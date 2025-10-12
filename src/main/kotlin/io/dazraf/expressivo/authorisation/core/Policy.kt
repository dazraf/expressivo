package io.dazraf.expressivo.authorisation.core

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName
import io.dazraf.expressivo.dsl.Getter

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("policy")
data class Policy<Resource : Any>(
    val name: String,
    val description: String,
    val resourceAttributes: ResourceAttributes<Resource>,
    val operation: String,
    val verifier: Getter<Request<Resource>, Action>
) {
    fun evaluate(request: Request<Resource>): Action {
        return verifier.resolve(request)
    }
}

class PolicyBuilder<Resource : Any>(
    private val resourceMapper: ResourceMapper<Resource>
) {
    var name: String = ""
    var description: String = ""
    lateinit var resource: Resource
    lateinit var operation: String
    lateinit var verify: Getter<Request<Resource>, Action>
    fun build() = Policy(name, description, resourceMapper.fromResource(resource), operation, verify)
}

inline fun <reified Resource : Any> policy(
    resourceMapper: ResourceMapper<Resource> = defaultResourceMapper(Resource::class),
    block: PolicyBuilder<Resource>.() -> Unit
) = PolicyBuilder<Resource>(resourceMapper).apply(block).build()