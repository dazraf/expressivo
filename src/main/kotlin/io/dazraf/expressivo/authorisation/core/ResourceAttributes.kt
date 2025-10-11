package io.dazraf.expressivo.authorisation.core

data class ResourceAttributes<R : Any>(val parts: Map<String, Any> = emptyMap()) {
    fun matches(resourceAttributes: ResourceAttributes<R>): Boolean {
        return parts.all { (k, v) -> resourceAttributes.parts[k] == v }
    }

    fun matches(resource: R, resourceMapper: ResourceMapper<R>) =
        matches(resourceMapper.fromResource(resource))
}