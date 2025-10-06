package io.dazraf.io.dazraf.expressivo.utils

import kotlin.ClassCastException
import kotlin.reflect.KClass

fun <T: Any> safeCast(value: Any?, clazz: KClass<T>): T? {
    @Suppress("UNCHECKED_CAST")
    return when {
        value == null -> null
        clazz.isInstance(value) -> value as T
        else -> throw ClassCastException("value ${value}:${value.javaClass.kotlin.qualifiedName} is not of type ${clazz.qualifiedName}")
    }
}