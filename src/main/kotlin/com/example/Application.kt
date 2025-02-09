package com.example

import io.micronaut.context.annotation.Context
import io.micronaut.http.annotation.Get
import io.micronaut.http.client.annotation.Client
import io.micronaut.runtime.Micronaut
import jakarta.annotation.PostConstruct

class Application

fun main() {
  Micronaut.build().mainClass(Application::class.java).banner(false).start()
}

@Client("https://simulatehttpcode.vercel.app")
interface DeclarativeClient {
  @Get("/statuscode?q=500") fun get(): String
}

@Context
class Example(private val declarativeClient: DeclarativeClient) {
  @PostConstruct
  fun postContstruct() {
    declarativeClient.get()
  }
}
