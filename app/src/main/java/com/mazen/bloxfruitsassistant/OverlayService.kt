package com.mazen.bloxfruitsassistant

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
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
    private val prefs by lazy { getSharedPreferences("player_profile", MODE_PRIVATE) }
    private val white = Color.rgb(241, 247, 255)
    private val muted = Color.rgb(157, 174, 196)
    private val cyan = Color.rgb(49, 203, 239)

    override fun onBind(intent: Intent?): IBinder? = null
    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        showBubble()
    }

    private fun windowType() =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else WindowManager.LayoutParams.TYPE_PHONE

    private fun params(width: Int, height: Int, gravity: Int) =
        WindowManager.LayoutParams(width, height, windowType(),
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT).apply { this.gravity = gravity }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun showBubble() {
        val button = TextView(this).apply {
            text = "BF+"
            textSize = 14f
            gravity = Gravity.CENTER
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.rgb(0, 133, 174))
                cornerRadius = dp(18).toFloat()
                setStroke(dp(1), cyan)
            }
            setPadding(dp(15), dp(10), dp(15), dp(10))
        }
        val p = params(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            Gravity.TOP or Gravity.END).apply { x = dp(12); y = dp(180) }
        var sx = 0; var sy = 0; var tx = 0f; var ty = 0f
        var moved = false
        button.setOnTouchListener { v, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> { sx = p.x; sy = p.y; tx = e.rawX; ty = e.rawY; moved = false; true }
                MotionEvent.ACTION_MOVE -> {
                    if (kotlin.math.abs(e.rawX - tx) > dp(5) || kotlin.math.abs(e.rawY - ty) > dp(5)) moved = true
                    p.x = (sx - (e.rawX - tx).toInt()).coerceAtLeast(0)
                    p.y = (sy + (e.rawY - ty).toInt()).coerceAtLeast(0)
                    try { wm.updateViewLayout(v, p) } catch (_: Exception) {}
                    true
                }
                MotionEvent.ACTION_UP -> {
                    if (!moved) { if (panelOpen) hidePanel() else showPanel() }
                    true
                }
                else -> true
            }
        }
        bubble = button
        wm.addView(button, p)
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            text = value; textSize = size; setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(0, dp(3), 0, dp(3))
        }

    private fun showPanel() {
        val level = prefs.getInt("level", 707)
        val sea = prefs.getString("sea", "Second Sea") ?: "Second Sea"
        val fruit = prefs.getString("fruit", "T-Rex") ?: "T-Rex"
        val route = if (sea == "Second Sea") when (level) {
            in 700..724 -> "Raiders  •  Kingdom of Rose"
            in 725..774 -> "Mercenary  •  Kingdom of Rose"
            in 775..799 -> "Swan Pirates  •  Kingdom of Rose"
            in 800..874 -> "Factory Staff  •  Kingdom of Rose"
            in 875..899 -> "Marine Lieutenant  •  Kingdom of Rose"
            in 900..949 -> "Marine Captain  •  Kingdom of Rose"
            in 950..2600 -> "Zombie  •  Graveyard"
            else -> "راجع لوحة المهام داخل اللعبة"
        } else "راجع لوحة المهام حسب مستواك"
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(16), dp(18), dp(16))
            background = GradientDrawable().apply {
                setColor(0xF20C1626.toInt())
                cornerRadius = dp(20).toFloat()
                setStroke(dp(1), 0xFF24506A.toInt())
            }
        }
        root.addView(text("BF+  /  COMPANION", 11f, cyan, true))
        root.addView(text("SMART GRINDING", 20f, white, true))
        root.addView(text("LEVEL  $level     •     $sea", 15f, white, true))
        root.addView(text("FRUIT  $fruit", 13f, cyan, true))
        val recommendation = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(13), dp(12), dp(13), dp(12))
            background = GradientDrawable().apply {
                setColor(0xFF17283F.toInt())
                cornerRadius = dp(14).toFloat()
            }
        }
        recommendation.addView(text("YOUR NEXT GRIND", 10f, cyan, true))
        recommendation.addView(text(route, 17f, white, true))
        recommendation.addView(text("تحقق من متطلبات المهمة داخل اللعبة؛ قد تتغير بيانات التقدم بعد التحديثات.", 12f, muted))
        root.addView(space(10))
        root.addView(recommendation)
        root.addView(space(8))
        root.addView(text("المساعد معلوماتي فقط ولا يتحكم في Roblox.", 12f, muted))
        root.addView(Button(this).apply {
            text = "إغلاق"
            isAllCaps = false
            setOnClickListener { hidePanel() }
        })
        val scroll = ScrollView(this).apply { addView(root) }
        panel = scroll
        wm.addView(scroll, params((resources.displayMetrics.widthPixels * 0.88f).toInt(),
            (resources.displayMetrics.heightPixels * 0.62f).toInt(), Gravity.CENTER))
        panelOpen = true
    }

    private fun space(h: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(h))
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
