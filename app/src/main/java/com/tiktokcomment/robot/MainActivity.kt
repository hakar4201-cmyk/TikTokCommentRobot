
package com.tiktokcomment.robot

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.content.Context
import android.content.ClipboardManager
import android.content.ClipData
import android.widget.*

class MainActivity : Activity() {

    private val handler = Handler(Looper.getMainLooper())
    private val inputs = mutableListOf<EditText>()
    private var running = false
    private var interval = 5
    private var comments = listOf<String>()
    private var index = 0
    private var randomMode = true
    private var selectedFolder = 1

    private lateinit var seconds: EditText
    private lateinit var random: CheckBox
    private lateinit var status: TextView
    private lateinit var root: LinearLayout

    private val religious = listOf(
        "اللهم صل وسلم على نبينا محمد ﷺ 🤍",
        "سبحان الله وبحمده 🌿",
        "أستغفر الله العظيم وأتوب إليه 🤲",
        "الحمد لله على نعمة الإسلام ☝️",
        "لا إله إلا الله محمد رسول الله 💚",
        "اللهم ارزقنا الجنة ونعيمها 🕋",
        "يا رب اشرح صدورنا ويسر أمورنا 🤲",
        "اللهم اغفر لنا ولوالدينا ❤️",
        "ما شاء الله تبارك الرحمن 🌹",
        "اللهم اجعل القرآن نور قلوبنا 📖",
        "يا رب لا تحرمنا رحمتك 🤍",
        "اللهم ارزقنا حسن الخاتمة 🕊️",
        "الصلاة نور والقرآن حياة 🌙",
        "سبحانك ربي ما أعظمك ☝️",
        "اللهم ثبت قلوبنا على دينك 💚",
        "يا رب فرج هم كل مهموم 🤲",
        "اللهم اشف كل مريض 🥺",
        "اللهم ارزقنا راحة البال 🌸",
        "رضيت بالله رباً وبالإسلام ديناً 🤍",
        "اللهم اجعلنا من أهل الجنة 🌷",
        "يا رب استجب دعاءنا 🤲",
        "اللهم بارك لنا في أعمارنا ✨",
        "اللهم ارزقنا رزقاً حلالاً طيباً 💚",
        "أكثروا من الصلاة على النبي ﷺ 🌹",
        "لا حول ولا قوة إلا بالله ☝️",
        "اللهم ارحم موتانا وموتى المسلمين 🤲",
        "يا رب احفظ أهلنا وأحبابنا ❤️",
        "اللهم اجعل أيامنا كلها خيراً 🌺",
        "بذكر الله تطمئن القلوب 🤍",
        "اللهم اهدنا الصراط المستقيم 🕌",
        "اللهم ارزقنا لذة النظر إلى وجهك الكريم 🌙",
        "يا رب حقق لنا ما نتمنى 🤲",
        "اللهم أبعد عنا الحزن والهم 💕",
        "الحمد لله دائماً وأبداً 🌿",
        "اللهم اجعلنا من الذاكرين الشاكرين 🤍",
        "ربي إني لما أنزلت إلي من خير فقير 🤲",
        "اللهم لا تجعل الدنيا أكبر همنا 🌸",
        "يا رب اجبر خواطرنا جميعاً ❤️",
        "اللهم ارزقنا زيارة بيتك الحرام 🕋",
        "اللهم تقبل منا صالح الأعمال 🤲",
        "من توكل على الله فهو حسبه 💚",
        "اللهم ارزقنا قلوباً سليمة 🌷",
        "يا رب اجعل لنا من كل ضيق مخرجاً 🤍",
        "اللهم اجعلنا من عتقائك من النار 🌙",
        "اللهم نور قبورنا وقبور موتانا 🕊️",
        "يا رب لا ترد لنا دعاءً 🤲",
        "اللهم ارزقنا الإخلاص في القول والعمل 🌹",
        "سبحان الله والحمد لله ولا إله إلا الله والله أكبر ☝️",
        "اللهم صل على محمد وعلى آل محمد ﷺ ❤️",
        "اللهم اجعل آخر كلامنا من الدنيا لا إله إلا الله 🤍"
    )

