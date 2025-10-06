package io.dazraf.expressivo

import io.dazraf.io.dazraf.expressivo.utils.safeCast
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import kotlin.ClassCastException

class TypesafeUtilsTest {
    @Test
    fun `safeCast returns value when type matches`() {
        val value: Any = "hello"
        val result = safeCast(value, String::class)
        assertEquals("hello", result)
    }

    @Test
    fun `safeCast throws when type does not match`() {
        val value: Any = 123
        assertThrows(ClassCastException::class.java) {
            safeCast(value, String::class)
        }
    }

    @Test
    fun `safeCast works with custom class`() {
        data class Foo(val x: Int)
        val foo: Any = Foo(42)
        val result = safeCast(foo, Foo::class)
        assertEquals(Foo(42), result)
    }

    @Test
    fun `safeCast throws with null value`() {
        val value: Any? = null
        assertNull(safeCast(value, String::class))
    }
}