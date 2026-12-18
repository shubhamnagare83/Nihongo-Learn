package com.example.data.content

import com.example.data.model.JlptLevel
import com.example.data.model.VocabItem

object VocabN5Data {
    val categories = listOf("All", "Greetings", "People", "Food", "Places", "Time", "Verbs", "Adjectives", "Daily Life", "Katakana")

    val items: List<VocabItem> = listOf(
        // Greetings
        v("n5_001", "Greetings", "今日は", "こんにちは", "", "konnichiwa", "Hello / Good afternoon", "नमस्कार", "こんにちは、元気ですか。", "Konnichiwa, genki desu ka.", "Hello, how are you?", "नमस्कार, तुम्ही कसे आहात?"),
        v("n5_002", "Greetings", "おはようございます", "おはようございます", "", "ohayou gozaimasu", "Good morning (polite)", "शुभ सकाळ", "先生、おはようございます。", "Sensei, ohayou gozaimasu.", "Good morning, teacher.", "सर, शुभ सकाळ."),
        v("n5_003", "Greetings", "今晩は", "こんばんは", "", "こんばんは", "Good evening", "शुभ संध्याकाळ", "こんばんは、寒いですね。", "Konbanwa, samui desu ne.", "Good evening, it is cold.", "शुभ संध्याकाळ, थंडी आहे ना."),
        v("n5_004", "Greetings", "有難うございます", "ありがとうございます", "", "arigatou gozaimasu", "Thank you (polite)", "धन्यवाद", "手伝ってくれてありがとうございます。", "Tetsudatte kurete arigatou gozaimasu.", "Thank you for helping me.", "मदत केल्याबद्दल धन्यवाद."),
        v("n5_005", "Greetings", "すみません", "すみません", "", "sumimasen", "Excuse me / Sorry", "माफ करा", "すみません、駅はどこですか。", "Sumimasen, eki wa doko desu ka.", "Excuse me, where is the station?", "माफ करा, स्टेशन कुठे आहे?"),
        v("n5_006", "Greetings", "さようなら", "さようなら", "", "sayounara", "Goodbye", "निरोप / बाय", "また明日、さようなら。", "Mata ashita, sayounara.", "See you tomorrow, goodbye.", "उद्या भेटू, निरोप."),
        v("n5_007", "Greetings", "いただきます", "いただきます", "", "itadakimasu", "Phrase before eating", "जेवणापूर्वीचा नमस्कार", "ご飯の前、いただきますと言います。", "Gohan no mae, itadakimasu to iimasu.", "Before meals, we say itadakimasu.", "जेवण्यापूर्वी इतादाकिमास म्हणतात."),
        v("n5_008", "Greetings", "お願いします", "おねがいします", "", "onegaishimasu", "Please (request)", "कृपया", "水を一つお願いします。", "Mizu o hitotsu onegaishimasu.", "One water, please.", "कृपया एक पाणी द्या."),
        v("n5_009", "Greetings", "大丈夫", "だいじょうぶ", "", "daijoubu", "Okay / All right", "ठीक आहे", "心配しないで、大丈夫です。", "Shinpai shinaide, daijoubu desu.", "Don't worry, it's okay.", "काळजी करू नका, ठीक आहे."),
        v("n5_010", "Greetings", "失礼します", "しつれいします", "", "shitsurei shimasu", "Excuse me (entering/leaving)", "परवानगी घ्या / माफ करा", "お先に失礼します。", "Osaki ni shitsurei shimasu.", "Excuse me for leaving first.", "मी आधी निघतो, माफ करा."),

        // People
        v("n5_011", "People", "私", "わたし", "", "watashi", "I / me", "मी", "私は学生です。", "Watashi wa gakusei desu.", "I am a student.", "मी विद्यार्थी आहे."),
        v("n5_012", "People", "先生", "せんせい", "", "sensei", "Teacher", "शिक्षक", "田中先生は優しいです。", "Tanaka sensei wa yasashii desu.", "Teacher Tanaka is kind.", "तानाका सर दयाळू आहेत."),
        v("n5_013", "People", "学生", "がくせい", "", "gakusei", "Student", "विद्यार्थी", "私は日本語の学生です。", "Watashi wa Nihongo no gakusei desu.", "I am a Japanese student.", "मी जपानी भाषेचा विद्यार्थी आहे."),
        v("n5_014", "People", "友達", "ともだち", "", "tomodachi", "Friend", "मित्र", "週末に友達と会います。", "Shuumatsu ni tomodachi to aimasu.", "I meet my friend on weekends.", "मी आठवड्याच्या शेवटी मित्राला भेटतो."),
        v("n5_015", "People", "家族", "かぞく", "", "kazoku", "Family", "कुटुंब", "私の家族は四人です。", "Watashi no kazoku wa yonin desu.", "My family has four people.", "माझ्या कुटुंबात चार जण आहेत."),
        v("n5_016", "People", "母", "はは", "", "haha", "My mother", "आई", "母は料理が上手です。", "Haha wa ryouri ga jouzu desu.", "My mother is good at cooking.", "माझी आई चांगला स्वयंपाक करते."),
        v("n5_017", "People", "父", "ちち", "", "chichi", "My father", "वडील", "父は会社員です。", "Chichi wa kaishain desu.", "My father is an office worker.", "माझे वडील कंपनीत काम करतात."),
        v("n5_018", "People", "子供", "こども", "", "kodomo", "Child", "मुलगा / मूल", "公園で子供が遊んでいます。", "Kouen de kodomo ga asonde imasu.", "Children are playing in the park.", "बागेत मुले खेळत आहेत."),
        v("n5_019", "People", "医者", "いしゃ", "", "isha", "Doctor", "डॉक्टर", "姉は病院の医者です。", "Ane wa byouin no isha desu.", "My older sister is a hospital doctor.", "माझी मोठी बहीण रुग्णालयात डॉक्टर आहे."),
        v("n5_020", "People", "人", "ひと", "", "hito", "Person", "व्यक्ती / माणूस", "あの人は誰ですか。", "Ano hito wa dare desu ka.", "Who is that person?", "ती व्यक्ती कोण आहे?"),

        // Food
        v("n5_021", "Food", "水", "みず", "", "mizu", "Water", "पाणी", "冷たい水を飲みます。", "Tsumetai mizu o nomimasu.", "I drink cold water.", "मी थंड पाणी पितो."),
        v("n5_022", "Food", "ご飯", "ごはん", "", "gohan", "Rice / Meal", "भात / जेवण", "朝ご飯を食べました。", "Asagohan o tabemashita.", "I ate breakfast.", "मी सकाळचा नाश्ता केला."),
        v("n5_023", "Food", "お茶", "おちゃ", "", "ocha", "Japanese tea", "चहा (हिरवा चहा)", "毎日緑のお茶を飲みます。", "Mainichi midori no ocha o nomimasu.", "I drink green tea every day.", "मी दररोज हिरवा चहा पितो."),
        v("n5_024", "Food", "魚", "さかな", "", "sakana", "Fish", "मासा", "この魚はとても新鮮です。", "Kono sakana wa totemo shinsen desu.", "This fish is very fresh.", "हा मासा खूप ताजा आहे."),
        v("n5_025", "Food", "肉", "にく", "", "niku", "Meat", "मांस", "スーパーで肉を買いました。", "Suupaa de niku o kaimashita.", "I bought meat at the supermarket.", "मी सुपरमार्केटमधून मांस विकत घेतले."),
        v("n5_026", "Food", "野菜", "やさい", "", "yasai", "Vegetables", "भाज्या", "野菜をたくさん食べてください。", "Yasai o takusan tabete kudasai.", "Please eat lots of vegetables.", "कृपया भरपूर भाज्या खा."),
        v("n5_027", "Food", "果物", "くだもの", "", "kudamono", "Fruit", "फळ", "日本の果物は甘いです。", "Nihon no kudamono wa amai desu.", "Japanese fruit is sweet.", "जपानी फळे गोड असतात."),
        v("n5_028", "Food", "卵", "たまご", "", "tamago", "Egg", "अंडे", "朝に卵を二つ食べます。", "Asa ni tamago o futatsu tabemasu.", "I eat two eggs in the morning.", "मी सकाळी दोन अंडी खातो."),
        v("n5_029", "Food", "牛乳", "ぎゅうにゅう", "", "gyuunyuu", "Milk", "दूध", "冷蔵庫に牛乳があります。", "Reizouko ni gyuunyuu ga arimasu.", "There is milk in the fridge.", "फ्रिजमध्ये दूध आहे."),
        v("n5_030", "Food", "料理", "りょうり", "", "ryouri", "Cooking / Dish", "स्वयंपाक / पदार्थ", "インド料理が好きです。", "Indo ryouri ga suki desu.", "I like Indian cuisine.", "मला भारतीय जेवण आवडते."),

        // Places
        v("n5_031", "Places", "学校", "がっこう", "", "gakkou", "School", "शाळा", "八時に学校へ行きます。", "Hachiji ni gakkou e ikimasu.", "I go to school at eight.", "मी आठ वाजता शाळेत जातो."),
        v("n5_032", "Places", "駅", "えき", "", "eki", "Train station", "रेल्वे स्टेशन", "駅の前で待ちます。", "Eki no mae de machimasu.", "I will wait in front of the station.", "मी स्टेशनसमोर वाट पाहतो."),
        v("n5_033", "Places", "家", "いえ", "", "ie", "House / Home", "घर", "私の家は駅から近いです。", "Watashi no ie wa eki kara chikai desu.", "My house is close to the station.", "माझे घर स्टेशनजवळ आहे."),
        v("n5_034", "Places", "病院", "びょういん", "", "byouin", "Hospital", "रुग्णालय", "頭が痛いので病院に行きます。", "Atama ga itai node byouin ni ikimasu.", "My head hurts so I'll go to the hospital.", "डोके दुखत असल्याने मी रुग्णालयात जातो."),
        v("n5_035", "Places", "図書館", "としょかん", "", "toshokan", "Library", "ग्रंथालय", "図書館で本を借ります。", "Toshokan de hon o karimasu.", "I borrow books from the library.", "मी ग्रंथालयातून पुस्तके घेतो."),
        v("n5_036", "Places", "銀行", "ぎんこう", "", "ginkou", "Bank", "बँक", "銀行は三時までです。", "Ginkou wa sanji made desu.", "The bank is open until 3 o'clock.", "बँक तीन वाजेपर्यंत सुरू असते."),
        v("n5_037", "Places", "公園", "こうえん", "", "kouen", "Park", "उद्यान / बाग", "公園で散歩しました。", "Kouen de sanpo shimashita.", "I took a walk in the park.", "मी बागेत फिरायला गेलो."),
        v("n5_038", "Places", "店", "みせ", "", "mise", "Shop / Store", "दुकान", "あの店はとても安いです。", "Ano mise wa totemo yasui desu.", "That shop is very cheap.", "ते दुकान खूप स्वस्त आहे."),
        v("n5_039", "Places", "会社", "かいしゃ", "", "kaisha", "Company / Office", "कंपनी", "地下鉄で会社に行きます。", "Chikatetsu de kaisha ni ikimasu.", "I go to the office by subway.", "मी मेट्रोने ऑफिसला जातो."),
        v("n5_040", "Places", "部屋", "へや", "", "heya", "Room", "खोली", "私の部屋は広いです。", "Watashi no heya wa hiroi desu.", "My room is spacious.", "माझी खोली मोठी आहे."),

        // Time
        v("n5_041", "Time", "今日", "きょう", "", "kyou", "Today", "आज", "今日はいい天気ですね。", "Kyou wa ii tenki desu ne.", "Today is nice weather, isn't it?", "आज हवामान छान आहे ना."),
        v("n5_042", "Time", "明日", "あした", "", "ashita", "Tomorrow", "उद्या", "明日テストがあります。", "Ashita tesuto ga arimasu.", "There is a test tomorrow.", "उद्या परीक्षा आहे."),
        v("n5_043", "Time", "昨日", "きのう", "", "kinou", "Yesterday", "काल", "昨日映画を見ました。", "Kinou eiga o mimashita.", "I watched a movie yesterday.", "मी काल चित्रपट पाहिला."),
        v("n5_044", "Time", "毎日", "まいにち", "", "mainichi", "Every day", "दररोज", "毎日漢字を勉強します。", "Mainichi kanji o benkyou shimasu.", "I study kanji every day.", "मी दररोज कांजीचा अभ्यास करतो."),
        v("n5_045", "Time", "朝", "あさ", "", "asa", "Morning", "सकाळ", "毎朝六時に起きます。", "Maiasa rokuji ni okimasu.", "I wake up at 6 every morning.", "मी दररोज सकाळी सहा वाजता उठतो."),
        v("n5_046", "Time", "夜", "よる", "", "yoru", "Night", "रात्र", "夜に音楽を聴きます。", "Yoru ni ongaku o kikimasu.", "I listen to music at night.", "मी रात्री संगीत ऐकतो."),
        v("n5_047", "Time", "今", "いま", "", "ima", "Now", "आता", "今、何時ですか。", "Ima, nanji desu ka.", "What time is it now?", "आता किती वाजले आहेत?"),
        v("n5_048", "Time", "時間", "じかん", "", "jikan", "Time / Hour", "वेळ", "時間がありません。", "Jikan ga arimasen.", "I don't have time.", "माझ्याकडे वेळ नाही."),
        v("n5_049", "Time", "週末", "しゅうまつ", "", "shuumatsu", "Weekend", "आठवड्याचा शेवट", "週末に何をしますか。", "Shuumatsu ni nani o shimasu ka.", "What will you do this weekend?", "तुम्ही या वीकेंडला काय करणार आहात?"),
        v("n5_050", "Time", "今年", "ことし", "", "kotoshi", "This year", "या वर्षी", "今年日本へ行きたいです。", "Kotoshi Nihon e ikitai desu.", "I want to go to Japan this year.", "मला या वर्षी जपानला जायचे आहे."),

        // Verbs
        v("n5_051", "Verbs", "食べる", "たべる", "", "taberu", "To eat", "खाणे", "ラーメンを食べたいです。", "Raamen o tabetai desu.", "I want to eat ramen.", "मला रामेन खायचे आहे."),
        v("n5_052", "Verbs", "飲む", "のむ", "", "nomu", "To drink", "पिणे", "朝コーヒーを飲みます。", "Asa koohii o nomimasu.", "I drink coffee in the morning.", "मी सकाळी कॉफी पितो."),
        v("n5_053", "Verbs", "行く", "いく", "", "iku", "To go", "जाणे", "東京へ行きます。", "Toukyou e ikimasu.", "I am going to Tokyo.", "मी टोकियोला जात आहे."),
        v("n5_054", "Verbs", "来る", "くる", "", "kuru", "To come", "येणे", "友達が家に来ます。", "Tomodachi ga ie ni kimasu.", "My friend is coming to my house.", "माझा मित्र माझ्या घरी येत आहे."),
        v("n5_055", "Verbs", "帰る", "かえる", "", "kaeru", "To return home", "परत जाणे", "五時に家へ帰ります。", "Goji ni ie e kaerimasu.", "I return home at five.", "मी पाच वाजता घरी परततो."),
        v("n5_056", "Verbs", "見る", "みる", "", "miru", "To see / watch", "पाहणे", "テレビを見ます。", "Terebi o mimasu.", "I watch TV.", "मी टीव्ही पाहतो."),
        v("n5_057", "Verbs", "聞く", "きく", "", "kiku", "To listen / ask", "ऐकणे / विचारणे", "先生に質問を聞きます。", "Sensei ni shitsumon o kikimasu.", "I ask the teacher a question.", "मी शिक्षकांना प्रश्न विचारतो."),
        v("n5_058", "Verbs", "読む", "よむ", "", "yomu", "To read", "वाचणे", "毎晩本を読みます。", "Maiban hon o yomimasu.", "I read a book every night.", "मी दररोज रात्री पुस्तक वाचतो."),
        v("n5_059", "Verbs", "書く", "かく", "", "kaku", "To write", "लिहिणे", "ノートに名前を書きます。", "Nooto ni namae o kakimasu.", "I write my name in the notebook.", "मी वहीत माझे नाव लिहितो."),
        v("n5_060", "Verbs", "話す", "はなす", "", "hanasu", "To speak", "बोलणे", "少し日本語を話せます。", "Sukoshi Nihongo o hanasemasu.", "I can speak a little Japanese.", "मला थोडी जपानी भाषा येते."),
        v("n5_061", "Verbs", "買う", "かう", "", "kau", "To buy", "विकत घेणे", "新しい靴を買います。", "Atarashii kutsu o kaimasu.", "I buy new shoes.", "मी नवीन बूट विकत घेतो."),
        v("n5_062", "Verbs", "勉強する", "べんきょうする", "", "benkyou suru", "To study", "अभ्यास करणे", "図書館で勉強します。", "Toshokan de benkyou shimasu.", "I study at the library.", "मी ग्रंथालयात अभ्यास करतो."),
        v("n5_063", "Verbs", "寝る", "ねる", "", "neru", "To sleep", "झोपणे", "十一時に寝ます。", "Juuichiji ni nemasu.", "I sleep at 11 o'clock.", "मी अकरा वाजता झोपतो."),
        v("n5_064", "Verbs", "起きる", "おきる", "", "okiru", "To wake up", "उठणे", "早く起きました。", "Hayaku okimashita.", "I woke up early.", "मी लवकर उठलो."),
        v("n5_065", "Verbs", "作る", "つくる", "", "tsukuru", "To make", "बनवणे", "カレーを作ります。", "Karee o tsukurimasu.", "I make curry.", "मी करी बनवतो."),

        // Adjectives
        v("n5_066", "Adjectives", "大きい", "おおきい", "", "ookii", "Big / Large", "मोठा", "東京は大きい町です。", "Toukyou wa ookii machi desu.", "Tokyo is a big city.", "टोकियो हे मोठे शहर आहे."),
        v("n5_067", "Adjectives", "小さい", "ちいさい", "", "chiisai", "Small", "लहान", "小さい犬がいます。", "Chiisai inu ga imasu.", "There is a small dog.", "एक लहान कुत्रा आहे."),
        v("n5_068", "Adjectives", "新しい", "あたらしい", "", "atarashii", "New", "नवीन", "新しい電話を買いました。", "Atarashii denwa o kaimashita.", "I bought a new phone.", "मी नवीन फोन विकत घेतला."),
        v("n5_069", "Adjectives", "古い", "ふるい", "", "furui", "Old (things)", "जुने", "このお寺は古いです。", "Kono otera wa furui desu.", "This temple is old.", "हे मंदिर जुने आहे."),
        v("n5_070", "Adjectives", "暑い", "あつい", "", "atsui", "Hot (weather)", "गरम / उष्ण", "夏は毎日暑いです。", "Natsu wa mainichi atsui desu.", "Summer is hot every day.", "उन्हाळ्यात दररोज गरम असते."),
        v("n5_071", "Adjectives", "寒い", "さむい", "", "samui", "Cold (weather)", "थंड", "冬はとても寒いです。", "Fuyu wa totemo samui desu.", "Winter is very cold.", "हिवाळ्यात खूप थंडी असते."),
        v("n5_072", "Adjectives", "美味しい", "おいしい", "", "oishii", "Delicious", "चविष्ट", "このお寿司は美味しいです。", "Kono osushi wa oishii desu.", "This sushi is delicious.", "ही सुशी खूप चविष्ट आहे."),
        v("n5_073", "Adjectives", "高い", "たかい", "", "takai", "Expensive / Tall", "महाग / उंच", "このカバンは高いです。", "Kono kaban wa takai desu.", "This bag is expensive.", "ही बॅग महाग आहे."),
        v("n5_074", "Adjectives", "安い", "やすい", "", "yasui", "Cheap / Inexpensive", "स्वस्त", "あのレストランは安いです。", "Ano resutoran wa yasui desu.", "That restaurant is inexpensive.", "ते रेस्टॉरंट स्वस्त आहे."),
        v("n5_075", "Adjectives", "静か", "しずか", "", "shizuka", "Quiet", "शांत", "図書館は静かです。", "Toshokan wa shizuka desu.", "The library is quiet.", "ग्रंथालय शांत आहे."),
        v("n5_076", "Adjectives", "好き", "すき", "", "suki", "Like / Fond of", "आवडते", "アニメが好きです。", "Anime ga suki desu.", "I like anime.", "मला अ‍ॅनिमे आवडते."),
        v("n5_077", "Adjectives", "楽しい", "たのしい", "", "tanoshii", "Fun / Enjoyable", "मजेदार", "旅行はとても楽しかったです。", "Ryokou wa totemo tanoshikatta desu.", "The trip was very fun.", "प्रवास खूप मजेदार होता."),

        // Daily Life
        v("n5_078", "Daily Life", "本", "ほん", "", "hon", "Book", "पुस्तक", "日本語の本を読みます。", "Nihongo no hon o yomimasu.", "I read a Japanese book.", "मी जपानी पुस्तक वाचतो."),
        v("n5_079", "Daily Life", "電車", "でんしゃ", "", "densha", "Train", "रेल्वे गाडी", "電車は速くて便利です。", "Densha wa hayakute benri desu.", "Trains are fast and convenient.", "रेल्वे वेगवान आणि सोयीस्कर आहे."),
        v("n5_080", "Daily Life", "車", "くるま", "", "kuruma", "Car", "गाडी", "青い車が欲しいです。", "Aoi kuruma ga hoshii desu.", "I want a blue car.", "मला निळी गाडी हवी आहे."),
        v("n5_081", "Daily Life", "電話", "でんわ", "", "denwa", "Telephone", "फोन / दूरध्वनी", "後で電話をします。", "Ato de denwa o shimasu.", "I will call you later.", "मी नंतर फोन करतो."),
        v("n5_082", "Daily Life", "お金", "おかね", "", "okane", "Money", "पैसे", "お金を銀行から出します。", "Okane o ginkou kara dashimasu.", "I withdraw money from the bank.", "मी बँकेतून पैसे काढतो."),
        v("n5_083", "Daily Life", "天気", "てんき", "", "tenki", "Weather", "हवामान", "明日の天気は晴れです。", "Ashita no tenki wa hare desu.", "Tomorrow's weather will be sunny.", "उद्याचे हवामान स्वच्छ असेल."),
        v("n5_084", "Daily Life", "雨", "あめ", "", "ame", "Rain", "पाऊस", "雨が降っています。", "Ame ga futte imasu.", "It is raining.", "पाऊस पडत आहे."),
        v("n5_085", "Daily Life", "名前", "なまえ", "", "namae", "Name", "नाव", "お名前は何ですか。", "Onamae wa nan desu ka.", "What is your name?", "तुमचे नाव काय आहे?"),
        v("n5_086", "Daily Life", "英語", "えいご", "", "eigo", "English language", "इंग्रजी भाषा", "英語が少し分かります。", "Eigo ga sukoshi wakarimasu.", "I understand a little English.", "मला थोडे इंग्रजी समजते."),
        v("n5_087", "Daily Life", "日本語", "にほんご", "", "nihongo", "Japanese language", "जपानी भाषा", "日本語は面白いです。", "Nihongo wa omoshiroi desu.", "Japanese is interesting.", "जपानी भाषा रंजक आहे."),
        v("n5_088", "Daily Life", "仕事", "しごと", "", "shigoto", "Work / Job", "काम / नोकरी", "仕事は毎日忙しいです。", "Shigoto wa mainichi isogashii desu.", "Work is busy every day.", "काम दररोज व्यस्त असते."),
        v("n5_089", "Daily Life", "質問", "しつもん", "", "shitsumon", "Question", "प्रश्न", "質問がありますか。", "Shitsumon ga arimasu ka.", "Do you have any questions?", "तुम्हाला काही प्रश्न आहेत का?"),
        v("n5_090", "Daily Life", "切符", "きっぷ", "", "kippu", "Ticket", "तिकीट", "駅の窓口で切符を買います。", "Eki no madoguchi de kippu o kaimasu.", "I buy a ticket at the station counter.", "मी स्टेशनच्या खिडकीवर तिकीट घेतो."),

        // Katakana
        v("n5_091", "Katakana", "", "コーヒー", "コーヒー", "koohii", "Coffee", "कॉफी", "温かいコーヒーをください。", "Atatakai koohii o kudasai.", "A hot coffee, please.", "कृपया गरम कॉफी द्या."),
        v("n5_092", "Katakana", "", "パン", "パン", "pan", "Bread", "पाव / ब्रेड", "朝にパンを食べます。", "Asa ni pan o tabemasu.", "I eat bread in the morning.", "मी सकाळी ब्रेड खातो."),
        v("n5_093", "Katakana", "", "レストラン", "レストラン", "resutoran", "Restaurant", "रेस्टॉरंट", "有名なレストランに行きました。", "Yuumei na resutoran ni ikimashita.", "I went to a famous restaurant.", "मी प्रसिद्ध रेस्टॉरंटमध्ये गेलो."),
        v("n5_094", "Katakana", "", "カメラ", "カメラ", "kamera", "Camera", "कॅमेरा", "カメラで写真を撮ります。", "Kamera de shashin o torimasu.", "I take photos with a camera.", "मी कॅमेऱ्याने फोटो काढतो."),
        v("n5_095", "Katakana", "", "テレビ", "テレビ", "terebi", "Television", "टीव्ही", "家族とテレビを見ます。", "Kazoku to terebi o mimasu.", "I watch TV with my family.", "मी कुटुंबासोबत टीव्ही पाहतो."),
        v("n5_096", "Katakana", "", "スーパー", "スーパー", "suupaa", "Supermarket", "सुपरमार्केट", "スーパーでリンゴを買います。", "Suupaa de ringo o kaimasu.", "I buy apples at the supermarket.", "मी सुपरमार्केटमधून सफरचंद घेतो."),
        v("n5_097", "Katakana", "", "バス", "バス", "basu", "Bus", "बस", "バスで大学へ通います。", "Basu de daigaku e kayoimasu.", "I commute to university by bus.", "मी बसने विद्यापीठात जातो."),
        v("n5_098", "Katakana", "", "ホテル", "ホテル", "hoteru", "Hotel", "हॉटेल", "静かなホテルに泊まりました。", "Shizuka na hoteru ni tomarimashita.", "I stayed at a quiet hotel.", "मी एका शांत हॉटेलमध्ये राहिलो."),
        v("n5_099", "Katakana", "", "ノート", "ノート", "nooto", "Notebook", "वही", "ノートにメモを取ります。", "Nooto ni memo o torimasu.", "I take notes in my notebook.", "मी वहीत नोंदी घेतो."),
        v("n5_100", "Katakana", "", "スポーツ", "スポーツ", "supootsu", "Sports", "खेळ", "どんなスポーツが好きですか。", "Donna supootsu ga suki desu ka.", "What kind of sports do you like?", "तुम्हाला कोणता खेळ आवडतो?")
    ).map {
        // Fix n5_003 romaji accidental katakana in helper call
        if (it.id == "n5_003") it.copy(katakana = "", romaji = "konbanwa") else it
    }

    private fun v(
        id: String, category: String, kanji: String, hiragana: String, katakana: String,
        romaji: String, en: String, mr: String, exJp: String, exRo: String, exEn: String, exMr: String
    ) = VocabItem(id, JlptLevel.N5, category, kanji, hiragana, katakana, romaji, en, mr, exJp, exRo, exEn, exMr)
}
