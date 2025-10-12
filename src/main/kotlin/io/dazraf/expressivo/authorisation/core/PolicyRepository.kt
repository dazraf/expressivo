package io.dazraf.expressivo.authorisation.core

interface PolicyRepository<Resource : Any> {
    val kind: String
    val resourceAttributeNames: Set<String>

    val allPolicies: List<Policy<Resource>>
    fun findPolicies(request: Request<Resource>): List<Policy<Resource>>
    fun savePolicy(policy: Policy<Resource>)
}

fun <Resource : Any> PolicyRepository<Resource>.verifyRequest(request: Request<Resource>): Action {
    return findPolicies(request).stream()
        .map { policy -> policy.evaluate(request) }
        .filter { it == Action.Deny }
        .findFirst().orElse(Action.Allow)
}

inline fun <reified Resource : Any> PolicyRepository<Resource>.createPolicy(
    resourceMapper: ResourceMapper<Resource> = defaultResourceMapper(Resource::class),
    block: PolicyBuilder<Resource>.() -> Unit
): Policy<Resource> {
    val policy = PolicyBuilder<Resource>(resourceMapper).apply(block).build()
    savePolicy(policy)
    return policy
}