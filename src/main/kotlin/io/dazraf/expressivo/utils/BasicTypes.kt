package io.dazraf.expressivo.utils

import kotlin.reflect.KClass

object BasicTypes {
    private val primitiveClasses = setOf(
        String::class,
        Int::class,
        Long::class,
        Double::class,
        Float::class,
        Boolean::class,
        Char::class,
        Byte::class,
        Short::class
    )

    fun <T: Any>isBasicType(kClass: KClass<T>): Boolean {
        return primitiveClasses.contains(kClass)
    }
}