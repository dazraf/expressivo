package io.dazraf.expressivo

import io.dazraf.expressivo.domain.specialised.ExampleResource
import io.dazraf.io.dazraf.expressivo.dsl.and
import io.dazraf.io.dazraf.expressivo.dsl.constant
import io.dazraf.io.dazraf.expressivo.dsl.evaluator
import io.dazraf.io.dazraf.expressivo.dsl.resolve
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class AndTest {
    @Test
    fun `that we can AND two boolean constants`() {
        assertFalse((constant(true) and constant(false)).resolve())
        assertTrue((constant(true) and constant(true)).resolve())
    }

    @Test
    fun `can combine `() {
        val resource = ExampleResource(group = "Finance", desk = "Reporting")
        val isFinance = evaluator<ExampleResource, Boolean>(
            """
            group == "Finance"
            """.trimIndent()
        )
        val isReporting = evaluator<ExampleResource, Boolean>(
            """
            desk == "Reporting"
            """.trimIndent()
        )
        val isOk = constant(true)
        val isFinanceReporting = isOk and isFinance and isReporting

        assertTrue(isFinanceReporting.resolve(resource))
    }
}