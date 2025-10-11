package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("constant")
data class Constant<Context, Value>(val value: Value) : Getter<Context, Value> {
    override fun resolve(context: Context) = value
}

fun <T> constant(value: T): Constant<in Any, T> = Constant(value)
fun <T> constant(fn: () -> T): Constant<in Any, T> = Constant(fn())