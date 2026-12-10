package com.kotlinground.datastructures.crdt.cvrdt

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class MergeableStateFlowImpl<T : Mergeable<T>>(private val states: MutableStateFlow<T>) : MergeableStateFlow<T>,
    StateFlow<T> by states {

    override fun merge(incoming: T): T {
        states.update { it.merge(incoming) }
        return value
    }

    override fun update(block: (state: T) -> T) {
        states.update(block)
    }
}
