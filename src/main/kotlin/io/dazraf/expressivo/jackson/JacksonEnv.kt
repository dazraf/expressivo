package io.dazraf.expressivo.jackson

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.module.kotlin.KotlinModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import kotlin.reflect.KClass

object JacksonEnv {
    val mapper: ObjectMapper
    val kotlinModule = KotlinModule.Builder().build()

    init {
        kotlinModule
            .addSerializer(KClass::class.java, KClassSerializer())
            .addDeserializer(KClass::class.java, KClassDeserializer())
        mapper = jacksonObjectMapper().also { initializeMapper(it) }
    }

    fun initializeMapper(mapper: ObjectMapper) {
        mapper.registerModule(kotlinModule)
            .enable(SerializationFeature.INDENT_OUTPUT)
    }
}