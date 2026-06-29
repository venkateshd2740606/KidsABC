package com.kidsabc.engine

import com.kidsabc.domain.model.AlphabetEntry

object AlphabetBank {

    val all: List<AlphabetEntry> = listOf(
        entry('A', "Apple", "सेब", "ఆపిల్", "ஆப்பிள்", "🍎", listOf('B', 'E', 'O')),
        entry('B', "Ball", "गेंद", "బంతి", "பந்து", "⚽", listOf('D', 'P', 'R')),
        entry('C', "Cat", "बिल्ली", "పిల్లి", "பூனை", "🐱", listOf('K', 'S', 'T')),
        entry('D', "Dog", "कुत्ता", "కుక్క", "நாய்", "🐕", listOf('B', 'F', 'G')),
        entry('E', "Elephant", "हाथी", "ఏనుగు", "யானை", "🐘", listOf('A', 'I', 'L')),
        entry('F', "Fish", "मछली", "చేప", "மீன்", "🐟", listOf('P', 'S', 'T')),
        entry('G', "Grapes", "अंगूर", "ద్రాక్ష", "திராட்சை", "🍇", listOf('C', 'P', 'R')),
        entry('H', "House", "घर", "ఇల్లు", "வீடு", "🏠", listOf('M', 'R', 'S')),
        entry('I', "Ice cream", "आइसक्रीम", "ఐస్ క్రీమ్", "ஐஸ்க்ரீம்", "🍦", listOf('A', 'E', 'O')),
        entry('J', "Juice", "जूस", "జ్యూస్", "ஜூஸ்", "🧃", listOf('G', 'L', 'S')),
        entry('K', "Kite", "पतंग", "గాలిపటం", "பட்டம்", "🪁", listOf('C', 'P', 'T')),
        entry('L', "Lion", "शेर", "సింహం", "சிங்கம்", "🦁", listOf('B', 'N', 'T')),
        entry('M', "Moon", "चाँद", "చంద్రుడు", "சந்திரன்", "🌙", listOf('N', 'S', 'T')),
        entry('N', "Nest", "घोंसला", "గూడు", "கூடு", "🪺", listOf('M', 'R', 'T')),
        entry('O', "Orange", "संतरा", "నారింజ", "ஆரஞ்சு", "🍊", listOf('A', 'I', 'U')),
        entry('P', "Parrot", "तोता", "చిలుక", "கிளி", "🦜", listOf('B', 'R', 'T')),
        entry('Q', "Queen", "रानी", "రాణి", "ராணி", "👑", listOf('K', 'C', 'G')),
        entry('R', "Rabbit", "खरगोश", "కుందేలు", "முயல்", "🐰", listOf('D', 'P', 'T')),
        entry('S', "Sun", "सूरज", "సూర్యుడు", "சூரியன்", "☀️", listOf('M', 'T', 'C')),
        entry('T', "Tree", "पेड़", "చెట్టు", "மரம்", "🌳", listOf('F', 'R', 'S')),
        entry('U', "Umbrella", "छाता", "గొడుగు", "குடை", "☂️", listOf('A', 'O', 'I')),
        entry('V', "Van", "वैन", "వ్యాన్", "வான்", "🚐", listOf('B', 'C', 'T')),
        entry('W', "Water", "पानी", "నీరు", "நீர்", "💧", listOf('V', 'T', 'S')),
        entry('X', "Xylophone", "ज़ाइलोफोन", "జైలోఫోన్", "சைலோபோன்", "🎵", listOf('Z', 'S', 'C')),
        entry('Y', "Yak", "याक", "యాక్", "யாக்", "🐂", listOf('Z', 'X', 'T')),
        entry('Z', "Zebra", "ज़ेबरा", "జీబ్రా", "வரிக்குதிரை", "🦓", listOf('X', 'S', 'B'))
    )

    fun byIndex(index: Int): AlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: Char): AlphabetEntry? =
        all.firstOrNull { it.letter.equals(letter, ignoreCase = true) }

    private fun entry(
        letter: Char,
        englishWord: String,
        hindiWord: String,
        teluguWord: String,
        tamilWord: String,
        emoji: String,
        distractors: List<Char>
    ): AlphabetEntry = AlphabetEntry(
        letter = letter,
        englishWord = englishWord,
        hindiWord = hindiWord,
        teluguWord = teluguWord,
        tamilWord = tamilWord,
        emoji = emoji,
        quizDistractors = distractors
    )
}
