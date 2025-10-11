package io.dazraf.expressivo.authorisation

class AuthorisationClientFactory(val config: AuthorisationClientConfig) {
    fun create(): AuthorisationClient {
        if (config is InMemoryConfiguration) {
            return InMemoryAuthorisationClient()
        } else {
            error("Unsupported configuration: $config")
        }
    }
}