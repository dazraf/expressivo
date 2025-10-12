package io.dazraf.expressivo.authorisation.server

import io.ktor.server.application.Application
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

fun Application.healthModule() {
    routing {
        get("/health") {
            call.respondText("I'm a healthy server")
        }
    }
}