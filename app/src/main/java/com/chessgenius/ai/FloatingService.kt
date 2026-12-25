package com.chessgenius.ai

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class FloatingService : Service() {

    private lateinit var windowManager: WindowManager
    private var bubble: TextView? = null
    private var panel: LinearLayout? = null

    override fun onCreate() {
        super.onCreate()

        windowManager =
            getSystemService(WINDOW_SERVICE) as WindowManager

        showBubble()
    }

    private fun createParams(width: Int, height: Int) =
        WindowManager.LayoutParams(
            width,
            height,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.END
            x = 18
            y = 220
        }

    private fun showBubble() {
        val x = TextView(this).apply {
            text = "X"
            textSize = 23f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setTypeface(null, Typeface.BOLD)
            setBackgroundColor(Color.BLACK)

            setOnClickListener {
                if (panel == null) {
                    showPanel()
                } else {
                    closePanel()
                }
            }
        }

        bubble = x
        windowManager.addView(x, createParams(54, 54))
    }

    private fun showPanel() {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 18, 22, 18)
            setBackgroundColor(Color.rgb(25, 25, 25))
        }

        val title = TextView(this).apply {
            text = "CHESS GENIUS AI"
            textSize = 17f
            setTextColor(Color.WHITE)
            setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Aguardando seu comando..."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 0)
        }

        val analyze = Button(this).apply {
            text = "ANALISAR"

            setOnClickListener {
                status.text =
                    "Análise de posições de estudo será integrada na próxima etapa."
            }
        }

        val close = TextView(this).apply {
            text = "FECHAR"
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 0)

            setOnClickListener {
                closePanel()
            }
        }

        box.addView(title)
        box.addView(analyze)
        box.addView(status)
        box.addView(close)

        panel = box

        windowManager.addView(
            box,
            createParams(245, WindowManager.LayoutParams.WRAP_CONTENT)
        )
    }

    private fun closePanel() {
        panel?.let {
            windowManager.removeView(it)
        }
        panel = null
    }

    override fun onDestroy() {
        closePanel()

        bubble?.let {
            windowManager.removeView(it)
        }

        bubble = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
