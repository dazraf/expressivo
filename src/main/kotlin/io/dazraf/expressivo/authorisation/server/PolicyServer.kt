package io.dazraf.expressivo.authorisation.server

import io.dazraf.expressivo.jackson.JacksonEnv
import io.dazraf.expressivo.utils.kotlinLogger
import io.ktor.serialization.jackson.jackson
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.defaultheaders.DefaultHeaders

class PolicyServer(private val config: PolicyServerConfig) {
    companion object {
        private val logger = kotlinLogger()
    }
    fun start() {
        logger.info("Starting server http://localhost:${config.port}")
        embeddedServer(Netty, config.port) {
            install(DefaultHeaders)
            install(ContentNegotiation) {
                jackson {
                    JacksonEnv.initializeMapper(this)
                }
            }
            healthModule()
            policyModule()
        }.start(wait = true)
    }
}

fun main() {
    PolicyServer(inMemoryPolicyServerConfig()).start()
}