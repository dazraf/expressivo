package io.dazraf.expressivo.dsl

import io.dazraf.io.dazraf.expressivo.dsl.constant
import io.dazraf.io.dazraf.expressivo.dsl.or
import io.dazraf.io.dazraf.expressivo.dsl.resolve
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test

class OrTest {
    @Test
    fun `that we can OR two boolean constants`() {
        assertTrue((constant(true) or constant(false)).resolve())
        assertFalse((constant(false) or constant(false)).resolve())
    }

    @Test
    fun `that we can chain multiple OR operations`() {
        val result = false or false or constant(true)
        assertTrue(result.resolve())
    }
}