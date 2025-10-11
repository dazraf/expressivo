package io.dazraf.expressivo.utils

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class TypesafeUtilsTest {
    @Test
    fun `safeCast returns value when type matches`() {
        val value: Any = "hello"
        val result = safeCast<String>(value)
        Assertions.assertEquals("hello", result)
    }

    @Test
    fun `safeCast throws when type does not match`() {
        val value: Any = 123
        Assertions.assertThrows(ClassCastException::class.java) {
            safeCast<String>(value)
        }
    }

    @Test
    fun `safeCast works with custom class`() {
        data class Foo(val x: Int)

        val foo: Any = Foo(42)
        val result = safeCast<Foo>(foo)
        Assertions.assertEquals(Foo(42), result)
    }

    @Test
    fun `safeCast throws with null value`() {
        val value: Any? = null
        Assertions.assertNull(safeCast<String>(value))
    }
}