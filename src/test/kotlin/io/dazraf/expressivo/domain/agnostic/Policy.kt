package io.dazraf.expressivo.domain.agnostic

import io.dazraf.io.dazraf.expressivo.dsl.Getter

data class VerificationPayload<Resource: Any, Operation: Any>(
    val request: Request<Resource, Operation>,
    val verificationContext: VerificationContext
)

data class Policy<Resource : Any, Operation : Any>(
    val resource: Resource,
    val operation: Operation,
    val subject: Subject,
    val verifier: Getter<VerificationPayload<Resource, Operation>, Action>
) {
    fun verify(request: Request<Resource, Operation>, verificationContext: VerificationContext): Action {
        val payload = VerificationPayload(request, verificationContext)
        return verifier.resolve(payload)
    }
}

class PolicyBuilder<R : Any, O : Any> {
    lateinit var resource: R
    lateinit var operation: O
    lateinit var subject: Subject
    lateinit var verify: Getter<VerificationPayload<R, O>, Action>
}

fun <R : Any, O : Any> policy(block: PolicyBuilder<R, O>.() -> Unit): Policy<R, O> {
    val builder = PolicyBuilder<R, O>()
    builder.apply(block)
    return Policy(
        builder.resource,
        builder.operation,
        builder.subject,
        builder.verify
    )
}