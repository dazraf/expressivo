package io.dazraf.io.dazraf.expressivo.dsl

data class Switch<Context, ConditionValue, Output>(
    val condition: Getter<Context, ConditionValue>,
    val cases: Map<ConditionValue, Getter<Context, Output>>,
    val default: Getter<Context, Output>? = null
) : Getter<Context, Output> {
    override fun resolve(context: Context): Output {
        val conditionValue = condition.resolve(context)
        val case = cases[conditionValue]
        return case?.resolve(context) ?: default?.resolve(context)
        ?: throw IllegalStateException("No case matched and no default provided for condition value: $conditionValue")
    }
}

class SwitchBuilder<Context, ConditionValue, Output>(
    private val condition: Getter<Context, ConditionValue>
) {
    private val cases: MutableMap<ConditionValue, Getter<Context, Output>> = mutableMapOf()
    private var default: Getter<Context, Output>? = null

    fun case(value: ConditionValue, fn: () -> Getter<Context, Output>) {
        cases[value] = fn()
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