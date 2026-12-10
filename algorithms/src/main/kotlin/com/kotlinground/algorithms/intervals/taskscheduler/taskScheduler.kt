package com.kotlinground.algorithms.intervals.taskscheduler

import java.util.PriorityQueue
import kotlin.math.max

fun leastIntervalsMathematical(tasks: List<String>, n: Int): Int {
    // get the total number of tasks
    val totalTasks = tasks.size

    // get all frequencies of tasks
    val taskCountMap = hashMapOf<String, Int>()
    for (task in tasks) {
        if (taskCountMap.containsKey(task)) {
            val taskCount = taskCountMap.get(task)
            taskCountMap[task] = taskCount!! + 1
        } else {
            taskCountMap[task] = 1
        }
    }

    // get the maximum frequency task from the taskCount
    var maxFreq = 0
    for (taskEntry in taskCountMap.entries) {
        maxFreq = max(taskEntry.value, maxFreq)
    }

    // Calculate how many tasks share the max frequency
    // This is slightly more efficient than looping through the full dictionary
    //  because it stops checking once frequencies drop below max_freq
    val maxFreqCount = taskCountMap.values
        .filter { it == maxFreq }
        .map { 1 }
        .sum()

    // Calculate the least number of intervals
    val result = (maxFreq - 1) * (n + 1) + maxFreqCount

    return max(result, totalTasks)
}

/**
 * Greedily runs the task with the most remaining executions at every time unit. A max heap holds the remaining counts
 * of tasks that are ready to run, while a queue holds tasks that are cooling down along with the time they become
 * available again.
 *
 * Complexity Analysis:
 * - Time Complexity: O(T log K) where T is the total number of tasks and K is the number of distinct tasks
 * - Space Complexity: O(K)
 */
fun leastIntervalsMaxHeap(tasks: List<String>, n: Int): Int {
    val maxHeap = PriorityQueue<Int>(compareByDescending { it })
    tasks.groupingBy { it }.eachCount().values.forEach { maxHeap.add(it) }

    // pairs of (remaining count, time at which the task can run again)
    val cooldown = java.util.ArrayDeque<Pair<Int, Int>>()
    var time = 0

    while (maxHeap.isNotEmpty() || cooldown.isNotEmpty()) {
        time++

        if (maxHeap.isNotEmpty()) {
            val remaining = maxHeap.poll() - 1
            if (remaining > 0) {
                cooldown.add(Pair(remaining, time + n))
            }
        } else {
            // nothing is ready, so idle until the next task is available
            time = cooldown.peek().second
        }

        if (cooldown.isNotEmpty() && cooldown.peek().second == time) {
            maxHeap.add(cooldown.poll().first)
        }
    }

    return time
}
