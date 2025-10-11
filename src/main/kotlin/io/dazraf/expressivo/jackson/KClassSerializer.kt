package io.dazraf.expressivo.jackson

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonDeserializer
import com.fasterxml.jackson.databind.JsonSerializer
import com.fasterxml.jackson.databind.SerializerProvider
import kotlin.reflect.KClass

class KClassSerializer : JsonSerializer<KClass<*>>() {
    override fun serialize(
        value: KClass<*>,
        gen: JsonGenerator,
        serializers: SerializerProvider
    ) {
        gen.writeString(value.qualifiedName)
    }
}

class KClassDeserializer : JsonDeserializer<KClass<*>>() {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): KClass<*> {
        val className = p.text
        val clazz = Class.forName(className)
        return clazz.kotlin
    }
}