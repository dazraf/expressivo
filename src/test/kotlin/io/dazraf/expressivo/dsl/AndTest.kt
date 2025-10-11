package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.module.kotlin.readValue
import io.dazraf.expressivo.authorisation.ExampleResource
import io.dazraf.expressivo.jackson.JacksonEnv.mapper
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class AndTest {
    @Test
    fun `that we can AND two boolean constants`() {
        Assertions.assertFalse((constant(true) and constant(false)).resolve())
        Assertions.assertTrue((constant(true) and constant(true)).resolve())
    }

    @Test
    fun `can combine `() {
        val resource = ExampleResource(group = "Finance", desk = "Reporting")
        val isFinance = evaluator<ExampleResource, Boolean> {
            """
            group == "Finance"
            """.trimIndent()
        }
        val isReporting = evaluator<ExampleResource, Boolean> {
            """
            desk == "Reporting"
            """.trimIndent()
        }
        val isOk = constant(true)
        val isFinanceReporting = isOk and isFinance and isReporting

        Assertions.assertTrue(isFinanceReporting.resolve(resource))
    }

    @Test
    fun `that we can serialize`() {
        val and = constant(true) and constant(false)
        val json = mapper.writeValueAsString(and)
        val and2 = mapper.readValue<And<*>>(json)
        assertEquals(and, and2)
    }
}