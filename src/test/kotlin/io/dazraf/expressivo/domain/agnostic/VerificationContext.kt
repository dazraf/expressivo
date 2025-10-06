package io.dazraf.expressivo.domain.agnostic

interface VerificationContext {
    fun getUserGroups(userId: String): List<String>
}
