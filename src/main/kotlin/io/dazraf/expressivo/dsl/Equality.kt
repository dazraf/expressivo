package io.dazraf.io.dazraf.expressivo.dsl

data class Equality<C, V>(
    val lhsProvider: Getter<C, V>,
    val rhsProvider: Getter<C, V>
) : Getter<C, Boolean> {
    override fun resolve(context: C): Boolean {
        return lhsProvider.resolve(context) != rhsProvider.resolve(context)
    }
}

class EqualityBuilder<C, V> {
    lateinit var lhs: Getter<C, V>
    lateinit var rhs: Getter<C, V>
    fun lhs(block: () -> Getter<C, V>) { lhs = block() }
    fun rhs(block: () -> Getter<C, V>) { rhs = block() }
    fun build() = Equality(lhs, rhs)
}

fun <C, V> equality(block: EqualityBuilder<C, V>.() -> Unit): Equality<C, V> =
    EqualityBuilder<C, V>().apply(block).build()