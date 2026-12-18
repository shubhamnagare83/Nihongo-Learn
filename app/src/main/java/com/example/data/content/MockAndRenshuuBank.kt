package com.example.data.content

import com.example.data.model.JlptLevel
import com.example.data.model.QuizQuestion
import kotlin.random.Random

object CurriculumCatalog {
    fun vocab(level: JlptLevel) = if (level == JlptLevel.N5) VocabN5Data.items else VocabN4Data.items
    fun vocabCategories(level: JlptLevel) = if (level == JlptLevel.N5) VocabN5Data.categories else VocabN4Data.categories
    fun kanji(level: JlptLevel) = if (level == JlptLevel.N5) KanjiN5Data.items else KanjiN4Data.items
    fun grammar(level: JlptLevel) = if (level == JlptLevel.N5) GrammarN5Data.items else GrammarN4Data.items
    fun readings(level: JlptLevel) = ReadingListeningData.readingPassages.filter { it.level == level }
    fun listenings(level: JlptLevel) = ReadingListeningData.listeningLessons.filter { it.level == level }
}

object MockAndRenshuuBank {
    fun buildVocabMcqs(level: JlptLevel, count: Int = 8): List<QuizQuestion> {
        val pool = CurriculumCatalog.vocab(level)
        return pool.shuffled().take(count.coerceAtMost(pool.size)).map { item ->
            val distractors = pool.filter { it.id != item.id }.shuffled().take(3).map { it.english }
            val allOptions = (distractors + item.english).shuffled()
            val displayWord = item.kanji.ifBlank { item.katakana.ifBlank { item.hiragana } }
            QuizQuestion(
                id = "vq_${item.id}",
                level = level,
                section = "VOCAB",
                prompt = "What is the meaning of this word?",
                japaneseText = "$displayWord (${item.hiragana})",
                audioScript = item.hiragana,
                options = allOptions,
                answerIndex = allOptions.indexOf(item.english),
                explanationEn = "${item.romaji} = ${item.english}",
                explanationMr = "मराठी अर्थ: ${item.marathi}"
            )
        }
    }

    fun buildKanjiMcqs(level: JlptLevel, count: Int = 8): List<QuizQuestion> {
        val pool = CurriculumCatalog.kanji(level)
        return pool.shuffled().take(count.coerceAtMost(pool.size)).map { item ->
            val distractors = pool.filter { it.id != item.id }.shuffled().take(3).map { it.english }
            val allOptions = (distractors + item.english).shuffled()
            QuizQuestion(
                id = "kq_${item.id}",
                level = level,
                section = "KANJI",
                prompt = "Which meaning matches this Kanji?",
                japaneseText = item.character,
                audioScript = item.kunyomi.substringBefore("・").replace(".", ""),
                options = allOptions,
                answerIndex = allOptions.indexOf(item.english),
                explanationEn = "On: ${item.onyomi} | Kun: ${item.kunyomi}",
                explanationMr = "मराठी अर्थ: ${item.marathi}"
            )
        }
    }

    fun buildGrammarMcqs(level: JlptLevel, count: Int = 8): List<QuizQuestion> {
        return CurriculumCatalog.grammar(level).shuffled().take(count).map { g ->
            QuizQuestion(
                id = "gq_${g.id}",
                level = level,
                section = "GRAMMAR",
                prompt = g.quizQuestion,
                japaneseText = g.pattern,
                options = g.quizOptions,
                answerIndex = g.quizAnswerIndex,
                explanationEn = g.explanation,
                explanationMr = g.marathiExplanation
            )
        }
    }

    fun buildFillBlank(level: JlptLevel): List<QuizQuestion> {
        return if (level == JlptLevel.N5) {
            listOf(
                QuizQuestion("fb_n5_1", JlptLevel.N5, "GRAMMAR", "Fill in the blank: 私＿＿学生です。", "〜は〜です", "", listOf("は", "を", "で", "から"), 0, "は marks the topic of the sentence.", "वाक्याचा विषय दाखवण्यासाठी は वापरतात."),
                QuizQuestion("fb_n5_2", JlptLevel.N5, "GRAMMAR", "Fill in the blank: 毎日コーヒー＿＿飲みます。", "〜を〜ます", "", listOf("に", "を", "へ", "が"), 1, "を marks the direct object of 飲みます.", "प्रत्यक्ष कर्मासाठी を वापरतात."),
                QuizQuestion("fb_n5_3", JlptLevel.N5, "GRAMMAR", "Fill in the blank: 七時＿＿起きます。", "〜に (Time)", "", listOf("で", "を", "に", "の"), 2, "に marks a specific clock time.", "निश्चित वेळेसाठी に वापरतात."),
                QuizQuestion("fb_n5_4", JlptLevel.N5, "GRAMMAR", "Fill in the blank: 公園＿＿犬がいます。", "〜に〜います", "", listOf("で", "を", "に", "から"), 2, "に marks the location of existence.", "असण्याचे ठिकाण दाखवण्यासाठी に वापरतात."),
                QuizQuestion("fb_n5_5", JlptLevel.N5, "GRAMMAR", "Fill in the blank: 日本へ＿＿たいです。", "〜たいです", "", listOf("行く", "行き", "行って", "行った"), 1, "Attach たい to the masu-stem 行き.", "masu-stem (行き) ला たい जोडतात.")
            )
        } else {
            listOf(
                QuizQuestion("fb_n4_1", JlptLevel.N4, "GRAMMAR", "Fill in the blank: 漢字を書く＿＿ができます。", "〜ことができる", "", listOf("こと", "の", "ため", "よう"), 0, "Dictionary verb + ことができる means 'can'.", "क्षमता दाखवण्यासाठी ことができます वापरतात."),
                QuizQuestion("fb_n4_2", JlptLevel.N4, "GRAMMAR", "Fill in the blank: 京都へ＿＿ことがあります。", "〜たことがある", "", listOf("行く", "行き", "行った", "行って"), 2, "Use た-form before ことがあります.", "अनुभवासाठी た-रूप वापरतात."),
                QuizQuestion("fb_n4_3", JlptLevel.N4, "GRAMMAR", "Fill in the blank: 音楽を聴き＿＿勉強します。", "〜ながら", "", listOf("ながら", "ので", "ために", "てみる"), 0, "Use verb stem + ながら for simultaneous actions.", "एकाच वेळी दोन कृतींसाठी ながら वापरतात."),
                QuizQuestion("fb_n4_4", JlptLevel.N4, "GRAMMAR", "Fill in the blank: 静か＿＿ので、眠れます。", "〜ので", "", listOf("だ", "な", "に", "の"), 1, "Add な before ので for na-adjectives.", "な-विशेषणासोबत なので वापरतात."),
                QuizQuestion("fb_n4_5", JlptLevel.N4, "GRAMMAR", "Fill in the blank: 早く寝た＿＿がいいです。", "〜たほうがいい", "", listOf("ほう", "こと", "もの", "とき"), 0, "Verb た-form + ほうがいい gives advice.", "सल्ला देण्यासाठी ほうがいい वापरतात.")
            )
        }
    }

