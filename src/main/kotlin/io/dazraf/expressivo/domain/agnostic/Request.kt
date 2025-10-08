package io.dazraf.io.dazraf.expressivo.domain.agnostic

data class Request<Resource : Any, Operation : Any>(
    val resource: Resource,
    val subject: Subject,
    val operation: Operation
)

class RequestBuilder<R : Any, O : Any> {
    lateinit var resource: R
    lateinit var subject: Subject
    lateinit var operation: O
}

fun <R : Any, O : Any> request(block: RequestBuilder<R, O>.() -> Unit): Request<R, O> {
    val builder = RequestBuilder<R, O>()
    builder.apply(block)
    return Request(
        builder.resource,
        builder.subject,
        builder.operation,
    )
}