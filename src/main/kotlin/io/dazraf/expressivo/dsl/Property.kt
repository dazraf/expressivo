package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("property")
data class Property<C, V>(val propertyPath: String) : Getter<C, V> {
    init {
        // check for injection vulnerabilities
        require(propertyPath.matches(Regex("^[a-zA-Z_][a-zA-Z0-9_.]*$"))) {
            "Invalid property path: $propertyPath"
        }
    }
    private val evaluator: Getter<C, V> = evaluator { propertyPath }
    override fun resolve(context: C): V {
        return evaluator.resolve(context)
    }
}

fun <C, V> property(propertyPath: String) = Property<C, V>(propertyPath)