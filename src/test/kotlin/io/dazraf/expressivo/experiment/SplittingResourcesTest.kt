package io.dazraf.expressivo.experiment

import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import org.junit.jupiter.api.Test
import kotlin.test.assertTrue

class SplittingResourcesTest {

    @Test
    fun `that we can split a resource into its parts`() {
        val resourceMapper = defaultResourceMapper(Resource::class)
        val resourceMap = resourceMapper.fromResource(
            Resource(
                "Finance",
                "Document"
            )
        )

        val resource = Resource(
            "Finance",
            "Document",
            "Confidential"
        )
        assertTrue(resourceMap.matches(resourceMapper.fromResource(resource)), "Template should match resource")
    }
}

