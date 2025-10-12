package io.dazraf.expressivo.authorisation.server.storage

import com.fasterxml.jackson.module.kotlin.readValue
import io.dazraf.expressivo.authorisation.core.Policy
import io.dazraf.expressivo.jackson.JacksonEnv.mapper
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

object PolicyTable : IntIdTable("policy") {
    val name = varchar("name", 255)
    val kind = reference("kind", PolicyKindTable)
    val json = text("json")
    init {
        uniqueIndex(name, kind)
    }
}

class PolicyEntity(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<PolicyEntity>(PolicyTable)
    var name by PolicyTable.name
    var kind by PolicyKindEntity referencedOn PolicyTable.kind
    var json by PolicyTable.json

    var policy: Policy<*, *>
        get() = mapper.readValue(json)
        set(value) {
            name = value.name
            json = mapper.writeValueAsString(value)
        }
}