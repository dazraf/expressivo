package io.dazraf.expressivo.authorisation

import io.dazraf.expressivo.authorisation.EndToEndTests.MyResourceAccessOperation.READ
import io.dazraf.expressivo.authorisation.agnostic.Action
import io.dazraf.expressivo.authorisation.agnostic.policy
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.Subject
import io.dazraf.expressivo.dsl.Getter
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFails
import kotlin.test.assertSame
import kotlin.test.assertTrue

class EndToEndTests {
    data class MyResource(
        val company: String,
        val department: String? = null,
        val city: String? = null,
        val documentId: String? = null
    )

    enum class MyResourceAccessOperation {
        READ,
        WRITE
    }

    @Test
    fun `that in memory client correctly handles searches for unknown kinds`() {
        val authClient: AuthorisationClient = AuthorisationClientFactory(InMemoryConfiguration).create()
        val policyKinds = authClient.listPolicyKinds()
        assertTrue(policyKinds.isEmpty())
        assertFails {
            authClient.getPolicyRepository<MyResource, MyResourceAccessOperation>("unknown kind")
        }
    }

    @Test
    fun `that we can create a policy repository`() {
        val repositoryKind = "document-access"
        val authClient: AuthorisationClient = AuthorisationClientFactory(InMemoryConfiguration).create()
        val exampleResource = MyResource(company = "Acme", department = "Engineering", city = "London")
        val repository = authClient.createPolicyRepository<MyResource, MyResourceAccessOperation>(repositoryKind, MyResource::class)
        assertEquals(1, authClient.listPolicyKinds().size)
        assertEquals(repositoryKind, repository.kind)
        assertSame(repository, authClient.getPolicyRepository<MyResource, MyResourceAccessOperation>("document-access"))
    }

    @Test
    fun `that we can register a policy and retrieve it`() {
        val repositoryKind = "document-access"
        val authClient: AuthorisationClient = AuthorisationClientFactory(InMemoryConfiguration).create()
        val repository = authClient.createPolicyRepository<MyResource, MyResourceAccessOperation>(repositoryKind)
        val p1 = repository.createPolicy {
            resource = MyResource(company = "Acme", city = "London")
            operation = READ
            verify = Getter { Action.Allow }
        }
        val policies = repository.findPolicies(Request(
            MyResource(company = "Acme", "Sales", "London", "doc-1"),
            Subject.User("user-1"),
            READ
        ))
        assertEquals(1, policies.size)
        assertSame(p1, policies[0])
    }

}