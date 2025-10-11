package io.dazraf.expressivo.authorisation.core

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName
import io.dazraf.expressivo.dsl.Getter

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("subjectInGroup")
data class SubjectInGroup<Resource : Any, Operation : Any>(val groupId: String) :
    Getter<Request<Resource, Operation>, Boolean> {
    constructor(group: Subject.Group) : this(group.id)

    override fun resolve(context: Request<Resource, Operation>): Boolean {
        return context.subject.allGroups.firstOrNull { group -> group.id == groupId } != null
    }
}