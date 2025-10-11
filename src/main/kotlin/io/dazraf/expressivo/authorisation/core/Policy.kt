package io.dazraf.expressivo.authorisation.core

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName
import io.dazraf.expressivo.dsl.Getter

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("policy")
data class Policy<Resource : Any, Operation : Any>(
    val name: String,
    val description: String,
    val resourceAttributes: ResourceAttributes<Resource>,
    val operation: Operation,
    val verifier: Getter<Request<Resource, Operation>, Action>
) {
    fun evaluate(request: Request<Resource, Operation>): Action {
        return verifier.resolve(request)
    }
}

class PolicyBuilder<R : Any, O : Any>(
    private val resourceMapper: ResourceMapper<R>
) {
    var name: String = ""
    var description: String = ""
    lateinit var resource: R
    lateinit var operation: O
    lateinit var verify: Getter<Request<R, O>, Action>
    fun build() = Policy(name, description, resourceMapper.fromResource(resource), operation, verify)
}

inline fun <reified R : Any, O : Any> policy(
    resourceMapper: ResourceMapper<R> = defaultResourceMapper(R::class),
    block: PolicyBuilder<R, O>.() -> Unit
) = PolicyBuilder<R, O>(resourceMapper).apply(block).build()