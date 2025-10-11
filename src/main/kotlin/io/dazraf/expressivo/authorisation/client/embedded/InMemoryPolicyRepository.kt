package io.dazraf.expressivo.authorisation.client.embedded

import io.dazraf.expressivo.authorisation.core.Action
import io.dazraf.expressivo.authorisation.core.Policy
import io.dazraf.expressivo.authorisation.core.PolicyBuilder
import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.ResourceMapper
import kotlin.reflect.KClass

data class InMemoryPolicyRepository<Resource : Any, Operation : Any>(
    override val kind: String,
    val resourceClass: KClass<Resource>,
    val resourceMapper: ResourceMapper<Resource>
) : PolicyRepository<Resource, Operation> {
    private val policies = mutableMapOf<String, Policy<Resource, Operation>>()

    override val resourceAttributeNames: Set<String> by lazy {  resourceMapper.resourceAttributeNames }

    override fun findPolicies(request: Request<Resource, Operation>): List<Policy<Resource, Operation>> {
        return policies.values.filter { policy ->
            policy.resourceAttributes.matches(request.resource, resourceMapper) && policy.operation == request.operation
        }
    }

    override fun verifyRequest(request: Request<Resource, Operation>): Action {
        return findPolicies(request).stream()
            .map { policy -> policy.evaluate(request) }
            .filter { it == Action.Deny }
            .findFirst().orElse(Action.Allow)
    }

    override fun createPolicy(block: PolicyBuilder<Resource, Operation>.() -> Unit): Policy<Resource, Operation> {
        val policy = PolicyBuilder<Resource, Operation>(resourceMapper).apply(block).build()
        if (policies.containsKey(policy.name)) {
            error("policy repository contains policy with the same name: ${policy.name}")
        }

        policies[policy.name] = policy
        return policy
    }
}