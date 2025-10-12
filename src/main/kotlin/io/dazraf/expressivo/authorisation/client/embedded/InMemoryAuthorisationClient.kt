package io.dazraf.expressivo.authorisation.client.embedded

import io.dazraf.expressivo.authorisation.client.AuthorisationClient
import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.ResourceMapper
import kotlin.reflect.KClass

class InMemoryAuthorisationClient : AuthorisationClient {
    private val kinds = mutableMapOf<String, InMemoryPolicyRepository<*, *>>()
    override fun listPolicyKinds(): List<PolicyKind> {
        return kinds.values.map {
            PolicyKind(it.kind, it.resourceAttributeNames)
        }
    }

    override fun <Resource : Any, Operation : Any> createPolicyRepository(
        policyKind: String,
        resourceClass: KClass<Resource>,
        resourceMapper: ResourceMapper<Resource>
    ): PolicyRepository<Resource, Operation> {
        if (kinds.containsKey(policyKind)) {
            error("Kind already registered: $policyKind")
        }
        val policyRepository = InMemoryPolicyRepository<Resource, Operation>(policyKind, resourceClass, resourceMapper)
        kinds[policyKind] = policyRepository
        return policyRepository
    }

    override fun <Resource : Any, Operation : Any> getPolicyRepository(kindName: String): PolicyRepository<Resource, Operation> {
        val repo = kinds[kindName] ?: error("Kind not registered: $kindName")
        @Suppress("UNCHECKED_CAST")
        return repo as PolicyRepository<Resource, Operation>
    }
}
