package com.example.data.catalog

import com.example.domain.model.AfricanLanguage
import com.example.domain.model.ToneGuideItem
import com.example.domain.model.ToneLevel
import com.example.domain.model.TtsRoutingProvider

object AfricanLanguagesCatalog {
    val allLanguages: List<AfricanLanguage> = listOf(
        AfricanLanguage(
            id = "ak",
            code = "ak",
            name = "Akan (Twi)",
            nativeName = "Akan Twi",
            family = "Niger-Congo • Kwa",
            scriptNote = "Latin script with open vowels ɛ (eh) and ɔ (aw) — distinct from e and o.",
            toneSystemNote = "Two-level terraced pitch system (High & Low). Honorifics like agya (father) & ɛna (mother) show elder respect.",
            isPhase1Core = true,
            routingProvider = TtsRoutingProvider.GHANA_NLP,
            primaryCountries = listOf("Ghana", "Côte d'Ivoire", "Togo"),
            sampleGreeting = "Maakye!",
            sampleTranslation = "Good morning!",
            specialCharacters = listOf("ɛ", "ɔ", "ŋ", "ky", "dw"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "ɛ",
                    title = "Open-mid 'eh' (as in 'bet')",
                    explanation = "Never pronounce 'ɛ' as 'ay'. Keep the mouth relaxed and open.",
                    examplePhrase = "Wo ho te sɛn?",
                    exampleMeaning = "How are you?",
                    tones = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH)
                ),
                ToneGuideItem(
                    symbol = "ɔ",
                    title = "Open-mid 'aw' (as in 'law')",
                    explanation = "Rounded back vowel distinct from closed 'o'.",
                    examplePhrase = "Ɔdɔ",
                    exampleMeaning = "Love",
                    tones = listOf(ToneLevel.LOW, ToneLevel.HIGH)
                ),
                ToneGuideItem(
                    symbol = "agya / ɛna",
                    title = "Elder Honorifics",
                    explanation = "Add 'agya' (elder man) or 'ɛna' (elder woman) after morning greetings to show respect.",
                    examplePhrase = "Maakye, agya",
                    exampleMeaning = "Good morning, elder / father",
                    tones = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH)
                )
            ),
            accentHexIndex = 0
        ),
        AfricanLanguage(
            id = "yo",
            code = "yo",
            name = "Yorùbá",
            nativeName = "Èdè Yorùbá",
            family = "Niger-Congo • Volta-Niger",
            scriptNote = "Latin script with under-dots (ẹ, ọ, ṣ) and tonal diacritics on every syllable.",
            toneSystemNote = "Three-tone system: High (acute ´ = mí), Mid (unmarked = mi), Low (grave ` = mì). Respect prefix Ẹ marks honorifics.",
            isPhase1Core = true,
            routingProvider = TtsRoutingProvider.REGIONAL_CURATED,
            primaryCountries = listOf("Nigeria", "Benin", "Togo"),
            sampleGreeting = "Ẹ káàárọ̀!",
            sampleTranslation = "Good morning! (respectful)",
            specialCharacters = listOf("ẹ", "ọ", "ṣ", "gb", "á / à"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "á (High)",
                    title = "High Tone — Do-Re-Mi 'Mi'",
                    explanation = "Acute accent raises pitch cleanly. Changing tone changes the word's meaning.",
                    examplePhrase = "Báwo ni?",
                    exampleMeaning = "How is it / How are you?",
                    tones = listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID)
                ),
                ToneGuideItem(
                    symbol = "a (Mid)",
                    title = "Mid Tone — Do-Re-Mi 'Re'",
                    explanation = "Unmarked vowels sit in a steady middle speaking register.",
                    examplePhrase = "Dáadáa ni",
                    exampleMeaning = "I am fine",
                    tones = listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID, ToneLevel.MID)
                ),
                ToneGuideItem(
                    symbol = "à (Low) & Ẹ",
                    title = "Low Tone 'Do' + Respect Ẹ",
                    explanation = "Grave accent drops pitch. Prefixing 'Ẹ' addresses elders or groups politely.",
                    examplePhrase = "Ẹ káàárọ̀",
                    exampleMeaning = "Good morning (respectful)",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 1
        ),
        AfricanLanguage(
            id = "sw",
            code = "sw",
            name = "Swahili",
            nativeName = "Kiswahili",
            family = "Niger-Congo • Bantu",
            scriptNote = "Pure phonetic Latin orthography — every written letter is sounded clearly.",
            toneSystemNote = "Non-tonal! Stress nearly always falls on the second-to-last (penultimate) syllable. Elder respect uses Shikamoo / Marahaba.",
            isPhase1Core = true,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("Tanzania", "Kenya", "Uganda", "Rwanda", "Burundi", "DR Congo", "Comoros", "Mozambique"),
            sampleGreeting = "Hujambo!",
            sampleTranslation = "Hello / How are you?",
            specialCharacters = listOf("ng'", "dh", "gh", "ny", "kh"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "a e i o u",
                    title = "Five Pure Vowels",
                    explanation = "Vowels never glide: a (ah), e (eh), i (ee), o (oh), u (oo).",
                    examplePhrase = "Habari gani?",
                    exampleMeaning = "What is the news?",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID)
                ),
                ToneGuideItem(
                    symbol = "Shikamoo",
                    title = "Elder Respect Call-and-Response",
                    explanation = "Younger speakers say 'Shikamoo' to elders; elders reply 'Marahaba'.",
                    examplePhrase = "Shikamoo — Marahaba",
                    exampleMeaning = "I respect you — I accept your respect",
                    tones = listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID)
                )
            ),
            accentHexIndex = 2
        ),
        AfricanLanguage(
            id = "ha",
            code = "ha",
            name = "Hausa",
            nativeName = "Harshen Hausa",
            family = "Afroasiatic • Chadic",
            scriptNote = "Boko Latin orthography with hooked implosives/ejectives (ɓ, ɗ, ƙ, 'y).",
            toneSystemNote = "Two primary tones (High & Low) plus vowel length distinction that shapes grammar.",
            isPhase1Core = true,
            routingProvider = TtsRoutingProvider.REGIONAL_CURATED,
            primaryCountries = listOf("Nigeria", "Niger", "Ghana", "Burkina Faso", "Chad", "Cameroon"),
            sampleGreeting = "Sannu!",
            sampleTranslation = "Hello!",
            specialCharacters = listOf("ɓ", "ɗ", "ƙ", "'y", "ts"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "ɓ / ɗ / ƙ",
                    title = "Hooked Consonants",
                    explanation = "Pronounced with a crisp glottal pop or inward breath (implosive).",
                    examplePhrase = "Ina kwana?",
                    exampleMeaning = "Good morning (How did you sleep?)",
                    tones = listOf(ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID)
                )
            ),
            accentHexIndex = 0
        ),
        AfricanLanguage(
            id = "zu",
            code = "zu",
            name = "isiZulu",
            nativeName = "isiZulu",
            family = "Niger-Congo • Nguni Bantu",
            scriptNote = "Latin script featuring three distinct click consonants: c (dental), q (palatal), x (lateral).",
            toneSystemNote = "Tonal language with penultimate vowel lengthening and Ubuntu-centered greetings ('Sawubona' = I see you).",
            isPhase1Core = true,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("South Africa", "Eswatini", "Zimbabwe", "Namibia"),
            sampleGreeting = "Sawubona!",
            sampleTranslation = "Hello! (I see you)",
            specialCharacters = listOf("c (click)", "q (click)", "x (click)", "hl", "ng"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "c / q / x",
                    title = "Nguni Click Consonants",
                    explanation = "'c' is like 'tsk' behind teeth; 'q' pops off the roof of the mouth; 'x' clicks at the side.",
                    examplePhrase = "Ngiyabonga",
                    exampleMeaning = "Thank you",
                    tones = listOf(ToneLevel.LOW, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 2
        ),
        AfricanLanguage(
            id = "am",
            code = "am",
            name = "Amharic",
            nativeName = "አማርኛ (Amarəñña)",
            family = "Afroasiatic • Semitic",
            scriptNote = "Written in Ge'ez Fidäl (ፊደል), an indigenous African abugida where each glyph pairs consonant + vowel.",
            toneSystemNote = "Non-tonal with consonant gemination (doubling) and ejective consonants (t', k', ch').",
            isPhase1Core = true,
            routingProvider = TtsRoutingProvider.REGIONAL_CURATED,
            primaryCountries = listOf("Ethiopia", "Eritrea", "Sudan"),
            sampleGreeting = "ሰላም! (Selam!)",
            sampleTranslation = "Peace / Hello!",
            specialCharacters = listOf("ሰ", "ላ", "ም", "እ", "አ"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "ፊደል (Fidäl)",
                    title = "Syllabic Consonant-Vowel Script",
                    explanation = "Each base character transforms systematically across 7 vowel orders.",
                    examplePhrase = "ሰላም ነው? (Selam new?)",
                    exampleMeaning = "Is it peace? / How are you?",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID)
                )
            ),
            accentHexIndex = 1
        ),
        AfricanLanguage(
            id = "ln",
            code = "ln",
            name = "Lingala",
            nativeName = "Lingála",
            family = "Niger-Congo • Bantu",
            scriptNote = "Latin script using open vowels ɛ and ɔ plus High/Low tonal distinctions.",
            toneSystemNote = "Musical two-tone language famous across Congolese rumba and Central African commerce.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("DR Congo", "Republic of the Congo", "Central African Republic", "Gabon", "Angola"),
            sampleGreeting = "Mbɔ́tɛ!",
            sampleTranslation = "Hello!",
            specialCharacters = listOf("ɛ", "ɔ", "mb", "ng", "nz"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "Mbɔ́tɛ",
                    title = "Open 'ɔ' + High Tone",
                    explanation = "A crisp nasalized 'mb' followed by open 'aw' on a rising high tone.",
                    examplePhrase = "Mbɔ́tɛ na yɔ̌",
                    exampleMeaning = "Hello to you",
                    tones = listOf(ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.MID, ToneLevel.HIGH)
                )
            ),
            accentHexIndex = 0
        ),
        AfricanLanguage(
            id = "ar",
            code = "ar",
            name = "Arabic",
            nativeName = "العربية",
            family = "Afroasiatic • Semitic",
            scriptNote = "Right-to-left Arabic script accompanied by Latin phonetic transcription for beginners.",
            toneSystemNote = "Stress-timed with emphatic pharyngeal consonants and warm universal greetings across North & Sahel Africa.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.BASELINE_TTS,
            primaryCountries = listOf("Egypt", "Morocco", "Algeria", "Tunisia", "Libya", "Sudan", "Mauritania", "Chad", "Comoros", "Djibouti", "Somalia", "Eritrea", "South Sudan"),
            sampleGreeting = "السلام عليكم (As-salāmu ʿalaykum)",
            sampleTranslation = "Peace be upon you",
            specialCharacters = listOf("ع", "ح", "خ", "ق", "غ"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "ع (ʿAyn)",
                    title = "Voiced Pharyngeal",
                    explanation = "Resonates gently from deep in the throat in words like 'ʿalaykum'.",
                    examplePhrase = "مرحبا (Marḥaban)",
                    exampleMeaning = "Welcome / Hello",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 2
        ),
        AfricanLanguage(
            id = "wo",
            code = "wo",
            name = "Wolof",
            nativeName = "Wolof",
            family = "Niger-Congo • Senegambian",
            scriptNote = "Latin script using ë (schwa), ñ, and ŋ plus doubled vowels for length.",
            toneSystemNote = "Non-tonal! Meaning changes through vowel length (short vs long) and doubled consonants.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.REGIONAL_CURATED,
            primaryCountries = listOf("Senegal", "The Gambia", "Mauritania", "Mali", "Guinea"),
            sampleGreeting = "Nanga def?",
            sampleTranslation = "How are you?",
            specialCharacters = listOf("ë", "ñ", "ŋ", "à", "é"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "ë / ŋ",
                    title = "Central 'uh' & Velar 'ng'",
                    explanation = "'ë' sounds like the 'u' in 'but'; 'ŋ' is the 'ng' in 'sing' at the start of a word.",
                    examplePhrase = "Jërëjëf",
                    exampleMeaning = "Thank you",
                    tones = listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH)
                )
            ),
            accentHexIndex = 1
        ),
        AfricanLanguage(
            id = "so",
            code = "so",
            name = "Somali",
            nativeName = "Af-Soomaali",
            family = "Afroasiatic • Cushitic",
            scriptNote = "Latin script where 'c' represents voiced pharyngeal [ʕ] and 'x' represents voiceless [ħ].",
            toneSystemNote = "Pitch-accent system distinguishing masculine/feminine nouns and plural forms by tone.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("Somalia", "Djibouti", "Ethiopia", "Kenya"),
            sampleGreeting = "Iska warran!",
            sampleTranslation = "How are you? (Tell me the news)",
            specialCharacters = listOf("c (ʿayn)", "x (ħ)", "kh", "dh", "q"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "c / x",
                    title = "Somali Orthography Keys",
                    explanation = "'c' is a deep voiced throat sound (like 'Calaykum'); 'x' is a breathy 'h' (like 'Xamar').",
                    examplePhrase = "Mahadsanid",
                    exampleMeaning = "Thank you",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 2
        ),
        AfricanLanguage(
            id = "om",
            code = "om",
            name = "Oromo",
            nativeName = "Afaan Oromoo",
            family = "Afroasiatic • Cushitic",
            scriptNote = "Qubee Latin alphabet using doubled vowels (aa, ee) and consonant digraphs (dh, ny, ph).",
            toneSystemNote = "Pitch-accent and vowel length contrast meaningfully across East Africa's most spoken Cushitic language.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.REGIONAL_CURATED,
            primaryCountries = listOf("Ethiopia", "Kenya"),
            sampleGreeting = "Akkam jirta?",
            sampleTranslation = "How are you?",
            specialCharacters = listOf("dh", "ny", "ph", "ch", "sh"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "aa / ee",
                    title = "Doubled Long Vowels",
                    explanation = "Hold doubled vowels twice as long as single vowels for natural rhythm.",
                    examplePhrase = "Galatoomi",
                    exampleMeaning = "Thank you",
                    tones = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID)
                )
            ),
            accentHexIndex = 0
        ),
        AfricanLanguage(
            id = "ff",
            code = "ff",
            name = "Fulfulde / Pulaar",
            nativeName = "Fulfulde • Pulaar",
            family = "Niger-Congo • Atlantic",
            scriptNote = "Pan-Sahelian Latin orthography using implosives ɓ, ɗ, ƴ and nasal ŋ, ñ.",
            toneSystemNote = "Non-tonal with rich noun classes and consonant mutations across 15+ West & Central African nations.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.REGIONAL_CURATED,
            primaryCountries = listOf("Nigeria", "Senegal", "Guinea", "Mali", "Burkina Faso", "Niger", "Cameroon", "Chad", "The Gambia", "Mauritania"),
            sampleGreeting = "Jam waali?",
            sampleTranslation = "Did you sleep in peace? (Good morning)",
            specialCharacters = listOf("ɓ", "ɗ", "ƴ", "ŋ", "ñ"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "Jam",
                    title = "Peace at the Heart of Greeting",
                    explanation = "Nearly all Pulaar/Fulfulde greetings revolve around 'Jam' (peace).",
                    examplePhrase = "Jam tan!",
                    exampleMeaning = "Peace only! (I am well)",
                    tones = listOf(ToneLevel.HIGH, ToneLevel.MID)
                )
            ),
            accentHexIndex = 1
        ),
        AfricanLanguage(
            id = "ny",
            code = "ny",
            name = "Chichewa / Nyanja",
            nativeName = "Chichewa • ChiNyanja",
            family = "Niger-Congo • Bantu",
            scriptNote = "Phonetic Latin script with clear open vowels and aspirated consonants (ph, th, kh).",
            toneSystemNote = "Two-tone system (High & Low) that distinguishes tense and meaning across Malawi and Zambia.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("Malawi", "Zambia", "Mozambique", "Angola"),
            sampleGreeting = "Muli bwanji?",
            sampleTranslation = "How are you?",
            specialCharacters = listOf("ng'", "ph", "th", "kh", "dz"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "bwanji",
                    title = "Gracious Question Melody",
                    explanation = "Rising tone on 'bwa-' followed by gentle fall on '-nji'.",
                    examplePhrase = "Ndili bwino",
                    exampleMeaning = "I am fine",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 2
        ),
        AfricanLanguage(
            id = "sn",
            code = "sn",
            name = "ChiShona",
            nativeName = "ChiShona",
            family = "Niger-Congo • Bantu",
            scriptNote = "Latin script famous for whistled sibilants (sv, zv) and breathy 'mh', 'nh'.",
            toneSystemNote = "High and Low tonal contrasts paired with respectful plural forms when greeting elders.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("Zimbabwe", "Mozambique"),
            sampleGreeting = "Makadii?",
            sampleTranslation = "How are you?",
            specialCharacters = listOf("sv", "zv", "bh", "vh", "nh"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "Makadii",
                    title = "Plural Respect Form",
                    explanation = "Uses the plural 'Ma-' even for one person to show warmth and respect.",
                    examplePhrase = "Ndiripo, makadiiwo?",
                    exampleMeaning = "I am well, and how are you?",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 0
        ),
        AfricanLanguage(
            id = "tn",
            code = "tn",
            name = "Setswana / Sesotho",
            nativeName = "Setswana • Sesotho",
            family = "Niger-Congo • Sotho-Tswana",
            scriptNote = "Phonetic Latin script using 'tlh', 'kg', and 'tsh' consonant clusters.",
            toneSystemNote = "High/Low tonal contrasts; greetings invoke rain ('Pula!') and peace ('Kgotso!').",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("Botswana", "South Africa", "Lesotho", "Namibia"),
            sampleGreeting = "Dumela!",
            sampleTranslation = "Hello!",
            specialCharacters = listOf("tlh", "kg", "tsh", "ny", "ng"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "Dumela",
                    title = "Agreeing in Goodwill",
                    explanation = "Literally means 'I agree with you / I greet you with peace'. Add 'rra' (sir) or 'mma' (ma'am).",
                    examplePhrase = "O kae?",
                    exampleMeaning = "How are you?",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 1
        ),
        AfricanLanguage(
            id = "rw",
            code = "rw",
            name = "Kinyarwanda / Kirundi",
            nativeName = "Ikinyarwanda • Ikirundi",
            family = "Niger-Congo • Great Lakes Bantu",
            scriptNote = "Phonetic Latin orthography with soft palatal clusters ('by', 'jy', 'shy', 'cy').",
            toneSystemNote = "High/Low tone and vowel length carry grammatical precision across Rwanda & Burundi.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.PAN_AFRICAN_TTS,
            primaryCountries = listOf("Rwanda", "Burundi", "Uganda"),
            sampleGreeting = "Muraho!",
            sampleTranslation = "Hello!",
            specialCharacters = listOf("cy", "jy", "shy", "by", "rw"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "Muraho",
                    title = "Wishing Continued Life",
                    explanation = "Comes from '-riho' (to exist/be alive), celebrating someone's presence.",
                    examplePhrase = "Amakuru?",
                    exampleMeaning = "What's the news? / How are you?",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 2
        ),
        AfricanLanguage(
            id = "mg",
            code = "mg",
            name = "Malagasy",
            nativeName = "Fiteny Malagasy",
            family = "Austronesian • Barito",
            scriptNote = "Latin script without c, q, u, w, x; final '-a', '-ka', '-tra' are whispered softly.",
            toneSystemNote = "Non-tonal; primary stress sits near the start/penult with delicate whispered final vowels.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.BASELINE_TTS,
            primaryCountries = listOf("Madagascar"),
            sampleGreeting = "Salama!",
            sampleTranslation = "Hello / Peace!",
            specialCharacters = listOf("ts", "tr", "dr", "mp", "nt"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "-tra / -ka",
                    title = "Whispered Final Syllables",
                    explanation = "In 'Misaotra' (Thank you), the final '-tra' is softly devoiced.",
                    examplePhrase = "Manao ahoana!",
                    exampleMeaning = "How are you?",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 0
        ),
        AfricanLanguage(
            id = "kea",
            code = "kea",
            name = "African Creoles (Kriolu / Krio)",
            nativeName = "Kriolu • Krio • Seselwa",
            family = "Atlantic & Indian Ocean Creoles",
            scriptNote = "ALUPEC phonetic alphabet in Cabo Verde & Guinea-Bissau; phonetic English/French-rooted Creoles.",
            toneSystemNote = "Non-tonal rhythmic stress; blends West African syntax with maritime trade vocabulary.",
            isPhase1Core = false,
            routingProvider = TtsRoutingProvider.BASELINE_TTS,
            primaryCountries = listOf("Cabo Verde", "Guinea-Bissau", "Sierra Leone", "Liberia", "Mauritius", "Seychelles", "São Tomé and Príncipe", "Equatorial Guinea"),
            sampleGreeting = "Modi ki bu sta?",
            sampleTranslation = "How are you?",
            specialCharacters = listOf("dj", "tx", "nh", "lh", "ñ"),
            toneGuide = listOf(
                ToneGuideItem(
                    symbol = "tx / dj",
                    title = "Crisp Palatal Sounds",
                    explanation = "'tx' sounds like 'ch' in 'church'; 'dj' sounds like 'j' in 'joy'.",
                    examplePhrase = "Obrigadu",
                    exampleMeaning = "Thank you",
                    tones = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW)
                )
            ),
            accentHexIndex = 1
        )
    )

    fun getLanguageById(id: String): AfricanLanguage {
        return allLanguages.firstOrNull { it.id == id } ?: allLanguages.first()
    }
}