    private val general = listOf(
        "منورين يا أحلى ناس 😍",
        "شنو هالجمال كله ❤️",
        "وجودكم يسعد القلب 🥰",
        "أحلى ناس وأحلى أجواء 🌹",
        "ربي يديم ضحكتكم 💕",
        "نورتوا اللايف يا غوالي ✨",
        "شنو هالحضور الراقي 😎",
        "تحياتي لكل الموجودين ❤️",
        "أجواءكم تجنن 🔥",
        "الله يسعد أيامكم 🌸",
        "منورين بوجودكم 🤍",
        "أحلى تحية لأحلى ناس 🫶",
        "الابتسامة الحلوة ما تفارقكم 😊",
        "ربي يحفظكم جميعاً 🌷",
        "لايكاتكم يا أبطال 👍",
        "وين هالذوق الحلو 😍",
        "كل الحب والاحترام لكم ❤️",
        "لايف جميل بوجودكم 🎶",
        "أحلى طاقة إيجابية 🥳",
        "تستاهلون كل الخير 💖",
        "شنو هالذوق الراقي 🌹",
        "ربي يفرح قلوبكم 🤲",
        "حضوركم يشرح الصدر 🥰",
        "أحلى ناس على تيك توك ❤️",
        "كل واحد موجود هنا وردة 🌺",
        "تحية من القلب للجميع 💕",
        "يا سلام على هالأجواء 🔥",
        "نورتوا المكان كله ✨",
        "الابتسامة سر الجمال 😊",
        "ربي يديم المحبة بينكم 🤍",
        "متابعين من ذهب 💎",
        "لايفكم غير عن الكل 😍",
        "كل التوفيق والنجاح لكم 🌷",
        "أحلى طلة وأحلى حضور ❤️",
        "شنو هالحلاوة ما شاء الله 🥰",
        "يسعد مساكم يا غوالي 🌙",
        "صباحكم ورد وياسمين 🌹",
        "تستاهلون المتابعة والدعم 🫶",
        "ناس راقية وأخلاق عالية 🤍",
        "الله يديم هاللمة الحلوة 💖",
        "منورين يا أهل الذوق 😍",
        "أحلى تجمع وأحلى أصدقاء 🎉",
        "ربي يكتب لكم السعادة ❤️",
        "كل الحب للموجودين هنا 🌸",
        "طلتكم أحلى من الورد 🌹",
        "يا عيني على هالأجواء 😎",
        "حضوركم له طعم ثاني 🥰",
        "ربي يحفظ هالوجوه الحلوة 🤍",
        "أحلى لايف وأحلى صاحب 🎶",
        "المحبة تجمعنا دائماً ❤️",
        "شرفتونا ونورتونا 🌷",
        "أرقى ناس وأطيب قلوب 💕",
        "الله لا يحرمنا من هالجمعة 🫶",
        "كل الاحترام والتقدير لكم 🤝",
        "يا زين هالضحكة 😍",
        "خليكم دائماً مبسوطين 🥳",
        "لايف مليان حب وفرح ❤️",
        "أحلى ناس وأحلى تفاعل 🔥",
        "ربي يحقق أمانيكم 🤲",
        "منورين الشاشة يا حلوين ✨",
        "شنو هالطاقة الحلوة 💃",
        "أحلى فخامة وأحلى ذوق 👑",
        "الله يسعد كل قلب موجود هنا 💖",
        "تحية خاصة لصاحب اللايف 🌹",
        "ربي يزيدكم نور وجمال 🤍",
        "وجودكم أحلى دعم ❤️",
        "يا سلام على الرقي 😍",
        "كل يوم وأنتم بخير 🌸",
        "أجواء تستاهل المتابعة 🎉",
        "أحلى ناس من كل مكان 🌍",
        "نورتوا بوجودكم يا أحباب 💕",
        "ربي يجعل الفرح دربكم 🥰",
        "لايف يستاهل مليون لايك ❤️",
        "قلوبكم بيضاء مثل الورد 🤍",
        "كل الحب لأهل الطيبة 🌷",
        "شنو هالتميز كله 👏",
        "الله يديم اللمة الحلوة 🫶",
        "حضوركم يجنن والله 😍",
        "أحلى ناس وأحلى تعامل 💖",
        "ربي يحفظكم من كل شر 🤲",
        "وين ما تكونون تكون الفرحة 🌹",
        "كل الاحترام لأصحاب الذوق ❤️",
        "أجمل ناس وأجمل ذكريات ✨",
        "ضحكتكم بالدنيا تسوى 😊",
        "يسعد قلب كل شخص هنا 💕",
        "منورين يا أهل الكرم 🌺",
        "أحلى تفاعل وأحلى جمهور 🔥",
        "ربي يرزقكم راحة البال 🤍",
        "تستاهلون كل المحبة 🥰",
        "يا حلو جمعتكم 🎉",
        "تحية لكل قلب طيب ❤️",
        "ربي يجعل أيامكم أفراح 🌷",
        "أحلى حضور وأحلى ناس 😍",
        "الله يديم عليكم النعمة 💚",
        "مكانكم بالقلب يا غوالي 🫶",
        "كل يوم وأنتم أجمل 🌸",
        "نورتوا اللايف يا أبطال 👑",
        "ربي يسعدكم وين ما كنتم 🤲",
        "محبة وسلام لكل الموجودين ❤️",
        "أجمل ختام لأجمل ناس 🌹"
    )

