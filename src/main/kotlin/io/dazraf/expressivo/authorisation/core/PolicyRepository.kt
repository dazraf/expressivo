package io.dazraf.expressivo.authorisation.core

interface PolicyRepository<Resource : Any, Operation : Any> {
    val kind: String
    val resourceAttributeNames: Set<String>
    fun findPolicies(request: Request<Resource, Operation>): List<Policy<Resource, Operation>>

    fun createPolicy(block: PolicyBuilder<Resource, Operation>.() -> Unit): Policy<Resource, Operation>
}