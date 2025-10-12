package io.dazraf.expressivo.authorisation.server

import io.dazraf.expressivo.authorisation.core.Policy
import io.dazraf.expressivo.authorisation.core.PolicyKind
import io.dazraf.expressivo.authorisation.server.storage.PersistentPolicyKindsRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing

fun Application.policyModule() {
    val repository = PersistentPolicyKindsRepository()

    routing {
        get("/policy-kind/") {
            call.respond(repository.getPolicyKinds())
        }
        get("/policy-kind/{kind}") {
            val kindName = call.parameters["kind"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val policyKind = repository.getPolicyKind(kindName)
            if (policyKind == null) {
                return@get call.respond(HttpStatusCode.NotFound)
            } else {
                call.respond(policyKind)
            }
        }
        post("/policy-kind/") {
            val policyKind = call.receive<PolicyKind>()
            repository.createPolicyKind(policyKind)
            call.respond(HttpStatusCode.OK)
        }
        get("/policy-kind/{kind}/policy") {
            val kind = call.parameters["kind"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val policyRepository = repository.getPolicyRepository<Any>(kind)
            val allPolicies = policyRepository.allPolicies
            call.respond(allPolicies)
        }
        post("/policy-kind/{kind}/policies") {
            val kindName = call.parameters["kind"] ?: return@post call.respond(HttpStatusCode.BadRequest)
            val policy = call.receive<Policy<Any>>()
            val policyRepository = repository.getPolicyRepository<Any>(kindName)
            policyRepository.savePolicy(policy)
            call.respond(HttpStatusCode.OK)
        }
    }
}