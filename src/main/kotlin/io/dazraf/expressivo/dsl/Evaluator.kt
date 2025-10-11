package io.dazraf.expressivo.dsl

import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonTypeName
import io.dazraf.expressivo.utils.safeCast
import java.io.Serializable
import org.mvel2.MVEL

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "@type")
@JsonTypeName("evaluator")
data class Evaluator<in C, V : Any>(val script: String, val resultClass: Class<V>) : Getter<C, V> {
    private val compiledScript: Serializable = MVEL.compileExpression(script)
    override fun resolve(context: C): V {
        val result: Any? = MVEL.executeExpression(compiledScript, context)
        return safeCast(result, resultClass)
            ?: error("Script result is null, expected type: ${resultClass.name}")
    }
}

inline fun <C, reified V : Any> evaluator(scriptProvider: () -> String): Evaluator<C, V> =
    Evaluator(scriptProvider(), V::class.java)