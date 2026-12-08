package br.com.projetoRest.rest_com_springboot_kotlin

import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.concurrent.atomic.AtomicLong

@RestController
class GreetingController {
    val counter: AtomicLong = AtomicLong()

    // Mapear requisição GET para o endpoint /greeting
    // RequestParam, valores
    // /greeting?name=Luis
    @RequestMapping("/greeting")
    fun greeting(
        @RequestParam(value = "name", defaultValue = "World")
        name:String): Greeting{
        return Greeting(counter.incrementAndGet(), "Hello $name")
    }
}