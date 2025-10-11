package io.dazraf.expressivo.authorisation.core

sealed interface Subject {

    val groups: List<Group>
    val allGroups: List<Group> get() = groups + groups.flatMap { it.allGroups }

    data class User(val id: String, override val groups: List<Group> = emptyList()) : Subject {
        override fun toString(): String {
            return "u:${id}"
        }

    }

    data class Group(val id: String, override val groups: List<Group> = emptyList()) : Subject {
        override fun toString(): String {
            return "g:${id}"
        }
    }
}

fun user(id: String, groups: List<Subject.Group> = emptyList()) = Subject.User(id, groups)
fun group(id: String, groups: List<Subject.Group> = emptyList()) = Subject.Group(id, groups)
