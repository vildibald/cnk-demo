package eu.vildibald.cnkdemo

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
    fromApplication<CnkDemoApplication>().with(TestcontainersConfiguration::class).run(*args)
}
