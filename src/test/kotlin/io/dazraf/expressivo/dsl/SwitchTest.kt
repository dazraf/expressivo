package io.dazraf.expressivo.dsl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SwitchTest {
    @Test
    fun `that we can switch on a value`() {
        val s = switch(constant("B")) {
            case("A") {
                constant("Value is A")
            }
            case("B") {
                constant("Value is B")
            }
            case("C") {
                constant("Value is C")
            }
        }
        assertEquals("Value is B", s.resolve(Unit))
    }

    @Test
    fun `that we can switch on a value with default`() {
        val s = switch(constant("B")) {
            case("A") {
                constant("Value is A")
            }
            default {
                constant("Value is something else")
            }
        }
        assertEquals("Value is something else", s.resolve(Unit))
    }

    @Test
    fun `that we can switch on booleans`() {
        val s = switch(constant(true)) {
            case(false) {
                constant("Value is false")
            }
            default {
                constant("Value is true")
            }
        }
        assertEquals("Value is true", s.resolve(Unit))
    }

    @Test
    fun `that we can switch on integers`() {
        val s = switch(constant(3)) {
            case(1) {
                constant("Value is 1")
            }
            case(2) {
                constant("Value is 2")
            }
            case(3) {
                constant("Value is 3")
            }
            default {
                constant("Value is something else")
            }
        }
        assertEquals("Value is 3", s.resolve(Unit))
    }
}