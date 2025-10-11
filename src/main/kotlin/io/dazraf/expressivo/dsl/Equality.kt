package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("equals")
data class Equality<C, V>(
    val lhsProvider: Getter<C, V>,
    val rhsProvider: Getter<C, V>
) : Getter<C, Boolean> {
    override fun resolve(context: C): Boolean {
        return lhsProvider.resolve(context) == rhsProvider.resolve(context)
    }
}

infix fun <C, V> Getter<C, V>.eq(other: Getter<C, V>): Equality<C, V> =
    Equality(this, other)

fun <V> Equality<Unit, V>.resolve(): Boolean = resolve(Unit)