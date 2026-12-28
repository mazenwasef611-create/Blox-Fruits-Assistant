package com.mazen.bloxfruitsassistant

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = 0xFF0B1220.toInt()
    private val card = 0xFF172338.toInt()
    private val white = 0xFFF4F7FB.toInt()
    private val muted = 0xFFB6C2D2.toInt()
    private val accent = 0xFF35C6F4.toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 26, 20, 24)
            setBackgroundColor(bg)
        }
        page.addView(label("BLOX FRUITS", 27f, white, true))
        page.addView(label("ASSISTANT  /  SMART GRINDING", 12f, accent, true))
        page.addView(label("مساعدك لمتابعة التقدم واختيار المهام", 14f, muted))
        page.addView(space(18))
        page.addView(section("ملف اللاعب"))
        val stats = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        stats.addView(statCard("LEVEL", "707"))
        stats.addView(statCard("SEA", "SECOND"))
        stats.addView(statCard("FRUIT", "T-REX"))
        page.addView(stats)
        page.addView(space(18))
        page.addView(section("SMART GRINDING"))
        page.addView(infoCard("المنطقة المقترحة", "Kingdom of Rose", "اختيار مناسب لمستواك الحالي في Second Sea."))
        page.addView(infoCard("المهمة الحالية", "Raiders  •  اهزم 8", "مهمة متاحة عند مستواك. Mercenary تفتح عند المستوى 725."))
        page.addView(space(14))
        page.addView(section("أدوات المساعد"))
        page.addView(infoCard("متابعة التقدم", "سجّل مستواك بعد كل جلسة", "قارن تقدمك يدويًا من غير أي تدخل في لعبة Roblox."))
        page.addView(infoCard("معلومة مهمة", "مساعد خارجي آمن", "لا يغيّر سرعة الشخصية ولا يفعّل الطيران أو ينفّذ حركات داخل اللعبة."))
        page.addView(space(18))
        val start = actionButton("تشغيل اللوحة العائمة") { enableOverlay() }
        val stop = actionButton("إيقاف اللوحة العائمة") {
            stopService(Intent(this, OverlayService::class.java))
            Toast.makeText(this, "تم إيقاف اللوحة العائمة", Toast.LENGTH_SHORT).show()
        }
        page.addView(start)
        page.addView(stop)
        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
    }

    private fun label(value: String, size: Float, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            text = value; textSize = size; setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(0, 3, 0, 3)
        }

    private fun space(h: Int) = View(this).apply { layoutParams = LinearLayout.LayoutParams(1, h) }

    private fun section(name: String) = label(name, 15f, accent, true).apply {
        setPadding(0, 0, 0, 10)
    }

    private fun statCard(caption: String, value: String) = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(12, 14, 8, 14)
        setBackgroundColor(card)
        addView(label(caption, 10f, muted, true))
        addView(label(value, 16f, white, true))
        layoutParams = LinearLayout.LayoutParams(0, -2, 1f).apply { setMargins(0, 0, 8, 0) }
    }

    private fun infoCard(title: String, headline: String, body: String) = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(16, 13, 16, 13)
        setBackgroundColor(card)
        addView(label(title, 12f, muted, true))
        addView(label(headline, 18f, white, true))
        addView(label(body, 13f, muted))
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, 0, 0, 9) }
    }

    private fun actionButton(caption: String, action: () -> Unit) = Button(this).apply {
        text = caption
        setOnClickListener { action() }
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, 5, 0, 5) }
    }

    private fun enableOverlay() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this)) {
            startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            Toast.makeText(this, "اسمح بالظهور فوق التطبيقات ثم ارجع واضغط تشغيل", Toast.LENGTH_LONG).show()
            return
        }
        startService(Intent(this, OverlayService::class.java))
        Toast.makeText(this, "اللوحة العائمة بدأت", Toast.LENGTH_SHORT).show()
    }
}
