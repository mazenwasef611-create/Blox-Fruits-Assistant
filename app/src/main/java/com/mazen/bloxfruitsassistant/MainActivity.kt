package com.mazen.bloxfruitsassistant

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import android.widget.EditText

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("player_profile", MODE_PRIVATE) }
    private val bg = Color.rgb(7, 13, 25)
    private val panel = Color.rgb(17, 28, 47)
    private val panel2 = Color.rgb(22, 38, 61)
    private val white = Color.rgb(241, 247, 255)
    private val muted = Color.rgb(148, 166, 190)
    private val cyan = Color.rgb(49, 203, 239)
    private val green = Color.rgb(72, 218, 159)
    private var level = 707
    private var sea = "Second Sea"
    private var fruit = "T-Rex"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        level = prefs.getInt("level", 707).coerceIn(1, 2600)
        sea = prefs.getString("sea", "Second Sea") ?: "Second Sea"
        fruit = prefs.getString("fruit", "T-Rex") ?: "T-Rex"
        render()
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(20), dp(18), dp(28))
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            addView(root)
        }
        root.addView(label("BF  /  COMPANION", 12f, cyan, true))
        root.addView(label("Blox Fruits", 31f, white, true))
        root.addView(label("خطتك الذكية للتقدم — بدون تدخل في اللعبة", 13f, muted))
        root.addView(space(20))

        val hero = card(panel2, 20)
        hero.addView(label("PLAYER OVERVIEW", 11f, cyan, true))
        hero.addView(space(8))
        val stats = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        stats.addView(stat("LEVEL", level.toString(), 1f))
        stats.addView(stat("WORLD", if (sea == "Second Sea") "SEA 2" else if (sea == "First Sea") "SEA 1" else "SEA 3", 1f))
        stats.addView(stat("FRUIT", fruit.uppercase(), 1.25f))
        hero.addView(stats)
        hero.addView(space(12))
        hero.addView(actionButton("تعديل ملف اللاعب", false) { editProfile() })
        root.addView(hero)
        root.addView(space(20))

        root.addView(section("SMART GRINDING", "اقتراح التدريب"))
        val recommendation = recommendation()
        val rec = card(panel, 18)
        rec.addView(label("BEST MATCH FOR YOUR LEVEL", 10f, green, true))
        rec.addView(label(recommendation.first, 23f, white, true))
        rec.addView(label(recommendation.second, 14f, cyan, true))
        rec.addView(space(8))
        rec.addView(label(recommendation.third, 13f, muted))
        rec.addView(space(12))
        rec.addView(progressTrack())
        rec.addView(label(recommendation.fourth, 11f, muted))
        root.addView(rec)
        root.addView(space(18))

        root.addView(section("YOUR ROUTINE", "جلسة لعب منظمة"))
        val routine = card(panel, 16)
        routine.addView(routineRow("01", "ابدأ بالمهمة المقترحة", "التزم بالمهمة المناسبة لنطاق مستواك."))
        routine.addView(routineRow("02", "اجمع المهام بكفاءة", "قلّل وقت التنقل وركّز على هدف واحد."))
        routine.addView(routineRow("03", "حدّث مستواك", "عدّل ملفك بعد التقدم لتحديث الاقتراح."))
        root.addView(routine)
        root.addView(space(18))

        root.addView(section("QUICK TOOLS", "أدوات سريعة"))
        root.addView(actionButton("تحديث اقتراح التدريب", true) { render() })
        root.addView(actionButton("تشغيل اللوحة العائمة", false) { enableOverlay() })
        root.addView(actionButton("إيقاف اللوحة العائمة", false) {
            stopService(Intent(this, OverlayService::class.java))
            Toast.makeText(this, "تم إيقاف اللوحة العائمة", Toast.LENGTH_SHORT).show()
        })
        root.addView(space(16))
        val note = card(Color.rgb(35, 31, 25), 14)
        note.addView(label("مهم", 12f, Color.rgb(255, 195, 112), true))
        note.addView(label("التطبيق مساعد معلوماتي فقط. لا يقرأ ذاكرة Roblox ولا ينفّذ أوامر أو يغيّر السرعة أو يفعّل الطيران.", 12f, Color.rgb(226, 203, 170)))
        root.addView(note)
        root.addView(space(18))
        root.addView(label("BLOX COMPANION  •  BUILD 1.2", 10f, muted, true).apply { gravity = Gravity.CENTER })
        setContentView(scroll)
    }

    private fun recommendation(): Quad {
        if (sea == "Second Sea") {
            return when (level) {
                in 700..724 -> Quad("Kingdom of Rose", "Raiders  •  Quest level 700", "مهمة مناسبة لنطاق مستواك الحالي. Mercenary تصبح متاحة عند المستوى 725.", "NEXT UNLOCK  •  MERCENARY AT 725")
                in 725..774 -> Quad("Kingdom of Rose", "Mercenary  •  Quest level 725", "انتقل إلى مهمة Mercenary بعد فتحها؛ راجع لوحة المهام داخل اللعبة للتأكد من المتطلبات الحالية.", "CURRENT RANGE  •  725–774")
                in 775..799 -> Quad("Kingdom of Rose", "Swan Pirates  •  Quest level 775", "مهمة ضمن نطاق مستواك في هذا الجزء من Second Sea.", "NEXT UNLOCK  •  FACTORY STAFF AT 800")
                in 800..874 -> Quad("Kingdom of Rose", "Factory Staff  •  Quest level 800", "مهمة ضمن نطاق مستواك في هذا الجزء من Second Sea.", "NEXT UNLOCK  •  MARINE LIEUTENANT AT 875")
                in 875..899 -> Quad("Kingdom of Rose", "Marine Lieutenant  •  Quest level 875", "مهمة ضمن نطاق مستواك في هذا الجزء من Second Sea.", "NEXT UNLOCK  •  MARINE CAPTAIN AT 900")
                in 900..949 -> Quad("Kingdom of Rose", "Marine Captain  •  Quest level 900", "مهمة ضمن نطاق مستواك في هذا الجزء من Second Sea.", "NEXT UNLOCK  •  ZOMBIE AT 950")
                in 950..2600 -> Quad("Graveyard", "Zombie  •  Quest level 950", "مهمة ضمن نطاق مستواك؛ تحقق من موقع المهمة ومتطلباتها داخل اللعبة.", "CURRENT ROUTE")
                else -> Quad("Second Sea", "راجع لوحة المهام", "حدّث العالم أو المستوى إذا كانت بيانات ملفك غير صحيحة.", "PROFILE CHECK")
            }
        }
        if (sea == "First Sea") return Quad("First Sea", "اختيار المهمة حسب المستوى", "افتح لوحة المهام داخل اللعبة وطابق مستوى المهمة مع مستواك الحالي.", "FIRST SEA ROUTE")
        return Quad("Third Sea", "اختيار المهمة حسب المستوى", "المهام تتغير حسب نطاق المستوى والتقدم؛ راجع لوحة المهام داخل اللعبة.", "THIRD SEA ROUTE")
    }

    private data class Quad(val first: String, val second: String, val third: String, val fourth: String)

    private fun editProfile() {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(20), dp(8), dp(20), 0) }
        val levelInput = EditText(this).apply { setText(level.toString()); hint = "Level"; inputType = 2 }
        box.addView(label("المستوى الحالي", 13f, muted, true))
        box.addView(levelInput)
        AlertDialog.Builder(this)
            .setTitle("تعديل ملف اللاعب")
            .setView(box)
            .setSingleChoiceItems(arrayOf("First Sea", "Second Sea", "Third Sea"), arrayOf("First Sea", "Second Sea", "Third Sea").indexOf(sea)) { d, which ->
                sea = arrayOf("First Sea", "Second Sea", "Third Sea")[which]
            }
            .setPositiveButton("حفظ") { _, _ ->
                level = (levelInput.text.toString().toIntOrNull() ?: level).coerceIn(1, 2600)
                prefs.edit().putInt("level", level).putString("sea", sea).putString("fruit", fruit).apply()
                render()
            }
            .setNegativeButton("إلغاء", null)
            .show()
    }

    private fun progressTrack(): View {
        val wrap = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        row.addView(label("مستواك المسجل", 12f, muted))
        row.addView(TextView(this).apply { text = "$level"; textSize = 13f; setTextColor(white); setTypeface(null, Typeface.BOLD); gravity = Gravity.END; layoutParams = LinearLayout.LayoutParams(0, -2, 1f) })
        wrap.addView(row)
        val bar = View(this).apply {
            background = GradientDrawable().apply { cornerRadius = dp(5).toFloat(); setColor(cyan) }
        }
        wrap.addView(bar, LinearLayout.LayoutParams(-1, dp(5)).apply { topMargin = dp(8) })
        return wrap
    }

    private fun routineRow(number: String, title: String, detail: String) = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.TOP
        setPadding(0, dp(7), 0, dp(7))
        addView(TextView(this@MainActivity).apply { text = number; textSize = 12f; setTextColor(cyan); setTypeface(null, Typeface.BOLD); setPadding(0, 0, dp(12), 0) })
        addView(LinearLayout(this@MainActivity).apply {
            orientation = LinearLayout.VERTICAL
            addView(label(title, 14f, white, true))
            addView(label(detail, 12f, muted))
        })
    }

    private fun section(tag: String, title: String): View = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        addView(label(tag, 10f, cyan, true))
        addView(label(title, 19f, white, true))
        setPadding(0, 0, 0, dp(10))
    }

    private fun stat(caption: String, value: String, weight: Float) = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        layoutParams = LinearLayout.LayoutParams(0, -2, weight)
        addView(label(caption, 9f, muted, true))
        addView(label(value, 14f, white, true))
    }

    private fun card(color: Int, radius: Int) = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(15), dp(16), dp(15))
        background = GradientDrawable().apply { setColor(color); cornerRadius = dp(radius).toFloat() }
        layoutParams = LinearLayout.LayoutParams(-1, -2)
    }

    private fun label(value: String, size: Float, color: Int, bold: Boolean = false) = TextView(this).apply {
        text = value; textSize = size; setTextColor(color)
        if (bold) setTypeface(null, Typeface.BOLD)
        setPadding(0, dp(2), 0, dp(2))
    }

    private fun actionButton(caption: String, primary: Boolean, action: () -> Unit) = Button(this).apply {
        text = caption
        isAllCaps = false
        setTextColor(if (primary) Color.rgb(4, 22, 34) else white)
        background = GradientDrawable().apply {
            setColor(if (primary) cyan else panel2)
            cornerRadius = dp(13).toFloat()
        }
        setOnClickListener { action() }
        layoutParams = LinearLayout.LayoutParams(-1, dp(52)).apply { topMargin = dp(6); bottomMargin = dp(6) }
    }

    private fun space(height: Int) = View(this).apply { layoutParams = LinearLayout.LayoutParams(1, dp(height)) }
    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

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
