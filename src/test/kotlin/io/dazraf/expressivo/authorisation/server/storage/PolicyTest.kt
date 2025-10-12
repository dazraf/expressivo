package io.dazraf.expressivo.authorisation.server.storage

import io.dazraf.expressivo.authorisation.core.Action
import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import io.dazraf.expressivo.authorisation.core.policy
import io.dazraf.expressivo.dsl.constant
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PolicyTest: AbstractDatabaseTest() {
    data class MyResource(
        val company: String,
        val department: String? = null,
        val city: String? = null,
        val documentId: String? = null
    )

    enum class MyResourceOps {
        Read
    }
    private val resourceMapper = defaultResourceMapper(MyResource::class)

    @Test
    fun `that we can create a policy kind and policy and retrieve them`() {
        val policyKind1 = PolicyKind("kind-1", resourceMapper.resourceAttributeNames)
        // SAVE PolicyKind
        val policy1 = policy<MyResource, MyResourceOps> {
            name = "policy-1"
            description = "my policy"
            resource = MyResource(
                company = "my-company"
            )
            operation = MyResourceOps.Read
            verify = constant { Action.Allow }
        }
        // SAVE Policy
        transaction {
            PolicyKindEntity.new {
                this.policyKind = policyKind1
            }
            val policyKindEntity = PolicyKindEntity.find { PolicyKindTable.kind eq policyKind1.name }.first()
            PolicyEntity.new {
                this.policy = policy1
                this.kind = policyKindEntity
            }
        }

        val policies = transaction {
            PolicyEntity.all().map { it.policy }
        }
        assertEquals(1, policies.size)
        val loadedPolicy = policies.first()
        assertEquals(policy1, loadedPolicy)
    }
}