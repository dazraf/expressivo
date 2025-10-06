package io.dazraf.expressivo.domain.specialised

/**
 * A resource represents an entity within a system that can be accessed or manipulated.
 * It can be any coordinate system that makes sense for your application.
 */
data class ExampleResource(
    val group: String = "",
    val desk: String = "",
    val documentName: String = ""
)

class ExampleResourceBuilder {
    var group: String = ""
    var desk: String = ""

    var documentName: String = ""

    fun build() = ExampleResource(group, desk, documentName)
}

enum class ExampleOperation {
    READ_DATA,
    WRITE_DATA
}

fun resource(block: ExampleResourceBuilder.() -> Unit) = ExampleResourceBuilder().apply(block).build()