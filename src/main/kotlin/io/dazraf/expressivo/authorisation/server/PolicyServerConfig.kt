package io.dazraf.expressivo.authorisation.server

data class PolicyServerConfig(
    val port: Int = 8080,
    val database: DatabaseConfig,
)

data class DatabaseConfig(
    val connectionString: String,
    val driver: String
)

fun inMemoryPolicyServerConfig() = PolicyServerConfig(
    port = 8080,
    database = inMemoryDatabaseConfig()
)

fun inMemoryDatabaseConfig() = DatabaseConfig(
    connectionString = "jdbc:h2:mem:test;DB_CLOSE_DELAY=-1",
    driver = "org.h2.Driver"
)