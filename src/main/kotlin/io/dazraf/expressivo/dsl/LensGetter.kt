package io.dazraf.io.dazraf.expressivo.dsl

class LensGetter<C, F, V>(val lensValue: Getter<C, F>, val value: Getter<F, V>): Getter<C, V> {
    override fun resolve(context: C): V {
        val lens = lensValue.resolve(context)
        return value.resolve(lens)
    }
}

infix fun <C, F, V> Getter<C, F>.applyAsLens(value: Getter<F, V>): LensGetter<C, F, V> =
    LensGetter(this, value)