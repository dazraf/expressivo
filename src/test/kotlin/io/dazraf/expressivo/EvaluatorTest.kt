package io.dazraf.expressivo

import io.dazraf.expressivo.domain.agnostic.Action
import io.dazraf.expressivo.domain.agnostic.group
import io.dazraf.expressivo.domain.specialised.ExampleResource
import io.dazraf.io.dazraf.expressivo.dsl.Evaluator
import io.dazraf.io.dazraf.expressivo.jackson.JacksonEnv
import io.dazraf.io.dazraf.expressivo.dsl.evaluator
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class EvaluatorTest {
    private val mapper = JacksonEnv.mapper

    data class AdditionParams(val x: Int, val y: Int)

    @Test
    fun `should evaluate script and return result as Int`() {
        val provider = Evaluator<AdditionParams, Int>("x + y", Int::class)
        val context = AdditionParams(2, 3)
        val result = provider.resolve(context)
        assertEquals(5, result)
    }

    @Test
    fun `should throw ClassCastException if result type does not match`() {
        val provider = Evaluator<AdditionParams, String>("x + y", String::class)
        val context = AdditionParams(2, 3)
        assertThrows(ClassCastException::class.java) {
            provider.resolve(context)
        }
    }

    @Test
    fun `should evaluate script and return result as String`() {
        val provider = Evaluator<AdditionParams, String>("'sum=' + (x + y)", String::class)
        val context = AdditionParams(2, 3)
        val result = provider.resolve(context)
        assertEquals("sum=5", result)
    }

    @Test
    fun `should be able to map from a parameter to an enum value`() {

        val resource = ExampleResource(group = "Trading", desk = "FX", documentName = "Report-1")
        val allowedSubject = group("fx-group")
        val notAllowedSubject = group("finance-group")

        // setup a context - this could be a strong type as well
        val context = mapOf(
            "resource" to resource,
            "subject" to allowedSubject,
            "operation" to "read-data",
            "Action" to Action::class.java
        )
        val policy = evaluator<Map<String, Any>, Action>(
            """
            if (resource.group == "Trading" && subject.toString() == "g:fx-group")
                Action.Allow
            else 
                Action.Deny
            """.trimIndent()
        )
        assertEquals(Action.Allow, policy.resolve(context))

        // try with a subject that is not allowed
        val context2 = context.toMutableMap()
        context2["subject"] = notAllowedSubject
        assertEquals(Action.Deny, policy.resolve(context2))

        val json = mapper.writeValueAsString(policy)
        println(json)
    }

    @Test
    fun `that we can serialize and deserialize an evaluator and it still works`() {
        val evaluator = evaluator<Any, Action>("Action.Allow")

        val json = mapper.writeValueAsString(evaluator)
        @Suppress("UNCHECKED_CAST") val evaluator2 = mapper.readValue(json, Evaluator::class.java) as Evaluator<Any, Action>
        val result = evaluator.resolve(mapOf("Action" to Action::class.java))
        assertEquals(Action.Allow, result)
    }
}