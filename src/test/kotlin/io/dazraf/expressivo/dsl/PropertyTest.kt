package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.module.kotlin.readValue
import io.dazraf.expressivo.jackson.JacksonEnv.mapper
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PropertyTest {
    data class Baz(val value: String)
    data class Bar(val baz: Baz)
    data class Foo(val bar: Bar)

    @Test
    fun `that we can create a property and use it to get values`() {
        val foo = Foo(Bar(Baz("Hello, Property!")))
        val barProperty = property<Foo, String>("bar.baz.value")
        val bazValue = barProperty.resolve(foo)
        assertEquals(foo.bar.baz.value, bazValue)
    }

    @Test
    fun `that we can serialize to json`() {
        val barProperty = property<Foo, Bar>("bar")
        val json = mapper.writeValueAsString(barProperty)
        val barProperty2 = mapper.readValue<Property<Foo, Bar>>(json)
        assertEquals(barProperty, barProperty2)
    }
}