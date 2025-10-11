package io.dazraf.expressivo.authorisation

import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.ResourceMapper
import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import kotlin.reflect.KClass

interface AuthorisationClient {
    fun listPolicyKinds(): List<AuthorisationKind>

    fun <Resource : Any, Operation : Any> createPolicyRepository(
        policyKind: String,
        resourceClass: KClass<Resource>,
        resourceMapper: ResourceMapper<Resource> = defaultResourceMapper(resourceClass)
    ): PolicyRepository<Resource, Operation>

    fun <Resource : Any, Operation : Any> getPolicyRepository(kindName: String): PolicyRepository<Resource, Operation>
}

inline fun <reified Resource : Any, Operation : Any> AuthorisationClient.createPolicyRepository(policyKind: String) =
    createPolicyRepository<Resource, Operation>(policyKind, Resource::class)