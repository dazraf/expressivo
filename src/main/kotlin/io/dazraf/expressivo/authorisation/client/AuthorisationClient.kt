package io.dazraf.expressivo.authorisation.client

import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.ResourceMapper
import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import kotlin.reflect.KClass


interface AuthorisationClient {

    fun listPolicyKinds(): List<PolicyKind>

    fun <Resource : Any> createPolicyRepository(
        policyKind: String,
        resourceClass: KClass<Resource>,
        resourceMapper: ResourceMapper<Resource> = defaultResourceMapper(resourceClass)
    ): PolicyRepository<Resource>

    fun <Resource : Any> getPolicyRepository(kindName: String): PolicyRepository<Resource>
}

inline fun <reified Resource : Any> AuthorisationClient.createPolicyRepository(policyKind: String) =
    createPolicyRepository<Resource>(policyKind, Resource::class)

