package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.module.kotlin.readValue
import io.dazraf.expressivo.authorisation.ExampleResource
import io.dazraf.expressivo.authorisation.agnostic.Action
import io.dazraf.expressivo.authorisation.agnostic.Policy
import io.dazraf.expressivo.authorisation.core.Request
import io.dazraf.expressivo.authorisation.core.SubjectInGroup
import io.dazraf.expressivo.authorisation.core.defaultResourceMapper
import io.dazraf.expressivo.authorisation.core.group
import io.dazraf.expressivo.authorisation.agnostic.policy
import io.dazraf.expressivo.authorisation.core.request
import io.dazraf.expressivo.authorisation.core.user
import io.dazraf.expressivo.jackson.JacksonEnv.mapper
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class EvaluatorTest {

    data class AdditionParams(val x: Int, val y: Int)

    @Test
    fun `should evaluate script and return result as Int`() {
        val provider = Evaluator<AdditionParams, Int>("x + y", Int::class.java)
        val context = AdditionParams(2, 3)
        val result = provider.resolve(context)
        assertEquals(5, result)
    }

    @Test
    fun `should throw ClassCastException if result type does not match`() {
        val provider = Evaluator<AdditionParams, String>("x + y", String::class.java)
        val context = AdditionParams(2, 3)
        assertThrows(ClassCastException::class.java) {
            provider.resolve(context)
        }
    }

    @Test
    fun `should evaluate script and return result as String`() {
        val provider = Evaluator<AdditionParams, String>("'sum=' + (x + y)", String::class.java)
        val context = AdditionParams(2, 3)
        val result = provider.resolve(context)
        assertEquals("sum=5", result)
    }

    @Suppress("UNCHECKED_CAST")
    @Test
    fun `should be able to map from a parameter to an enum value`() {
        val res1 = ExampleResource(group = "Trading", desk = "FX", documentName = "Report-1")
        val allowedSubject = group("fx-group")
        group("finance-group")

        // set up a context - this could be a weaker type like a Map as well
        val inGroup = SubjectInGroup<ExampleResource, String>(allowedSubject)
        val resourceMatch = evaluator<Request<ExampleResource, String>, Boolean> {
            """
                resource.group == "Trading"
            """.trimIndent()
        }
        val policy = policy<ExampleResource, String> {
            resource = res1
            operation = "read-data"
            verify = switch(inGroup and resourceMatch) {
                case(true) {
                    constant { Action.Allow }
                }
                default {
                    constant { Action.Deny }
                }
            }
        }

        val request = request {
            resource = res1
            subject = user("jim", listOf(allowedSubject))
            operation = "read-data"
        }

        assertEquals(Action.Allow, policy.evaluate(request))

        val json = mapper.writeValueAsString(policy)
        val policy2 = mapper.readValue<Policy<ExampleResource, String>>(json)

        assertEquals(Action.Allow, policy2.evaluate(request))
    }

    @Test
    fun `that we can serialize and deserialize an evaluator and it still works`() {
        val evaluator = evaluator<Any, Action> { "Action.Allow" }
        val json = mapper.writeValueAsString(evaluator)
        val evaluator2 = mapper.readValue<Evaluator<Any, Action>>(json)
        assertEquals(evaluator.script, evaluator2.script)
        assertEquals(evaluator, evaluator2)
    }
}