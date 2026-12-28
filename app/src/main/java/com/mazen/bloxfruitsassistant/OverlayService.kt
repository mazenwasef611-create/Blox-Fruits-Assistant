package com.mazen.bloxfruitsassistant

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private var bubble: View? = null
    private var panel: View? = null
    private var panelOpen = false

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        showBubble()
    }

    private fun overlayType(): Int =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else WindowManager.LayoutParams.TYPE_PHONE

    private fun params(width: Int, height: Int, gravity: Int) =
        WindowManager.LayoutParams(width, height, overlayType(),
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT).apply { this.gravity = gravity }

    private fun showBubble() {
        val button = Button(this).apply {
            text = "BF"
            textSize = 15f
            setOnClickListener { if (panelOpen) hidePanel() else showPanel() }
        }
        val p = params(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            Gravity.TOP or Gravity.END).apply { x = 18; y = 180 }
        var startX = 0
        var startY = 0
        var touchX = 0f
        var touchY = 0f
        button.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = p.x; startY = p.y
                    touchX = event.rawX; touchY = event.rawY
                    false
                }
                MotionEvent.ACTION_MOVE -> {
                    p.x = (startX - (event.rawX - touchX).toInt()).coerceAtLeast(0)
                    p.y = (startY + (event.rawY - touchY).toInt()).coerceAtLeast(0)
                    wm.updateViewLayout(button, p)
                    true
                }
                else -> false
            }
        }
        bubble = button
        wm.addView(button, p)
    }

    private fun showPanel() {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 16, 20, 16)
            setBackgroundColor(0xEE101827.toInt())
        }
        val heading = TextView(this).apply {
            text = "SMART GRINDING"
            textSize = 18f
            setTextColor(0xFFFFFFFF.toInt())
        }
        val details = TextView(this).apply {
            text = "المستوى 707 • Second Sea\nالفاكهة: T-Rex\n\nKingdom of Rose\nالمهمة: Raiders — اهزم 8\n\nالسبب: المهمة متاحة لمستواك. مهمة Mercenary تفتح عند 725.\n\nالتوصية حسب مستوى المهمة، وليست ضمانًا بأنها الأسرع لكل أسلوب لعب."
            textSize = 14f
            setTextColor(0xFFE5E7EB.toInt())
            setPadding(0, 12, 0, 12)
        }
        val close = Button(this).apply { text = "إغلاق"; setOnClickListener { hidePanel() } }
        box.addView(heading); box.addView(details); box.addView(close)
        panel = box
        wm.addView(box, params(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT, Gravity.CENTER))
        panelOpen = true
    }

    private fun hidePanel() {
        panel?.let { try { wm.removeView(it) } catch (_: Exception) {} }
        panel = null
        panelOpen = false
    }

    override fun onDestroy() {
        hidePanel()
        bubble?.let { try { wm.removeView(it) } catch (_: Exception) {} }
        bubble = null
        super.onDestroy()
    }
}
