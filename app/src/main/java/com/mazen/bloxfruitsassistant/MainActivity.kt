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
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("player_profile", MODE_PRIVATE) }
    private val bg = Color.rgb(6, 12, 25)
    private val panel = Color.rgb(15, 27, 48)
    private val panel2 = Color.rgb(21, 39, 66)
    private val white = Color.rgb(241, 247, 255)
    private val muted = Color.rgb(151, 170, 196)
    private val cyan = Color.rgb(54, 207, 244)
    private val purple = Color.rgb(163, 111, 255)
    private val green = Color.rgb(75, 224, 164)
    private var level = 707
    private var sea = "Second Sea"
    private var fruit = "T-Rex"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        loadProfile()
        render()
    }

    override fun onResume() {
        super.onResume()
        loadProfile()
    }

    private fun loadProfile() {
        level = prefs.getInt("level", 707).coerceIn(1, 2600)
        sea = prefs.getString("sea", "Second Sea") ?: "Second Sea"
        fruit = prefs.getString("fruit", "T-Rex") ?: "T-Rex"
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(22), dp(18), dp(30))
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
            addView(root)
        }

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; layoutParams = LinearLayout.LayoutParams(0, -2, 1f) }
        brand.addView(label("B F   /   COMPANION", 11f, cyan, true))
        brand.addView(label("Blox Fruits", 30f, white, true))
        brand.addView(label("مساعدك الذكي للتقدم", 13f, muted))
        top.addView(brand)
        top.addView(actionButton("⚙", false, 48) { showSettings() }.apply { layoutParams = LinearLayout.LayoutParams(dp(52), dp(48)) })
        root.addView(top)
        root.addView(space(18))

        val hero = card(panel2, 22)
        hero.addView(label("PLAYER PROFILE   •   ملف اللاعب", 10f, cyan, true))
        hero.addView(space(9))
        val stats = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        stats.addView(stat("LEVEL", level.toString(), 1f))
        stats.addView(stat("WORLD", sea.replace(" ", "\n").uppercase(), 1f))
        stats.addView(stat("FRUIT", fruit.uppercase(), 1.3f))
        hero.addView(stats)
        hero.addView(space(14))
        hero.addView(actionButton("تعديل بيانات اللاعب", false) { editProfile() })
        root.addView(hero)
        root.addView(space(22))

        root.addView(section("SMART GRINDING", "خطة التدريب الذكية"))
        val recData = recommendation()
        val rec = card(panel, 18)
        rec.addView(label("اقتراح حسب ملفك الحالي", 11f, green, true))
        rec.addView(label(recData.first, 23f, white, true))
        rec.addView(label(recData.second, 15f, cyan, true))
        rec.addView(space(7))
        rec.addView(label(recData.third, 13f, muted))
        rec.addView(space(10))
        rec.addView(label(recData.fourth, 10f, purple, true))
        root.addView(rec)
        root.addView(space(20))

        root.addView(section("DAILY CHECKLIST", "قائمة جلسة اللعب"))
        val checklist = card(panel, 18)
        checklist.addView(label("علّم على الخطوات التي أنهيتها بنفسك.", 12f, muted))
        checklist.addView(checkRow("goal_1", "تنفيذ المهمة المناسبة", "ابدأ بالمهمة المقترحة وتأكد من شروطها داخل اللعبة."))
        checklist.addView(checkRow("goal_2", "جمع المكافآت", "راجع المكافآت والعناصر التي حصلت عليها."))
        checklist.addView(checkRow("goal_3", "تحديث ملف اللاعب", "حدّث المستوى والفاكهة بعد تقدمك."))
        checklist.addView(checkRow("goal_4", "مراجعة الهدف التالي", "اختر هدفًا واضحًا للجلسة القادمة."))
        checklist.addView(actionButton("إعادة تعيين قائمة الجلسة", false) {
            listOf("goal_1", "goal_2", "goal_3", "goal_4").forEach { prefs.edit().putBoolean(it, false).apply() }
            render()
            Toast.makeText(this, "تمت إعادة تعيين القائمة", Toast.LENGTH_SHORT).show()
        })
        root.addView(checklist)
        root.addView(space(20))

        root.addView(section("QUICK ACCESS", "الوصول السريع"))
        val quick = card(panel, 18)
        quick.addView(actionButton("تحديث التوصية", true) {
            loadProfile()
            render()
            Toast.makeText(this, "تم تحديث بيانات التوصية", Toast.LENGTH_SHORT).show()
        })
        quick.addView(actionButton("تشغيل المساعد العائم  BF+", false) { enableOverlay() })
        quick.addView(actionButton("إيقاف المساعد العائم", false) {
            stopService(Intent(this, OverlayService::class.java))
            Toast.makeText(this, "تم إيقاف اللوحة العائمة", Toast.LENGTH_SHORT).show()
        })
        root.addView(quick)
        root.addView(space(16))

        val note = card(Color.rgb(39, 31, 25), 15)
        note.addView(label("تنبيه مهم", 12f, Color.rgb(255, 194, 112), true))
        note.addView(label("التطبيق Companion معلوماتي: لا يغيّر Roblox، ولا ينفّذ اللعب تلقائيًا، ولا يقرأ ذاكرة اللعبة. قد تتغير المهام بعد تحديثات اللعبة؛ تحقق دائمًا من لوحة المهام داخلها.", 12f, Color.rgb(231, 211, 184)))
        root.addView(note)
        root.addView(space(20))
        root.addView(label("BLOX FRUITS ASSISTANT  •  VERSION 1.3", 10f, muted, true).apply { gravity = Gravity.CENTER })
        setContentView(scroll)
    }

    private fun recommendation(): Quad {
        if (sea == "Second Sea") {
            return when (level) {
                in 700..724 -> Quad("Kingdom of Rose", "Raiders  •  Level 700", "مهمة ضمن نطاق مستواك المسجل. تأكد من ظهورها ومتطلباتها في لوحة المهام.", "NEXT CHECK  •  MERCENARY AT 725")
                in 725..774 -> Quad("Kingdom of Rose", "Mercenary  •  Level 725", "اقتراح مبدئي حسب المستوى؛ راجع لوحة المهام داخل اللعبة قبل الانتقال.", "CURRENT RANGE  •  725–774")
                in 775..799 -> Quad("Kingdom of Rose", "Swan Pirates  •  Level 775", "اقتراح مبدئي لهذا النطاق. تحقق من المتطلبات داخل اللعبة.", "NEXT CHECK  •  LEVEL 800")
                in 800..874 -> Quad("Kingdom of Rose", "Factory Staff  •  Level 800", "اقتراح مبدئي حسب المستوى المسجل؛ قد تختلف أفضلية التدريب حسب تقدمك.", "CURRENT RANGE  •  800–874")
                in 875..899 -> Quad("Kingdom of Rose", "Marine Lieutenant  •  Level 875", "تحقق من لوحة المهام وموقع المهمة قبل بدء التدريب.", "CURRENT RANGE  •  875–899")
                in 900..949 -> Quad("Kingdom of Rose", "Marine Captain  •  Level 900", "اقتراح مبدئي حسب المستوى؛ تحقق من توافر المهمة.", "CURRENT RANGE  •  900–949")
                in 950..2600 -> Quad("Graveyard", "Zombie  •  Level 950", "راجع لوحة المهام للتأكد من المتطلبات الحالية ومدى ملاءمة المهمة.", "CURRENT ROUTE")
                else -> Quad("Second Sea", "راجع لوحة المهام", "المستوى المسجل خارج نطاق التوصيات المضمنة حاليًا.", "PROFILE CHECK")
            }
        }
        return Quad(sea, "اختيار المهمة حسب المستوى", "هذا الإصدار لا يحتوي بعد على جدول موثوق كامل لهذا العالم. استخدم لوحة المهام داخل اللعبة.", "MORE ROUTES COMING")
    }

    private data class Quad(val first: String, val second: String, val third: String, val fourth: String)

    private fun editProfile() {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), 0)
        }
        val levelInput = EditText(this).apply {
            setText(level.toString())
            hint = "Level"
            inputType = 2
            setTextColor(white)
        }
        val fruitInput = EditText(this).apply {
            setText(fruit)
            hint = "Fruit name"
            setTextColor(white)
        }
        val seaSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, arrayOf("First Sea", "Second Sea", "Third Sea"))
            setSelection(arrayOf("First Sea", "Second Sea", "Third Sea").indexOf(sea).coerceAtLeast(0))
        }
        box.addView(label("المستوى الحالي", 13f, muted, true))
        box.addView(levelInput)
        box.addView(label("العالم", 13f, muted, true))
        box.addView(seaSpinner)
        box.addView(label("الفاكهة الحالية", 13f, muted, true))
        box.addView(fruitInput)
        AlertDialog.Builder(this)
            .setTitle("ملف اللاعب")
            .setView(box)
            .setPositiveButton("حفظ") { _, _ ->
                level = (levelInput.text.toString().toIntOrNull() ?: level).coerceIn(1, 2600)
                sea = seaSpinner.selectedItem.toString()
                fruit = fruitInput.text.toString().trim().ifBlank { fruit }
                prefs.edit().putInt("level", level).putString("sea", sea).putString("fruit", fruit).apply()
                render()
            }
            .setNegativeButton("إلغاء", null)
            .show()
    }

    private fun showSettings() {
        AlertDialog.Builder(this)
            .setTitle("إعدادات المساعد")
            .setItems(arrayOf("تعديل ملف اللاعب", "تشغيل اللوحة العائمة", "إيقاف اللوحة العائمة", "حول التطبيق")) { _, which ->
                when (which) {
                    0 -> editProfile()
                    1 -> enableOverlay()
                    2 -> {
                        stopService(Intent(this, OverlayService::class.java))
                        Toast.makeText(this, "تم إيقاف اللوحة العائمة", Toast.LENGTH_SHORT).show()
                    }
                    3 -> AlertDialog.Builder(this)
                        .setTitle("Blox Fruits Assistant")
                        .setMessage("رفيق معلوماتي لتنظيم تقدمك في Blox Fruits. لا يتحكم في اللعبة ولا يجمع بيانات حسابك.")
                        .setPositiveButton("حسنًا", null).show()
                }
            }.show()
    }

    private fun checkRow(key: String, title: String, detail: String): View {
        val wrap = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(8), 0, dp(8))
        }
        val check = CheckBox(this).apply {
            buttonTintList = android.content.res.ColorStateList.valueOf(cyan)
            isChecked = prefs.getBoolean(key, false)
            setOnCheckedChangeListener { _, checked -> prefs.edit().putBoolean(key, checked).apply() }
        }
        val texts = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; layoutParams = LinearLayout.LayoutParams(0, -2, 1f) }
        texts.addView(label(title, 14f, white, true))
        texts.addView(label(detail, 11f, muted))
        wrap.addView(check)
        wrap.addView(texts)
        return wrap
    }

    private fun section(tag: String, title: String) = LinearLayout(this).apply {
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
        background = GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            setStroke(dp(1), Color.rgb(34, 58, 88))
        }
        layoutParams = LinearLayout.LayoutParams(-1, -2)
    }

    private fun label(value: String, size: Float, color: Int, bold: Boolean = false) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        if (bold) setTypeface(null, Typeface.BOLD)
        setPadding(0, dp(2), 0, dp(2))
    }

    private fun actionButton(caption: String, primary: Boolean, height: Int = 50, action: () -> Unit) = Button(this).apply {
        text = caption
        isAllCaps = false
        textSize = 14f
        setTextColor(if (primary) Color.rgb(4, 22, 34) else white)
        background = GradientDrawable().apply {
            setColor(if (primary) cyan else panel2)
            cornerRadius = dp(14).toFloat()
            setStroke(dp(1), if (primary) cyan else Color.rgb(45, 76, 110))
        }
        setOnClickListener { action() }
        layoutParams = LinearLayout.LayoutParams(-1, dp(height)).apply { topMargin = dp(5); bottomMargin = dp(5) }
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
        Toast.makeText(this, "المساعد العائم بدأ", Toast.LENGTH_SHORT).show()
    }
}
