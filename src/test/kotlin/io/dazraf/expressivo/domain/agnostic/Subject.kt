package io.dazraf.expressivo.domain.agnostic

sealed interface Subject {
    companion object {
        fun user(id: String): Subject = User(id)
        fun group(id: String): Subject = Group(id)
    }

    data class User(val id: String) : Subject {
        override fun toString(): String {
            return "u:${id}"
        }
    }

    data class Group(val id: String) : Subject {
        override fun toString(): String {
            return "g:${id}"
        }
    }
}

fun user(id: String): Subject = Subject.user(id)
fun group(id: String): Subject = Subject.group(id)
