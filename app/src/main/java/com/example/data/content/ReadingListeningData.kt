package com.example.data.content

import com.example.data.model.JlptLevel
import com.example.data.model.ListeningLesson
import com.example.data.model.QuizQuestion
import com.example.data.model.ReadingPassage

object ReadingListeningData {
    val readingPassages: List<ReadingPassage> = listOf(
        ReadingPassage(
            id = "r_n5_01",
            level = JlptLevel.N5,
            titleJp = "私の毎日",
            titleEn = "My Daily Routine",
            titleMr = "माझी दैनंदिनी",
            japaneseBody = "私はアーロンです。毎朝六時半に起きます。朝ご飯にパンと卵を食べて、コーヒーを飲みます。八時に電車で学校へ行きます。学校の図書館で日本語と漢字を勉強します。五時に家へ帰って、夜に音楽を聴きます。",
            englishTranslation = "I am Aaron. I wake up at 6:30 every morning. For breakfast I eat bread and eggs, and drink coffee. At 8 o'clock I go to school by train. I study Japanese and kanji in the school library. I return home at 5 o'clock, and listen to music at night.",
            marathiTranslation = "मी अ‍ॅरॉन आहे. मी दररोज सकाळी साडेसहा वाजता उठतो. सकाळच्या नाश्त्याला मी ब्रेड आणि अंडी खातो आणि कॉफी पितो. आठ वाजता मी ट्रेनने शाळेत जातो. शाळेच्या ग्रंथालयात मी जपानी आणि कांजीचा अभ्यास करतो. पाच वाजता घरी येतो आणि रात्री संगीत ऐकतो.",
            questions = listOf(
                QuizQuestion(
                    id = "rq_n5_01a", level = JlptLevel.N5, section = "READING",
                    prompt = "What time does Aaron wake up?",
                    options = listOf("6:00", "6:30", "7:00", "8:00"),
                    answerIndex = 1,
                    explanationEn = "毎朝六時半に起きます means 'wake up at 6:30 every morning'.",
                    explanationMr = "六時半 म्हणजे साडेसहा वाजता."
                ),
                QuizQuestion(
                    id = "rq_n5_01b", level = JlptLevel.N5, section = "READING",
                    prompt = "Where does Aaron study Japanese?",
                    options = listOf("At home", "In a park", "School library", "At a station"),
                    answerIndex = 2,
                    explanationEn = "学校の図書館で勉強します means 'studies in the school library'.",
                    explanationMr = "学校の図書館 म्हणजे शाळेचे ग्रंथालय."
                )
            )
        ),
        ReadingPassage(
            id = "r_n5_02",
            level = JlptLevel.N5,
            titleJp = "週末の公園",
            titleEn = "Weekend at the Park",
            titleMr = "वीकेंडला बागेत",
            japaneseBody = "日曜日はいい天気でした。私は友達と大きい公園へ行きました。公園にはきれいな花と小さい犬がたくさんいました。昼に美味しいお弁当を食べました。とても楽しい一日でした。",
            englishTranslation = "Sunday had nice weather. I went to a big park with my friend. There were many pretty flowers and small dogs in the park. At noon we ate delicious bento boxes. It was a very fun day.",
            marathiTranslation = "रविवारी हवामान खूप छान होते. मी माझ्या मित्रासोबत मोठ्या बागेत गेलो. बागेत खूप सुंदर फुले आणि लहान कुत्रे होते. दुपारी आम्ही चविष्ट बेन्टो (जेवणाचा डबा) खाल्ला. तो खूप मजेदार दिवस होता.",
            questions = listOf(
                QuizQuestion(
                    id = "rq_n5_02a", level = JlptLevel.N5, section = "READING",
                    prompt = "Who did the writer go to the park with?",
                    options = listOf("Mother", "Teacher", "Friend", "Alone"),
                    answerIndex = 2,
                    explanationEn = "友達と大きい公園へ行きました means 'went to the big park with a friend'.",
                    explanationMr = "友達と म्हणजे मित्रासोबत."
                ),
                QuizQuestion(
                    id = "rq_n5_02b", level = JlptLevel.N5, section = "READING",
                    prompt = "What did they eat at noon?",
                    options = listOf("Ramen", "Sushi", "Bread", "Bento"),
                    answerIndex = 3,
                    explanationEn = "昼に美味しいお弁当を食べました means 'ate delicious bento at noon'.",
                    explanationMr = "お弁当 म्हणजे जेवणाचा डबा (बेन्टो)."
                )
            )
        ),
        ReadingPassage(
            id = "r_n4_01",
            level = JlptLevel.N4,
            titleJp = "京都の旅行",
            titleEn = "A Trip to Kyoto",
            titleMr = "क्योटोचा प्रवास",
            japaneseBody = "先月、私は日本の文化を見るために京都へ旅行しました。前の週に新幹線と旅館を予約しておきました。京都は古いお寺がたくさんあって、山からの景色がとてもきれいでした。お土産に抹茶のお菓子を買って、家族に渡しました。いい経験になったので、また行ってみたいです。",
            englishTranslation = "Last month, I traveled to Kyoto to see Japanese culture. I had reserved the bullet train and a traditional inn the week before. Kyoto has many old temples, and the view from the mountains was very beautiful. I bought matcha sweets as souvenirs and gave them to my family. It was a great experience, so I want to try going again.",
            marathiTranslation = "गेल्या महिन्यात मी जपानी संस्कृती पाहण्यासाठी क्योटोला गेलो होतो. आदल्या आठवड्यातच मी बुलेट ट्रेन आणि पारंपरिक लॉज (र्योकान) आरक्षित केले होते. क्योटोमध्ये अनेक जुनी मंदिरे आहेत आणि डोंगरावरून दिसणारे दृश्य खूप सुंदर होते. मी भेटवस्तू म्हणून माचा मिठाई घेतली आणि कुटुंबाला दिली. तो एक छान अनुभव होता, म्हणून मला पुन्हा जाऊन पाहायचे आहे.",
            questions = listOf(
                QuizQuestion(
                    id = "rq_n4_01a", level = JlptLevel.N4, section = "READING",
                    prompt = "Why did the writer travel to Kyoto?",
                    options = listOf("For work meeting", "To see Japanese culture", "To visit a hospital", "To study math"),
                    answerIndex = 1,
                    explanationEn = "日本の文化を見るために means 'in order to see Japanese culture'.",
                    explanationMr = "日本の文化を見るために म्हणजे जपानी संस्कृती पाहण्यासाठी."
                ),
                QuizQuestion(
                    id = "rq_n4_01b", level = JlptLevel.N4, section = "READING",
                    prompt = "What souvenir did the writer buy?",
                    options = listOf("Postcards", "Tea cups", "Matcha sweets", "Kimono"),
                    answerIndex = 2,
                    explanationEn = "お土産に抹茶のお菓子を買って means 'bought matcha sweets as a souvenir'.",
                    explanationMr = "抹茶のお菓子 म्हणजे माचा मिठाई."
                )
            )
        ),
        ReadingPassage(
            id = "r_n4_02",
            level = JlptLevel.N4,
            titleJp = "健康のための習慣",
            titleEn = "Habits for Health",
            titleMr = "आरोग्यासाठी चांगल्या सवयी",
            japaneseBody = "最近、仕事が忙しくて残業が多いので、疲れやすいです。医者に相談したところ、毎日三十分くらい運動したほうがいいとアドバイスをもらいました。それからは、毎朝公園を歩きながら音楽を聴いています。夜も無理をしないで早く寝るようにしています。おかげで体の具合がよくなりました。",
            englishTranslation = "Recently work has been busy with lots of overtime, so I get tired easily. When I consulted a doctor, I received advice that I should exercise for about 30 minutes daily. Since then, I walk in the park every morning while listening to music. I also avoid overdoing it and try to sleep early at night. Thanks to that, my health has improved.",
            marathiTranslation = "अलीकडे काम खूप व्यस्त आणि ओव्हरटाईम जास्त असल्याने मला लवकर थकवा येतो. मी डॉक्टरांचा सल्ला घेतला तेव्हा त्यांनी दररोज सुमारे ३० मिनिटे व्यायाम करण्याचा सल्ला दिला. तेव्हापासून मी दररोज सकाळी संगीत ऐकत बागेत चालतो. रात्रीही अती ताण न घेता लवकर झोपण्याचा प्रयत्न करतो. त्यामुळे माझी तब्येत सुधारली आहे.",
            questions = listOf(
                QuizQuestion(
                    id = "rq_n4_02a", level = JlptLevel.N4, section = "READING",
                    prompt = "What advice did the doctor give?",
                    options = listOf("Eat more meat", "Exercise 30 mins daily", "Quit the job", "Drink more coffee"),
                    answerIndex = 1,
                    explanationEn = "毎日三十分くらい運動したほうがいい means 'you should exercise about 30 minutes every day'.",
                    explanationMr = "毎日三十分くらい運動 म्हणजे दररोज सुमारे ३० मिनिटे व्यायाम."
                ),
                QuizQuestion(
                    id = "rq_n4_02b", level = JlptLevel.N4, section = "READING",
                    prompt = "How is the writer feeling now?",
                    options = listOf("Worse", "Still has fever", "Better condition", "Very sleepy"),
                    answerIndex = 2,
                    explanationEn = "体の具合がよくなりました means 'my physical condition got better'.",
                    explanationMr = "体の具合がよくなりました म्हणजे तब्येत चांगली झाली."
                )
            )
        )
    )

