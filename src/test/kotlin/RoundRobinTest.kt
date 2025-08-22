package com.zonaconstru

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

/*
Estos tests serán los que evalúen el algoritmo de Round Robin.
 */

class RoundRobinTest {

    @Test
    fun `single process fits in one quantum`() {
        val input = RoundRobinInput(
            quantumTime = 5,
            contextSwitchTime = 1,
            processes = listOf(
                Process("p1", arrivalTime = 0, processingTime = 3, remainingTime = 3)
            )
        )
        val output = RoundRobin(input)
        assertEquals(3, output.averageTurnaroundTime)
        assertEquals(0, output.averageWaitingTime)
        assertEquals(0, output.averageResponseTime)
    }

    @Test
    fun `single process needs multiple quantums`() {
        val input = RoundRobinInput(
            quantumTime = 2,
            contextSwitchTime = 1,
            processes = listOf(
                Process("p1", arrivalTime = 0, processingTime = 5, remainingTime = 5)
            )
        )
        val output = RoundRobin(input)
        assertEquals(7, output.averageTurnaroundTime)
        assertEquals(2, output.averageWaitingTime)
        assertEquals(0, output.averageResponseTime)
    }

    @Test
    fun `multiple processes arriving at same time`() {
        val input = RoundRobinInput(
            quantumTime = 2,
            contextSwitchTime = 0,
            processes = listOf(
                Process("p1", 0, 4, 4),
                Process("p2", 0, 3, 3),
                Process("p3", 0, 1, 1)
            )
        )
        val output = RoundRobin(input)
        assertEquals(5, output.processingQueue.size) // 5 slices expected
    }

    @Test
    fun `processes arriving later`() {
        val input = RoundRobinInput(
            quantumTime = 3,
            contextSwitchTime = 1,
            processes = listOf(
                Process("p1", 0, 5, 5),
                Process("p2", 4, 4, 4)
            )
        )
        val output = RoundRobin(input)
        assertTrue(output.processingQueue.any { it.process.processId == "p2" })
    }

    @Test
    fun `quantum larger than all processing times`() {
        val input = RoundRobinInput(
            quantumTime = 10,
            contextSwitchTime = 1,
            processes = listOf(
                Process("p1", 0, 3, 3),
                Process("p2", 1, 4, 4)
            )
        )
        val output = RoundRobin(input)
        assertEquals(2, output.processingQueue.size) // each finishes in one go
    }

    @Test
    fun `all processes same processing time`() {
        val input = RoundRobinInput(
            quantumTime = 2,
            contextSwitchTime = 1,
            processes = listOf(
                Process("p1", 0, 6, 6),
                Process("p2", 0, 6, 6),
                Process("p3", 0, 6, 6)
            )
        )
        val output = RoundRobin(input)
        assertEquals(9, output.processingQueue.size) // 3 processes × 3 slices each
    }

    @Test
    fun `high context switch overhead`() {
        val input = RoundRobinInput(
            quantumTime = 2,
            contextSwitchTime = 5,
            processes = listOf(
                Process("p1", 0, 4, 4),
                Process("p2", 0, 4, 4)
            )
        )
        val output = RoundRobin(input)
        val totalTime = output.processingQueue.maxOf { it.endTime }
        assertTrue(totalTime > 20) // overhead dominates
    }

    @Test
    fun `process arrives after others finish`() {
        val input = RoundRobinInput(
            quantumTime = 3,
            contextSwitchTime = 1,
            processes = listOf(
                Process("p1", 0, 2, 2),
                Process("p2", 0, 2, 2),
                Process("p3", 10, 4, 4)
            )
        )
        val output = RoundRobin(input)
        val idleGap = output.processingQueue.minOf { it.startTime }
        assertTrue(output.processingQueue.any { it.process.processId == "p3" })
    }

    @Test
    fun `zero quantum invalid input`() {
        val input = RoundRobinInput(
            quantumTime = 0,
            contextSwitchTime = 1,
            processes = listOf(
                Process("p1", 0, 5, 5)
            )
        )
        assertThrows<IllegalArgumentException> {
            RoundRobin(input)
        }
    }

    @Test
    fun `no processes`() {
        val input = RoundRobinInput(
            quantumTime = 2,
            contextSwitchTime = 1,
            processes = emptyList()
        )
        val output = RoundRobin(input)
        assertTrue(output.processingQueue.isEmpty())
        assertEquals(0, output.averageTurnaroundTime)
        assertEquals(0, output.averageWaitingTime)
        assertEquals(0, output.averageResponseTime)
    }
}