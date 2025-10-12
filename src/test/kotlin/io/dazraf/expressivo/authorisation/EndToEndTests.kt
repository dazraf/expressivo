package io.dazraf.expressivo.authorisation

import io.dazraf.expressivo.authorisation.EndToEndTests.MyResourceAccessOperation.READ
import io.dazraf.expressivo.authorisation.client.AuthorisationClient
import io.dazraf.expressivo.authorisation.client.AuthorisationClientFactory
import io.dazraf.expressivo.authorisation.client.embedded.InMemoryConfiguration
import io.dazraf.expressivo.authorisation.client.createPolicyRepository
import io.dazraf.expressivo.authorisation.core.Action
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.Subject
import io.dazraf.expressivo.authorisation.core.createPolicy
import io.dazraf.expressivo.authorisation.core.verifyRequest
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
        READ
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
        val repositoryKind = "test-kind-1"
        val authClient: AuthorisationClient = AuthorisationClientFactory(InMemoryConfiguration).create()
        val policyRepository = authClient.createPolicyRepository<MyResource, MyResourceAccessOperation>(repositoryKind, MyResource::class)
        assertEquals(1, authClient.listPolicyKinds().size)
        assertEquals(repositoryKind, policyRepository.kind)
        assertSame(policyRepository, authClient.getPolicyRepository(repositoryKind))
    }

    @Test
    fun `that we can register a policy and retrieve it`() {
        val repositoryKind = "test-kind-2"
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

    @Test
    fun `that we can register a policy with partial resource and match correctly`() {
        val repositoryKind = "test-kind-3"
        val authClient: AuthorisationClient = AuthorisationClientFactory(InMemoryConfiguration).create()
        val repository = authClient.createPolicyRepository<MyResource, MyResourceAccessOperation>(repositoryKind)
        repository.createPolicy {
            resource = MyResource(company = "Acme", city = "London")
            operation = READ
            verify = Getter { Action.Allow }
        }

        val request = Request(
            MyResource(company = "Acme", "Sales", "London", "doc-1"),
            Subject.User("user-1"),
            READ
        )
        val result = repository.verifyRequest(request)
        assertEquals(Action.Allow, result)
    }
}