package io.dazraf.expressivo.utils

import org.slf4j.Logger
import org.slf4j.LoggerFactory

inline fun <reified C> C.kotlinLogger(): Logger {
    return LoggerFactory.getLogger(C::class.java)
}