package io.dazraf.expressivo.experiment

data class Resource(
    val namespace: String,
    val dataType: String,
    val tag: String? = null,
    val name: String? = null,
    val version: Int? = null
)