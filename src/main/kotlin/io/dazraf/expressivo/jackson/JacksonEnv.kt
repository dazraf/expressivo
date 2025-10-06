package io.dazraf.io.dazraf.expressivo.jackson

import KClassDeserializer
import KClassSerializer
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.module.SimpleModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import kotlin.reflect.KClass

object JacksonEnv {
    val mapper: ObjectMapper

    init {
        val module = SimpleModule()
        module.addSerializer(KClass::class.java, KClassSerializer())
        module.addDeserializer(KClass::class.java, KClassDeserializer())
        mapper = jacksonObjectMapper().registerModule(module)
    }
}