    private val funny = listOf(
        "😂 اللي يسويلي متابعة اليوم إله معاملة خاصة!",
        "😎 المتابعة ببلاش يا جماعة لا تخافون!",
        "🤣 اللي يتابعني اليوم يدخل التاريخ!",
        "😂 وين الشجعان؟ نريد نشوفكم!",
        "😜 تابعني وخلي الباقي على الله!",
        "🤭 أول واحد يتابعني إله احترام خاص!",
        "😂 لا تسوون نفسكم ما شفتوا طلب المتابعة!",
        "😁 اللي يتابعني أعتبره من الجماعة!",
        "🤣 شنو صعبة ضغطة المتابعة؟",
        "😎 نريد أبطال مو متفرجين!",
        "😂 المتابعة ما تنقص من رصيدكم!",
        "😜 اللي يتابعني أبعثله باقة ورد!",
        "🤣 لا تخلي زر المتابعة يزعل منك!",
        "😎 وين أصحاب الكرم؟",
        "😂 متابعة صغيرة تفرح قلب كبير!",
        "🤭 شكلك ناوي تتابع بس مستحي!",
        "😁 لا تطلع قبل ما تسوي متابعة!",
        "🤣 المتابعة أسهل من كتابة تعليق!",
        "😜 خلي نشوف أهل الطيب!",
        "😂 منو يريد يصير مشهور ويانا؟",
        "😎 اليوم يوم الشجعان!",
        "🤭 لا تخاف ما أعض!",
        "🤣 زر المتابعة ينتظرك!",
        "😂 اللي يتابعني إله تحية خاصة!",
        "😁 شنو رأيكم نسوي جيش متابعين؟",
        "😜 لا تبخل علينا بضغطة!",
        "🤣 المتفرج الصامت كشفناه!",
        "😂 أعرف أكو واحد يريد يتابع!",
        "😎 خلي نشوف الكرم الحقيقي!",
        "🤭 متابعة وحدة مو طلب مستحيل!",
        "😂 اللي يتابعني ذوقه عالي!",
        "🤣 لا تخليني أنتظر هواي!",
        "😁 وين أصحاب الهمة؟",
        "😜 اليوم نريد مفاجآت!",
        "😂 منو أول بطل يسوي متابعة؟",
        "😎 المتابعة للناس الراقية!",
        "🤣 لا تمر مرور الكرام!",
        "🤭 شفتك تضحك، يلا تابع!",
        "😂 خلي نكبر العائلة الحلوة!",
        "😁 كل متابعة إلها فرحة!",
        "😜 لا تخلي إصبعك كسول!",
        "🤣 زر المتابعة مو للزينة!",
        "😂 اللي يتابعني عنده ذوق!",
        "😎 نريد ناس مو أرقام!",
        "🤭 لا تستحي، إحنا أهل!",
        "😁 منو يحب المفاجآت؟",
        "😂 المتابعة اليوم عليها ابتسامة!",
        "🤣 واحد يتابع والثاني يشجع!",
        "😜 خلونا نشوف النشاط!",
        "😎 وين النشامى؟",
        "😂 لا تخلون الحساب وحيد!",
        "🤭 أكو متابع جديد بالطريق؟",
        "🤣 اللي يتابعني أعتبره صديق!",
        "😁 يلا نكسر حاجز الصمت!",
        "😜 شنو هالكرم المخفي؟",
        "😂 أريد أشوف الأبطال بالتعليقات!",
        "😎 أهل الذوق وينكم؟",
        "🤣 لا تسوي نفسك مشغول!",
        "🤭 أعرفك ناوي تتابع!",
        "😂 خلي نضحك ونكبر سوا!",
        "😁 منو كريم اليوم؟",
        "😜 متابعة وتصبح من الأحباب!",
        "🤣 لا تخلي الفرصة تفوتك!",
        "😎 نريد تفاعل مو مراقبة!",
        "😂 اللي يتابعني اليوم نورتني!",
        "🤭 لا تخاف المتابعة مجانية!",
        "😁 يلا ورونا الهمة!",
        "🤣 زر المتابعة مشتاقلك!",
        "😜 منو يحب يكون من جماعتنا؟",
        "😂 لا تبقى مجهول!",
        "😎 خل نشوف أصحاب المبادرة!",
        "🤭 واحد يتابع ويفرحنا!",
        "🤣 المتابعة مو امتحان!",
        "😁 وين أهل النخوة؟",
        "😂 لا تخليني أحچي وحدي!",
        "😜 خلي اسمك ينور عندي!",
        "😎 المتابعة للناس الحلوة!",
        "🤣 لا تمر وتنسى السلام!",
        "🤭 شنو رأيك تصير من جماعتنا؟",
        "😂 اليوم نريد متابعين شجعان!",
        "😁 منو يرفع المعنويات؟",
        "😜 تابع وخلي الضحكة علينا!",
        "🤣 لا تخلي زر المتابعة وحيد!",
        "😎 وين أصحاب المفاجآت؟",
        "😂 كلنا بدينا بمتابعة وحدة!",
        "🤭 يلا لا تتردد!",
        "😁 نورتوا حتى قبل المتابعة!",
        "🤣 اللي يتابعني اليوم بطل!",
        "😜 شنو ننتظر؟",
        "😂 خلي نعرف منو ويانا!",
        "😎 أهل الكرم ما يقصرون!",
        "🤭 متابعة وتكمل اللمة!",
        "😁 لا تخلي اللايف يخلص!",
        "🤣 أريد أشوف أول متابع جديد!",
        "😂 منو يثبت إنه كريم؟",
        "😜 يلا يا أبطال ورونا!",
        "😎 نورتوا المكان يا غوالي!",
        "🤣 المتابعة ضغطة والفرحة كبيرة!"
    )

