package io.dazraf.expressivo.authorisation.client.embedded

import io.dazraf.expressivo.authorisation.core.Policy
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
    override val allPolicies: List<Policy<Resource, Operation>>
        get() = policies.values.toList()

    override fun findPolicies(request: Request<Resource, Operation>): List<Policy<Resource, Operation>> {
        return policies.values.filter { policy ->
            policy.resourceAttributes.matches(request.resource, resourceMapper) && policy.operation == request.operation
        }
    }

    override fun savePolicy(policy: Policy<Resource, Operation>) {
        if (policies.containsKey(policy.name)) {
            error("policy repository contains policy with the same name: ${policy.name}")
        }
        policies[policy.name] = policy
    }
}