    fun buildSentenceFormation(level: JlptLevel): List<QuizQuestion> {
        return if (level == JlptLevel.N5) {
            listOf(
                QuizQuestion("sf_n5_1", JlptLevel.N5, "SENTENCE", "Arrange the tiles to say: 'I eat bread.'", "私はパンを食べます。", "", listOf("私はパンを食べます。"), 0, "Subject (私は) + Object (パンを) + Verb (食べます).", "मी ब्रेड खातो.", listOf("私は", "パンを", "食べます。")),
                QuizQuestion("sf_n5_2", JlptLevel.N5, "SENTENCE", "Arrange: 'I go to school at 8.'", "八時に学校へ行きます。", "", listOf("八時に学校へ行きます。"), 0, "Time (八時に) + Destination (学校へ) + Verb (行きます).", "मी आठ वाजता शाळेत जातो.", listOf("八時に", "学校へ", "行きます。")),
                QuizQuestion("sf_n5_3", JlptLevel.N5, "SENTENCE", "Arrange: 'Please speak slowly.'", "ゆっくり話してください。", "", listOf("ゆっくり話してください。"), 0, "Adverb (ゆっくり) + Te-form (話して) + ください.", "कृपया हळू बोला.", listOf("ゆっくり", "話して", "ください。"))
            )
        } else {
            listOf(
                QuizQuestion("sf_n4_1", JlptLevel.N4, "SENTENCE", "Arrange: 'I have climbed Mt. Fuji.'", "富士山に登ったことがあります。", "", listOf("富士山に登ったことがあります。"), 0, "Place (富士山に) + た-form (登った) + ことがあります。", "मी माउंट फुजी चढलो आहे.", listOf("富士山に", "登った", "ことが", "あります。")),
                QuizQuestion("sf_n4_2", JlptLevel.N4, "SENTENCE", "Arrange: 'I walk for my health.'", "健康のために毎日歩きます。", "", listOf("健康のために毎日歩きます。"), 0, "Purpose (健康のために) + Time (毎日) + Action (歩きます).", "मी आरोग्यासाठी दररोज चालतो.", listOf("健康のために", "毎日", "歩きます。")),
                QuizQuestion("sf_n4_3", JlptLevel.N4, "SENTENCE", "Arrange: 'I must study every day.'", "毎日勉強しなければなりません。", "", listOf("毎日勉強しなければなりません。"), 0, "Time + Verb-なければなりません.", "दररोज अभ्यास केलाच पाहिजे.", listOf("毎日", "勉強しなければ", "なりません。"))
            )
        }
    }

    fun buildTranslationMcqs(level: JlptLevel, count: Int = 6): List<QuizQuestion> {
        val pool = CurriculumCatalog.vocab(level)
        return pool.shuffled().take(count.coerceAtMost(pool.size)).map { item ->
            val distractors = pool.filter { it.id != item.id }.shuffled().take(3).map { it.marathi }
            val allOptions = (distractors + item.marathi).shuffled()
            QuizQuestion(
                id = "tr_${item.id}",
                level = level,
                section = "TRANSLATION",
                prompt = "Choose the Marathi meaning for:",
                japaneseText = "${item.kanji.ifBlank { item.hiragana }} (${item.english})",
                audioScript = item.hiragana,
                options = allOptions,
                answerIndex = allOptions.indexOf(item.marathi),
                explanationEn = "${item.hiragana} (${item.romaji}) → ${item.english}",
                explanationMr = "अचूक मराठी अर्थ: ${item.marathi}"
            )
        }
    }

    fun buildMockExam(level: JlptLevel): List<QuizQuestion> {
        val vocabPart = buildVocabMcqs(level, 4)
        val grammarPart = buildGrammarMcqs(level, 4)
        val readingPart = CurriculumCatalog.readings(level).flatMap { it.questions }.take(4)
        val listeningPart = CurriculumCatalog.listenings(level).flatMap { it.questions }.take(4)
        return vocabPart + grammarPart + readingPart + listeningPart
    }

    fun generateDailySeed(dateKey: String): Random = Random(dateKey.hashCode())
}
