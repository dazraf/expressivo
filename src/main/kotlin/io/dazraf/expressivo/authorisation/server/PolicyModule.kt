package io.dazraf.expressivo.authorisation.server

import io.dazraf.expressivo.authorisation.core.Action
import io.dazraf.expressivo.authorisation.core.policy
import io.dazraf.expressivo.dsl.constant
import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

fun Application.policyModule() {
    routing {
        get("/policy") {
            val testPolicy = policy<String, String> {
                name = "example"
                description = "my policy"
                resource = "document"
                operation = "read"
                verify = constant { Action.Allow }
            }
            call.respond(testPolicy)
        }
    }
}