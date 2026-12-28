package com.mazen.bloxfruitsassistant

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.LinearGradient
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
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
        brand.addView(brandChip())
        brand.addView(label("Blox Fruits", 30f, white, true))
        brand.addView(label("مساعدك الذكي للتقدم", 13f, muted))
        top.addView(brand)
        top.addView(actionButton("⚔ Blox Fruits", true, 52) {
            val target = root.findViewWithTag<View>("smart_grinding_section")
            if (target != null) scroll.post { scroll.smoothScrollTo(0, target.top) }
        }.apply { textSize = 15f; layoutParams = LinearLayout.LayoutParams(dp(132), dp(52)).apply { marginEnd = dp(7) } })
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

        root.addView(section("SMART GRINDING", "خطة التدريب الذكية").apply { tag = "smart_grinding_section" })
        val recData = recommendation()
        val rec = card(panel, 18)
        rec.addView(label("أفضل مكان تبدأ منه حسب مستواك", 11f, green, true))
        rec.addView(IslandArtView(this, recData.art))
        rec.addView(space(10))
        rec.addView(label(recData.island, 23f, white, true))
        rec.addView(label("المهمة: " + recData.quest, 16f, cyan, true))
        rec.addView(label("المستوى: " + recData.levelRange, 12f, purple, true))
        rec.addView(space(7))
        rec.addView(label(recData.detail, 13f, muted))
        rec.addView(space(8))
        rec.addView(label("📍 " + recData.direction, 12f, white, true))
        rec.addView(label("الصورة رسم توضيحي للجزيرة وليست لقطة فعلية من اللعبة.", 10f, muted))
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
        root.addView(quick)
        root.addView(space(16))

        val note = card(Color.rgb(39, 31, 25), 15)
        note.addView(label("تنبيه مهم", 12f, Color.rgb(255, 194, 112), true))
        note.addView(label("التطبيق Companion معلوماتي: لا يغيّر Roblox، ولا ينفّذ اللعب تلقائيًا، ولا يقرأ ذاكرة اللعبة. قد تتغير المهام بعد تحديثات اللعبة؛ تحقق دائمًا من لوحة المهام داخلها.", 12f, Color.rgb(231, 211, 184)))
        root.addView(note)
        root.addView(space(20))
        root.addView(label("BLOX FRUITS ASSISTANT  •  VERSION 1.5", 10f, muted, true).apply { gravity = Gravity.CENTER })
        setContentView(scroll)
    }

    private fun recommendation(): Route {
        if (sea == "Second Sea") return when (level) {
            in 700..724 -> Route("Kingdom of Rose","Raiders","700–724","مهمة البداية في البحر الثاني؛ تحقق من لوحة المهام.","جزيرة البداية في البحر الثاني.","rose")
            in 725..774 -> Route("Kingdom of Rose","Mercenaries","725–774","انتقل لهذه المهمة إذا كانت متاحة عند مستواك.","في نفس الجزيرة؛ اتبع علامة المهمة.","rose")
            in 775..799 -> Route("Kingdom of Rose","Swan Pirates","775–799","مهمة مناسبة لهذا النطاق وفق جداول المهام المنشورة.","اتجه إلى منطقة Swan Pirates في الجزيرة.","rose")
            in 800..874 -> Route("Kingdom of Rose","Factory Staff","800–874","تأكد من فتح المهمة في لوحة المهام.","اتجه إلى منطقة المصنع في الجزيرة.","rose")
            in 875..899 -> Route("Green Zone","Marine Lieutenants","875–899","ابدأ بهذه المهمة إذا كانت متاحة.","من Kingdom of Rose اتجه شمالًا/شمال غرب عبر الجسر.","green")
            in 900..949 -> Route("Green Zone","Marine Captains","900–949","تحقق من المستوى المطلوب داخل اللعبة.","شمال غرب Kingdom of Rose.","green")
            in 950..974 -> Route("Graveyard","Zombies","950–974","هذه أول مهمة في نطاق Graveyard.","من Kingdom of Rose اتجه غربًا.","graveyard")
            in 975..999 -> Route("Graveyard","Vampires","975–999","انتقل لهذه المهمة إذا كانت ظاهرة.","في جزيرة Graveyard غرب Kingdom of Rose.","graveyard")
            in 1000..1049 -> Route("Snow Mountain","Snow Troopers","1000–1049","ابدأ بمهمة Snow Troopers إذا كانت متاحة.","من Kingdom of Rose اتجه شمال شرق.","snow")
            in 1050..1099 -> Route("Snow Mountain","Winter Warriors","1050–1099","المرحلة التالية في Snow Mountain.","اتبع علامة المهمة أعلى الجبل.","snow")
            in 1100..1124 -> Route("Hot and Cold","Lab Subordinates","1100–1124","تحقق من لوحة المهام قبل البدء.","شمال غرب Green Zone.","hotcold")
            in 1125..1174 -> Route("Hot and Cold","Horned Warriors","1125–1174","مهمة هذا النطاق في الجزء البارد.","الجزء البارد من Hot and Cold.","hotcold")
            in 1175..1199 -> Route("Hot and Cold","Magma Ninjas","1175–1199","المهمة التالية في المنطقة البركانية.","الجزء البركاني من Hot and Cold.","hotcold")
            in 1200..1249 -> Route("Hot and Cold","Lava Pirates","1200–1249","تأكد من ظهور المهمة في اللوحة.","الجزء البركاني من Hot and Cold.","hotcold")
            in 1250..1274 -> Route("Cursed Ship","Ship Deckhands","1250–1274","ابدأ بطاقم السفينة إذا كانت المهمة متاحة.","السفينة قرب Graveyard.","ship")
            in 1275..1299 -> Route("Cursed Ship","Ship Engineers","1275–1299","مهمة ضمن مراحل السفينة.","داخل Cursed Ship.","ship")
            in 1300..1324 -> Route("Cursed Ship","Ship Stewards","1300–1324","تحقق من المهمة المفتوحة.","داخل Cursed Ship.","ship")
            in 1325..1349 -> Route("Cursed Ship","Ship Officers","1325–1349","المرحلة التالية في السفينة.","داخل Cursed Ship.","ship")
            in 1350..1374 -> Route("Ice Castle","Arctic Warriors","1350–1374","ابدأ بهذه المهمة عند توفرها.","جنوب شرق Snow Mountain.","ice")
            in 1375..1424 -> Route("Ice Castle","Snow Lurkers","1375–1424","مهمة ضمن نطاق Ice Castle.","قرب القلعة داخل الجزيرة.","ice")
            in 1425..1449 -> Route("Forgotten Island","Sea Soldiers","1425–1449","ابدأ بهذه المهمة عند ظهورها.","شمال شرق Green Zone.","forgotten")
            in 1450..1499 -> Route("Forgotten Island","Water Fighters","1450–1499","المرحلة التالية في Forgotten Island.","قرب المنطقة المائية.","forgotten")
            else -> Route("Third Sea","متطلبات الانتقال","1500+","وصلت لمستوى الانتقال؛ راجع متطلبات فتح البحر الثالث داخل اللعبة.","تحدث إلى Experienced Captain بعد إكمال المتطلبات.","third")
        }
        return Route(sea,"المهام غير مكتملة لهذا العالم","—","هذا الإصدار يركز حاليًا على البحر الثاني حتى لا يعرض موقعًا غير مؤكد.","استخدم لوحة المهام داخل اللعبة.","unknown")
    }

    private data class Route(val island:String,val quest:String,val levelRange:String,val detail:String,val direction:String,val art:String)

    private fun brandChip(): View = TextView(this).apply {
        text = "BFA  •  GAME GUIDE"
        textSize = 10f
        letterSpacing = 0.12f
        setTextColor(cyan)
        setTypeface(null, Typeface.BOLD)
        gravity = Gravity.CENTER
        setPadding(dp(11),dp(7),dp(11),dp(7))
        background = GradientDrawable().apply { setColor(Color.rgb(13,43,66)); cornerRadius=dp(30).toFloat(); setStroke(dp(1),Color.rgb(35,130,170)) }
        layoutParams = LinearLayout.LayoutParams(-2,-2).apply { bottomMargin=dp(5) }
    }

    private inner class IslandArtView(context: android.content.Context, private val kind:String): View(context) {
        private val paint=Paint(Paint.ANTI_ALIAS_FLAG)
        override fun onDraw(canvas:Canvas) {
            super.onDraw(canvas)
            canvas.save()
            canvas.scale(width/320f,height/150f)
            val colors=when(kind) {
                "snow","ice" -> intArrayOf(Color.rgb(24,70,112),Color.rgb(117,190,225))
                "hotcold" -> intArrayOf(Color.rgb(38,49,83),Color.rgb(194,85,57))
                "ship" -> intArrayOf(Color.rgb(21,31,62),Color.rgb(94,79,125))
                "green" -> intArrayOf(Color.rgb(17,69,70),Color.rgb(75,151,108))
                "graveyard" -> intArrayOf(Color.rgb(34,42,75),Color.rgb(108,104,136))
                "forgotten" -> intArrayOf(Color.rgb(19,68,83),Color.rgb(57,151,146))
                "third" -> intArrayOf(Color.rgb(39,42,105),Color.rgb(130,94,177))
                else -> intArrayOf(Color.rgb(22,56,96),Color.rgb(70,131,172))
            }
            paint.shader=LinearGradient(0f,0f,320f,150f,colors[0],colors[1],Shader.TileMode.CLAMP)
            canvas.drawRoundRect(0f,0f,320f,150f,22f,22f,paint)
            paint.shader=null
            paint.color=Color.argb(65,120,220,255)
            for(i in 0..4) canvas.drawOval((i*78-20).toFloat(),112f+(i%2)*10,(i*78+72).toFloat(),124f+(i%2)*10,paint)
            paint.color=Color.rgb(31,105,92)
            canvas.drawPath(Path().apply { moveTo(35f,112f);quadTo(92f,84f,142f,99f);quadTo(224f,77f,287f,111f);quadTo(253f,137f,72f,132f);close() },paint)
            paint.color=if(kind=="snow"||kind=="ice") Color.rgb(211,235,244) else if(kind=="hotcold") Color.rgb(192,83,54) else Color.rgb(65,151,104)
            canvas.drawOval(58f,88f,260f,126f,paint)
            when(kind) {
                "snow","ice" -> { paint.color=Color.rgb(231,245,250); canvas.drawPath(Path().apply { moveTo(110f,103f);lineTo(160f,24f);lineTo(213f,103f);close() },paint) }
                "ship" -> { paint.color=Color.rgb(39,31,43);canvas.drawRect(120f,52f,215f,100f,paint);paint.color=Color.WHITE;canvas.drawRect(162f,20f,166f,57f,paint);canvas.drawPath(Path().apply { moveTo(168f,24f);lineTo(207f,53f);lineTo(168f,53f);close() },paint) }
                "hotcold" -> { paint.color=Color.rgb(244,111,54);canvas.drawOval(83f,85f,138f,125f,paint);paint.color=Color.rgb(191,225,240);canvas.drawOval(185f,83f,242f,122f,paint) }
                "graveyard" -> { paint.color=Color.rgb(190,197,212);for(x in listOf(112f,151f,192f)) canvas.drawRoundRect(x,77f,x+13f,111f,5f,5f,paint) }
                else -> { paint.color=Color.rgb(221,192,155);canvas.drawRect(137f,59f,185f,107f,paint);paint.color=Color.rgb(240,208,151);canvas.drawRect(153f,38f,169f,65f,paint);if(kind=="green"||kind=="forgotten"){paint.color=Color.rgb(29,111,75);canvas.drawCircle(82f,80f,23f,paint);canvas.drawCircle(240f,80f,27f,paint)} }
            }
            paint.color=Color.argb(180,255,255,255)
            canvas.drawCircle(42f,31f,10f,paint);canvas.drawCircle(56f,31f,13f,paint);canvas.drawCircle(70f,33f,9f,paint)
            canvas.restore()
        }
        override fun onMeasure(w:Int,h:Int) { setMeasuredDimension(MeasureSpec.getSize(w),dp(150)) }
    }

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
            .setItems(arrayOf("تعديل ملف اللاعب", "حول التطبيق")) { _, which ->
                when (which) {
                    0 -> editProfile()
                    1 -> AlertDialog.Builder(this)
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

}
