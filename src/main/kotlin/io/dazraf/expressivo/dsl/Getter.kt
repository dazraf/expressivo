package io.dazraf.expressivo.dsl

fun interface Getter<in Context, out Value> {
    fun resolve(context: Context): Value
}

fun <V> Getter<Unit, V>.resolve() = resolve(Unit)