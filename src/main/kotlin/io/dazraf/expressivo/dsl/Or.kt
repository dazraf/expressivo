package io.dazraf.io.dazraf.expressivo.dsl


data class Or<in Context>(
    val lhsProvider: Getter<Context, Boolean>,
    val rhsProvider: Getter<Context, Boolean>
) : Getter<Context, Boolean> {
    override fun resolve(context: Context): Boolean {
        return lhsProvider.resolve(context) || rhsProvider.resolve(context)
    }
}

@JvmName("booleanOr")
infix fun Getter<Unit, Boolean>.or(other: Getter<Unit, Boolean>): Or<Unit> =
    Or(other, this.lift())

@JvmName("thisLiftOr")
infix fun <Context> Getter<Unit, Boolean>.or(other: Getter<Context, Boolean>): Or<Context> =
    Or(other, this.lift())

@JvmName("otherLiftOr")
infix fun <Context> Getter<Context, Boolean>.or(other: Getter<Unit, Boolean>): Or<Context> =
    Or(this, other.lift())

infix fun <Context> Getter<Context, Boolean>.or(rhs: Getter<Context, Boolean>): Or<Context> =
    Or(this, rhs)

infix fun <Context> Boolean.or(rhs: Getter<Context, Boolean>): Or<Context> =
    Or(constant(this).lift(), rhs)

infix fun <Context> Getter<Context, Boolean>.or(rhs: Boolean): Or<Context> =
    Or(this,  constant(rhs).lift())
