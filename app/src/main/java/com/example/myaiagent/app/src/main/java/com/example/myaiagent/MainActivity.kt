package com.example.myaiagent

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val agentManager = GolfzonSafeAgentManager()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val statusText = TextView(this).apply {
            text = "GalaxyS26Agent 대기 중"
            textSize = 16f
            setPadding(32, 32, 32, 24)
        }

        val settingsButton = Button(this).apply {
            text = "접근성 설정 열기"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        val inspectButton = Button(this).apply {
            text = "현재 화면 UI 확인"
            setOnClickListener {
                agentManager.clearStop()
                val uiItems = agentManager.inspectCurrentUi()
                Log.d(TAG, "UI count=${uiItems.size}: $uiItems")
                statusText.text = "UI 항목 ${uiItems.size}개 수집 (Logcat 확인)"
            }
        }

        val stopButton = Button(this).apply {
            text = "긴급 정지"
            setOnClickListener {
                agentManager.requestStop()
                statusText.text = "긴급 정지 활성화됨"
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            addView(statusText)
            addView(settingsButton)
            addView(inspectButton)
            addView(stopButton)
        }

        setContentView(layout)
    }

    companion object {
        private const val TAG = "MainActivityAgent"
    }
}
