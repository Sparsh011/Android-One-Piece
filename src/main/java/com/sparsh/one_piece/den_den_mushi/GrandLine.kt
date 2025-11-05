package com.sparsh.one_piece.den_den_mushi

import okhttp3.Interceptor

interface GrandLine {
    fun getBaseUrl(): String
    fun getTimeout(): Long
    fun getInterceptors(): List<Interceptor>
    fun getStaticHeaders(): Map<String, String>
    fun getRuntimeHeaders(): Map<String, String>
}