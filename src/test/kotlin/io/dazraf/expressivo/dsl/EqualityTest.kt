package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.module.kotlin.readValue
import io.dazraf.expressivo.jackson.JacksonEnv.mapper
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class EqualityTest {
    @Test
    fun `that we can test equality of two constants`() {
        val eq1 = constant(5) eq constant(5)
        val eq2 = constant(5) eq constant(6)
        assertTrue(eq1.resolve())
        assertFalse(eq2.resolve())
    }

    @Test
    fun `that we can serialize equality expressions`() {
        val eq = constant("test") eq constant("test")
        val json = mapper.writeValueAsString(eq)
        val eq2 = mapper.readValue<Equality<*, *>>(json)
        // check the types of lhs and rhs
        assertEquals(eq.lhsProvider, eq2.lhsProvider)
        assertEquals(eq.rhsProvider, eq2.rhsProvider)
        assertEquals(eq, eq2)
    }
}