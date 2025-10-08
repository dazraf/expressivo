package io.dazraf.io.dazraf.expressivo.dsl

data class Property<C, V>(val propertyPath: String) : Getter<C, V> {
    // NB. TBD: check for injection issues

    private val evaluator: Getter<C, V> = evaluator { propertyPath }
    override fun resolve(context: C): V {
        return evaluator.resolve(context)
    }
}

fun <C, V> property(propertyPath: String) = Property<C, V>(propertyPath)