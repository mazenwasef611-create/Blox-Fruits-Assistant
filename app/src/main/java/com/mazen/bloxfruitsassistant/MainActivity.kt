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
import android.os.Handler
import android.os.Looper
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

    private val screenshotUrls = mapOf(
        "pirate" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-pirate-village-320x180.jpg",
        "jungle" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-jungle-320x180.jpg",
        "desert" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-desert-320x180.jpg",
        "frozen" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-snow-320x180.jpg",
        "marine" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-marine-fortress-320x180.jpg",
        "sky" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-skylands-320x180.jpg",
        "prison" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-prison-320x180.jpg",
        "colosseum" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-colosseum-outside-320x180.jpg",
        "magma" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-magma-village-320x180.jpg",
        "underwater" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-underwater-city-320x180.jpg",
        "fountain" to "https://www.gamezebo.com/wp-content/uploads/2026/09/blox-fruits-fountain-city-1-320x180.jpg",
        "rose" to "https://wiki-media.bloxodes.com/994732206/locations/kingdom-of-rose-c3bd3eccfd63b67b.webp",
        "green" to "https://wiki-media.bloxodes.com/994732206/locations/green-zone-b20b68efbb565197.webp",
        "graveyard" to "https://wiki-media.bloxodes.com/994732206/locations/graveyard-island-15e49b505cbdb192.webp",
        "hotcold" to "https://wiki-media.bloxodes.com/994732206/locations/hot-and-cold-134f132287426e27.webp",
        "ship" to "https://wiki-media.bloxodes.com/994732206/locations/cursed-ship-cb03b333fd6b4d2b.webp",
        "ice" to "https://wiki-media.bloxodes.com/994732206/locations/ice-castle-5b3f0973729185c2.webp",
        "forgotten" to "https://wiki-media.bloxodes.com/994732206/locations/forgotten-island-ac06a3ff7d012fd9.webp",
        "port" to "https://wiki-media.bloxodes.com/994732206/locations/port-town-5a1977ae18ab675c.webp",
        "hydra" to "https://wiki-media.bloxodes.com/994732206/locations/hydra-island-f179284a4c78ca49.webp",
        "greattree" to "https://wiki-media.bloxodes.com/994732206/locations/great-tree-3cb8ec90a2841c44.webp",
        "turtle" to "https://wiki-media.bloxodes.com/994732206/locations/floating-turtle-0f80533dcd562e6b.webp",
        "haunted" to "https://wiki-media.bloxodes.com/994732206/locations/haunted-castle-6907d27c1a52dd7a.webp",
        "treats" to "https://wiki-media.bloxodes.com/994732206/locations/sea-of-treats-304800b89a731442.webp",
        "castle" to "https://wiki-media.bloxodes.com/994732206/locations/castle-on-the-sea-1536b0a668ddd8d6.webp"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        loadProfile()
        showWelcomeScreen()
    }

    private fun showWelcomeScreen() {
        window.statusBarColor = Color.rgb(5, 15, 34)
        window.navigationBarColor = Color.rgb(5, 15, 34)
        val splash = android.widget.FrameLayout(this).apply {
            setBackground(GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(4, 13, 31), Color.rgb(8, 43, 78), Color.rgb(5, 17, 39))))
        }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(28), dp(30), dp(28), dp(30))
        }
        val logo = android.widget.ImageView(this).apply {
            setImageResource(com.mazen.bloxfruitsassistant.R.drawable.luffy_icon)
            scaleType = android.widget.ImageView.ScaleType.FIT_CENTER
            layoutParams = LinearLayout.LayoutParams(dp(184), dp(184)).apply { bottomMargin = dp(22) }
            elevation = dp(12).toFloat()
        }
        content.addView(logo)
        content.addView(label("CALCULATOR", 29f, white, true).apply { gravity = Gravity.CENTER; letterSpacing = 0.10f })
        content.addView(label("BLOX FRUITS", 17f, cyan, true).apply { gravity = Gravity.CENTER; letterSpacing = 0.24f })
        content.addView(space(12))
        content.addView(label("كل حسابات لعبتك في مكان واحد", 15f, Color.rgb(203, 220, 240), true).apply { gravity = Gravity.CENTER })
        content.addView(space(34))
        val loading = android.widget.ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            isIndeterminate = true
            indeterminateTintList = android.content.res.ColorStateList.valueOf(cyan)
            layoutParams = LinearLayout.LayoutParams(dp(150), dp(4))
        }
        content.addView(loading)
        content.addView(space(12))
        content.addView(label("BLOX FRUITS CALCULATOR", 9f, muted, true).apply { gravity = Gravity.CENTER; letterSpacing = 0.16f })
        splash.addView(content, android.widget.FrameLayout.LayoutParams(-1, -1))
        content.alpha = 0f
        content.scaleX = 0.94f
        content.scaleY = 0.94f
        setContentView(splash)
        content.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(550).start()
        Handler(Looper.getMainLooper()).postDelayed({ render() }, 1500)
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

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, -2, 1f)
        }
        brand.addView(label("BLOX FRUITS TOOLS", 10f, cyan, true))
        brand.addView(label("Calculator", 31f, white, true))
        brand.addView(label("حاسبات عملية للاعبين", 13f, muted))
        header.addView(brand)
        header.addView(actionButton("⚙", false, 48) { showSettings() }.apply {
            layoutParams = LinearLayout.LayoutParams(dp(52), dp(48))
        })
        root.addView(header)
        root.addView(space(18))

        val intro = card(panel2, 20)
        intro.addView(label("PLAYER PROFILE", 10f, cyan, true))
        intro.addView(space(6))
        intro.addView(label("Level $level  •  $sea", 19f, white, true))
        intro.addView(label("Fruit: $fruit", 13f, muted))
        intro.addView(space(10))
        intro.addView(actionButton("تعديل بيانات اللاعب", false) { editProfile() })
        root.addView(intro)
        root.addView(space(22))

        root.addView(section("STAT CALCULATOR", "حاسبة توزيع نقاط الإحصائيات"))
        val statsCard = card(panel, 18)
        statsCard.addView(label("قسّم نقاطك المتاحة على Melee وDefense والفاكهة أو السيف، واعرف إجمالي كل قسم.", 13f, muted))
        statsCard.addView(space(10))
        statsCard.addView(actionButton("افتح حاسبة الإحصائيات", true) { showBuildPlanner() })
        root.addView(statsCard)
        root.addView(space(16))

        root.addView(section("TRADING VALUE CALCULATOR", "حاسبة قيم التداول"))
        val tradeCard = card(panel, 18)
        tradeCard.addView(label("قائمة عناصر بتصميم سوق التداول: فواكه وسكنات وGamepasses.", 13f, muted))
        tradeCard.addView(actionButton("افتح سوق الأسعار", true) { showTradingValues() })
        root.addView(tradeCard)
        root.addView(space(16))

        root.addView(section("PLAYER UTILITIES", "أدوات اللاعب"))
        val tools = card(panel, 18)
        tools.addView(label("ملف اللاعب يُستخدم لحفظ مستواك وعالمك والفاكهة الحالية لتسهيل الحسابات.", 13f, muted))
        tools.addView(actionButton("تحديث المستوى والفاكهة", false) { editProfile() })
        root.addView(tools)
        root.addView(space(18))

        val note = card(Color.rgb(39, 31, 25), 15)
        note.addView(label("ملاحظة", 12f, Color.rgb(255, 194, 112), true))
        note.addView(label("هذه الحاسبة أداة مساعدة مستقلة؛ لا تتصل بحساب Roblox ولا تغيّر بيانات اللعبة. نسب التوزيع قوالب تقريبية وليست توصية رسمية أو Build مثاليًا لكل لاعب.", 12f, Color.rgb(231, 211, 184)))
        root.addView(note)
        root.addView(space(20))
        root.addView(label("CALCULATOR BLOX FRUITS • VERSION 2.2.0", 10f, muted, true).apply { gravity = Gravity.CENTER })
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

    private fun brandChip(): View = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        setPadding(dp(7), dp(6), dp(12), dp(6))
        background = GradientDrawable().apply {
            setColor(Color.rgb(13, 35, 61))
            cornerRadius = dp(18).toFloat()
            setStroke(dp(1), Color.rgb(48, 145, 190))
        }
        val mark = android.widget.ImageView(this@MainActivity).apply {
            setImageResource(R.drawable.luffy_icon)
            scaleType = android.widget.ImageView.ScaleType.CENTER_CROP
            contentDescription = "شعار الجمجمة والفاكهة"
            layoutParams = LinearLayout.LayoutParams(dp(42), dp(42)).apply { marginEnd = dp(9) }
        }
        addView(mark)
        addView(TextView(this@MainActivity).apply {
            text = "BFA  •  PIRATE GUIDE"
            textSize = 10f
            letterSpacing = 0.10f
            setTextColor(cyan)
            setTypeface(null, Typeface.BOLD)
        })
        layoutParams = LinearLayout.LayoutParams(-2, -2).apply { bottomMargin = dp(8) }
    }

    private inner class IslandArtView(context: android.content.Context, private val kind:String, private val artHeight:Int = 176): View(context) {
        private val p=Paint(Paint.ANTI_ALIAS_FLAG)
        private fun fill(c:Canvas,color:Int){p.color=color;p.style=Paint.Style.FILL;p.shader=null}
        private fun oval(c:Canvas,color:Int,l:Float,t:Float,r:Float,b:Float){fill(c,color);c.drawOval(l,t,r,b,p)}
        private fun rect(c:Canvas,color:Int,l:Float,t:Float,r:Float,b:Float){fill(c,color);c.drawRect(l,t,r,b,p)}
        private fun poly(c:Canvas,color:Int,vararg pts:Float){fill(c,color);val path=Path();path.moveTo(pts[0],pts[1]);var i=2;while(i<pts.size){path.lineTo(pts[i],pts[i+1]);i+=2};path.close();c.drawPath(path,p)}
        override fun onDraw(c:Canvas) {
            super.onDraw(c); val sx=width/360f;val sy=height/176f;c.save();c.scale(sx,sy)
            val palette=when(kind){
                "snow","ice"->intArrayOf(Color.rgb(25,66,112),Color.rgb(132,198,229),Color.rgb(215,237,246))
                "hotcold"->intArrayOf(Color.rgb(37,45,83),Color.rgb(218,112,70),Color.rgb(245,185,104))
                "ship"->intArrayOf(Color.rgb(23,30,64),Color.rgb(101,92,142),Color.rgb(182,172,202))
                "green"->intArrayOf(Color.rgb(16,68,78),Color.rgb(79,157,139),Color.rgb(157,205,160))
                "graveyard"->intArrayOf(Color.rgb(29,39,70),Color.rgb(101,102,139),Color.rgb(177,171,191))
                "forgotten"->intArrayOf(Color.rgb(14,70,91),Color.rgb(63,157,157),Color.rgb(164,211,188))
                "third","castle"->intArrayOf(Color.rgb(35,40,104),Color.rgb(119,102,177),Color.rgb(202,174,214))
                "jungle","greattree"->intArrayOf(Color.rgb(18,72,69),Color.rgb(66,139,102),Color.rgb(166,194,128))
                "desert","magma"->intArrayOf(Color.rgb(88,48,37),Color.rgb(191,105,61),Color.rgb(239,184,112))
                "frozen"->intArrayOf(Color.rgb(38,73,116),Color.rgb(126,185,221),Color.rgb(222,239,247))
                "marine","port","hub"->intArrayOf(Color.rgb(26,60,102),Color.rgb(87,145,190),Color.rgb(182,209,229))
                "sky","skyupper"->intArrayOf(Color.rgb(55,77,145),Color.rgb(144,173,224),Color.rgb(225,226,246))
                "submerged","underwater"->intArrayOf(Color.rgb(9,57,93),Color.rgb(27,135,158),Color.rgb(112,206,199))
                "mirage"->intArrayOf(Color.rgb(26,60,102),Color.rgb(87,145,190),Color.rgb(182,209,229))
                "prison","haunted"->intArrayOf(Color.rgb(30,34,58),Color.rgb(91,94,124),Color.rgb(174,171,184))
                "colosseum"->intArrayOf(Color.rgb(91,56,49),Color.rgb(184,126,88),Color.rgb(235,195,142))
                "hydra","turtle","tiki"->intArrayOf(Color.rgb(13,67,78),Color.rgb(53,143,127),Color.rgb(159,204,157))
                "fountain"->intArrayOf(Color.rgb(23,77,115),Color.rgb(62,159,190),Color.rgb(170,221,226))
                "treats"->intArrayOf(Color.rgb(88,50,100),Color.rgb(192,113,157),Color.rgb(247,198,176))
                "starter","pirate"->intArrayOf(Color.rgb(28,73,108),Color.rgb(89,157,183),Color.rgb(190,218,208))
                else->intArrayOf(Color.rgb(23,57,100),Color.rgb(82,143,186),Color.rgb(183,213,225))
            }
            p.shader=LinearGradient(0f,0f,0f,176f,palette[0],palette[1],Shader.TileMode.CLAMP);c.drawRect(0f,0f,360f,176f,p);p.shader=null
            oval(c,Color.rgb(255,226,164),275f,18f,315f,58f)
            // distant clouds
            for(x in listOf(38f,168f,300f)){oval(c,Color.argb(100,245,250,255),x,32f,x+45,43f);oval(c,Color.argb(100,245,250,255),x+13,24f,x+57,43f)}
            // sea and layered waves
            rect(c,Color.rgb(18,93,132),0f,112f,360f,176f)
            for(i in 0..5){p.color=Color.argb(65,178,238,255);p.strokeWidth=2.2f;p.style=Paint.Style.STROKE;c.drawArc(i*68f-18,119f+(i%2)*13, i*68f+62,134f+(i%2)*13,190f,150f,false,p)};p.style=Paint.Style.FILL
            // island silhouette
            oval(c,Color.rgb(37,91,78),26f,94f,338f,157f)
            when(kind){
                "snow","ice"->{
                    poly(c,Color.rgb(82,132,158),90f,119f,170f,25f,250f,119f)
                    poly(c,Color.rgb(229,244,250),170f,25f,151f,61f,170f,55f,187f,64f)
                    poly(c,Color.rgb(57,103,129),210f,121f,268f,58f,323f,121f)
                    poly(c,Color.rgb(238,248,252),268f,58f,252f,83f,270f,78f,286f,93f)
                    rect(c,Color.rgb(117,83,65),150f,103f,190f,137f)
                }
                "ship"->{
                    poly(c,Color.rgb(43,35,53),80f,112f,295f,112f,267f,143f,115f,143f)
                    rect(c,Color.rgb(225,215,194),178f,38f,182f,115f)
                    poly(c,Color.rgb(237,232,215),184f,43f,249f,92f,184f,92f)
                    poly(c,Color.rgb(194,205,220),174f,55f,126f,91f,174f,91f)
                    rect(c,Color.rgb(111,76,60),112f,103f,260f,116f)
                }
                "hotcold"->{
                    poly(c,Color.rgb(126,67,51),30f,125f,95f,62f,155f,125f)
                    oval(c,Color.rgb(245,111,53),70f,80f,113f,119f)
                    poly(c,Color.rgb(169,207,224),211f,123f,260f,65f,320f,123f)
                    poly(c,Color.rgb(240,247,250),260f,65f,246f,89f,267f,82f,282f,99f)
                }
                "graveyard"->{
                    rect(c,Color.rgb(72,66,92),90f,76f,270f,130f)
                    for(x in listOf(112f,155f,198f,241f)){rect(c,Color.rgb(184,190,205),x,77f,x+12,111f);oval(c,Color.rgb(184,190,205),x,70f,x+12,84f)}
                    rect(c,Color.rgb(44,52,75),0f,128f,360f,176f)
                }
                "green","forgotten"->{
                    rect(c,Color.rgb(151,111,78),143f,69f,217f,128f)
                    poly(c,Color.rgb(93,57,51),132f,72f,180f,37f,229f,72f)
                    rect(c,Color.rgb(235,195,126),169f,92f,190f,128f)
                    for(x in listOf(65f,290f)){rect(c,Color.rgb(93,69,45),x,77f,x+8,132f);oval(c,Color.rgb(35,126,83),x-23,49f,x+31,101f);oval(c,Color.rgb(49,151,91),x-15,36f,x+35,88f)}
                }
                "third"->{
                    poly(c,Color.rgb(104,76,139),55f,127f,115f,62f,172f,127f)
                    poly(c,Color.rgb(73,58,119),183f,127f,252f,43f,325f,127f)
                    rect(c,Color.rgb(185,157,201),151f,80f,209f,130f)
                    poly(c,Color.rgb(219,194,219),141f,82f,180f,53f,219f,82f)
                }
                "jungle","greattree","turtle","hydra"->{
                    rect(c,Color.rgb(105,75,49),173f,72f,187f,139f)
                    for(x in listOf(55f,105f,245f,300f)){rect(c,Color.rgb(101,69,44),x,73f,x+9f,139f);oval(c,Color.rgb(33,125,75),x-24f,39f,x+34f,100f);oval(c,Color.rgb(51,153,88),x-18f,26f,x+38f,89f)}
                    poly(c,Color.rgb(104,87,61),125f,128f,180f,62f,238f,128f)
                }
                "desert","magma"->{
                    poly(c,Color.rgb(190,130,76),25f,131f,110f,73f,175f,131f)
                    poly(c,Color.rgb(164,100,61),185f,131f,264f,56f,338f,131f)
                    rect(c,Color.rgb(119,69,48),147f,91f,213f,133f)
                    if(kind=="magma"){oval(c,Color.rgb(255,104,40),75f,111f,130f,144f);oval(c,Color.rgb(255,173,57),87f,117f,118f,136f)}
                }
                "frozen"->{
                    poly(c,Color.rgb(113,161,188),35f,128f,115f,48f,190f,128f)
                    poly(c,Color.rgb(207,235,246),115f,48f,99f,76f,119f,68f,138f,82f)
                    rect(c,Color.rgb(110,84,70),210f,91f,257f,135f)
                }
                "marine","port","castle","hub"->{
                    rect(c,Color.rgb(129,115,105),116f,76f,244f,133f)
                    poly(c,Color.rgb(89,82,88),101f,78f,180f,34f,259f,78f)
                    rect(c,Color.rgb(223,194,143),171f,98f,190f,133f)
                    for(x in listOf(128f,225f)){rect(c,Color.rgb(79,91,108),x,91f,x+18f,112f)}
                }
                "sky","skyupper"->{
                    poly(c,Color.rgb(193,190,175),30f,130f,180f,68f,330f,130f)
                    oval(c,Color.rgb(229,232,245),135f,46f,225f,104f)
                    rect(c,Color.rgb(190,176,145),155f,93f,205f,129f)
                }
                "prison","haunted"->{
                    rect(c,Color.rgb(72,73,91),92f,73f,268f,137f)
                    for(x in listOf(116f,151f,186f,221f)){rect(c,Color.rgb(31,39,57),x,87f,x+13f,119f)}
                    poly(c,Color.rgb(52,57,77),78f,74f,180f,32f,282f,74f)
                }
                "colosseum"->{
                    oval(c,Color.rgb(160,111,77),87f,57f,273f,143f)
                    oval(c,Color.rgb(77,60,56),112f,75f,248f,130f)
                    for(x in listOf(112f,145f,178f,211f,244f)){rect(c,Color.rgb(212,170,118),x,83f,x+8f,118f)}
                }
                "underwater","submerged"->{
                    oval(c,Color.rgb(26,115,145),65f,55f,130f,110f)
                    oval(c,Color.rgb(36,146,166),250f,66f,310f,118f)
                    rect(c,Color.rgb(81,132,126),140f,86f,218f,134f)
                    for(x in listOf(80f,115f,250f,285f)){rect(c,Color.rgb(40,153,130),x,112f,x+5f,158f)}
                }
                "fountain"->{
                    rect(c,Color.rgb(112,137,151),100f,83f,260f,135f)
                    poly(c,Color.rgb(75,97,112),91f,85f,180f,43f,269f,85f)
                    rect(c,Color.rgb(31,118,156),0f,128f,360f,176f)
                    oval(c,Color.rgb(123,207,222),135f,118f,225f,145f)
                }
                "mirage"->{
                    poly(c,Color.rgb(118,151,170),65f,129f,180f,54f,295f,129f)
                    poly(c,Color.rgb(196,224,232),180f,54f,160f,91f,180f,83f,201f,91f)
                    oval(c,Color.argb(100,225,245,255),115f,62f,245f,120f)
                }
                "treats"->{
                    rect(c,Color.rgb(208,135,154),116f,84f,244f,132f)
                    poly(c,Color.rgb(246,201,164),105f,86f,180f,43f,255f,86f)
                    oval(c,Color.rgb(255,217,130),152f,91f,207f,122f)
                }
                "starter","pirate"->{
                    rect(c,Color.rgb(151,111,78),137f,76f,223f,130f)
                    poly(c,Color.rgb(106,63,56),126f,78f,180f,42f,234f,78f)
                    rect(c,Color.rgb(237,198,135),170f,94f,190f,130f)
                    for(x in listOf(55f,302f)){rect(c,Color.rgb(105,70,43),x,78f,x+7f,134f);oval(c,Color.rgb(38,126,78),x-21f,49f,x+29f,101f)}
                }
                else->{
                    rect(c,Color.rgb(167,126,88),137f,76f,223f,130f)
                    poly(c,Color.rgb(106,63,56),126f,78f,180f,42f,234f,78f)
                    rect(c,Color.rgb(237,198,135),170f,94f,190f,130f)
                    for(x in listOf(55f,302f)){rect(c,Color.rgb(105,70,43),x,78f,x+7,134f);oval(c,Color.rgb(38,126,78),x-21,49f,x+29,101f)}
                }
            }
            // foreground shore highlights and decorative palms
            p.color=Color.argb(130,255,225,161);p.strokeWidth=2f;p.style=Paint.Style.STROKE;c.drawLine(35f,143f,116f,151f,p);c.drawLine(258f,151f,333f,139f,p);p.style=Paint.Style.FILL
            c.restore()
        }
        override fun onMeasure(w:Int,h:Int){setMeasuredDimension(MeasureSpec.getSize(w),dp(artHeight))}
    }


    private fun islandRow(first: Triple<String,String,String>, second: Triple<String,String,String>): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.TOP
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(10) }
        }
        fun tile(item: Triple<String,String,String>): View {
            val tile = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(7), dp(7), dp(7), dp(8))
                background = GradientDrawable().apply {
                    setColor(Color.rgb(10, 22, 40))
                    cornerRadius = dp(13).toFloat()
                    setStroke(dp(1), Color.rgb(38, 91, 133))
                }
                layoutParams = LinearLayout.LayoutParams(0, -2, 1f).apply {
                    marginStart = dp(3); marginEnd = dp(3)
                }
            }
            tile.addView(islandImage(item.third, 100))
            tile.addView(label(item.first, 12f, white, true))
            tile.addView(label("Lv. " + item.second, 10f, cyan, true))
            return tile
        }
        row.addView(tile(first))
        row.addView(tile(second))
        return row
    }


    private fun islandImage(kind: String, height: Int): View {
        val frame = android.widget.FrameLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(-1, dp(height))
            setBackgroundColor(Color.rgb(8, 18, 32))
        }
        frame.addView(IslandArtView(this, kind, height))
        val url = screenshotUrls[kind] ?: return frame
        val image = android.widget.ImageView(this).apply {
            layoutParams = android.widget.FrameLayout.LayoutParams(-1, -1)
            scaleType = android.widget.ImageView.ScaleType.CENTER_CROP
            contentDescription = "لقطة من اللعبة"
        }
        frame.addView(image)
        Thread {
            var connection: java.net.HttpURLConnection? = null
            try {
                connection = (java.net.URL(url).openConnection() as java.net.HttpURLConnection).apply {
                    connectTimeout = 8000
                    readTimeout = 8000
                    setRequestProperty("User-Agent", "Mozilla/5.0 BloxFruitsAssistant/1.9")
                    instanceFollowRedirects = true
                }
                val bitmap = connection.inputStream.use {
                    android.graphics.BitmapFactory.decodeStream(it)
                }
                if (bitmap != null) runOnUiThread { image.setImageBitmap(bitmap) }
            } catch (_: Exception) {
                runOnUiThread { image.visibility = View.GONE }
            } finally {
                connection?.disconnect()
            }
        }.start()
        return frame
    }


    private fun showTradingValues() {
        data class TradeItem(val name:String,val category:String,val value:String,val tag:String,val emoji:String)
        val items = listOf(
            TradeItem("Ruby Diamond","Skins","100M","LIMITED","💎"),
            TradeItem("Torment Pain","Skins","90M","LIMITED","🩷"),
            TradeItem("Requiem Eagle","Skins","50M","LIMITED","🦅"),
            TradeItem("Scarlet Ghost","Skins","25M","LIMITED","👻"),
            TradeItem("Glacier Eagle","Skins","25M","LIMITED","🦅"),
            TradeItem("Bluesteel Rocket","Skins","10M","LIMITED","🚀"),
            TradeItem("Topaz Diamond","Skins","15M","LIMITED","💠"),
            TradeItem("Celebration Bomb","Skins","15M","LIMITED","💣"),
            TradeItem("Lime Blade","Skins","10M","LIMITED","🗡️"),
            TradeItem("Vibes (Frame Break)","Skins","12.31B","LIMITED","🌅"),
            TradeItem("Galaxy Empyrean","Skins","11.13B","LIMITED","🌌"),
            TradeItem("Empyrean (Kitsune)","Skins","8.71B","LIMITED","🦊"),
            TradeItem("Ember Dragon (West)","Skins","8.82B","LIMITED","🐉"),
            TradeItem("Parrot Eagle","Skins","12.74B","LIMITED","🦜"),
            TradeItem("Meme-Meme","Skins","13.5B","LIMITED","🚧"),
            TradeItem("Purple Lightning","Skins","6.33B","LIMITED","⚡"),
            TradeItem("Ravenous Venom","Skins","3.19B","LIMITED","☠️"),
            TradeItem("Super Spirit Pain","Skins","3.55B","LIMITED","🌀"),
            TradeItem("Arcsteel Magnet","Skins","8.31B","LIMITED","🧲"),
            TradeItem("Snow Leopard Tiger","Skins","7.92B","LIMITED","🐅"),
            TradeItem("Runic Fiend (Yeti)","Skins","6.93B","LIMITED","👹"),
            TradeItem("Fruit Notifier","Gamepasses","2.88B","GAMEPASS","📡"),
            TradeItem("Mythical Scrolls","Gamepasses","1.2B","GAMEPASS","📜"),
            TradeItem("Dark Blade","Gamepasses","825M","GAMEPASS","⚔️"),
            TradeItem("Legendary Scrolls","Gamepasses","480M","GAMEPASS","📜"),
            TradeItem("2x Mastery","Gamepasses","300M","GAMEPASS","✨"),
            TradeItem("2x Money","Gamepasses","300M","GAMEPASS","💰"),
            TradeItem("+1 Fruit Storage","Gamepasses","270M","GAMEPASS","🎒"),
            TradeItem("2x Boss Drops","Gamepasses","180M","GAMEPASS","🎁"),
            TradeItem("Fast Boats","Gamepasses","180M","GAMEPASS","🚤")
        )
        val purple = Color.rgb(105, 55, 224)
        val purpleLight = Color.rgb(239, 233, 255)
        val ink = Color.rgb(35, 35, 43)
        val grey = Color.rgb(119, 119, 129)
        val page = Color.rgb(255,255,255)
        window.statusBarColor = purple
        window.navigationBarColor = page
        if (Build.VERSION.SDK_INT >= 23) window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        val pageRoot = LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL
            setBackgroundColor(page)
        }
        val scroll = ScrollView(this).apply { isFillViewport=true; clipToPadding=false }
        val body = LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL
            setPadding(dp(14),dp(14),dp(14),dp(150))
            setBackgroundColor(page)
        }
        scroll.addView(body)

        val top = LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL; gravity=Gravity.CENTER_VERTICAL }
        top.addView(label("Add to Your items",22f,ink,true),LinearLayout.LayoutParams(0,-2,1f))
        val close=actionButton("✕",false,44) { render() }
        top.addView(close,LinearLayout.LayoutParams(dp(48),dp(46)))
        body.addView(top)
        body.addView(space(16))

        val searchWrap=LinearLayout(this).apply {
            orientation=LinearLayout.HORIZONTAL; gravity=Gravity.CENTER_VERTICAL
            setPadding(dp(15),0,dp(5),0)
            background=GradientDrawable().apply { setColor(Color.rgb(244,244,246));cornerRadius=dp(30).toFloat();setStroke(dp(1),Color.rgb(232,232,235)) }
        }
        val search=EditText(this).apply {
            hint="Search items"; textSize=16f; setSingleLine(true)
            setTextColor(ink);setHintTextColor(grey)
            background=null
            layoutParams=LinearLayout.LayoutParams(0,dp(52),1f)
        }
        searchWrap.addView(search)
        val searchButton=TextView(this).apply {
            text="⌕";textSize=30f;gravity=Gravity.CENTER
            setTextColor(Color.WHITE)
            background=GradientDrawable().apply { setColor(purple);cornerRadius=dp(28).toFloat() }
            layoutParams=LinearLayout.LayoutParams(dp(46),dp(46))
        }
        searchWrap.addView(searchButton)
        body.addView(searchWrap)
        body.addView(space(15))

        var category="All"
        var rarityOnly=false
        val selected=linkedSetOf<String>()
        val categoryTabs=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER }
        val content=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }
        val selectedText=label("Nothing picked yet",15f,ink,true)
        val done=Button(this).apply {
            text="Done";isAllCaps=false;textSize=17f
            setTextColor(Color.WHITE)
            background=GradientDrawable().apply { setColor(purple);cornerRadius=dp(12).toFloat() }
        }
        fun updateSelected() {
            selectedText.text=if(selected.isEmpty()) "Nothing picked yet" else selected.joinToString("  •  ")
        }
        fun refreshGrid() {
            content.removeAllViews()
            val q=search.text.toString().trim().lowercase()
            val filtered=items.filter {
                (category=="All" || it.category==category) &&
                (!rarityOnly || it.tag=="LIMITED") &&
                (q.isEmpty() || it.name.lowercase().contains(q))
            }
            if(filtered.isEmpty()) {
                content.addView(label(if(category=="Fruits") "قائمة الفواكه وأسعارها هتظهر بعد إضافة مصدر موثوق." else "No items found",13f,grey).apply { setPadding(dp(8),dp(22),dp(8),dp(22)) })
                return
            }
            filtered.chunked(3).forEach { group ->
                val row=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL;gravity=Gravity.TOP }
                group.forEach { item ->
                    val tile=LinearLayout(this).apply {
                        orientation=LinearLayout.VERTICAL
                        setPadding(dp(9),dp(9),dp(9),dp(10))
                        background=GradientDrawable().apply {
                            setColor(if(selected.contains(item.name)) purpleLight else Color.rgb(247,247,249))
                            cornerRadius=dp(18).toFloat()
                            setStroke(dp(1),if(selected.contains(item.name)) purple else Color.rgb(245,245,247))
                        }
                        layoutParams=LinearLayout.LayoutParams(0,-2,1f).apply { setMargins(dp(3),dp(4),dp(3),dp(5)) }
                        isClickable=true;isFocusable=true
                        setOnClickListener {
                            if(selected.contains(item.name)) selected.remove(item.name) else selected.add(item.name)
                            updateSelected();refreshGrid()
                        }
                    }
                    val art=android.widget.FrameLayout(this).apply {
                        background=GradientDrawable().apply { setColor(Color.WHITE);cornerRadius=dp(14).toFloat() }
                        layoutParams=LinearLayout.LayoutParams(-1,dp(92))
                    }
                    art.addView(label(item.emoji,39f,ink,true).apply { gravity=Gravity.CENTER })
                    val badge=TextView(this).apply {
                        text=item.tag;textSize=8f;setTextColor(Color.WHITE);gravity=Gravity.CENTER
                        setPadding(dp(5),dp(3),dp(5),dp(3))
                        background=GradientDrawable().apply { setColor(if(item.tag=="LIMITED") Color.rgb(235,91,25) else Color.rgb(115,115,120));cornerRadius=dp(10).toFloat() }
                    }
                    art.addView(badge,android.widget.FrameLayout.LayoutParams(-2,-2,Gravity.TOP or Gravity.END).apply { topMargin=dp(5);rightMargin=dp(3) })
                    tile.addView(art)
                    tile.addView(space(7))
                    tile.addView(label(item.name,12f,ink,true).apply { minLines=2;maxLines=2 })
                    tile.addView(space(5))
                    tile.addView(label("◆  "+item.value,14f,ink,true))
                    row.addView(tile)
                }
                if(group.size<3) repeat(3-group.size) {
                    row.addView(View(this).apply { layoutParams=LinearLayout.LayoutParams(0,dp(1),1f) })
                }
                content.addView(row)
            }
        }
        fun addCategory(title:String,key:String) {
            val b=TextView(this).apply {
                text=title;textSize=12f;gravity=Gravity.CENTER
                setTextColor(if(category==key) purple else grey)
                setPadding(dp(8),dp(11),dp(8),dp(11))
                layoutParams=LinearLayout.LayoutParams(0,dp(54),1f)
                setOnClickListener { category=key;refreshGrid(); 
                    for(i in 0 until categoryTabs.childCount) (categoryTabs.getChildAt(i) as TextView).setTextColor(if((categoryTabs.getChildAt(i).tag as String)==category) purple else grey)
                }
                tag=key
            }
            categoryTabs.addView(b)
        }
        addCategory("▦\nAll","All")
        addCategory("🍈\nFruits","Fruits")
        addCategory("🧩\nSkins","Skins")
        addCategory("🎟\nGamepasses","Gamepasses")
        body.addView(categoryTabs)
        body.addView(space(8))

        val subTabs=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL }
        val allTab=label("All items",14f,purple,true)
        val haveTab=label("Have  0",13f,grey)
        val wantTab=label("Want  "+selected.size,13f,grey)
        allTab.setPadding(dp(10),dp(12),dp(10),dp(12))
        haveTab.setPadding(dp(10),dp(12),dp(10),dp(12))
        wantTab.setPadding(dp(10),dp(12),dp(10),dp(12))
        subTabs.addView(allTab);subTabs.addView(haveTab);subTabs.addView(wantTab)
        body.addView(subTabs)

        val filters=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL }
        val rarity=Button(this).apply {
            text="💎  Mythical";isAllCaps=false;textSize=11f
            setTextColor(ink);background=GradientDrawable().apply { setColor(Color.WHITE);cornerRadius=dp(24).toFloat();setStroke(dp(1),Color.rgb(230,230,233)) }
            layoutParams=LinearLayout.LayoutParams(0,dp(42),1f).apply { setMargins(dp(2),dp(5),dp(4),dp(8)) }
            setOnClickListener { rarityOnly=!rarityOnly;setTextColor(if(rarityOnly) purple else ink);refreshGrid() }
        }
        val valueSort=Button(this).apply {
            text="Value ↓";isAllCaps=false;textSize=11f;setTextColor(ink)
            background=GradientDrawable().apply { setColor(Color.WHITE);cornerRadius=dp(24).toFloat();setStroke(dp(1),Color.rgb(230,230,233)) }
            layoutParams=LinearLayout.LayoutParams(0,dp(42),1f).apply { setMargins(dp(4),dp(5),dp(2),dp(8)) }
        }
        filters.addView(rarity);filters.addView(valueSort)
        body.addView(filters)
        body.addView(content)
        search.addTextChangedListener(object:android.text.TextWatcher {
            override fun beforeTextChanged(s:CharSequence?,start:Int,count:Int,after:Int) {}
            override fun onTextChanged(s:CharSequence?,start:Int,before:Int,count:Int) { refreshGrid() }
            override fun afterTextChanged(s:android.text.Editable?) {}
        })
        refreshGrid()

        val bottom=LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL
            setPadding(dp(18),dp(12),dp(18),dp(18))
            background=GradientDrawable().apply { setColor(Color.rgb(247,247,249));cornerRadii=floatArrayOf(dp(24).toFloat(),dp(24).toFloat(),dp(24).toFloat(),dp(24).toFloat(),0f,0f,0f,0f) }
            elevation=dp(8).toFloat()
        }
        bottom.addView(selectedText)
        bottom.addView(space(10))
        bottom.addView(done,LinearLayout.LayoutParams(-1,dp(48)))
        done.setOnClickListener { Toast.makeText(this,if(selected.isEmpty()) "اختار عنصر الأول" else "تم اختيار "+selected.size+" عنصر",Toast.LENGTH_SHORT).show() }
        pageRoot.addView(scroll,LinearLayout.LayoutParams(-1,0,1f))
        pageRoot.addView(bottom)
        setContentView(pageRoot)
    }

    private fun showBuildPlanner() {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(8), dp(18), 0)
        }
        val pointsInput = EditText(this).apply {
            hint = "عدد النقاط غير الموزعة"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
            setTextColor(white)
        }
        val buildSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item,
                arrayOf("Fruit Main • فاكهة", "Sword Main • سيف", "Balanced • متوازن"))
        }
        box.addView(label("النقاط المتاحة", 13f, muted, true))
        box.addView(pointsInput)
        box.addView(space(8))
        box.addView(label("نوع البناء المقترح", 13f, muted, true))
        box.addView(buildSpinner)
        val result = label("أدخل عدد النقاط ثم اضغط احسب.", 14f, cyan, true)
        box.addView(space(10))
        box.addView(result)
        val dialog = AlertDialog.Builder(this)
            .setTitle("Stat Build Calculator")
            .setView(box)
            .setPositiveButton("احسب", null)
            .setNegativeButton("إغلاق", null)
            .create()
        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val points = pointsInput.text.toString().toIntOrNull()
                if (points == null || points <= 0) {
                    pointsInput.error = "أدخل عدد نقاط صحيح"
                    return@setOnClickListener
                }
                val allocation = when (buildSpinner.selectedItemPosition) {
                    0 -> Triple(35, 25, 40)
                    1 -> Triple(30, 30, 40)
                    else -> Triple(34, 33, 33)
                }
                val melee = points * allocation.first / 100
                val defense = points * allocation.second / 100
                val third = points - melee - defense
                val thirdName = when (buildSpinner.selectedItemPosition) {
                    0 -> "Blox Fruit"
                    1 -> "Sword"
                    else -> "Third stat (اختره بنفسك)"
                }
                result.text = "Melee: $melee نقطة\\nDefense: $defense نقطة\\n$thirdName: $third نقطة\\n\\nالإجمالي: ${melee + defense + third} / $points"
            }
        }
        dialog.show()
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
