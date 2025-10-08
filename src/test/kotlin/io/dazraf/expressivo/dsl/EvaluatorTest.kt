package io.dazraf.expressivo.dsl

import io.dazraf.io.dazraf.expressivo.domain.agnostic.Action
import io.dazraf.io.dazraf.expressivo.domain.agnostic.group
import io.dazraf.io.dazraf.expressivo.domain.agnostic.policy
import io.dazraf.io.dazraf.expressivo.domain.agnostic.request
import io.dazraf.expressivo.domain.ExampleResource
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

        val res1 = ExampleResource(group = "Trading", desk = "FX", documentName = "Report-1")
        val allowedSubject = group("fx-group")
        val notAllowedSubject = group("finance-group")

        // set up a context - this could be a weaker type like a Map as well
        val policy = policy {
            resourceTemplate = res1
            operation = "read-data"
            subject = allowedSubject
            verify = evaluator {
                """
                if (request.resource.group == "Trading" && request.subject.toString() == "g:fx-group")
                    action.Allow
                else 
                    action.Deny
                """.trimIndent()
            }
        }
        val request = request {
            resource = res1
            subject = allowedSubject
            operation = "read-data"
        }
        assertEquals(Action.Allow, policy.verify(request))
    }

    @Test
    fun `that we can serialize and deserialize an evaluator and it still works`() {
        val evaluator = evaluator<Any, Action> {"Action.Allow" }

        val json = mapper.writeValueAsString(evaluator)
        @Suppress("UNCHECKED_CAST") val evaluator2 = mapper.readValue(json, Evaluator::class.java) as Evaluator<Any, Action>
        val result = evaluator.resolve(mapOf("Action" to Action::class.java))
        assertEquals(Action.Allow, result)
    }
}