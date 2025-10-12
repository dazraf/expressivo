package io.dazraf.expressivo.authorisation.core

import io.dazraf.expressivo.utils.BasicTypes
import kotlin.reflect.KClass
import kotlin.reflect.full.memberProperties

interface ResourceMapper<Resource : Any> {
    val resourceAttributeNames: Set<String>
    fun fromResource(resource: Resource): ResourceAttributes<Resource>
}

fun <Resource : Any> defaultResourceMapper(resourceKlass: KClass<Resource>): ResourceMapper<Resource> {
    return object : ResourceMapper<Resource> {
        override val resourceAttributeNames: Set<String> by lazy {
            resourceKlass.memberProperties.map { it.name }.toSet()
        }

        override fun fromResource(resource: Resource): ResourceAttributes<Resource> {
            val map = when {
                BasicTypes.isBasicType(resourceKlass) -> mapOf("value" to resource)
                else -> resource::class.memberProperties
                    .map { it.name to it.call(resource) }
                    .filter { (_, v) -> v != null }
                    .associate { (k, v) -> k to v as Any }
            }
            return ResourceAttributes(map)
        }
    }
}