package io.dazraf.expressivo.authorisation.server

import io.dazraf.expressivo.authorisation.core.Action
import io.dazraf.expressivo.authorisation.core.policy
import io.dazraf.expressivo.dsl.constant
import io.dazraf.expressivo.jackson.JacksonEnv
import io.dazraf.expressivo.utils.kotlinLogger
import io.ktor.serialization.jackson.jackson
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.defaultheaders.DefaultHeaders
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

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