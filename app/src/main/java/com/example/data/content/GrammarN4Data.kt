package com.example.data.content

import com.example.data.model.GrammarExample
import com.example.data.model.GrammarItem
import com.example.data.model.JlptLevel

object GrammarN4Data {
    val items: List<GrammarItem> = listOf(
        GrammarItem(
            id = "g_n4_01", level = JlptLevel.N4, pattern = "〜ことができる",
            romajiTitle = "~koto ga dekiru", structure = "[Verb dictionary form] + ことができる",
            meaningEn = "Can / Be able to", meaningMr = "[क्रिया] करू शकतो / जमते",
            explanation = "Turns a verb into a noun phrase using こと to express ability or possibility.",
            marathiExplanation = "एखादी गोष्ट करण्याची क्षमता किंवा शक्यता सांगण्यासाठी वापरतात.",
            commonMistake = "Use が before できる, never を.",
            examples = listOf(
                GrammarExample("私は漢字を書くことができます。", "Watashi wa kanji o kaku koto ga dekimasu.", "I can write kanji.", "मी कांजी लिहू शकतो."),
                GrammarExample("ここで写真を撮ることができます。", "Koko de shashin o toru koto ga dekimasu.", "You can take photos here.", "तुम्ही येथे फोटो काढू शकता.")
            ),
            quizQuestion = "Complete: 日本語で話す＿＿ができます。",
            quizOptions = listOf("の", "こと", "もの", "とき"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n4_02", level = JlptLevel.N4, pattern = "〜たことがある",
            romajiTitle = "~ta koto ga aru", structure = "[Verb た-form] + ことがある",
            meaningEn = "Have experienced / Have done before", meaningMr = "[क्रिया] करण्याचा अनुभव आहे",
            explanation = "Used to talk about past life experiences.",
            marathiExplanation = "भूतकाळात कधीतरी अनुभवलेल्या गोष्टी सांगण्यासाठी हे व्याकरण वापरतात.",
            commonMistake = "Always attach to the た-form, not dictionary form.",
            examples = listOf(
                GrammarExample("富士山に登ったことがあります。", "Fujisan ni nobotta koto ga arimasu.", "I have climbed Mt. Fuji.", "मी माउंट फुजी चढण्याचा अनुभव घेतला आहे."),
                GrammarExample("お寿司を食べたことがありません。", "Osushi o tabeta koto ga arimasen.", "I have never eaten sushi.", "मी कधीही सुशी खाल्ली नाही.")
            ),
            quizQuestion = "Complete: 日本へ＿＿ことがありますか。",
            quizOptions = listOf("行く", "行って", "行った", "行き"),
            quizAnswerIndex = 2
        ),
        GrammarItem(
            id = "g_n4_03", level = JlptLevel.N4, pattern = "〜なければならない",
            romajiTitle = "~nakereba naranai", structure = "[Verb ない-form minus い] + ければならない",
            meaningEn = "Must / Have to", meaningMr = "[क्रिया] केलीच पाहिजे",
            explanation = "Expresses obligation or strong necessity.",
            marathiExplanation = "एखादी कृती करणे आवश्यक किंवा बंधनकारक आहे असे सांगण्यासाठी वापरतात.",
            commonMistake = "Drop the final い from the ない-form before adding ければならない.",
            examples = listOf(
                GrammarExample("毎日勉強しなければなりません。", "Mainichi benkyou shinakereba narimasen.", "I must study every day.", "दररोज अभ्यास केलाच पाहिजे."),
                GrammarExample("薬を飲まなければなりません。", "Kusuri o nomanakereba narimasen.", "I have to take medicine.", "औषध घ्यावेच लागेल.")
            ),
            quizQuestion = "Complete: 朝早く起き＿＿なりません。",
            quizOptions = listOf("なければ", "ないで", "なくても", "ながら"),
            quizAnswerIndex = 0
        ),
        GrammarItem(
            id = "g_n4_04", level = JlptLevel.N4, pattern = "〜てみる",
            romajiTitle = "~te miru", structure = "[Verb て-form] + みる",
            meaningEn = "Try doing [something]", meaningMr = "[क्रिया] करून पाहणे",
            explanation = "Shows trying an action out to see what happens or how it tastes/feels.",
            marathiExplanation = "एखादी गोष्ट कशी वाटते ते पाहण्यासाठी प्रयत्न करून पाहणे.",
            commonMistake = "みる here means 'try', not literal 'look with eyes'.",
            examples = listOf(
                GrammarExample("この服を着てみます。", "Kono fuku o kite mimasu.", "I will try wearing these clothes.", "मी हे कपडे घालून पाहतो."),
                GrammarExample("先生に聞いてみてください。", "Sensei ni kiite mite kudasai.", "Please try asking the teacher.", "कृपया शिक्षकांना विचारून पहा.")
            ),
            quizQuestion = "Complete: 日本料理を食べ＿＿たいです。",
            quizOptions = listOf("てみ", "たみ", "てい", "ながら"),
            quizAnswerIndex = 0
        ),
        GrammarItem(
            id = "g_n4_05", level = JlptLevel.N4, pattern = "〜ながら",
            romajiTitle = "~nagara", structure = "[Verb stem] + ながら [Main Verb]",
            meaningEn = "While doing [A], do [B]", meaningMr = "[A] करत असताना [B] करणे",
            explanation = "Expresses two simultaneous actions done by the same person.",
            marathiExplanation = "एकाच व्यक्तीने एकाच वेळी दोन कृती केल्यास वापरतात.",
            commonMistake = "The main, more important action goes at the end of the sentence.",
            examples = listOf(
                GrammarExample("音楽を聴きながら勉強します。", "Ongaku o kikinagara benkyou shimasu.", "I study while listening to music.", "मी संगीत ऐकत असताना अभ्यास करतो."),
                GrammarExample("歩きながら電話してはいけません。", "Arukinagara denwa shite wa ikemasen.", "You must not talk on the phone while walking.", "चालताना फोनवर बोलू नये.")
            ),
            quizQuestion = "Choose the right form for 'while drinking' (飲みます):",
            quizOptions = listOf("飲むながら", "飲んでながら", "飲みながら", "飲んだながら"),
            quizAnswerIndex = 2
        ),
        GrammarItem(
            id = "g_n4_06", level = JlptLevel.N4, pattern = "〜たほうがいい",
            romajiTitle = "~ta hou ga ii", structure = "[Verb た-form] + ほうがいい",
            meaningEn = "Should / Had better", meaningMr = "[क्रिया] केले तर चांगले राहील",
            explanation = "Used to give friendly advice or recommendation.",
            marathiExplanation = "कोणालाही चांगला सल्ला देण्यासाठी हे व्याकरण वापरतात.",
            commonMistake = "Use た-form for positive advice, ない-form for negative advice (行かないほうがいい).",
            examples = listOf(
                GrammarExample("早く寝たほうがいいです。", "Hayaku neta hou ga ii desu.", "You should go to sleep early.", "तुम्ही लवकर झोपलेले चांगले."),
                GrammarExample("無理をしないほうがいいです。", "Muri o shinai hou ga ii desu.", "You had better not overdo it.", "तुम्ही अती ताण न घेतलेला चांगला.")
            ),
            quizQuestion = "Complete: 病院へ＿＿ほうがいいですよ。",
            quizOptions = listOf("行く", "行った", "行って", "行き"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n4_07", level = JlptLevel.N4, pattern = "〜ので (Polite reason)",
            romajiTitle = "~node", structure = "[Plain form] + ので (な-adj/Noun + なので)",
            meaningEn = "Because / Since (polite)", meaningMr = "त्यामुळे / कारण (नम्र)",
            explanation = "Softer and more polite way to state a reason than から.",
            marathiExplanation = "から पेक्षा अधिक नम्र व सौम्य पद्धतीने कारण सांगण्यासाठी वापरतात.",
            commonMistake = "Remember to add な after な-adjectives and nouns: 静かなので / 雨なので.",
            examples = listOf(
                GrammarExample("雨なので、家にいます。", "Ame na node, ie ni imasu.", "Since it is raining, I stay home.", "पाऊस असल्यामुळे मी घरी आहे."),
                GrammarExample("電車が遅れたので、遅刻しました。", "Densha ga okureta node, chikoku shimashita.", "Because the train was delayed, I was late.", "ट्रेन उशिरा आली म्हणून मला उशीर झाला.")
            ),
            quizQuestion = "Complete: 静か＿＿ので、勉強しやすいです。",
            quizOptions = listOf("だ", "な", "に", "の"),
            quizAnswerIndex = 1
        ),
        GrammarItem(
            id = "g_n4_08", level = JlptLevel.N4, pattern = "〜ために (Purpose)",
            romajiTitle = "~tame ni", structure = "[Verb dict form / Noun の] + ために",
            meaningEn = "In order to / For the sake of", meaningMr = "[उद्देशाने / साठी]",
            explanation = "Expresses a clear purpose or goal behind an intentional action.",
            marathiExplanation = "कोणत्यातरी स्पष्ट उद्देशाने किंवा कोणासाठीतरी कृती करताना वापरतात.",
            commonMistake = "Always use の between a noun and ために (健康のために).",
            examples = listOf(
                GrammarExample("健康のために毎日歩きます。", "Kenkou no tame ni mainichi arukimasu.", "I walk every day for my health.", "मी आरोग्यासाठी दररोज चालतो."),
                GrammarExample("日本へ行くためにお金を貯めています。", "Nihon e iku tame ni okane o tamete imasu.", "I save money in order to go to Japan.", "जपानला जाण्यासाठी मी पैसे साठवत आहे.")
            ),
            quizQuestion = "Complete: 合格する＿＿一生懸命勉強します。",
            quizOptions = listOf("ために", "ように", "ことに", "までに"),
            quizAnswerIndex = 0
        )
    )
}
