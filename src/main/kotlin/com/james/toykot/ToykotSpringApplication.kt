package com.james.toykot

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class ToykotSpringApplication

fun main(args: Array<String>) {
    runApplication<ToykotSpringApplication>(*args)
}