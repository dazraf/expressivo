package io.dazraf.expressivo

import io.dazraf.expressivo.domain.agnostic.Action
import io.dazraf.expressivo.domain.specialised.ExampleResource
import io.dazraf.expressivo.domain.agnostic.Subject.Companion.group
import io.dazraf.expressivo.domain.agnostic.Request
import io.dazraf.io.dazraf.expressivo.dsl.Constant
import io.dazraf.io.dazraf.expressivo.jackson.JacksonEnv
import io.dazraf.io.dazraf.expressivo.dsl.constant
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mvel2.MVEL

class ConstantTest {
    private val mapper = JacksonEnv.mapper

    @Test
    fun `that we can serialize and deserialize a constant`() {
        val constant = constant(42)
        val json = JacksonEnv.mapper.writeValueAsString(constant)
        println(json)
        val constant2 = mapper.readValue(json, Constant::class.java)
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