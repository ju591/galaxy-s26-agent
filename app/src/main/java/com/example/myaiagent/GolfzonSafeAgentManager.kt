package com.example.myaiagent

import android.util.Log

class GolfzonSafeAgentManager(
    private val serviceProvider: () -> AgentAccessibilityService? = { AgentAccessibilityService.instance }
) {

    @Volatile
    private var stopRequested: Boolean = false

    fun requestStop() {
        stopRequested = true
        Log.w(TAG, "Stop requested by user")
    }

    fun clearStop() {
        stopRequested = false
    }

    fun inspectCurrentUi(maxNodes: Int = 60): List<String> {
        if (stopRequested) return emptyList()
        val service = serviceProvider() ?: return emptyList()
        return service.collectUiSummary(maxNodes)
    }

    fun safeTap(x: Float, y: Float, confirmHighRisk: Boolean = false): Boolean {
        if (stopRequested) {
            Log.w(TAG, "Blocked tap at ($x, $y): stopRequested is true")
            return false
        }
        if (isHighRiskZone(y) && !confirmHighRisk) {
            Log.w(TAG, "Blocked tap at ($x, $y): high-risk area requires explicit confirmation")
            return false
        }
        val service = serviceProvider()
        if (service == null) {
            Log.w(TAG, "Blocked tap at ($x, $y): accessibility service not connected")
            return false
        }
        return service.tapAt(x, y)
    }

    private fun isHighRiskZone(y: Float): Boolean {
        return y > 1850f
    }

    companion object {
        private const val TAG = "GolfzonSafeAgent"
    }
}
