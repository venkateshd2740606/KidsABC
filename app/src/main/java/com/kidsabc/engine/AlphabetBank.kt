package com.kidsabc.engine

import com.kidsabc.domain.model.AlphabetEntry

object AlphabetBank {

    val all: List<AlphabetEntry> = listOf(
        entry('A', "Apple", "सेब", "🍎", listOf('B', 'E', 'O')),
        entry('B', "Ball", "गेंद", "⚽", listOf('D', 'P', 'R')),
        entry('C', "Cat", "बिल्ली", "🐱", listOf('K', 'S', 'T')),
        entry('D', "Dog", "कुत्ता", "🐕", listOf('B', 'F', 'G')),
        entry('E', "Elephant", "हाथी", "🐘", listOf('A', 'I', 'L')),
        entry('F', "Fish", "मछली", "🐟", listOf('P', 'S', 'T')),
        entry('G', "Grapes", "अंगूर", "🍇", listOf('C', 'P', 'R')),
        entry('H', "House", "घर", "🏠", listOf('M', 'R', 'S')),
        entry('I', "Ice cream", "आइसक्रीम", "🍦", listOf('A', 'E', 'O')),
        entry('J', "Juice", "जूस", "🧃", listOf('G', 'L', 'S')),
        entry('K', "Kite", "पतंग", "🪁", listOf('C', 'P', 'T')),
        entry('L', "Lion", "शेर", "🦁", listOf('B', 'N', 'T')),
        entry('M', "Moon", "चाँद", "🌙", listOf('N', 'S', 'T')),
        entry('N', "Nest", "घोंसला", "🪺", listOf('M', 'R', 'T')),
        entry('O', "Orange", "संतरा", "🍊", listOf('A', 'I', 'U')),
        entry('P', "Parrot", "तोता", "🦜", listOf('B', 'R', 'T')),
        entry('Q', "Queen", "रानी", "👑", listOf('K', 'C', 'G')),
        entry('R', "Rabbit", "खरगोश", "🐰", listOf('D', 'P', 'T')),
        entry('S', "Sun", "सूरज", "☀️", listOf('M', 'T', 'C')),
        entry('T', "Tree", "पेड़", "🌳", listOf('F', 'R', 'S')),
        entry('U', "Umbrella", "छाता", "☂️", listOf('A', 'O', 'I')),
        entry('V', "Van", "वैन", "🚐", listOf('B', 'C', 'T')),
        entry('W', "Water", "पानी", "💧", listOf('V', 'T', 'S')),
        entry('X', "Xylophone", "ज़ाइलोफोन", "🎵", listOf('Z', 'S', 'C')),
        entry('Y', "Yak", "याक", "🐂", listOf('Z', 'X', 'T')),
        entry('Z', "Zebra", "ज़ेबरा", "🦓", listOf('X', 'S', 'B'))
    )

    fun byIndex(index: Int): AlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: Char): AlphabetEntry? =
        all.firstOrNull { it.letter.equals(letter, ignoreCase = true) }

    private fun entry(
        letter: Char,
        englishWord: String,
        hindiWord: String,
        emoji: String,
        distractors: List<Char>
    ): AlphabetEntry = AlphabetEntry(
        letter = letter,
        englishWord = englishWord,
        hindiWord = hindiWord,
        emoji = emoji,
        quizDistractors = distractors
    )
}
