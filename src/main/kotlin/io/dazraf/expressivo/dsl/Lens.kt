package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("lens")
data class Lens<C, F, V>(val lensValue: Getter<C, F>, val value: Getter<F, V>) : Getter<C, V> {
    override fun resolve(context: C): V {
        val lens = lensValue.resolve(context)
        return value.resolve(lens)
    }
}

infix fun <C, F, V> Getter<C, F>.applyLens(value: Getter<F, V>): Lens<C, F, V> =
    Lens(this, value)