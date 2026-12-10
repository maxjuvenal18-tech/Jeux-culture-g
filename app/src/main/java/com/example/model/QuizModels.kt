package com.example.model

enum class QuizCategory(
    val displayName: String,
    val shortName: String,
    val storageKey: String
) {
    ALL("Toutes", "Toutes", "all"),
    HISTORY("Histoire", "Histoire", "history"),
    GEOGRAPHY("Géographie", "Géographie", "geography"),
    SCIENCE("Sciences", "Sciences", "science"),
    ARTS("Arts & Littérature", "Arts & Litt.", "arts"),
    SPORT("Sport", "Sport", "sport"),
    AFRICA_WORLD("Culture Africaine & Mondiale", "Afrique & Monde", "africa_world");

    companion object {
        val playableCategories: List<QuizCategory> = entries
    }
}

enum class Difficulty(val displayName: String) {
    EASY("Facile"),
    MEDIUM("Moyen"),
    HARD("Difficile")
}

data class QuizQuestion(
    val id: Int,
    val category: QuizCategory,
    val difficulty: Difficulty,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
) {
    val correctAnswerText: String
        get() = options[correctIndex]

    fun withShuffledOptions(random: kotlin.random.Random = kotlin.random.Random.Default): QuizQuestion {
        val correctText = options[correctIndex]
        val shuffled = options.shuffled(random)
        val newCorrectIndex = shuffled.indexOf(correctText)
        return copy(options = shuffled, correctIndex = newCorrectIndex)
    }
}

data class AnsweredQuestionRecord(
    val question: QuizQuestion,
    val selectedIndex: Int?,
    val isCorrect: Boolean,
    val pointsEarned: Int,
    val speedBonusEarned: Int,
    val remainingSeconds: Int
)

data class QuizAppreciation(
    val title: String,
    val message: String
)

fun appreciationForScore(correctCount: Int, totalCount: Int): QuizAppreciation {
    val percentage = if (totalCount == 0) 0 else (correctCount * 100) / totalCount
    return when {
        percentage >= 90 -> QuizAppreciation(
            title = "Maître de la Culture !",
            message = "Une performance remarquable, vos connaissances sont impressionnantes."
        )
        percentage >= 70 -> QuizAppreciation(
            title = "Brillant Esprit !",
            message = "Très beau parcours avec une belle réactivité face au chronomètre."
        )
        percentage >= 50 -> QuizAppreciation(
            title = "Bel Effort !",
            message = "De solides bases et quelques découvertes à retenir pour la suite."
        )
        else -> QuizAppreciation(
            title = "Curieux en Devenir !",
            message = "Chaque partie enrichit votre culture générale. Retentez votre chance !"
        )
    }
}
