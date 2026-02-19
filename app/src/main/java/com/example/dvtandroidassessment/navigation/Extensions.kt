package com.example.dvtandroidassessment.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

/**
 * Clears the backstack and adds a new destination at the top
 */
fun NavBackStack<NavKey>.clearAndAdd(key: NavKey) {
    clear()
    add(key)
}