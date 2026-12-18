package com.example.data.content

import com.example.data.model.JlptLevel
import com.example.data.model.VocabItem

object VocabN4Data {
    val categories = listOf("All", "Work", "Travel", "Health", "Society", "Emotions", "Verbs", "Adverbs", "Katakana")

    val items: List<VocabItem> = listOf(
        // Work
        v("n4_001", "Work", "経験", "けいけん", "", "keiken", "Experience", "अनुभव", "いい経験になりました。", "Ii keiken ni narimashita.", "It became a good experience.", "तो एक चांगला अनुभव ठरला."),
        v("n4_002", "Work", "会議", "かいぎ", "", "kaigi", "Meeting", "बैठक / मीटिंग", "十時から会議があります。", "Juuji kara kaigi ga arimasu.", "There is a meeting from 10 o'clock.", "दहा वाजल्यापासून बैठक आहे."),
        v("n4_003", "Work", "予定", "よてい", "", "yotei", "Schedule / Plan", "नियोजन / वेळापत्रक", "来週の予定を教えてください。", "Raishuu no yotei o oshiete kudasai.", "Please tell me next week's plan.", "कृपया पुढच्या आठवड्याचे नियोजन सांगा."),
        v("n4_004", "Work", "準備", "じゅんび", "", "junbi", "Preparation", "तयारी", "試験の準備をしています。", "Shiken no junbi o shite imasu.", "I am preparing for the exam.", "मी परीक्षेची तयारी करत आहे."),
        v("n4_005", "Work", "連絡", "れんらく", "", "renraku", "Contact / Notice", "संपर्क / निरोप", "着いたら連絡してください。", "Tsuitara renraku shite kudasai.", "Please contact me when you arrive.", "पोहोचल्यावर कृपया संपर्क करा."),
        v("n4_006", "Work", "給料", "きゅうりょう", "", "kyuuryou", "Salary", "पगार", "毎月二十五日に給料をもらいます。", "Maitsuki nijuugonichi ni kyuuryou o moraimasu.", "I receive salary on the 25th each month.", "मला दरमहा २५ तारखेला पगार मिळतो."),
        v("n4_007", "Work", "残業", "ざんぎょう", "", "zangyou", "Overtime work", "जादा काम (ओव्हरटाईम)", "今週は残業が多いです。", "Konshuu wa zangyou ga ooi desu.", "There is a lot of overtime this week.", "या आठवड्यात ओव्हरटाईम जास्त आहे."),
        v("n4_008", "Work", "社長", "しゃちょう", "", "shachou", "Company president", "कंपनी अध्यक्ष", "社長と話しました。", "Shachou to hanashimashita.", "I spoke with the company president.", "मी कंपनीच्या अध्यक्षांशी बोललो."),
        v("n4_009", "Work", "事務所", "じむしょ", "", "jimusho", "Office", "कार्यालय", "事務所の鍵を閉めました。", "Jimusho no kagi o shimemashita.", "I locked the office key.", "मी कार्यालयाला कुलूप लावले."),
        v("n4_010", "Work", "成功", "せいこう", "", "seikou", "Success", "यश", "プロジェクトが成功しました。", "Purojekuto ga seikou shimashita.", "The project succeeded.", "प्रकल्प यशस्वी झाला."),

        // Travel
        v("n4_011", "Travel", "空港", "くうこう", "", "kuukou", "Airport", "विमानतळ", "空港までタクシーで行きます。", "Kuukou made takushii de ikimasu.", "I go to the airport by taxi.", "मी टॅक्सीने विमानतळावर जातो."),
        v("n4_012", "Travel", "旅館", "りょかん", "", "ryokan", "Japanese inn", "पारंपरिक जपानी लॉज", "温泉のある旅館に泊まりたいです。", "Onsen no aru ryokan ni tomaritai desu.", "I want to stay at a ryokan with a hot spring.", "मला गरम पाण्याचा झरा असलेल्या र्योकानमध्ये राहायचे आहे."),
        v("n4_013", "Travel", "予約", "よやく", "", "yoyaku", "Reservation", "आरक्षण / बुकिंग", "ホテルを予約しました。", "Hoteru o yoyaku shimashita.", "I reserved a hotel.", "मी हॉटेल आरक्षित केले."),
        v("n4_014", "Travel", "景色", "けしき", "", "keshiki", "Scenery / View", "निसर्गदृश्य", "山からの景色がきれいです。", "Yama kara no keshiki ga kirei desu.", "The view from the mountain is beautiful.", "डोंगरावरून दिसणारे दृश्य सुंदर आहे."),
        v("n4_015", "Travel", "地図", "ちず", "", "chizu", "Map", "नकाशा", "地図を見ながら歩きます。", "Chizu o minagara arukimasu.", "I walk while looking at the map.", "मी नकाशा पाहत चालतो."),
        v("n4_016", "Travel", "案内", "あんない", "", "annai", "Guidance / Tour", "मार्गदर्शन", "京都を案内してくれますか。", "Kyouto o annai shite kuremasu ka.", "Will you show me around Kyoto?", "तुम्ही मला क्योटो दाखवाल का?"),
        v("n4_017", "Travel", "お土産", "おみやげ", "", "omiyage", "Souvenir", "भेटवस्तू / आठवण", "友達にお土産を買いました。", "Tomodachi ni omiyage o kaimashita.", "I bought a souvenir for my friend.", "मी मित्रासाठी भेटवस्तू घेतली."),
        v("n4_018", "Travel", "荷物", "にもつ", "", "nimotsu", "Luggage / Parcel", "सामान", "この荷物はとても重いです。", "Kono nimotsu wa totemo omoi desu.", "This luggage is very heavy.", "हे सामान खूप जड आहे."),
        v("n4_019", "Travel", "乗り換える", "のりかえる", "", "norikaeru", "Transfer trains", "गाडी बदलणे", "次の駅で乗り換えてください。", "Tsugi no eki de norikaete kudasai.", "Please transfer at the next station.", "कृपया पुढच्या स्टेशनवर ट्रेन बदला."),
        v("n4_020", "Travel", "出発", "しゅっぱつ", "", "shuppatsu", "Departure", "प्रस्थान", "バスは九時に出発します。", "Basu wa kuji ni shuppatsu shimasu.", "The bus departs at 9 o'clock.", "बस नऊ वाजता निघेल."),

        // Health
        v("n4_021", "Health", "健康", "けんこう", "", "kenkou", "Health", "आरोग्य", "健康のために走ります。", "Kenkou no tame ni hashirimasu.", "I run for my health.", "मी आरोग्यासाठी धावतो."),
        v("n4_022", "Health", "具合", "ぐあい", "", "guai", "Condition (body)", "तब्येत / स्थिती", "今日は体の具合が悪いです。", "Kyou wa karada no guai ga warui desu.", "My physical condition is bad today.", "आज माझी तब्येत ठीक नाही."),
        v("n4_023", "Health", "運動", "うんどう", "", "undou", "Exercise", "व्यायाम", "毎日三十分運動します。", "Mainichi sanjuppun undou shimasu.", "I exercise 30 minutes every day.", "मी दररोज ३० मिनिटे व्यायाम करतो."),
        v("n4_024", "Health", "熱", "ねつ", "", "netsu", "Fever", "ताप", "昨日から熱があります。", "Kinou kara netsu ga arimasu.", "I have had a fever since yesterday.", "मला कालपासून ताप आहे."),
        v("n4_025", "Health", "薬", "くすり", "", "kusuri", "Medicine", "औषध", "食後に薬を飲んでください。", "Shokugo ni kusuri o nonde kudasai.", "Please take medicine after meals.", "कृपया जेवणानंतर औषध घ्या."),
        v("n4_026", "Health", "治る", "なおる", "", "naoru", "To recover / heal", "बरे होणे", "風邪がやっと治りました。", "Kaze ga yatto naorimashita.", "My cold finally got better.", "माझी सर्दी अखेर बरी झाली."),
        v("n4_027", "Health", "無理", "むり", "", "muri", "Impossible / Overdoing", "अशक्य / अती", "無理をしないで休んでください。", "Muri o shinaide yasunde kudasai.", "Please don't overdo it and rest.", "कृपया अती ताण घेऊ नका आणि विश्रांती घ्या."),
        v("n4_028", "Health", "注意", "ちゅうい", "", "chuui", "Caution / Attention", "काळजी / सूचना", "車に注意してください。", "Kuruma ni chuui shite kudasai.", "Please watch out for cars.", "कृपया गाड्यांपासून काळजी घ्या."),

        // Society
        v("n4_029", "Society", "文化", "ぶんか", "", "bunka", "Culture", "संस्कृती", "日本の文化に興味があります。", "Nihon no bunka ni kyoumi ga arimasu.", "I am interested in Japanese culture.", "मला जपानी संस्कृतीत रस आहे."),
        v("n4_030", "Society", "習慣", "しゅうかん", "", "shuukan", "Custom / Habit", "सवय / परंपरा", "国の習慣はそれぞれ違います。", "Kuni no shuukan wa sorezore chigaimasu.", "Customs differ by country.", "प्रत्येक देशाच्या परंपरा वेगळ्या असतात."),
        v("n4_031", "Society", "社会", "しゃかい", "", "shakai", "Society", "समाज", "社会のルールを守ります。", "Shakai no ruuru o mamorimasu.", "We follow society's rules.", "आपण समाजाचे नियम पाळतो."),
        v("n4_032", "Society", "理由", "りゆう", "", "riyuu", "Reason", "कारण", "遅れた理由を話しました。", "Okureta riyuu o hanashimashita.", "I explained the reason for being late.", "मी उशिरा येण्याचे कारण सांगितले."),
        v("n4_033", "Society", "意見", "いけん", "", "iken", "Opinion", "मत", "あなたの意見を聞かせてください。", "Anata no iken o kikasete kudasai.", "Please let me hear your opinion.", "कृपया तुमचे मत सांगा."),
        v("n4_034", "Society", "安全", "あんぜん", "", "anzen", "Safe / Safety", "सुरक्षित", "この町はとても安全です。", "Kono machi wa totemo anzen desu.", "This town is very safe.", "हे शहर खूप सुरक्षित आहे."),
        v("n4_035", "Society", "危険", "きけん", "", "kiken", "Danger", "धोका", "夜はここを歩くのは危険です。", "Yoru wa koko o aruku no wa kiken desu.", "Walking here at night is dangerous.", "रात्री इथून चालणे धोकादायक आहे."),
        v("n4_036", "Society", "規則", "きそく", "", "kisoku", "Rule / Regulation", "नियम", "学校の規則を守らなければなりません。", "Gakkou no kisoku o mamoranakereba narimasen.", "We must obey school rules.", "शाळेचे नियम पाळलेच पाहिजेत."),
        v("n4_037", "Society", "交通", "こうつう", "", "koutsuu", "Traffic / Transport", "वाहतूक", "ここは交通がとても便利です。", "Koko wa koutsuu ga totemo benri desu.", "Transportation here is very convenient.", "येथील वाहतूक खूप सोयीस्कर आहे."),
        v("n4_038", "Society", "教育", "きょういく", "", "kyouiku", "Education", "शिक्षण", "子供の教育は大切です。", "Kodomo no kyouiku wa taisetsu desu.", "Children's education is important.", "मुलांचे शिक्षण महत्त्वाचे आहे."),

        // Emotions
        v("n4_039", "Emotions", "嬉しい", "うれしい", "", "ureshii", "Happy / Glad", "आनंदी", "合格して本当に嬉しいです。", "Goukaku shite hontou ni ureshii desu.", "I am truly happy to have passed.", "उत्तीर्ण झाल्याबद्दल मला खूप आनंद झाला."),
        v("n4_040", "Emotions", "悲しい", "かなしい", "", "kanashii", "Sad", "दुःखी", "別れるのは悲しいです。", "Wakareru no wa kanashii desu.", "Parting ways is sad.", "निरोप घेणे दुःखद आहे."),
        v("n4_041", "Emotions", "心配", "しんぱい", "", "shinpai", "Worry", "काळजी", "試験の結果が心配です。", "Shiken no kekka ga shinpai desu.", "I am worried about the exam result.", "मला परीक्षेच्या निकालाची काळजी वाटते."),
        v("n4_042", "Emotions", "安心", "あんしん", "", "anshin", "Relief / Peace of mind", "निश्चिंत / दिलासा", "無事で安心しました。", "Buji de anshin shimashita.", "I am relieved you are safe.", "तुम्ही सुरक्षित आहात हे पाहून दिलासा मिळाला."),
        v("n4_043", "Emotions", "びっくり", "びっくり", "", "bikkuri", "Surprised", "आश्चर्यचकित", "大きな音にびっくりしました。", "Ookina oto ni bikkuri shimashita.", "I was surprised by the loud sound.", "मोठ्या आवाजाने मला धक्का बसला."),
        v("n4_044", "Emotions", "恥ずかしい", "はずかしい", "", "hazukashii", "Embarrassed / Shy", "लाजाळू / संकोच", "みんなの前で話すのは恥ずかしいです。", "Minna no mae de hanasu no wa hazukashii desu.", "Speaking before everyone is embarrassing.", "सर्वासमोर बोलताना संकोच वाटतो."),
        v("n4_045", "Emotions", "寂しい", "さびしい", "", "sabishii", "Lonely", "एकटे / उदास", "一人で住むと少し寂しいです。", "Hitori de sumu to sukoshi sabishii desu.", "Living alone is a bit lonely.", "एकटे राहताना थोडे उदास वाटते."),
        v("n4_046", "Emotions", "丁寧", "ていねい", "", "teinei", "Polite / Careful", "नम्र / काळजीपूर्वक", "丁寧な言葉を使ってください。", "Teinei na kotoba o tsukatte kudasai.", "Please use polite language.", "कृपया नम्र भाषा वापरा."),

        // Verbs
        v("n4_047", "Verbs", "調べる", "しらべる", "", "shiraberu", "To check / research", "शोधणे / तपासणे", "辞書で言葉の意味を調べます。", "Jisho de kotoba no imi o shirabemasu.", "I look up the word's meaning in a dictionary.", "मी शब्दकोशात शब्दाचा अर्थ शोधतो."),
        v("n4_048", "Verbs", "続ける", "つづける", "", "tsuzukeru", "To continue", "सुरू ठेवणे", "毎日勉強を続けています。", "Mainichi benkyou o tsuzukete imasu.", "I continue studying every day.", "मी दररोज अभ्यास सुरू ठेवला आहे."),
        v("n4_049", "Verbs", "決める", "きめる", "", "kimeru", "To decide", "ठरवणे", "来月の旅行を決めました。", "Raigetsu no ryokou o kimemashita.", "I decided on next month's trip.", "मी पुढच्या महिन्याचा प्रवास ठरवला."),
        v("n4_050", "Verbs", "見つける", "みつける", "", "mitsukeru", "To find", "सापडणे / शोधून काढणे", "いいアルバイトを見つけました。", "Ii arubaito o mitsukemashita.", "I found a good part-time job.", "मला चांगले अर्धवेळ काम मिळाले."),
        v("n4_051", "Verbs", "伝える", "つたえる", "", "tsutaeru", "To convey / tell", "सांगणे / पोहोचवणे", "感謝の気持ちを伝えます。", "Kansha no kimochi o tsutaemasu.", "I convey my gratitude.", "मी माझे आभार व्यक्त करतो."),
        v("n4_052", "Verbs", "集める", "あつめる", "", "atsumeru", "To collect", "गोळा करणे", "切手を集めるのが趣味です。", "Kitte o atsumeru no ga shumi desu.", "Collecting stamps is my hobby.", "तिकिटे गोळा करणे हा माझा छंद आहे."),
        v("n4_053", "Verbs", "迎える", "むかえる", "", "mukaeru", "To welcome / pick up", "स्वागत करणे", "空港へ両親を迎えに行きます。", "Kuukou e ryoushin o mukae ni ikimasu.", "I go to the airport to pick up my parents.", "मी आई-वडिलांना आणायला विमानतळावर जातो."),
        v("n4_054", "Verbs", "間違える", "まちがえる", "", "machigaeru", "To make a mistake", "चूक करणे", "電話番号を間違えました。", "Denwa bangou o machigaemashita.", "I dialed the wrong phone number.", "मी चुकीचा फोन नंबर लावला."),
        v("n4_055", "Verbs", "間に合う", "まにあう", "", "maniau", "To be in time", "वेळेवर पोहोचणे", "電車に間に合いました。", "Densha ni maniaimashita.", "I made it in time for the train.", "मी वेळेवर ट्रेन गाठली."),
        v("n4_056", "Verbs", "相談する", "そうだんする", "", "soudan suru", "To consult", "सल्लामसलत करणे", "先生に相談してみます。", "Sensei ni soudan shite mimasu.", "I will consult with my teacher.", "मी शिक्षकांशी सल्लामसलत करून पाहतो."),
        v("n4_057", "Verbs", "約束する", "やくそくする", "", "yakusoku suru", "To promise", "वचन देणे", "必ず来ると約束しました。", "Kanarazu kuru to yakusoku shimashita.", "I promised to definitely come.", "मी नक्की येण्याचे वचन दिले."),
        v("n4_058", "Verbs", "慣れる", "なれる", "", "nareru", "To get used to", "सवय होणे", "日本での生活に慣れました。", "Nihon de no seikatsu ni naremashita.", "I got used to life in Japan.", "मला जपानमधील जीवनाची सवय झाली."),

        // Adverbs
        v("n4_059", "Adverbs", "必ず", "かならず", "", "kanarazu", "Certainly / Always", "नक्कीच", "約束は必ず守ります。", "Yakusoku wa kanarazu mamorimasu.", "I will surely keep my promise.", "मी वचन नक्की पाळेन."),
        v("n4_060", "Adverbs", "ほとんど", "ほとんど", "", "hotondo", "Almost / Mostly", "जवळजवळ", "宿題はほとんど終わりました。", "Shukudai wa hotondo owarimashita.", "Homework is almost finished.", "गृहपाठ जवळजवळ पूर्ण झाला आहे."),
        v("n4_061", "Adverbs", "やっと", "やっと", "", "yatto", "At last / Finally", "शेवटी / अखेर", "やっとバスが来ました。", "Yatto basu ga kimashita.", "The bus finally arrived.", "अखेर बस आली."),
        v("n4_062", "Adverbs", "急に", "きゅうに", "", "kyuu ni", "Suddenly", "अचानक", "急に雨が降り出しました。", "Kyuu ni ame ga furidashimashita.", "It suddenly started raining.", "अचानक पाऊस सुरू झाला."),
        v("n4_063", "Adverbs", "しっかり", "しっかり", "", "shikkari", "Firmly / Properly", "व्यवस्थित / खंबीरपणे", "しっかり復習しましょう。", "Shikkari fukushuu shimashou.", "Let's review thoroughly.", "चला व्यवस्थित उजळणी करूया."),
        v("n4_064", "Adverbs", "絶対に", "ぜったいに", "", "zettai ni", "Absolutely", "नक्कीच / अजिबात", "絶対に忘れません。", "Zettai ni wasuremasen.", "I will never forget.", "मी अजिबात विसरणार नाही."),
        v("n4_065", "Adverbs", "実は", "じつは", "", "jitsu wa", "Actually / In fact", "खरं तर", "実は来月引越しします。", "Jitsu wa raigetsu hikkoshi shimasu.", "Actually, I'm moving next month.", "खरं तर मी पुढच्या महिन्यात घर बदलत आहे."),
        v("n4_066", "Adverbs", "特に", "とくに", "", "toku ni", "Especially", "विशेषतः", "特にラーメンが大好きです。", "Toku ni raamen ga daisuki desu.", "I especially love ramen.", "मला विशेषतः रामेन खूप आवडते."),

        // Katakana
        v("n4_067", "Katakana", "", "パソコン", "パソコン", "pasokon", "Personal computer", "संगणक / लॅपटॉप", "パソコンでメールを送ります。", "Pasokon de meeru o okurimasu.", "I send email using a computer.", "मी संगणकावरून ईमेल पाठवतो."),
        v("n4_068", "Katakana", "", "アルバイト", "アルバイト", "arubaito", "Part-time job", "अर्धवेळ काम", "放課後アルバイトをしています。", "Houkago arubaito o shite imasu.", "I do a part-time job after school.", "मी शाळेनंतर अर्धवेळ काम करतो."),
        v("n4_069", "Katakana", "", "プレゼント", "プレゼント", "purezento", "Gift / Present", "भेटवस्तू", "誕生日にプレゼントをもらいました。", "Tanjoubi ni purezento o moraimashita.", "I received a gift on my birthday.", "मला वाढदिवसाला भेटवस्तू मिळाली."),
        v("n4_070", "Katakana", "", "スケジュール", "スケジュール", "sukejuuru", "Schedule", "वेळापत्रक", "スケジュールを確認します。", "Sukejuuru o kakunin shimasu.", "I confirm the schedule.", "मी वेळापत्रक तपासतो."),
        v("n4_071", "Katakana", "", "アドバイス", "アドバイス", "adobaisu", "Advice", "सल्ला", "良いアドバイスをもらいました。", "Ii adobaisu o moraimashita.", "I received good advice.", "मला चांगला सल्ला मिळाला."),
        v("n4_072", "Katakana", "", "メッセージ", "メッセージ", "messeeji", "Message", "संदेश", "先生からメッセージが届きました。", "Sensei kara messeeji ga todokimashita.", "A message arrived from the teacher.", "शिक्षकांकडून संदेश आला."),
        v("n4_073", "Katakana", "", "チャンス", "チャンス", "chansu", "Chance / Opportunity", "संधी", "これはいいチャンスです。", "Kore wa ii chansu desu.", "This is a good opportunity.", "ही एक चांगली संधी आहे."),
        v("n4_074", "Katakana", "", "ニュース", "ニュース", "nyuusu", "News", "बातम्या", "朝ニュースを見ます。", "Asa nyuusu o mimasu.", "I watch the news in the morning.", "मी सकाळी बातम्या पाहतो."),
        v("n4_075", "Katakana", "", "ボランティア", "ボランティア", "borantia", "Volunteer", "स्वयंसेवक", "ボランティアに参加します。", "Borantia ni sanka shimasu.", "I participate as a volunteer.", "मी स्वयंसेवक म्हणून सहभागी होतो."),
        v("n4_076", "Katakana", "", "マンション", "マンション", "manshon", "Apartment building", "अपार्टमेंट इमारत", "駅近くのマンションに住んでいます。", "Eki chikaku no manshon ni sunde imasu.", "I live in an apartment near the station.", "मी स्टेशनजवळील अपार्टमेंटमध्ये राहतो."),
        v("n4_077", "Katakana", "", "エアコン", "エアコン", "eakon", "Air conditioner", "एअर कंडिशनर (एसी)", "暑いのでエアコンをつけました。", "Atsui node eakon o tsukemashita.", "It's hot so I turned on the AC.", "गरम असल्यामुळे मी एसी लावला."),
        v("n4_078", "Katakana", "", "サービス", "サービス", "saabisu", "Service", "सेवा", "この店のサービスは素晴らしいです。", "Kono mise no saabisu wa subarashii desu.", "This store's service is wonderful.", "या दुकानाची सेवा उत्कृष्ट आहे."),
        v("n4_079", "Katakana", "", "キャンセル", "キャンセル", "kyanseru", "Cancel", "रद्द करणे", "予約をキャンセルしました。", "Yoyaku o kyanseru shimashita.", "I canceled the reservation.", "मी आरक्षण रद्द केले."),
        v("n4_080", "Katakana", "", "チェック", "チェック", "chekku", "Check", "तपासणी", "出発前に荷物をチェックします。", "Shuppatsu mae ni nimotsu o chekku shimasu.", "I check luggage before departure.", "निघण्यापूर्वी मी सामान तपासतो.")
    )

    private fun v(
        id: String, category: String, kanji: String, hiragana: String, katakana: String,
        romaji: String, en: String, mr: String, exJp: String, exRo: String, exEn: String, exMr: String
    ) = VocabItem(id, JlptLevel.N4, category, kanji, hiragana, katakana, romaji, en, mr, exJp, exRo, exEn, exMr)
}
