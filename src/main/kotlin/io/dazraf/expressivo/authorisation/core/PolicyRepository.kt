package io.dazraf.expressivo.authorisation.core

interface PolicyRepository<Resource : Any, Operation : Any> {
    val kind: String
    val resourceAttributeNames: Set<String>

    val allPolicies: List<Policy<Resource, Operation>>
    fun findPolicies(request: Request<Resource, Operation>): List<Policy<Resource, Operation>>
    fun savePolicy(policy: Policy<Resource, Operation>)
}

fun <R : Any, O : Any> PolicyRepository<R, O>.verifyRequest(request: Request<R, O>): Action {
    return findPolicies(request).stream()
        .map { policy -> policy.evaluate(request) }
        .filter { it == Action.Deny }
        .findFirst().orElse(Action.Allow)
}

inline fun <reified R : Any, O : Any> PolicyRepository<R, O>.createPolicy(
    resourceMapper: ResourceMapper<R> = defaultResourceMapper(R::class),
    block: PolicyBuilder<R, O>.() -> Unit
): Policy<R, O> {
    val policy = PolicyBuilder<R, O>(resourceMapper).apply(block).build()
    savePolicy(policy)
    return policy
}