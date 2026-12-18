package com.example.data.model

enum class JlptLevel(val label: String, val subtitle: String, val japanese: String) {
    N5("N5", "Beginner Path", "入門・基礎"),
    N4("N4", "Elementary Path", "初級・応用");

    companion object {
        fun fromRaw(raw: String?): JlptLevel =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: N5
    }
}

enum class ItemType {
    VOCAB, KANJI, GRAMMAR, READING, LISTENING;

    companion object {
        fun fromRaw(raw: String?): ItemType =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: VOCAB
    }
}

enum class ThemeMode(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark");

    companion object {
        fun fromRaw(raw: String?): ThemeMode =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: SYSTEM
    }
}

enum class TutorMode(val label: String, val shortHint: String, val promptPrefix: String) {
    CHAT("Ask Sensei", "Ask anything about Japanese", ""),
    EXPLAIN_GRAMMAR("Grammar", "Explain a pattern simply", "Explain this Japanese grammar pattern clearly with structure, common mistakes, examples, and Marathi translation: "),
    CORRECT_SENTENCE("Correct Me", "Fix my Japanese sentence", "Check and correct this Japanese sentence. Show the corrected version, explain each change simply, and give English & Marathi translations: "),
    KAIWA("Kaiwa", "Practice dialogue roleplay", "Start or continue a polite Japanese Kaiwa conversation appropriate for my JLPT level. Reply in Japanese with furigana/romaji, English, and Marathi meaning: "),
    EXPLAIN_KANJI("Kanji Help", "Breakdown a Kanji", "Explain this Kanji with English & Marathi meanings, Onyomi, Kunyomi, radical/mnemonic memory aid, and 3 common words: "),
    MARATHI_TRANSLATE("Marathi", "Translate to Marathi", "Translate this Japanese text naturally into both Marathi and English, highlighting key vocabulary: "),
    QUIZ_GEN("Quiz Me", "Generate practice questions", "Generate 3 multiple-choice practice questions (with answer key & brief explanation in English and Marathi) for my JLPT level on: ");

    companion object {
        fun fromRaw(raw: String?): TutorMode =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: CHAT
    }
}

data class VocabItem(
    val id: String,
    val level: JlptLevel,
    val category: String,
    val kanji: String,
    val hiragana: String,
    val katakana: String = "",
    val romaji: String,
    val english: String,
    val marathi: String,
    val exampleJp: String,
    val exampleRomaji: String,
    val exampleEn: String,
    val exampleMr: String
)

data class StrokeSegment(
    val points: List<Pair<Float, Float>>
)

data class KanjiItem(
    val id: String,
    val level: JlptLevel,
    val character: String,
    val english: String,
    val marathi: String,
    val onyomi: String,
    val kunyomi: String,
    val strokeCount: Int,
    val mnemonic: String,
    val examples: List<String>,
    val strokes: List<StrokeSegment>
)

data class GrammarExample(
    val jp: String,
    val romaji: String,
    val en: String,
    val mr: String
)

data class GrammarItem(
    val id: String,
    val level: JlptLevel,
    val pattern: String,
    val romajiTitle: String,
    val structure: String,
    val meaningEn: String,
    val meaningMr: String,
    val explanation: String,
    val marathiExplanation: String,
    val commonMistake: String,
    val examples: List<GrammarExample>,
    val quizQuestion: String,
    val quizOptions: List<String>,
    val quizAnswerIndex: Int
)

data class QuizQuestion(
    val id: String,
    val level: JlptLevel,
    val section: String, // "VOCAB", "KANJI", "GRAMMAR", "READING", "LISTENING", "SENTENCE", "TRANSLATION"
    val prompt: String,
    val japaneseText: String = "",
    val audioScript: String = "",
    val options: List<String>,
    val answerIndex: Int,
    val explanationEn: String,
    val explanationMr: String = "",
    val sentenceTokens: List<String> = emptyList()
)

data class ReadingPassage(
    val id: String,
    val level: JlptLevel,
    val titleJp: String,
    val titleEn: String,
    val titleMr: String,
    val japaneseBody: String,
    val englishTranslation: String,
    val marathiTranslation: String,
    val questions: List<QuizQuestion>
)

data class ListeningLesson(
    val id: String,
    val level: JlptLevel,
    val title: String,
    val titleMr: String,
    val scenario: String,
    val speakers: String,
    val japaneseScript: String,
    val englishScript: String,
    val marathiScript: String,
    val questions: List<QuizQuestion>
)