    private fun prefs() = getSharedPreferences(
        if (selectedFolder == 1) "comments"
        else "comments_$selectedFolder",
        Context.MODE_PRIVATE
    )

    private fun seedDefaults() {
        val p1 = getSharedPreferences("comments", Context.MODE_PRIVATE)
        if (!p1.getBoolean("seeded_v2", false)) {
            p1.edit().apply {
                religious.forEachIndexed { i, value ->
                    putString("comment$i", value)
                }
                putBoolean("seeded_v2", true)
                apply()
            }
        }

        val p2 = getSharedPreferences("comments_2", Context.MODE_PRIVATE)
        if (!p2.getBoolean("seeded_v2", false)) {
            p2.edit().apply {
                general.forEachIndexed { i, value ->
                    putString("comment$i", value)
                }
                putBoolean("seeded_v2", true)
                apply()
            }
        }

        val p3 = getSharedPreferences("comments_3", Context.MODE_PRIVATE)
        if (!p3.getBoolean("seeded_v1", false)) {
            p3.edit().apply {
                funny.forEachIndexed { i, value ->
                    putString("comment$i", value)
                }
                putBoolean("seeded_v1", true)
                apply()
            }
        }
    }

    private val task = object : Runnable {
        override fun run() {
            if (!running || comments.isEmpty()) return

            val comment = comments[index]
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("Comment", comment))

            status.text = "Copied: $comment"

            Toast.makeText(
                this@MainActivity,
                "کۆمێنت ئامادەیە",
                Toast.LENGTH_SHORT
            ).show()

            index++

            if (index >= comments.size) {
                index = 0
                if (randomMode) comments = comments.shuffled()
            }

            handler.postDelayed(this, interval * 1000L)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        seedDefaults()
        showFolders()
    }