    val listeningLessons: List<ListeningLesson> = listOf(
        ListeningLesson(
            id = "l_n5_01",
            level = JlptLevel.N5,
            title = "At the Train Station",
            titleMr = "रेल्वे स्टेशनवर संवाद",
            scenario = "Asking for directions to the station and ticket price.",
            speakers = "Traveler & Staff",
            japaneseScript = "すみません、東京駅行きの電車はどれですか。三番の電車です。切符はいくらですか。二百円です。ありがとうございます。",
            englishScript = "Excuse me, which train goes to Tokyo Station? It is train number 3. How much is the ticket? It is 200 yen. Thank you very much.",
            marathiScript = "माफ करा, टोकियो स्टेशनला जाणारी ट्रेन कोणती आहे? ती तीन नंबरची ट्रेन आहे. तिकीट कितीचे आहे? दोनशे येन. खूप धन्यवाद.",
            questions = listOf(
                QuizQuestion(
                    id = "lq_n5_01a", level = JlptLevel.N5, section = "LISTENING",
                    prompt = "Which train goes to Tokyo Station?",
                    audioScript = "すみません、東京駅行きの電車はどれですか。三番の電車です。",
                    options = listOf("Track 1", "Track 2", "Track 3", "Track 4"),
                    answerIndex = 2,
                    explanationEn = "三番の電車 (sanban no densha) means train number 3.",
                    explanationMr = "三番 म्हणजे तीन नंबर."
                ),
                QuizQuestion(
                    id = "lq_n5_01b", level = JlptLevel.N5, section = "LISTENING",
                    prompt = "How much is the ticket?",
                    audioScript = "切符はいくらですか。二百円です。",
                    options = listOf("100 yen", "200 yen", "300 yen", "500 yen"),
                    answerIndex = 1,
                    explanationEn = "二百円 (nihyaku en) means 200 yen.",
                    explanationMr = "二百円 म्हणजे दोनशे येन."
                )
            )
        ),
        ListeningLesson(
            id = "l_n5_02",
            level = JlptLevel.N5,
            title = "Ordering at a Cafe",
            titleMr = "कॅफेमध्ये ऑर्डर देणे",
            scenario = "Two friends ordering drinks and bread at a morning cafe.",
            speakers = "Customer & Barista",
            japaneseScript = "いらっしゃいませ。何にしますか。冷たいコーヒーを一つと、パンをお願いします。全部で五百五十円です。",
            englishScript = "Welcome. What would you like? One iced coffee and bread, please. That will be 550 yen in total.",
            marathiScript = "स्वागत आहे. तुम्हाला काय हवे आहे? कृपया एक थंड कॉफी आणि ब्रेड द्या. एकूण पाचशे पन्नास येन झाले.",
            questions = listOf(
                QuizQuestion(
                    id = "lq_n5_02a", level = JlptLevel.N5, section = "LISTENING",
                    prompt = "What drink did the customer order?",
                    audioScript = "冷たいコーヒーを一つと、パンをお願いします。",
                    options = listOf("Green tea", "Hot milk", "Cold coffee", "Water"),
                    answerIndex = 2,
                    explanationEn = "冷たいコーヒー means iced/cold coffee.",
                    explanationMr = "冷たいコーヒー म्हणजे थंड कॉफी."
                )
            )
        ),
        ListeningLesson(
            id = "l_n4_01",
            level = JlptLevel.N4,
            title = "Confirming a Meeting Schedule",
            titleMr = "बैठकीचे वेळापत्रक निश्चित करणे",
            scenario = "Two coworkers adjusting the time of tomorrow's meeting.",
            speakers = "Kenji & Priya",
            japaneseScript = "プリヤさん、明日の会議の予定ですが、十時から十一時に変わりました。そうですか。連絡ありがとうございます。資料の準備をしておきます。",
            englishScript = "Priya, regarding tomorrow's meeting schedule, it changed from 10 o'clock to 11 o'clock. Is that so? Thank you for letting me know. I will prepare the documents in advance.",
            marathiScript = "प्रिया, उद्याच्या बैठकीचे वेळापत्रक दहा वाजण्याऐवजी अकरा वाजता झाले आहे. असे आहे का? कळवल्याबद्दल धन्यवाद. मी कागदपत्रांची तयारी करून ठेवते.",
            questions = listOf(
                QuizQuestion(
                    id = "lq_n4_01a", level = JlptLevel.N4, section = "LISTENING",
                    prompt = "What is the new meeting time?",
                    audioScript = "明日の会議の予定ですが、十時から十一時に変わりました。",
                    options = listOf("9:00", "10:00", "11:00", "13:00"),
                    answerIndex = 2,
                    explanationEn = "十時から十一時に変わりました means changed from 10 to 11.",
                    explanationMr = "बैठक दहावरून अकरा वाजता बदलली."
                )
            )
        ),
        ListeningLesson(
            id = "l_n4_02",
            level = JlptLevel.N4,
            title = "Hotel Check-in Request",
            titleMr = "हॉटेल चेक-इन संवाद",
            scenario = "A guest confirming a reservation and asking about breakfast.",
            speakers = "Guest & Receptionist",
            japaneseScript = "予約をしたタナカです。はい、二泊のご予約ですね。朝ご飯は何時からですか。七時から九時まで、一階のレストランで食べることができます。",
            englishScript = "I am Tanaka, I made a reservation. Yes, a reservation for two nights. What time is breakfast? From 7 to 9 AM, you can eat at the first-floor restaurant.",
            marathiScript = "मी तानाका आहे, मी आरक्षण केले आहे. होय, दोन रात्रींचे आरक्षण आहे ना. सकाळचा नाश्ता किती वाजल्यापासून असतो? सकाळी ७ ते ९ या वेळेत पहिल्या मजल्यावरील रेस्टॉरंटमध्ये तुम्ही नाश्ता करू शकता.",
            questions = listOf(
                QuizQuestion(
                    id = "lq_n4_02a", level = JlptLevel.N4, section = "LISTENING",
                    prompt = "How many nights did Tanaka book?",
                    audioScript = "はい、二泊のご予約ですね。",
                    options = listOf("1 night", "2 nights", "3 nights", "4 nights"),
                    answerIndex = 1,
                    explanationEn = "二泊 (nihaku) means a stay of two nights.",
                    explanationMr = "二泊 म्हणजे दोन रात्री."
                )
            )
        )
    )
}
