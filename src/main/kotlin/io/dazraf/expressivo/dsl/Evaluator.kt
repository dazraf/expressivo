package io.dazraf.io.dazraf.expressivo.dsl

import io.dazraf.io.dazraf.expressivo.utils.safeCast
import org.mvel2.MVEL
import java.io.Serializable
import kotlin.reflect.KClass

data class Evaluator<in C, V: Any>(val script: String, val resultClass: KClass<V>): Getter<C, V> {
    private val compiledScript: Serializable = MVEL.compileExpression(script)
    override fun resolve(context: C): V {
        @Suppress("UNCHECKED_CAST")

        val result: Any? = MVEL.executeExpression(compiledScript, context)
        return safeCast(result, resultClass) ?: error("Script result is null, expected type: ${resultClass.qualifiedName}")
    }
}

inline fun <C, reified V: Any> evaluator(scriptProvider: () -> String): Evaluator<C, V> =
    Evaluator(scriptProvider(), V::class)