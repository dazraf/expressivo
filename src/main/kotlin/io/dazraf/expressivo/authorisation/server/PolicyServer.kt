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
            routing {
                get("/health") {
                    call.respondText("I'm a healthy server")
                }
                get("/policy") {
                    val p = policy<String, String> {
                        name = "example"
                        description = "my policy"
                        resource = "document"
                        operation = "read"
                        verify = constant { Action.Allow }
                    }
                    call.respond(p)
                }
            }
        }.start(wait = true)
    }
}

fun main() {
    PolicyServer(inMemoryPolicyServerConfig()).start()
}