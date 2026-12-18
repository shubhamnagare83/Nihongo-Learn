package com.example.data.content

import com.example.data.model.JlptLevel
import com.example.data.model.KanjiItem
import com.example.data.model.StrokeSegment

object KanjiN4Data {
    private fun s(vararg pts: Pair<Float, Float>) = StrokeSegment(pts.toList())

    val items: List<KanjiItem> = listOf(
        KanjiItem("k_n4_01", JlptLevel.N4, "心", "Heart / Mind", "मन / हृदय", "シン", "こころ", 4,
            "A calm vessel holding three gentle beats of the heart.", listOf("安心 (あんしん) – relief", "心 (こころ) – heart"),
            listOf(s(0.20f to 0.50f, 0.14f to 0.72f),
                s(0.32f to 0.34f, 0.34f to 0.74f, 0.68f to 0.76f, 0.72f to 0.62f),
                s(0.50f to 0.24f, 0.58f to 0.42f), s(0.76f to 0.34f, 0.88f to 0.52f))),
        KanjiItem("k_n4_02", JlptLevel.N4, "力", "Power / Strength", "शक्ती / ताकद", "リョク・リキ", "ちから", 2,
            "A flexed strong arm ready to lift.", listOf("力 (ちから) – strength", "入力 (にゅうりょく) – input"),
            listOf(s(0.22f to 0.34f, 0.78f to 0.34f, 0.70f to 0.82f, 0.56f to 0.76f),
                s(0.50f to 0.14f, 0.44f to 0.52f, 0.20f to 0.84f))),
        KanjiItem("k_n4_03", JlptLevel.N4, "工", "Craft / Work", "काम / कारागिरी", "コウ・ク", "たくみ", 3,
            "A steel I-beam supporting construction.", listOf("工場 (こうじょう) – factory", "工事 (こうじ) – construction"),
            listOf(s(0.22f to 0.26f, 0.78f to 0.26f), s(0.50f to 0.26f, 0.50f to 0.76f), s(0.16f to 0.76f, 0.84f to 0.76f))),
        KanjiItem("k_n4_04", JlptLevel.N4, "文", "Sentence / Literature", "वाक्य / साहित्य", "ブン・モン", "ふみ", 4,
            "Crossed ink brushes under a tidy lid.", listOf("文化 (ぶんか) – culture", "作文 (さくぶん) – essay"),
            listOf(s(0.50f to 0.14f, 0.50f to 0.28f), s(0.18f to 0.30f, 0.82f to 0.30f),
                s(0.66f to 0.32f, 0.46f to 0.64f, 0.18f to 0.84f),
                s(0.32f to 0.34f, 0.56f to 0.64f, 0.84f to 0.84f))),
        KanjiItem("k_n4_05", JlptLevel.N4, "止", "Stop", "थांबणे", "シ", "と.まる・と.める", 4,
            "A planted footprint stepping firmly to stop.", listOf("止まる (とまる) – to stop", "中止 (ちゅうし) – cancel"),
            listOf(s(0.52f to 0.16f, 0.52f to 0.78f), s(0.52f to 0.46f, 0.78f to 0.46f),
                s(0.28f to 0.40f, 0.28f to 0.78f), s(0.16f to 0.78f, 0.86f to 0.78f))),
        KanjiItem("k_n4_06", JlptLevel.N4, "正", "Correct / True", "बरोबर / सत्य", "セイ・ショウ", "ただ.しい", 5,
            "Walking straight beneath one clear rule.", listOf("正しい (ただしい) – correct", "正月 (しょうがつ) – New Year"),
            listOf(s(0.20f to 0.22f, 0.80f to 0.22f), s(0.50f to 0.22f, 0.50f to 0.80f),
                s(0.50f to 0.50f, 0.76f to 0.50f), s(0.28f to 0.46f, 0.28f to 0.80f), s(0.16f to 0.80f, 0.84f to 0.80f))),
        KanjiItem("k_n4_07", JlptLevel.N4, "手", "Hand", "हात", "シュ", "て", 4,
            "Spread fingers reaching straight down.", listOf("手紙 (てがみ) – letter", "上手 (じょうず) – skillful"),
            listOf(s(0.68f to 0.18f, 0.26f to 0.24f), s(0.22f to 0.40f, 0.78f to 0.40f),
                s(0.14f to 0.58f, 0.86f to 0.58f), s(0.50f to 0.22f, 0.50f to 0.86f, 0.36f to 0.78f))),
        KanjiItem("k_n4_08", JlptLevel.N4, "田", "Field / Paddy", "शेत", "デン", "た", 5,
            "Irrigated square plot split into four zones.", listOf("田舎 (いなか) – countryside", "水田 (すいでん) – rice paddy"),
            listOf(s(0.22f to 0.22f, 0.22f to 0.80f), s(0.22f to 0.22f, 0.78f to 0.22f, 0.78f to 0.80f),
                s(0.22f to 0.50f, 0.78f to 0.50f), s(0.50f to 0.22f, 0.50f to 0.80f), s(0.22f to 0.80f, 0.78f to 0.80f))),
        KanjiItem("k_n4_09", JlptLevel.N4, "方", "Direction / Way", "दिशा / पद्धत", "ホウ", "かた", 4,
            "A compass banner pointing the way forward.", listOf("夕方 (ゆうがた) – evening", "読み方 (よみかた) – how to read"),
            listOf(s(0.50f to 0.14f, 0.50f to 0.30f), s(0.16f to 0.32f, 0.84f to 0.32f),
                s(0.50f to 0.48f, 0.72f to 0.48f, 0.64f to 0.84f, 0.52f to 0.78f),
                s(0.46f to 0.34f, 0.36f to 0.62f, 0.18f to 0.84f))),
        KanjiItem("k_n4_10", JlptLevel.N4, "引", "Pull", "ओढणे", "イン", "ひ.く", 4,
            "A bow drawn taut with one straight string.", listOf("引く (ひく) – to pull", "引っ越し (ひっこし) – moving house"),
            listOf(s(0.20f to 0.24f, 0.48f to 0.24f, 0.48f to 0.46f), s(0.20f to 0.46f, 0.48f to 0.46f),
                s(0.20f to 0.46f, 0.20f to 0.68f, 0.48f to 0.68f, 0.44f to 0.86f, 0.30f to 0.80f),
                s(0.76f to 0.16f, 0.76f to 0.86f))),
        KanjiItem("k_n4_11", JlptLevel.N4, "元", "Origin / Health", "मूळ / आरोग्य", "ゲン・ガン", "もと", 4,
            "Two foundations supporting energetic legs.", listOf("元気 (げんき) – healthy", "元々 (もともと) – originally"),
            listOf(s(0.28f to 0.24f, 0.72f to 0.24f), s(0.18f to 0.46f, 0.82f to 0.46f),
                s(0.40f to 0.46f, 0.36f to 0.68f, 0.18f to 0.84f),
                s(0.58f to 0.46f, 0.58f to 0.78f, 0.82f to 0.78f, 0.82f to 0.66f))),
        KanjiItem("k_n4_12", JlptLevel.N4, "天", "Heaven / Sky", "आकाश / स्वर्ग", "テン", "あめ・あま", 4,
            "A giant person beneath the sky ceiling.", listOf("天気 (てんき) – weather", "天ぷら (てんぷら) – tempura"),
            listOf(s(0.22f to 0.22f, 0.78f to 0.22f), s(0.16f to 0.46f, 0.84f to 0.46f),
                s(0.50f to 0.22f, 0.46f to 0.56f, 0.18f to 0.86f),
                s(0.50f to 0.48f, 0.68f to 0.70f, 0.86f to 0.86f)))
    )
}