    private fun prepareRoot() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
        }
    }

    private fun showFolders() {
        running = false
        handler.removeCallbacks(task)
        prepareRoot()

        root.addView(TextView(this).apply {
            text = "TikTok Comment Robot"
            textSize = 25f
            setPadding(0, 20, 0, 30)
        })

        repeat(3) { i ->
            root.addView(Button(this).apply {
                text = "فۆڵدەری ${i + 1}"
                textSize = 20f
                setOnClickListener {
                    selectedFolder = i + 1
                    showComments()
                }
            })
        }

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }

    private fun showComments() {
        inputs.clear()
        prepareRoot()

        root.addView(Button(this).apply {
            text = "← گەڕانەوە بۆ فۆڵدەرەکان"
            setOnClickListener {
                saveData()
                showFolders()
            }
        })

        root.addView(TextView(this).apply {
            text = "فۆڵدەری $selectedFolder"
            textSize = 24f
            setPadding(0, 20, 0, 20)
        })

        val count = when (selectedFolder) {
            1 -> 50
            2 -> 100
            else -> 100
        }

        repeat(count) { i ->
            val input = EditText(this).apply {
                hint = "Comment ${i + 1}"
                setText(prefs().getString("comment$i", ""))
                textSize = 17f
            }
            inputs.add(input)
            root.addView(input)
        }

        seconds = EditText(this).apply {
            hint = "Seconds between comments"
            inputType = 2
            setText(prefs().getString("seconds", "5"))
        }
        root.addView(seconds)

        random = CheckBox(this).apply {
            text = "Random order"
            isChecked = prefs().getBoolean("random", true)
        }
        root.addView(random)

        status = TextView(this).apply {
            text = "Ready"
            textSize = 16f
            setPadding(0, 15, 0, 15)
        }
        root.addView(status)

        root.addView(Button(this).apply {
            text = "START"
            setOnClickListener {
                saveData()

                comments = inputs.map {
                    it.text.toString().trim()
                }.filter {
                    it.isNotEmpty()
                }

                if (comments.isEmpty()) {
                    status.text = "Enter at least one comment"
                    return@setOnClickListener
                }

                interval = seconds.text.toString()
                    .toIntOrNull()?.coerceAtLeast(1) ?: 5

                randomMode = random.isChecked

                if (randomMode) comments = comments.shuffled()

                index = 0
                running = true
                handler.removeCallbacks(task)
                status.text = "Running..."
                task.run()
            }
        })

        root.addView(Button(this).apply {
            text = "STOP"
            setOnClickListener {
                running = false
                handler.removeCallbacks(task)
                status.text = "Stopped"
            }
        })

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }

    private fun saveData() {
        if (!::seconds.isInitialized || !::random.isInitialized) return

        prefs().edit().apply {
            inputs.forEachIndexed { i, input ->
                putString("comment$i", input.text.toString())
            }
            putString("seconds", seconds.text.toString())
            putBoolean("random", random.isChecked)
            apply()
        }
    }

    override fun onPause() {
        if (inputs.isNotEmpty()) saveData()
        super.onPause()
    }

    override fun onDestroy() {
        running = false
        handler.removeCallbacks(task)
        super.onDestroy()
    }
}
