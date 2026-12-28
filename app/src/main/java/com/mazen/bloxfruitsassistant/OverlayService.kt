package com.mazen.bloxfruitsassistant

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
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

    private fun type() =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else WindowManager.LayoutParams.TYPE_PHONE

    private fun params(width: Int, height: Int, gravity: Int) =
        WindowManager.LayoutParams(width, height, type(),
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT).apply { this.gravity = gravity }

    private fun showBubble() {
        val button = Button(this).apply {
            text = "BF+"
            textSize = 13f
            setTextColor(0xFFFFFFFF.toInt())
            setBackgroundColor(0xFF087FA8.toInt())
            setOnClickListener { if (panelOpen) hidePanel() else showPanel() }
        }
        val p = params(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            Gravity.TOP or Gravity.END).apply { x = 14; y = 190 }
        var sx = 0; var sy = 0; var tx = 0f; var ty = 0f
        button.setOnTouchListener { _, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> { sx = p.x; sy = p.y; tx = e.rawX; ty = e.rawY; false }
                MotionEvent.ACTION_MOVE -> {
                    p.x = (sx - (e.rawX - tx).toInt()).coerceAtLeast(0)
                    p.y = (sy + (e.rawY - ty).toInt()).coerceAtLeast(0)
                    wm.updateViewLayout(button, p); true
                }
                else -> false
            }
        }
        bubble = button
        wm.addView(button, p)
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            text = value; textSize = size; setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(0, 5, 0, 5)
        }

    private fun showPanel() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 16, 18, 16)
            setBackgroundColor(0xF20D192B.toInt())
        }
        root.addView(text("BLOX FRUITS  /  ASSISTANT", 17f, 0xFF35C6F4.toInt(), true))
        root.addView(text("SMART GRINDING", 12f, 0xFFB6C2D2.toInt(), true))
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        content.addView(text("LEVEL  707       SECOND SEA", 15f, 0xFFFFFFFF.toInt(), true))
        content.addView(text("FRUIT  •  T-REX", 14f, 0xFF35C6F4.toInt(), true))
        content.addView(text("المنطقة المقترحة", 12f, 0xFFB6C2D2.toInt(), true))
        content.addView(text("Kingdom of Rose", 19f, 0xFFFFFFFF.toInt(), true))
        content.addView(text("المهمة: Raiders — اهزم 8", 15f, 0xFFFFFFFF.toInt(), true))
        content.addView(text("مناسبة لمستواك الحالي. مهمة Mercenary تفتح عند 725.", 13f, 0xFFB6C2D2.toInt()))
        content.addView(text("━━━━━━━━━━━━━━━━━━", 12f, 0xFF35C6F4.toInt()))
        content.addView(text("PROGRESS TRACKER", 12f, 0xFF35C6F4.toInt(), true))
        content.addView(text("سجّل مستواك يدويًا بعد كل جلسة لمتابعة تقدمك.", 13f, 0xFFB6C2D2.toInt()))
        content.addView(text("تنبيه: اللوحة للمعلومات فقط؛ لا تتحكم في Roblox ولا تغيّر السرعة أو الطيران.", 12f, 0xFFFFD18A.toInt()))
        val scroll = ScrollView(this).apply { addView(content) }
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        val close = Button(this).apply {
            text = "إغلاق اللوحة"
            setOnClickListener { hidePanel() }
        }
        root.addView(close)
        panel = root
        wm.addView(root, params((resources.displayMetrics.widthPixels * 0.88f).toInt(), (resources.displayMetrics.heightPixels * 0.68f).toInt(), Gravity.CENTER))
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
