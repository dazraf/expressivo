package io.dazraf.expressivo.authorisation.client

import io.dazraf.expressivo.authorisation.client.embedded.InMemoryAuthorisationClient
import io.dazraf.expressivo.authorisation.client.embedded.InMemoryConfiguration

class AuthorisationClientFactory(val config: AuthorisationClientConfig) {
    fun create(): AuthorisationClient {
        if (config is InMemoryConfiguration) {
            return InMemoryAuthorisationClient()
        } else {
            error("Unsupported configuration: $config")
        }
    }
}