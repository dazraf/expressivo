package io.dazraf.expressivo.authorisation.core

data class Request<Resource : Any>(
    val resource: Resource,
    val subject: Subject,
    val operation: String
)

class RequestBuilder<Resource : Any> {
    lateinit var resource: Resource
    lateinit var subject: Subject
    lateinit var operation: String
}

fun <Resource : Any> request(block: RequestBuilder<Resource>.() -> Unit): Request<Resource> {
    val builder = RequestBuilder<Resource>()
    builder.apply(block)
    return Request(
        builder.resource,
        builder.subject,
        builder.operation,
    )
}