package io.dazraf.expressivo.authorisation.server.storage

import io.dazraf.expressivo.authorisation.core.Action
import io.dazraf.expressivo.authorisation.core.Policy
import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.core.PolicyRepository
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.Subject
import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import io.dazraf.expressivo.authorisation.core.policy
import io.dazraf.expressivo.dsl.constant
import kotlin.test.BeforeTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class PersistentPolicyRepositoryTest : AbstractDatabaseTest() {

    data class TestResource(val attr1: String, val attr2: String)

    private val policyKind = PolicyKind("testKind", setOf("attr1", "attr2"))
    private val resourceMapper = defaultResourceMapper(TestResource::class)
    private val policyKindRepo = PersistentPolicyKindsRepository()
    private lateinit var repository: PolicyRepository<TestResource>

    @BeforeTest
    fun setUp() {
        policyKindRepo.createPolicyKind(policyKind)
        repository = policyKindRepo.getPolicyRepository(policyKind.kindName, resourceMapper)
    }

    @Test
    fun `kind returns policyKind kindName`() {
        assertEquals("testKind", repository.kind)
    }

    @Test
    fun `resourceAttributeNames returns policyKind resourceAttributeNames`() {
        assertEquals(setOf("attr1", "attr2"), repository.resourceAttributeNames)
    }

    @Test
    fun `savePolicy adds a policy and allPolicies returns it`() {
        val policy = createPolicy()
        repository.savePolicy(policy)
        assertTrue(repository.allPolicies.contains(policy))
    }

    @Test
    fun `findPolicies returns matching policies`() {
        val policy1 = createPolicy()
        repository.savePolicy(policy1)
        val request = Request(
            resource = TestResource("value1", "value2"),
            operation = "read",
            subject = Subject.User("user1")
        )
        val policies = repository.findPolicies(request)
        assertTrue(policies.contains(policy1))
    }

    @Test
    fun `findPolicies returns empty when no policies match`() {
        val request = Request<TestResource>(
            resource = TestResource("foo", "bar"),
            operation = "read",
            subject = Subject.User("user1")
        )
        val policies = repository.findPolicies(request)
        assertTrue(policies.isEmpty())
    }

    private fun createPolicy(): Policy<TestResource> {
        val policy = policy<TestResource> {
            resource = TestResource("value1", "value2")
            name = "policy1"
            description = "a policy"
            operation = "read"
            verify = constant { Action.Allow }
        }
        return policy
    }

}