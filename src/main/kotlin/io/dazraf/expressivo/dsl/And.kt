package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeName("and")
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
data class And<in Context>(
    val lhsProvider: Getter<Context, Boolean>,
    val rhsProvider: Getter<Context, Boolean>
) : Getter<Context, Boolean> {
    override fun resolve(context: Context): Boolean {
        return lhsProvider.resolve(context) && rhsProvider.resolve(context)
    }
}

@JvmName("booleanAnd")
infix fun Getter<Unit, Boolean>.and(other: Getter<Unit, Boolean>): And<Unit> =
    And(other, this)

@JvmName("thisLiftAnd")
infix fun <Context> Getter<Unit, Boolean>.and(other: Getter<Context, Boolean>): And<Context> =
    And(other, this.lift())

@JvmName("otherLiftAnd")
infix fun <Context> Getter<Context, Boolean>.and(other: Getter<Unit, Boolean>): And<Context> =
    And(this, other.lift())

infix fun <Context> Getter<Context, Boolean>.and(rhs: Getter<Context, Boolean>): And<Context> =
    And(this, rhs)

infix fun <Context> Boolean.and(rhs: Getter<Context, Boolean>): And<Context> =
    And(constant(this).lift(), rhs)

infix fun <Context> Getter<Context, Boolean>.and(rhs: Boolean): And<Context> =
    And(this, constant(rhs).lift())
