package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName
import kotlin.test.assertEquals
import org.junit.jupiter.api.Test
import org.reflections.Reflections
import org.reflections.scanners.Scanners
import org.reflections.util.ClasspathHelper
import org.reflections.util.ConfigurationBuilder
import kotlin.test.assertTrue

class SerialisationTest {
    @Test
    fun `verify that all Getter implementations have jackson annotations`() {
        val reflections = Reflections(
            ConfigurationBuilder()
                // N.B. io.dazraf.expressivo doesn't work here for some reason
                .setUrls(ClasspathHelper.forPackage("io.dazraf"))
                .setScanners(Scanners.SubTypes)
        )
        val result = reflections.getSubTypesOf(Getter::class.java)
        assertTrue(result.isNotEmpty(), "No implementations of Getter found")
        result.forEach {
            val hasJsonTypeName = it.annotations.any { ann -> ann is JsonTypeName }
            assertTrue(hasJsonTypeName, "Missing JsonTypeName on ${it.name}")
            val jsonTypeInfo = it.annotations.filterIsInstance<JsonTypeInfo>()
            assertEquals(1, jsonTypeInfo.size, "Missing or multiple JsonTypeInfo on ${it.name}")
            assertEquals("@type",jsonTypeInfo[0].property, "JsonTypeInfo property must be '@type' on ${it.name}")
        }
    }
}