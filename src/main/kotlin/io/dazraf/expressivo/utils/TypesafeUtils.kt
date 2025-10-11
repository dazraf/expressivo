package io.dazraf.expressivo.utils

fun <T : Any> safeCast(value: Any?, clazz: Class<T>): T? {
    val boxedClazz = when (clazz) {
        java.lang.Integer.TYPE -> Integer::class.java
        java.lang.Long.TYPE -> java.lang.Long::class.java
        java.lang.Double.TYPE -> java.lang.Double::class.java
        java.lang.Float.TYPE -> java.lang.Float::class.java
        java.lang.Boolean.TYPE -> java.lang.Boolean::class.java
        java.lang.Character.TYPE -> java.lang.Character::class.java
        java.lang.Short.TYPE -> java.lang.Short::class.java
        java.lang.Byte.TYPE -> java.lang.Byte::class.java
        java.lang.Void.TYPE -> java.lang.Void::class.java
        else -> clazz
    }

    @Suppress("UNCHECKED_CAST")
    return when {
        value == null -> null
        boxedClazz.isInstance(value) -> value as T
        else -> throw ClassCastException("value ${value}:${value.javaClass.kotlin.qualifiedName} is not of type ${clazz.name}")
    }
}

inline fun <reified T : Any> safeCast(value: Any?) = safeCast(value, T::class.java)