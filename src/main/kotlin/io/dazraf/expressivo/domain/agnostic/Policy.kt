package io.dazraf.io.dazraf.expressivo.domain.agnostic

import io.dazraf.io.dazraf.expressivo.dsl.Getter

data class VerificationPayload<Resource: Any, Operation: Any>(
    val request: Request<Resource, Operation>,
    val policy: Policy<Resource,Operation>
) {
    val action: Class<Action> = Action::class.java
}

data class Policy<Resource : Any, Operation : Any>(
    val name: String,
    val description: String,
    val resourceTemplate: Resource,
    val operation: Operation,
    val verifier: Getter<VerificationPayload<Resource, Operation>, Action>
) {
    fun verify(request: Request<Resource, Operation>): Action {
        val payload = VerificationPayload(request = request, policy =this)
        return verifier.resolve(payload)
    }
}

class PolicyBuilder<R : Any, O : Any> {
    var name: String = ""
    var description: String = ""
    lateinit var resourceTemplate: R
    lateinit var operation: O
    lateinit var verify: Getter<VerificationPayload<R, O>, Action>
}

fun <R : Any, O : Any> policy(block: PolicyBuilder<R, O>.() -> Unit): Policy<R, O> {
    val builder = PolicyBuilder<R, O>()
    builder.apply(block)
    return Policy(
        builder.name,
        builder.description,
        builder.resourceTemplate,
        builder.operation,
        builder.verify
    )
}