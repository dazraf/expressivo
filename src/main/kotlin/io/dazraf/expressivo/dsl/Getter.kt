package io.dazraf.io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes(
    JsonSubTypes.Type(value = And::class, name = "and"),
    JsonSubTypes.Type(value = Constant::class, name = "constant"),
    JsonSubTypes.Type(value = Equality::class, name = "equality"),
    JsonSubTypes.Type(value = Evaluator::class, name = "script"),
    JsonSubTypes.Type(value = LensGetter::class, name = "lens"),
    JsonSubTypes.Type(value = Or::class, name = "or"),
    JsonSubTypes.Type(value = Property::class, name = "property"),
)
fun interface Getter<in Context, out Value> {
    fun resolve(context: Context): Value
}

fun <V> Getter<Unit, V>.resolve() = resolve(Unit)

fun <T, C> Getter<Unit, T>.lift(): Getter<C, T> = object : Getter<C, T> {
    override fun resolve(context: C): T = this@lift.resolve(Unit)
}