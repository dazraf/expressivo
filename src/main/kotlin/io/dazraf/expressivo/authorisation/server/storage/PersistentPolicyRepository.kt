package io.dazraf.expressivo.authorisation.server.storage

import io.dazraf.expressivo.authorisation.core.Policy
import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.ResourceMapper
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class PersistentPolicyRepository<R : Any>(
    private val policyKind: PolicyKind,
    private val resourceMapper: ResourceMapper<R>
) : PolicyRepository<R> {
    override val kind: String
        get() = policyKind.kindName
    override val resourceAttributeNames: Set<String>
        get() = policyKind.resourceAttributeNames

    override val allPolicies: List<Policy<R>>
        get() = transaction {
            PolicyEntity.all().map {
                @Suppress("UNCHECKED_CAST")
                it.policy as Policy<R>
            }
        }

    override fun findPolicies(request: Request<R>): List<Policy<R>> {
        return allPolicies.filter {
            it.resourceAttributes.matches(request.resource, resourceMapper)
        }
    }

    override fun savePolicy(policy: Policy<R>) {
        transaction {
            val policyKindEntity = PolicyKindEntity.find { PolicyKindTable.kind eq policyKind.kindName }.firstOrNull()
                ?: error("No such policy kind: ${policyKind.kindName}")
            PolicyEntity.new {
                this.kind = policyKindEntity
                this.policy = policy
            }
        }
    }
}