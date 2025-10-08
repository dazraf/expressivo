package io.dazraf.expressivo.dsl

import io.dazraf.io.dazraf.expressivo.dsl.constant
import io.dazraf.io.dazraf.expressivo.dsl.switch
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

}