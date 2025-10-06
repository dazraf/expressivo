package io.dazraf.io.dazraf.expressivo.dsl

data class Constant<Context, Value>(val value: Value) : Getter<Context, Value> {
    override fun resolve(context: Context) = value
}

fun <T> constant(value: T): Constant<in Any, T> = Constant(value)