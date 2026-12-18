package com.example.data.content

data class KanaChar(
    val hiragana: String,
    val katakana: String,
    val romaji: String,
    val marathi: String,
    val row: String
)

object KanaData {
    val all: List<KanaChar> = listOf(
        // Vowels
        KanaChar("あ", "ア", "a", "अ", "Vowels"),
        KanaChar("い", "イ", "i", "इ", "Vowels"),
        KanaChar("う", "ウ", "u", "उ", "Vowels"),
        KanaChar("え", "エ", "e", "ए", "Vowels"),
        KanaChar("お", "オ", "o", "ओ", "Vowels"),
        // K-row
        KanaChar("か", "カ", "ka", "क", "K"),
        KanaChar("き", "キ", "ki", "कि", "K"),
        KanaChar("く", "ク", "ku", "कु", "K"),
        KanaChar("け", "ケ", "ke", "के", "K"),
        KanaChar("こ", "コ", "ko", "को", "K"),
        // S-row
        KanaChar("さ", "サ", "sa", "स", "S"),
        KanaChar("し", "シ", "shi", "शि", "S"),
        KanaChar("す", "ス", "su", "सु", "S"),
        KanaChar("せ", "セ", "se", "से", "S"),
        KanaChar("そ", "ソ", "so", "सो", "S"),
        // T-row
        KanaChar("た", "タ", "ta", "त", "T"),
        KanaChar("ち", "チ", "chi", "चि", "T"),
        KanaChar("つ", "ツ", "tsu", "त्सु", "T"),
        KanaChar("て", "テ", "te", "ते", "T"),
        KanaChar("と", "ト", "to", "तो", "T"),
        // N-row
        KanaChar("な", "ナ", "na", "न", "N"),
        KanaChar("に", "ニ", "ni", "नि", "N"),
        KanaChar("ぬ", "ヌ", "nu", "नु", "N"),
        KanaChar("ね", "ネ", "ne", "ने", "N"),
        KanaChar("の", "ノ", "no", "नो", "N"),
        // H-row
        KanaChar("は", "ハ", "ha", "ह", "H"),
        KanaChar("ひ", "ヒ", "hi", "हि", "H"),
        KanaChar("ふ", "フ", "fu", "फु", "H"),
        KanaChar("へ", "ヘ", "he", "हे", "H"),
        KanaChar("ほ", "ホ", "ho", "हो", "H"),
        // M-row
        KanaChar("ま", "マ", "ma", "म", "M"),
        KanaChar("み", "ミ", "mi", "मि", "M"),
        KanaChar("む", "ム", "mu", "मु", "M"),
        KanaChar("め", "メ", "me", "मे", "M"),
        KanaChar("も", "モ", "mo", "मो", "M"),
        // Y-row
        KanaChar("や", "ヤ", "ya", "य", "Y"),
        KanaChar("ゆ", "ユ", "yu", "यु", "Y"),
        KanaChar("よ", "ヨ", "yo", "यो", "Y"),
        // R-row
        KanaChar("ら", "ラ", "ra", "र", "R"),
        KanaChar("り", "リ", "ri", "रि", "R"),
        KanaChar("る", "ル", "ru", "रु", "R"),
        KanaChar("れ", "レ", "re", "रे", "R"),
        KanaChar("ろ", "ロ", "ro", "रो", "R"),
        // W-row + N
        KanaChar("わ", "ワ", "wa", "व", "W"),
        KanaChar("を", "ヲ", "wo", "ओ", "W"),
        KanaChar("ん", "ン", "n", "न्", "N*")
    )

    val wordOfDayPool: List<Triple<String, String, String>> = listOf(
        Triple("頑張る (がんばる)", "ganbaru · To do one's best", "मराठी: पूर्ण प्रयत्न करणे"),
        Triple("一期一会 (いちごいちえ)", "ichigo ichie · One-time encounter", "मराठी: प्रत्येक भेट अमूल्य असते"),
        Triple("継続 (けいぞく)", "keizoku · Continuation", "मराठी: सातत्य ठेवणे"),
        Triple("努力 (どりょく)", "doryoku · Effort / Hard work", "मराठी: मेहनत / परिश्रम"),
        Triple("希望 (きぼう)", "kibou · Hope", "मराठी: आशा"),
        Triple("笑顔 (えがお)", "egao · Smiling face", "मराठी: हसरा चेहरा"),
        Triple("約束 (やくそく)", "yakusoku · Promise", "मराठी: वचन / शब्द")
    )
}
