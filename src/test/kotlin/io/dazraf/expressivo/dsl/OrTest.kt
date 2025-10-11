package io.dazraf.expressivo.dsl

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class OrTest {
    @Test
    fun `that we can OR two boolean constants`() {
        val or1: Getter<Unit, Boolean> = constant(true) or constant(false)
        val or2: Getter<Unit, Boolean> = constant(false) or constant(false)
        assertTrue(or1.resolve())
        assertFalse(or2.resolve())
    }

    @Test
    fun `that we can chain multiple OR operations`() {
        val result = false or constant(true) or false
        assertTrue(result.resolve())
    }
}