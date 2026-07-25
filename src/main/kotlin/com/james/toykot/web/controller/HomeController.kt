package com.james.toykot.web.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HomeController {
        @GetMapping("/")
    fun getHi(): String {
        return "hello, ko-world"
    }

}