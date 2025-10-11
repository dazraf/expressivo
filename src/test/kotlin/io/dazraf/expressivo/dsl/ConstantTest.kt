package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.module.kotlin.readValue
import io.dazraf.expressivo.authorisation.ExampleResource
import io.dazraf.expressivo.authorisation.agnostic.Action
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.group
import io.dazraf.expressivo.jackson.JacksonEnv
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mvel2.MVEL

class ConstantTest {
    private val mapper = JacksonEnv.mapper

    @Test
    fun `that we can serialize and deserialize a constant`() {
        val constant = constant(42)
        val json = JacksonEnv.mapper.writeValueAsString(constant)
        val constant2 = mapper.readValue<Constant<Any, Int>>(json)
        assertEquals(constant, constant2)
        assertEquals(42, constant.resolve(Unit))
    }

    @Test
    fun `that we can extract a property`() {

        val expression = """
            if (request.resource.group == "Finance" && request.subject.toString() == "g:special-group") {
                Action.Allow
            } else {
                Action.Deny
            }
        """.trimIndent()

        val compiledExpression = MVEL.compileExpression(expression)
        val resource = ExampleResource(group = "Finance")
        val subject = group("special-group")
        val operation = "read-data"
        val request1 = Request(resource, subject, operation)
        val context = mapOf("request" to request1, "Action" to Action::class.java)
        val result1 = MVEL.executeExpression(compiledExpression, context)
        assertEquals(Action.Allow, result1)
    }
}