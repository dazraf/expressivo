package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.module.kotlin.readValue
import io.dazraf.expressivo.jackson.JacksonEnv.mapper
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class LensTest {
    data class Bar(val baz: String)
    data class Foo(val bar: Bar)

    @Test
    fun `that we can create a lens and use it to get values`() {
        val foo = Foo(Bar("Hello, Lens!"))
        val barProperty = property<Foo, Bar>("bar")
        val bazProperty = barProperty.applyLens { it.baz }
        val result = bazProperty.resolve(foo)
        assert(result == "Hello, Lens!")
    }

    @Test
    fun `that we can serialize a lens`() {
        val barProperty = property<Foo, Bar>("bar")
        val bazProperty = barProperty.applyLens( property<Bar, String>("baz"))
        val foo = Foo(Bar("Hello, Lens!"))
        assertEquals(foo.bar.baz, bazProperty.resolve(foo))

        val json = mapper.writeValueAsString(bazProperty)
        val bazProperty2 = mapper.readValue<Lens<Foo, Bar, String>>(json)
        assertEquals(foo.bar.baz, bazProperty2.resolve(foo))
        assertEquals(bazProperty, bazProperty2)
    }
}