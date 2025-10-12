package io.dazraf.expressivo.authorisation.client.embedded

import io.dazraf.expressivo.authorisation.core.Policy
import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.ResourceMapper
import kotlin.reflect.KClass

data class InMemoryPolicyRepository<Resource : Any>(
    override val kind: String,
    val resourceClass: KClass<Resource>,
    val resourceMapper: ResourceMapper<Resource>
) : PolicyRepository<Resource> {
    private val policies = mutableMapOf<String, Policy<Resource>>()

    override val resourceAttributeNames: Set<String> by lazy {  resourceMapper.resourceAttributeNames }
    override val allPolicies: List<Policy<Resource>>
        get() = policies.values.toList()

    override fun findPolicies(request: Request<Resource>): List<Policy<Resource>> {
        return policies.values.filter { policy ->
            policy.resourceAttributes.matches(request.resource, resourceMapper) && policy.operation == request.operation
        }
    }

    override fun savePolicy(policy: Policy<Resource>) {
        if (policies.containsKey(policy.name)) {
            error("policy repository contains policy with the same name: ${policy.name}")
        }
        policies[policy.name] = policy
    }
}