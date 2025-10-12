package io.dazraf.expressivo.authorisation.server.storage

import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class PersistentPolicyKindsRepositoryTest: AbstractDatabaseTest() {
    data class SomeResource(val id: String, val owner: String)
    private val attributes = defaultResourceMapper(SomeResource::class).resourceAttributeNames
    private val repository = PersistentPolicyKindsRepository()

    @Test
    fun `createPolicyKind should add a new policy kind`() {
        val kind = PolicyKind("testKind", attributes)
        repository.createPolicyKind(kind)
        val fetched = repository.getPolicyKind("testKind")
        assertNotNull(fetched)
        assertEquals("testKind", fetched?.kindName)
    }

    @Test
    fun `getPolicyKind should return null for non-existent kind`() {
        val result = repository.getPolicyKind("nonExistentKind")
        assertNull(result)
    }

    @Test
    fun `getPolicyKinds should return all created kinds`() {
        val kind1 = PolicyKind("kind1", attributes)
        val kind2 = PolicyKind("kind2", attributes)
        repository.createPolicyKind(kind1)
        repository.createPolicyKind(kind2)
        val kinds = repository.getPolicyKinds().map { it.kindName }
        assertTrue(kinds.contains("kind1"))
        assertTrue(kinds.contains("kind2"))
    }

    @Test
    fun `getPolicyRepository should return a repository for existing kind`() {
        val kind = PolicyKind("repoKind", attributes)
        repository.createPolicyKind(kind)
        val policyRepo = repository.getPolicyRepository<SomeResource>("repoKind")
        assertEquals("repoKind", policyRepo.kind)
    }
}