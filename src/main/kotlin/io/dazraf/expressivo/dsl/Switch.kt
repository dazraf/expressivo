package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("switch")
data class Switch<Context, ConditionValue, Output>(
    val condition: Getter<Context, ConditionValue>,
    val cases: List<CaseMapper<Context, ConditionValue, Output>>,
    val default: Getter<Context, Output>? = null
) : Getter<Context, Output> {
    private val caseMap = cases.associate { it.case to it.output }

    override fun resolve(context: Context): Output {
        val conditionValue = condition.resolve(context)
        val case = caseMap[conditionValue]
        return case?.resolve(context) ?: default?.resolve(context)
        ?: throw IllegalStateException("No case matched and no default provided for condition value: $conditionValue")
    }
}

data class CaseMapper<Context, ConditionValue, Output>(val case: ConditionValue, val output: Getter<Context, Output>)
class SwitchBuilder<Context, ConditionValue, Output>(
    private val condition: Getter<Context, ConditionValue>
) {
    private val cases: MutableList<CaseMapper<Context, ConditionValue, Output>> = mutableListOf()
    private var default: Getter<Context, Output>? = null

    fun case(value: ConditionValue, fn: () -> Getter<Context, Output>) {
        cases.add(CaseMapper(value, fn()))
    }

    fun default(fn: () -> Getter<Context, Output>) {
        default = fn()
    }

    fun build(): Switch<Context, ConditionValue, Output> {
        return Switch(condition, cases, default)
    }
}

fun <Context, ConditionValue, Output> switch(
    condition: Getter<Context, ConditionValue>,
    default: Getter<Context, Output>? = null,
    builderAction: SwitchBuilder<Context, ConditionValue, Output>.() -> Unit,
): Switch<Context, ConditionValue, Output> {
    val builder = SwitchBuilder<Context, ConditionValue, Output>(condition)
    if (default != null) {
        builder.default {
            default
        }
    }
    builder.builderAction()
    return builder.build()
}