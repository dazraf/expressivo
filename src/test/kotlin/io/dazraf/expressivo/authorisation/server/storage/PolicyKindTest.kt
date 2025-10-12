package io.dazraf.expressivo.authorisation.server.storage

import io.dazraf.expressivo.authorisation.core.PolicyKind
import kotlin.test.assertEquals
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.junit.jupiter.api.Test

class PolicyKindTest: AbstractDatabaseTest() {
    @Test
    fun `that we can save and retrieve a policy kind`() {
        val policyKind = PolicyKind("kind-1", setOf("attr2", "attr1"))

        transaction {
            PolicyKindEntity.new {
                this.policyKind = policyKind
            }
        }
        val policyKinds = transaction {
            PolicyKindEntity.all().map { it.policyKind }.toList()
        }
        assertEquals(listOf(policyKind), policyKinds)
    }
}