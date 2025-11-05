package com.sparsh.one_piece.network

import com.sparsh.one_piece.den_den_mushi.OnePiece
import okhttp3.Cache
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.dnsoverhttps.DnsOverHttps
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File
import java.net.InetAddress
import java.net.Proxy
import java.util.concurrent.TimeUnit

internal object ApiService {
    private val appCache = Cache(File("cacheDir", "okhttpcache"), 10 * 1024 * 1024)

    private val bootstrapClient = OkHttpClient.Builder()
        .cache(appCache)
        .proxy(Proxy.NO_PROXY)
        .build()

    private val dns = DnsOverHttps.Builder()
        .client(bootstrapClient)
        .url("https://dns.google/dns-query".toHttpUrl())
        .bootstrapDnsHosts(InetAddress.getByName("8.8.4.4"), InetAddress.getByName("8.8.8.8"))
        .build()

    private val okHttpClient = OkHttpClient().newBuilder()
        .connectTimeout(OnePiece.grandLine.getTimeout(), TimeUnit.SECONDS)
        .readTimeout(OnePiece.grandLine.getTimeout(), TimeUnit.SECONDS)
        .writeTimeout(OnePiece.grandLine.getTimeout(), TimeUnit.SECONDS)
        .dns(dns)
        .proxy(Proxy.NO_PROXY)
        .build()


    val api : ApiInterface by lazy {
        Retrofit.Builder().baseUrl(OnePiece.grandLine.getBaseUrl())
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
            .create(ApiInterface::class.java)
    }
}