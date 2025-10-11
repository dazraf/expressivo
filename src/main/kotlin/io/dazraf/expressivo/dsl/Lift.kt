package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("lift")
data class Lift<C, V>(val getter: Getter<Unit, V>) : Getter<C, V> {
    override fun resolve(context: C): V = getter.resolve(Unit)
}

fun <V, C> Getter<Unit, V>.lift(): Getter<C, V> = Lift(this)