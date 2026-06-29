package com.kidsabc.engine

import com.kidsabc.domain.model.AlphabetEntry

object AlphabetBank {

    val all: List<AlphabetEntry> = listOf(
        entry('A', "Apple", "सेब", "ఆపిల్", "ஆப்பிள்", "ಸೇಬು", "ആപ്പിൾ", "🍎", listOf('B', 'E', 'O')),
        entry('B', "Ball", "गेंद", "బంతి", "பந்து", "ಬಾಲ್", "ബಾಲ്", "⚽", listOf('D', 'P', 'R')),
        entry('C', "Cat", "बिल्ली", "పిల్లి", "பூனை", "ಬೆಕ್ಕು", "പൂച്ച", "🐱", listOf('K', 'S', 'T')),
        entry('D', "Dog", "कुत्ता", "కుక్క", "நாய்", "ನಾಯಿ", "നായ്", "🐕", listOf('B', 'F', 'G')),
        entry('E', "Elephant", "हाथी", "ఏనుగు", "யானை", "ಆನೆ", "ആന", "🐘", listOf('A', 'I', 'L')),
        entry('F', "Fish", "मछली", "చేప", "மீன்", "ಮೀನು", "മീൻ", "🐟", listOf('P', 'S', 'T')),
        entry('G', "Grapes", "अंगूर", "ద్రాక్ష", "திராட்சை", "ದ್ರಾಕ್ಷಿ", "മുന്തിരി", "🍇", listOf('C', 'P', 'R')),
        entry('H', "House", "घर", "ఇల్లు", "வீடு", "ಮನೆ", "വീട്", "🏠", listOf('M', 'R', 'S')),
        entry('I', "Ice cream", "आइसक्रीम", "ఐస్ క్రీమ్", "ஐஸ்க்ரீம்", "ಐಸ್ ಕ್ರೀಮ್", "ഐസ് ക്രീം", "🍦", listOf('A', 'E', 'O')),
        entry('J', "Juice", "जूस", "జ్యూస్", "ஜூஸ்", "ಜ್ಯೂಸ್", "ജ്യൂസ്", "🧃", listOf('G', 'L', 'S')),
        entry('K', "Kite", "पतंग", "గాలిపటం", "பட்டம்", "ಗಾಳಿಪಟ", "പട്ടം", "🪁", listOf('C', 'P', 'T')),
        entry('L', "Lion", "शेर", "సింహం", "சிங்கம்", "ಸಿಂಹ", "പുലി", "🦁", listOf('B', 'N', 'T')),
        entry('M', "Moon", "चाँद", "చంద్రుడు", "சந்திரன்", "ಚಂದ್ರ", "ചന്ദ്രൻ", "🌙", listOf('N', 'S', 'T')),
        entry('N', "Nest", "घोंसला", "గూడు", "கூடு", "ಗೂಡು", "കൂട്", "🪺", listOf('M', 'R', 'T')),
        entry('O', "Orange", "संतरा", "నారింజ", "ஆரஞ்சு", "ಕಿತ್ತಳೆ", "ഓരഞ്ച്", "🍊", listOf('A', 'I', 'U')),
        entry('P', "Parrot", "तोता", "చిలుక", "கிளி", "ಗಿಳಿ", "തത്ത", "🦜", listOf('B', 'R', 'T')),
        entry('Q', "Queen", "रानी", "రాణి", "ராணி", "ರಾಣಿ", "രാജ്ഞി", "👑", listOf('K', 'C', 'G')),
        entry('R', "Rabbit", "खरगोश", "కుందేలు", "முயல்", "ಮುಳ್ಳು", "മുള്ളൻ", "🐰", listOf('D', 'P', 'T')),
        entry('S', "Sun", "सूरज", "సూర్యుడు", "சூரியன்", "ಸೂರ್ಯ", "സൂര്യൻ", "☀️", listOf('M', 'T', 'C')),
        entry('T', "Tree", "पेड़", "చెట్టు", "மரம்", "ಮರ", "മരം", "🌳", listOf('F', 'R', 'S')),
        entry('U', "Umbrella", "छाता", "గొడుగు", "குடை", "ಗಳಿಗೆ", "കുട", "☂️", listOf('A', 'O', 'I')),
        entry('V', "Van", "वैन", "వ్యాన్", "வான்", "ವ್ಯಾನ್", "വാൻ", "🚐", listOf('B', 'C', 'T')),
        entry('W', "Water", "पानी", "నీరు", "நீர்", "ನೀರು", "വെള്ളം", "💧", listOf('V', 'T', 'S')),
        entry('X', "Xylophone", "ज़ाइलोफोन", "జైలోఫోన్", "சைலோபோன்", "ಜೈಲೋಫೋನ್", "സൈലോഫോൺ", "🎵", listOf('Z', 'S', 'C')),
        entry('Y', "Yak", "याक", "యాక్", "யாக்", "ಯಾಕ್", "യാക്", "🐂", listOf('Z', 'X', 'T')),
        entry('Z', "Zebra", "ज़ेबरा", "జీబ్రా", "வரிக்குதிரை", "ವರೆಗೋ", "വരയ്ക്കുദിര", "🦓", listOf('X', 'S', 'B'))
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
        kannadaWord: String,
        malayalamWord: String,
        emoji: String,
        distractors: List<Char>
    ): AlphabetEntry = AlphabetEntry(
        letter = letter,
        englishWord = englishWord,
        hindiWord = hindiWord,
        teluguWord = teluguWord,
        tamilWord = tamilWord,
        kannadaWord = kannadaWord,
        malayalamWord = malayalamWord,
        emoji = emoji,
        quizDistractors = distractors
    )
}
