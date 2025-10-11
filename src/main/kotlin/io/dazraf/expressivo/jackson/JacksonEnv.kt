package io.dazraf.expressivo.jackson

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator
import com.fasterxml.jackson.module.kotlin.KotlinModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import kotlin.reflect.KClass

object JacksonEnv {
    val mapper: ObjectMapper

    init {
        val kotlinModule = KotlinModule.Builder()
            .build()

        kotlinModule
            .addSerializer(KClass::class.java, KClassSerializer())
            .addDeserializer(KClass::class.java, KClassDeserializer())
        mapper = jacksonObjectMapper()
            .registerModule(kotlinModule)
            .enable(SerializationFeature.INDENT_OUTPUT)
            .activateDefaultTypingAsProperty(
                BasicPolymorphicTypeValidator.builder().allowIfBaseType(Any::class.java).build(),
                ObjectMapper.DefaultTyping.EVERYTHING,
                "@type"
            )
    }
}