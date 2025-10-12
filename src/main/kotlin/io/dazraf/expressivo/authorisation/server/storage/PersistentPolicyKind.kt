package io.dazraf.expressivo.authorisation.server.storage

import io.dazraf.expressivo.authorisation.core.PolicyKind
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

object PolicyKindTable : IntIdTable("policy_kind") {
    val kind = varchar("kind", 255).uniqueIndex()
    val attributes = text("attributes")
}

class PolicyKindEntity(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<PolicyKindEntity>(PolicyKindTable)
    var kind by PolicyKindTable.kind
    var attributes by PolicyKindTable.attributes

    var policyKind: PolicyKind
        get() = PolicyKind(kind, attributes.split(",").map { it.trim() }.toSet())
        set(value) {
            kind = value.kindName
            attributes = value.resourceAttributeNames.joinToString(",")
        }
}
