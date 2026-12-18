package com.example.data.content

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarItem
import com.example.data.model.JlptLevel

object GrammarN5Data {
    val items: List<GrammarItem> = listOf(
        GrammarItem(
            id = "g_n5_01", level = JlptLevel.N5, pattern = "〜は〜です",
            romajiTitle = "~wa ~desu", structure = "[Noun A] は [Noun B] です。",
            meaningEn = "A is B (polite statement)", meaningMr = "A हे B आहे (नम्र विधान)",
            explanation = "Marks the topic with は (pronounced 'wa') and ends politely with です.",
            marathiExplanation = "वाक्याचा मुख्य विषय दाखवण्यासाठी は (वा) वापरतात आणि शेवटी नम्रपणासाठी です जोडतात.",
            commonMistake = "Remember to pronounce particle は as 'wa', not 'ha'.",
            examples = listOf(
                GrammarExample("私は学生です。", "Watashi wa gakusei desu.", "I am a student.", "मी विद्यार्थी आहे."),
                GrammarExample("これは本です。", "Kore wa hon desu.", "This is a book.", "हे पुस्तक आहे.")
            ),
            quizQuestion = "Choose the right particle: 私＿＿インド人です。",
            quizOptions = listOf("は", "を", "に", "で"),
            quizAnswerIndex = 0
        ),
        GrammarItem(
            id = "g_n5_02", level = JlptLevel.N5, pattern = "〜を〜ます",
            romajiTitle = "~o ~masu", structure = "[Object] を [Verb-masu]",
            meaningEn = "Do [verb] to [object]", meaningMr = "[वस्तू] वर [क्रिया] करणे",
            explanation = "Particle を (pronounced 'o') marks the direct object of an action verb.",
            marathiExplanation = "क्रिया ज्या वस्तूवर होते तिला दाखवण्यासाठी を (ओ) प्रत्यय वापरतात.",
            commonMistake = "Do not use を with intransitive verbs like 行きます (go) or あります (exist).",
            examples = listOf(
                GrammarExample("毎日水を飲みます。", "Mainichi mizu o nomimasu.", "I drink water every day.", "मी दररोज पाणी पितो."),
                GrammarExample("日本語を勉強します。", "Nihongo o benkyou shimasu.", "I study Japanese.", "मी जपानी भाषा शिकतो.")
            ),
            quizQuestion = "Complete: 朝、パン＿＿食べます。",
            quizOptions = listOf("は", "を", "で", "へ"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n5_03", level = JlptLevel.N5, pattern = "〜に (Time)",
            romajiTitle = "~ni (time)", structure = "[Specific Time] に [Verb]",
            meaningEn = "At / On [specific time]", meaningMr = "[निश्चित वेळी / तारखेला]",
            explanation = "Use に after clock times, days of the week, and dates — never after 今日, 明日, 昨日, or 毎日.",
            marathiExplanation = "घड्याळाची वेळ किंवा निश्चित तारीख दाखवताना に वापरतात. 今日/明日/毎日 सोबत に वापरत नाहीत.",
            commonMistake = "Never say 毎日に or 今日に!",
            examples = listOf(
                GrammarExample("六時に起きます。", "Rokuji ni okimasu.", "I wake up at 6 o'clock.", "मी सहा वाजता उठतो."),
                GrammarExample("月曜日にテストがあります。", "Getsuyoubi ni tesuto ga arimasu.", "There is a test on Monday.", "सोमवारी परीक्षा आहे.")
            ),
            quizQuestion = "Which sentence is correct?",
            quizOptions = listOf("七時に寝ます。", "毎日に寝ます。", "今日に寝ます。", "昨日に寝ます。"),
            quizAnswerIndex = 0
        ),
        GrammarItem(
            id = "g_n5_04", level = JlptLevel.N5, pattern = "〜で (Place of action)",
            romajiTitle = "~de (location)", structure = "[Place] で [Action Verb]",
            meaningEn = "At / In (where an action happens)", meaningMr = "[ठिकाणी] (क्रिया घडण्याचे ठिकाण)",
            explanation = "Use で to mark where an action takes place. Use に for existence (います / あります).",
            marathiExplanation = "जेथे प्रत्यक्ष कृती होते त्या ठिकाणापुढे で वापरतात. असणे (あります/います) साठी に वापरतात.",
            commonMistake = "Use 図書館で勉強します (study at library), not 図書館に勉強します.",
            examples = listOf(
                GrammarExample("図書館で本を読みます。", "Toshokan de hon o yomimasu.", "I read books at the library.", "मी ग्रंथालयात पुस्तके वाचतो."),
                GrammarExample("カフェでコーヒーを飲みます。", "Kafe de koohii o nomimasu.", "I drink coffee at a cafe.", "मी कॅफेमध्ये कॉफी पितो.")
            ),
            quizQuestion = "Complete: レストラン＿＿ラーメンを食べます。",
            quizOptions = listOf("を", "の", "で", "から"),
            quizAnswerIndex = 2
        ),
        GrammarItem(
            id = "g_n5_05", level = JlptLevel.N5, pattern = "〜たいです",
            romajiTitle = "~tai desu", structure = "[Verb-masu stem] + たいです",
            meaningEn = "Want to [verb]", meaningMr = "[क्रिया] करण्याची इच्छा आहे",
            explanation = "Attach たいです to the masu-stem of a verb to express your own desire.",
            marathiExplanation = "क्रियापदाच्या masu-stem ला たいです जोडून स्वतःची इच्छा व्यक्त करतात.",
            commonMistake = "Use 〜たいです for first person ('I want'). For others, say 〜たがっています.",
            examples = listOf(
                GrammarExample("日本へ行きたいです。", "Nihon e ikitai desu.", "I want to go to Japan.", "मला जपानला जायचे आहे."),
                GrammarExample("お寿司を食べたいです。", "Osushi o tabetai desu.", "I want to eat sushi.", "मला सुशी खायची आहे.")
            ),
            quizQuestion = "How do you say 'I want to drink' (飲みます)?",
            quizOptions = listOf("飲みますたいです", "飲みたいです", "飲むたいです", "飲んでたいです"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n5_06", level = JlptLevel.N5, pattern = "〜てください",
            romajiTitle = "~te kudasai", structure = "[Verb て-form] + ください",
            meaningEn = "Please [do action]", meaningMr = "कृपया [क्रिया] करा",
            explanation = "Polite request form formed by placing ください after the te-form of a verb.",
            marathiExplanation = "कृपया विनंती करण्यासाठी क्रियापदाच्या て-रूपानंतर ください जोडतात.",
            commonMistake = "Don't attach ください to dictionary form (書くください is wrong; use 書いてください).",
            examples = listOf(
                GrammarExample("ここに名前を書いてください。", "Koko ni namae o kaite kudasai.", "Please write your name here.", "कृपया येथे तुमचे नाव लिहा."),
                GrammarExample("ゆっくり話してください。", "Yukkuri hanashite kudasai.", "Please speak slowly.", "कृपया हळू बोला.")
            ),
            quizQuestion = "Choose the polite request for 見る (look):",
            quizOptions = listOf("見るください", "見てください", "見ますください", "見たください"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n5_07", level = JlptLevel.N5, pattern = "〜ています",
            romajiTitle = "~te imasu", structure = "[Verb て-form] + います",
            meaningEn = "Is doing (progressive / state)", meaningMr = "[क्रिया] करत आहे (चालू काळ)",
            explanation = "Shows an ongoing action right now or a continuing state (like living somewhere).",
            marathiExplanation = "सध्या चालू असलेली कृती किंवा टिकून राहिलेली स्थिती दाखवण्यासाठी वापरतात.",
            commonMistake = "Remember 結婚しています means 'is married', not 'getting married right now'.",
            examples = listOf(
                GrammarExample("今、雨が降っています。", "Ima, ame ga futte imasu.", "It is raining right now.", "आता पाऊस पडत आहे."),
                GrammarExample("東京に住んでいます。", "Toukyou ni sunde imasu.", "I live in Tokyo.", "मी टोकियोमध्ये राहतो.")
            ),
            quizQuestion = "Complete: 妹は音楽を聴い＿＿。",
            quizOptions = listOf("てください", "ています", "てあります", "てみます"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n5_08", level = JlptLevel.N5, pattern = "〜から (Because)",
            romajiTitle = "~kara (reason)", structure = "[Reason clause] から、[Result]",
            meaningEn = "Because / So", meaningMr = "कारण / म्हणून",
            explanation = "Places the reason clause before から, followed by the result.",
            marathiExplanation = "कारण सांगणाऱ्या वाक्यानंतर から जोडून परिणाम सांगतात.",
            commonMistake = "Do not mix the order — the reason always comes before から.",
            examples = listOf(
                GrammarExample("暑いですから、窓を開けます。", "Atsui desu kara, mado o akemasu.", "Because it is hot, I open the window.", "गरम असल्यामुळे मी खिडकी उघडतो."),
                GrammarExample("時間がないから、急ぎます。", "Jikan ga nai kara, isogimasu.", "Since there is no time, I hurry.", "वेळ नसल्यामुळे मी घाई करतो.")
            ),
            quizQuestion = "Complete: 高い＿＿、買いません。",
            quizOptions = listOf("まで", "から", "より", "ほど"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n5_09", level = JlptLevel.N5, pattern = "〜ませんか",
            romajiTitle = "~masen ka", structure = "[Verb stem] + ませんか",
            meaningEn = "Won't you...? (polite invite)", meaningMr = "तुम्ही ... का? (नम्र निमंत्रण)",
            explanation = "A gentle, polite way to invite someone to do something together.",
            marathiExplanation = "कोणालाही एकत्र काहीतरी करण्याचे नम्र निमंत्रण देण्यासाठी वापरतात.",
            commonMistake = "Do not confuse with negative question meaning 'don't you?'; context makes it an invitation!",
            examples = listOf(
                GrammarExample("一緒に昼ご飯を食べませんか。", "Issho ni hirugohan o tabemasen ka.", "Won't you eat lunch together?", "आपण एकत्र दुपारचे जेवण करूया का?"),
                GrammarExample("明日映画を見ませんか。", "Ashita eiga o mimasen ka.", "Shall we watch a movie tomorrow?", "उद्या आपण चित्रपट पाहूया का?")
            ),
            quizQuestion = "Pick the polite invitation:",
            quizOptions = listOf("お茶を飲みませんか。", "お茶を飲みませんでした。", "お茶を飲んでください。", "お茶を飲みたいです。"),
            quizAnswerIndex = 0
        ),
        GrammarItem(
            id = "g_n5_10", level = JlptLevel.N5, pattern = "〜があります / います",
            romajiTitle = "~ga arimasu / imasu", structure = "[Place] に [Thing] が あります / [Living] が います",
            meaningEn = "There is / There are", meaningMr = "[ठिकाणी] ... आहे",
            explanation = "Use あります for non-living things & plants, and います for people & animals.",
            marathiExplanation = "निर्जीव वस्तूंसाठी あります आणि माणसे व प्राण्यांसाठी います वापरतात.",
            commonMistake = "Always use います (not あります) for cats, dogs, and people!",
            examples = listOf(
                GrammarExample("机の上に本があります。", "Tsukue no ue ni hon ga arimasu.", "There is a book on the desk.", "टेबलावर पुस्तक आहे."),
                GrammarExample("公園に犬がいます。", "Kouen ni inu ga imasu.", "There is a dog in the park.", "बागेत एक कुत्रा आहे.")
            ),
            quizQuestion = "Complete: 部屋に猫が＿＿。",
            quizOptions = listOf("あります", "います", "します", "いきます"),
            quizAnswerIndex = 1
        )
    )
}
