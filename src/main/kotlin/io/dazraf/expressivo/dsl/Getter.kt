package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo
import io.dazraf.expressivo.authorisation.core.SubjectInGroup

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "@type"
)
@JsonSubTypes(
    JsonSubTypes.Type(value = And::class, name = "and"),
    JsonSubTypes.Type(value = Constant::class, name = "constant"),
    JsonSubTypes.Type(value = Equality::class, name = "equals"),
    JsonSubTypes.Type(value = Lens::class, name = "lens"),
    JsonSubTypes.Type(value = Lift::class, name = "lift"),
    JsonSubTypes.Type(value = Or::class, name = "or"),
    JsonSubTypes.Type(value = Property::class, name = "property"),
    JsonSubTypes.Type(value = Script::class, name = "script"),
    JsonSubTypes.Type(value = SubjectInGroup::class, name = "subjectInGroup"),
    JsonSubTypes.Type(value = Switch::class, name = "switch")
)
fun interface Getter<in Context, out Value> {
    fun resolve(context: Context): Value
}

fun <V> Getter<Unit, V>.resolve() = resolve(Unit)