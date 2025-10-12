package io.dazraf.expressivo.authorisation.server.storage

import kotlin.test.BeforeTest
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

abstract class AbstractDatabaseTest {
    @BeforeTest
    fun setup() {
        Database.connect(
            "jdbc:h2:mem:test;DB_CLOSE_DELAY=-1",
            driver = "org.h2.Driver"
        )
        transaction {
            SchemaUtils.drop(PolicyTable)
            SchemaUtils.drop(PolicyKindTable)
            SchemaUtils.create(PolicyKindTable)
            SchemaUtils.create(PolicyTable)
        }
    }
}