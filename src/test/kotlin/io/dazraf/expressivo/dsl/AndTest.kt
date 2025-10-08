package io.dazraf.expressivo.dsl

import io.dazraf.expressivo.domain.ExampleResource
import io.dazraf.io.dazraf.expressivo.dsl.and
import io.dazraf.io.dazraf.expressivo.dsl.constant
import io.dazraf.io.dazraf.expressivo.dsl.evaluator
import io.dazraf.io.dazraf.expressivo.dsl.resolve
import org.junit.jupiter.api.Assertions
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
}