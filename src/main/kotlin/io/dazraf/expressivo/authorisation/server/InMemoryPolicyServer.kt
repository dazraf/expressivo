package io.dazraf.expressivo.authorisation.server

fun main() {
    PolicyServer(inMemoryPolicyServerConfig()).start()
}