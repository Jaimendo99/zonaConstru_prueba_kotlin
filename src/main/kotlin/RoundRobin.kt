package com.zonaconstru

data class Process(
    val processId: String,
    //TODO tienes que agregar los otros atributos necesarios
)

data class RoundRobinInput(
    val quantumTime: Int, // Tiempo de quantum
    val contextSwitchTime: Int, // Tiempo de intercambio de contexto
    val processes: List<Process> // Procesos a simular
)

data class RoundRobinOutput(
    val processingQueue: List<ProcessQueueItem>, // cola de procesos con sus tiempos de inicio y fin
    val averageTurnaroundTime: Int, // Tiempo de retorno promedio
    val averageWaitingTime: Int, // Tiempo de espera promedio
    val averageResponseTime: Int // Tiempo de respuesta promedio
)

data class ProcessQueueItem(
    val process: Process, // Proceso
    val startTime: Int, // Tiempo de inicio del proceso
    val endTime: Int // Tiempo de fin del proceso
)

fun RoundRobin(input: RoundRobinInput): RoundRobinOutput {
    return RoundRobinOutput(
        processingQueue = emptyList(), // Aquí se implementaría la lógica de Round Robin
        averageTurnaroundTime = 0, // Calcular el tiempo de retorno promedio
        averageWaitingTime = 0, // Calcular el tiempo de espera promedio
        averageResponseTime = 0 // Calcular el tiempo de respuesta promedio
    )
}








