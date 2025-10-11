package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("or")
data class Or<in Context>(
    val lhsProvider: Getter<Context, Boolean>,
    val rhsProvider: Getter<Context, Boolean>
) : Getter<Context, Boolean> {
    override fun resolve(context: Context): Boolean {
        return lhsProvider.resolve(context) || rhsProvider.resolve(context)
    }
}

@JvmName("booleanOr")
infix fun <Context> Getter<Unit, Boolean>.or(other: Getter<Unit, Boolean>): Or<Context> =
    Or(other.lift(), this.lift())

@JvmName("thisLiftOr")
infix fun <Context> Getter<Unit, Boolean>.or(other: Getter<Context, Boolean>): Or<Context> =
    Or(other, this.lift())

@JvmName("otherLiftOr")
infix fun <Context> Getter<Context, Boolean>.or(other: Getter<Unit, Boolean>): Or<Context> =
    Or(this, other.lift())

infix fun Boolean.or(other: Getter<Unit, Boolean>): Getter<Unit, Boolean> =
    constant(this).or(other)

infix fun Getter<Unit, Boolean>.or(other: Boolean): Getter<Unit, Boolean> =
    this.or(constant(other))

infix fun <Context> Getter<Context, Boolean>.or(rhs: Getter<Context, Boolean>): Or<Context> =
    Or(this, rhs)

infix fun <Context> Boolean.or(rhs: Getter<Context, Boolean>): Or<Context> =
    Or(constant(this).lift(), rhs)

infix fun <Context> Getter<Context, Boolean>.or(rhs: Boolean): Or<Context> =
    Or(this, constant(rhs).lift())
