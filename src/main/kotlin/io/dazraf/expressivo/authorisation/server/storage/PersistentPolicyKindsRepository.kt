package io.dazraf.expressivo.authorisation.server.storage

import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.ResourceMapper
import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class PersistentPolicyKindsRepository {
    fun getPolicyKinds() = transaction {
        PolicyKindEntity.all().map {
            it.policyKind
        }
    }

    fun getPolicyKind(kindName: String): PolicyKind? = transaction {
        PolicyKindEntity.find { PolicyKindTable.kind eq kindName }.firstOrNull()?.policyKind
    }

    fun createPolicyKind(policyKind: PolicyKind) = transaction {
        PolicyKindEntity.new {
            this.policyKind = policyKind
        }
    }

    inline fun <reified Resource : Any> getPolicyRepository(
        kindName: String,
        resourceMapper: ResourceMapper<Resource> = defaultResourceMapper(Resource::class)
    ): PolicyRepository<Resource> {
        val policyKindEntity = transaction {
            PolicyKindEntity.find { PolicyKindTable.kind eq kindName }.firstOrNull()
                ?: error("No such policy kind: $kindName")
        }
        return PersistentPolicyRepository(policyKindEntity.policyKind, resourceMapper)
    }
}