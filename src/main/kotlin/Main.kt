package com.zonaconstru


/*
Este es el entrypoint de tu programa, aquí puedes ejecutar tu código.
 */
fun main() {
    val output = RoundRobin(
        RoundRobinInput(
            quantumTime = 2,
            contextSwitchTime = 1,
            processes = processList)
    )
    println(output)
}
