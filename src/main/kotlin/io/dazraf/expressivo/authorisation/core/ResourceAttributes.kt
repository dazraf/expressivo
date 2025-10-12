package io.dazraf.expressivo.authorisation.core

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("resource-attributes")
data class ResourceAttributes<R : Any>(val parts: Map<String, Any> = emptyMap()) {
    fun matches(resourceAttributes: ResourceAttributes<R>): Boolean {
        return parts.all { (k, v) -> resourceAttributes.parts[k] == v }
    }

    fun matches(resource: R, resourceMapper: ResourceMapper<R>) =
        matches(resourceMapper.fromResource(resource))
}