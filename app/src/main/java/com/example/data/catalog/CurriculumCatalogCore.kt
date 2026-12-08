package com.example.data.catalog

import com.example.domain.model.CurriculumModule
import com.example.domain.model.Exercise
import com.example.domain.model.ExerciseType
import com.example.domain.model.Lesson
import com.example.domain.model.PhraseItem
import com.example.domain.model.ToneLevel

object CurriculumCatalogCore {

    fun buildCoreModules(): List<CurriculumModule> = listOf(
        // ==================== AKAN (TWI) — GHANA ====================
        CurriculumModule(
            id = "mod_ak_1",
            languageId = "ak",
            orderIndex = 1,
            title = "Module 1: Greetings & Introductions",
            description = "Master morning greetings, elder honorifics (agya / ɛna), and sharing your name in Twi.",
            topicTag = "Greetings",
            lessons = listOf(
                Lesson(
                    id = "les_ak_1_1",
                    moduleId = "mod_ak_1",
                    languageId = "ak",
                    orderIndex = 1,
                    title = "Morning Greetings & Respect",
                    subtitle = "Maakye, Maaha, and elder honorifics",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_ak_1",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen to the Twi morning greeting and choose its meaning.",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_001",
                                languageId = "ak",
                                nativeText = "Mema wo akye / Maakye",
                                phoneticGuide = "meh-MAH woh ah-CHEH / mah-CHEH",
                                englishMeaning = "Good morning",
                                literalBreakdown = "Me-ma wo akye = I give you morning",
                                culturalNote = "Reply 'Yaa agya' (to a father/elder man) or 'Yaa ɛna' (to a mother/elder woman) to show warm Akan respect.",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH),
                                audioFileName = "ak_gh_twi_greetings_001.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("Good morning", "Good night", "Thank you", "What is your name?"),
                            correctOption = "Good morning",
                            hint = "Used from sunrise until around noon across Ghana."
                        ),
                        Exercise(
                            id = "ex_ak_2",
                            type = ExerciseType.TRANSLATE,
                            prompt = "How do you ask someone 'How are you?' in Akan Twi?",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_002",
                                languageId = "ak",
                                nativeText = "Wo ho te sɛn?",
                                phoneticGuide = "woh hoh teh sen",
                                englishMeaning = "How are you?",
                                literalBreakdown = "Wo ho (your body/self) + te sɛn (feels how?)",
                                culturalNote = "Notice the open 'ɛ' vowel in 'sɛn' — pronounced like 'eh' in 'bet', never 'ay'.",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH),
                                audioFileName = "ak_gh_twi_greetings_002.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("Wo ho te sɛn?", "Me ho yɛ", "Me din de Kwame", "Meda wo ase"),
                            correctOption = "Wo ho te sɛn?",
                            hint = "Literally asks how your body/being feels ('te sɛn')."
                        ),
                        Exercise(
                            id = "ex_ak_3",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Practice saying 'I am fine' with steady Twi pitch.",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_003",
                                languageId = "ak",
                                nativeText = "Me ho yɛ",
                                phoneticGuide = "meh hoh yeh",
                                englishMeaning = "I am fine",
                                literalBreakdown = "Me ho (my body/self) + yɛ (is good)",
                                culturalNote = "Often followed by 'Na wo nso ɛ?' ('And how about you?').",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.HIGH),
                                audioFileName = "ak_gh_twi_greetings_003.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("I am fine", "Good afternoon", "See you soon"),
                            correctOption = "I am fine",
                            hint = "Keep 'yɛ' crisp and open at the end."
                        )
                    )
                ),
                Lesson(
                    id = "les_ak_1_2",
                    moduleId = "mod_ak_1",
                    languageId = "ak",
                    orderIndex = 2,
                    title = "Sharing Names & Welcome",
                    subtitle = "Wo din de sɛn? & Akwaaba",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_ak_4",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and match the Twi question for asking someone's name.",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_004",
                                languageId = "ak",
                                nativeText = "Wo din de sɛn?",
                                phoneticGuide = "woh din deh sen",
                                englishMeaning = "What is your name?",
                                literalBreakdown = "Wo din (your name) + de sɛn (is called what?)",
                                culturalNote = "In Akan tradition, children also carry day-names based on the weekday of birth (e.g., Kwame = Saturday-born boy).",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.HIGH),
                                audioFileName = "ak_gh_twi_greetings_004.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("What is your name?", "Where are you going?", "How much is this?", "Good evening"),
                            correctOption = "What is your name?",
                            hint = "'Din' means name."
                        ),
                        Exercise(
                            id = "ex_ak_5",
                            type = ExerciseType.TRANSLATE,
                            prompt = "Translate: 'My name is Kwame'",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_005",
                                languageId = "ak",
                                nativeText = "Me din de Kwame",
                                phoneticGuide = "meh din deh KWAH-meh",
                                englishMeaning = "My name is Kwame",
                                literalBreakdown = "Me din (my name) + de (is called) + Kwame",
                                culturalNote = "Swap 'Me' (my) for 'Wo' (your) to switch between statement and question.",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "ak_gh_twi_greetings_005.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("Me din de Kwame", "Wo din de sɛn?", "Akwaaba, Kwame", "Yaa agya"),
                            correctOption = "Me din de Kwame",
                            hint = "Starts with 'Me din de...'."
                        ),
                        Exercise(
                            id = "ex_ak_6",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Say the iconic Ghanaian greeting of welcome!",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_006",
                                languageId = "ak",
                                nativeText = "Akwaaba!",
                                phoneticGuide = "ah-KWAH-bah",
                                englishMeaning = "Welcome!",
                                literalBreakdown = "A-kwaa-ba = Welcome upon arrival",
                                culturalNote = "Visitors are traditionally offered cool water first before business begins.",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "ak_gh_twi_greetings_006.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("Welcome!", "Goodbye", "Excuse me"),
                            correctOption = "Welcome!",
                            hint = "Emphasize the middle syllable '-kwaa-'."
                        )
                    )
                )
            )
        ),
        CurriculumModule(
            id = "mod_ak_2",
            languageId = "ak",
            orderIndex = 2,
            title = "Module 2: Politeness & Market Basics",
            description = "Express gratitude, polite requests, and everyday market phrases in Twi.",
            topicTag = "Politeness",
            lessons = listOf(
                Lesson(
                    id = "les_ak_2_1",
                    moduleId = "mod_ak_2",
                    languageId = "ak",
                    orderIndex = 1,
                    title = "Thank You & Excuse Me",
                    subtitle = "Meda wo ase & Mepa wo kyɛw",
                    estimatedMinutes = 3,
                    xpReward = 30,
                    exercises = listOf(
                        Exercise(
                            id = "ex_ak_7",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Hear the Twi expression of gratitude and select its meaning.",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_007",
                                languageId = "ak",
                                nativeText = "Meda wo ase",
                                phoneticGuide = "meh-DAH woh ah-SEH",
                                englishMeaning = "Thank you",
                                literalBreakdown = "Me-da wo ase = I lie down beneath you (deep gratitude)",
                                culturalNote = "Often spoken quickly as 'Medaase'. Adding 'papaapa' means 'Thank you very much'.",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.HIGH),
                                audioFileName = "ak_gh_twi_politeness_007.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("Thank you", "Good afternoon", "Please wait", "I am leaving"),
                            correctOption = "Thank you",
                            hint = "Used after receiving help, gifts, or hospitality."
                        ),
                        Exercise(
                            id = "ex_ak_8",
                            type = ExerciseType.TRANSLATE,
                            prompt = "How do you say 'Please / Excuse me' in Twi?",
                            targetPhrase = PhraseItem(
                                id = "phr_ak_008",
                                languageId = "ak",
                                nativeText = "Mepa wo kyɛw",
                                phoneticGuide = "meh-PAH woh CHEH-oo",
                                englishMeaning = "Please / Excuse me",
                                literalBreakdown = "Me-pa wo kyɛw = I remove my hat to you",
                                culturalNote = "One of the most important politeness phrases in Ghana — literally removing one's hat in respect.",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.LOW),
                                audioFileName = "ak_gh_twi_politeness_008.wav",
                                dialectTag = "Asante Twi"
                            ),
                            options = listOf("Mepa wo kyɛw", "Meda wo ase", "Sɛn ni?", "Yoo, medaase"),
                            correctOption = "Mepa wo kyɛw",
                            hint = "Involves 'kyɛw' (hat)."
                        )
                    )
                )
            )
        ),

        // ==================== YORÙBÁ — NIGERIA / BENIN / TOGO ====================
        CurriculumModule(
            id = "mod_yo_1",
            languageId = "yo",
            orderIndex = 1,
            title = "Module 1: Greetings & Tones",
            description = "Learn the respect prefix Ẹ and the three-tone system (High, Mid, Low) in Yorùbá.",
            topicTag = "Greetings",
            lessons = listOf(
                Lesson(
                    id = "les_yo_1_1",
                    moduleId = "mod_yo_1",
                    languageId = "yo",
                    orderIndex = 1,
                    title = "Respectful Greetings",
                    subtitle = "Ẹ káàárọ̀, Báwo ni?, and Dáadáa ni",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_yo_1",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen to the Yorùbá tone melody and pick the correct greeting.",
                            targetPhrase = PhraseItem(
                                id = "phr_yo_001",
                                languageId = "yo",
                                nativeText = "Ẹ káàárọ̀",
                                phoneticGuide = "eh KAH-ah-roh",
                                englishMeaning = "Good morning (respectful)",
                                literalBreakdown = "Ẹ (respect prefix) + ká (greet) + àárọ̀ (morning)",
                                culturalNote = "The 'Ẹ' prefix shows respect to elders or groups. Young men traditionally prostrate (dọ̀bálẹ̀) and young women kneel (kúnlẹ̀).",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "yo_ng_std_greetings_001.wav",
                                dialectTag = "Standard Yorùbá"
                            ),
                            options = listOf("Good morning (respectful)", "My name is Ade", "Thank you", "Goodbye"),
                            correctOption = "Good morning (respectful)",
                            hint = "'Àárọ̀' means morning."
                        ),
                        Exercise(
                            id = "ex_yo_2",
                            type = ExerciseType.TRANSLATE,
                            prompt = "Choose the natural Yorùbá phrase for 'How are you?'",
                            targetPhrase = PhraseItem(
                                id = "phr_yo_002",
                                languageId = "yo",
                                nativeText = "Báwo ni?",
                                phoneticGuide = "BAH-woh nee",
                                englishMeaning = "How are you?",
                                literalBreakdown = "Báwo (how) + ni (is it)?",
                                culturalNote = "Follows High-Mid-Mid tone contour. For elders, 'Ṣé àlàáfíà ni?' ('Is there peace?') is even more formal.",
                                tonePattern = listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID),
                                audioFileName = "yo_ng_std_greetings_002.wav",
                                dialectTag = "Standard Yorùbá"
                            ),
                            options = listOf("Báwo ni?", "Dáadáa ni", "Ẹ ṣéun", "Orúkọ mi ni Ade"),
                            correctOption = "Báwo ni?",
                            hint = "Starts with a high-tone 'Bá-'."
                        ),
                        Exercise(
                            id = "ex_yo_3",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Practice the response 'I am fine' with crisp High-Mid tones.",
                            targetPhrase = PhraseItem(
                                id = "phr_yo_003",
                                languageId = "yo",
                                nativeText = "Dáadáa ni",
                                phoneticGuide = "DAH-dah nee",
                                englishMeaning = "I am fine",
                                literalBreakdown = "Dáadáa (good/well) + ni (it is)",
                                culturalNote = "You can also reply 'Àlàáfíà ni' ('Peace/health is present').",
                                tonePattern = listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID, ToneLevel.MID),
                                audioFileName = "yo_ng_std_greetings_003.wav",
                                dialectTag = "Standard Yorùbá"
                            ),
                            options = listOf("I am fine", "Good evening", "Please"),
                            correctOption = "I am fine",
                            hint = "Hold the doubled 'aa' smoothly."
                        )
                    )
                ),
                Lesson(
                    id = "les_yo_1_2",
                    moduleId = "mod_yo_1",
                    languageId = "yo",
                    orderIndex = 2,
                    title = "Names & Politeness",
                    subtitle = "Kí ni orúkọ yín? & Orúkọ mi ni Ade",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_yo_4",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and match the polite Yorùbá name question.",
                            targetPhrase = PhraseItem(
                                id = "phr_yo_004",
                                languageId = "yo",
                                nativeText = "Kí ni orúkọ yín?",
                                phoneticGuide = "KEE nee oh-ROO-koh yeen",
                                englishMeaning = "What is your name?",
                                literalBreakdown = "Kí ni (what is) + orúkọ (name) + yín (your, respectful)",
                                culturalNote = "Using 'yín' instead of 'rẹ' shows politeness to strangers and elders.",
                                tonePattern = listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.HIGH),
                                audioFileName = "yo_ng_std_greetings_004.wav",
                                dialectTag = "Standard Yorùbá"
                            ),
                            options = listOf("What is your name?", "How was your night?", "Where are you from?", "Good afternoon"),
                            correctOption = "What is your name?",
                            hint = "'Orúkọ' means name."
                        ),
                        Exercise(
                            id = "ex_yo_5",
                            type = ExerciseType.TRANSLATE,
                            prompt = "Translate: 'My name is Ade'",
                            targetPhrase = PhraseItem(
                                id = "phr_yo_005",
                                languageId = "yo",
                                nativeText = "Orúkọ mi ni Ade",
                                phoneticGuide = "oh-ROO-koh mee nee Ah-deh",
                                englishMeaning = "My name is Ade",
                                literalBreakdown = "Orúkọ mi (my name) + ni (is) + Ade",
                                culturalNote = "'Adé' means crown in Yorùbá and appears in royal family names like Adédoyin and Adéwálé.",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH),
                                audioFileName = "yo_ng_std_greetings_005.wav",
                                dialectTag = "Standard Yorùbá"
                            ),
                            options = listOf("Orúkọ mi ni Ade", "Kí ni orúkọ yín?", "Ẹ káàárọ̀", "Ẹ jọ̀ọ́"),
                            correctOption = "Orúkọ mi ni Ade",
                            hint = "'mi' means 'my'."
                        )
                    )
                )
            )
        ),
        CurriculumModule(
            id = "mod_yo_2",
            languageId = "yo",
            orderIndex = 2,
            title = "Module 2: Courtesy & Everyday Expressions",
            description = "Thanking elders, asking politely, and afternoon/evening greetings.",
            topicTag = "Politeness",
            lessons = listOf(
                Lesson(
                    id = "les_yo_2_1",
                    moduleId = "mod_yo_2",
                    languageId = "yo",
                    orderIndex = 1,
                    title = "Gratitude & Afternoon Warmth",
                    subtitle = "Ẹ ṣéun, Ẹ jọ̀ọ́, & Ẹ káàsán",
                    estimatedMinutes = 3,
                    xpReward = 30,
                    exercises = listOf(
                        Exercise(
                            id = "ex_yo_6",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and select the meaning of this essential courtesy phrase.",
                            targetPhrase = PhraseItem(
                                id = "phr_yo_006",
                                languageId = "yo",
                                nativeText = "Ẹ ṣéun",
                                phoneticGuide = "eh SHEH-oon",
                                englishMeaning = "Thank you (respectful)",
                                literalBreakdown = "Ẹ (respectful) + ṣéun (thank you / well done)",
                                culturalNote = "You will also hear 'O ṣé' among peers and 'Ẹ ṣé púpọ̀' for 'Thank you very much'.",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID),
                                audioFileName = "yo_ng_std_politeness_006.wav",
                                dialectTag = "Standard Yorùbá"
                            ),
                            options = listOf("Thank you (respectful)", "Good afternoon", "Welcome home", "Excuse me"),
                            correctOption = "Thank you (respectful)",
                            hint = "Remember 'ṣ' with an under-dot sounds like 'sh'."
                        ),
                        Exercise(
                            id = "ex_yo_7",
                            type = ExerciseType.TRANSLATE,
                            prompt = "Translate: 'Please'",
                            targetPhrase = PhraseItem(
                                id = "phr_yo_007",
                                languageId = "yo",
                                nativeText = "Ẹ jọ̀ọ́",
                                phoneticGuide = "eh JOH-oh",
                                englishMeaning = "Please",
                                literalBreakdown = "Ẹ (respectful) + jọ̀ọ́ (please / kindly)",
                                culturalNote = "Used generously before requests in markets, buses, and homes.",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.LOW, ToneLevel.HIGH),
                                audioFileName = "yo_ng_std_politeness_007.wav",
                                dialectTag = "Standard Yorùbá"
                            ),
                            options = listOf("Ẹ jọ̀ọ́", "Ẹ káàsán", "Dáadáa ni", "Báwo ni?"),
                            correctOption = "Ẹ jọ̀ọ́",
                            hint = "Contains 'j' and double 'ọ̀ọ́'."
                        )
                    )
                )
            )
        ),

        // ==================== SWAHILI — EAST AFRICA ====================
        CurriculumModule(
            id = "mod_sw_1",
            languageId = "sw",
            orderIndex = 1,
            title = "Module 1: Greetings & Introductions",
            description = "Speak pure phonetic vowels, master penultimate stress, and greet elders with Shikamoo.",
            topicTag = "Greetings",
            lessons = listOf(
                Lesson(
                    id = "les_sw_1_1",
                    moduleId = "mod_sw_1",
                    languageId = "sw",
                    orderIndex = 1,
                    title = "Jambo, Hujambo & Shikamoo",
                    subtitle = "Everyday & elder-respect greetings in East Africa",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_sw_1",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen to this Swahili greeting and match its meaning.",
                            targetPhrase = PhraseItem(
                                id = "phr_sw_001",
                                languageId = "sw",
                                nativeText = "Hujambo? / Jambo",
                                phoneticGuide = "hoo-JAHM-boh / JAHM-boh",
                                englishMeaning = "Hello / How are you?",
                                literalBreakdown = "Hu- (you have no) + jambo (trouble/matter)?",
                                culturalNote = "'Hujambo?' is natural among native speakers (answer: 'Sijambo!'); 'Jambo' is widely used as a friendly hello.",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "sw_ke_tz_greetings_001.wav",
                                dialectTag = "Standard Kiswahili"
                            ),
                            options = listOf("Hello / How are you?", "My name is Zawadi", "Thank you very much", "Respect to an elder"),
                            correctOption = "Hello / How are you?",
                            hint = "Stress lands on '-JAHM-'."
                        ),
                        Exercise(
                            id = "ex_sw_2",
                            type = ExerciseType.TRANSLATE,
                            prompt = "How do you reply 'I am fine' to 'Hujambo?'",
                            targetPhrase = PhraseItem(
                                id = "phr_sw_002",
                                languageId = "sw",
                                nativeText = "Sijambo",
                                phoneticGuide = "see-JAHM-boh",
                                englishMeaning = "I am fine",
                                literalBreakdown = "Si- (I have no) + jambo (trouble)",
                                culturalNote = "Swahili prefixes flip the pronoun cleanly: Hu-jambo (you?) -> Si-jambo (I'm fine!), Ha-jambo (he/she is fine).",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "sw_ke_tz_greetings_002.wav",
                                dialectTag = "Standard Kiswahili"
                            ),
                            options = listOf("Sijambo", "Shikamoo", "Asante", "Karibu"),
                            correctOption = "Sijambo",
                            hint = "Starts with 'Si-' (I do not have)."
                        ),
                        Exercise(
                            id = "ex_sw_3",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Practice the traditional Swahili greeting of respect for an elder.",
                            targetPhrase = PhraseItem(
                                id = "phr_sw_003",
                                languageId = "sw",
                                nativeText = "Shikamoo",
                                phoneticGuide = "shee-kah-MOH",
                                englishMeaning = "Respectful greeting to an elder",
                                literalBreakdown = "Historically 'Shika miguu' = I hold your feet in respect",
                                culturalNote = "An elder always replies 'Marahaba' ('I accept your respect / thank you').",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.MID, ToneLevel.HIGH),
                                audioFileName = "sw_ke_tz_greetings_003.wav",
                                dialectTag = "Standard Kiswahili"
                            ),
                            options = listOf("Respectful greeting to an elder", "Good night", "What is your name?"),
                            correctOption = "Respectful greeting to an elder",
                            hint = "Used when greeting parents, teachers, and elders."
                        )
                    )
                ),
                Lesson(
                    id = "les_sw_1_2",
                    moduleId = "mod_sw_1",
                    languageId = "sw",
                    orderIndex = 2,
                    title = "Introducing Yourself",
                    subtitle = "Unaitwa nani? & Ninaitwa Zawadi",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_sw_4",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and select the English translation.",
                            targetPhrase = PhraseItem(
                                id = "phr_sw_004",
                                languageId = "sw",
                                nativeText = "Unaitwa nani?",
                                phoneticGuide = "oo-nah-EE-twah NAH-nee",
                                englishMeaning = "What is your name?",
                                literalBreakdown = "U-na-itwa (you are called) + nani (who?)",
                                culturalNote = "Another common way is 'Jina lako ni nani?' ('What is your name?').",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "sw_ke_tz_greetings_004.wav",
                                dialectTag = "Standard Kiswahili"
                            ),
                            options = listOf("What is your name?", "Where do you live?", "How old are you?", "What time is it?"),
                            correctOption = "What is your name?",
                            hint = "'Nani?' means 'who?'."
                        ),
                        Exercise(
                            id = "ex_sw_5",
                            type = ExerciseType.TRANSLATE,
                            prompt = "Translate: 'My name is Zawadi'",
                            targetPhrase = PhraseItem(
                                id = "phr_sw_005",
                                languageId = "sw",
                                nativeText = "Ninaitwa Zawadi",
                                phoneticGuide = "nee-nah-EE-twah zah-WAH-dee",
                                englishMeaning = "My name is Zawadi",
                                literalBreakdown = "Ni-na-itwa (I am called) + Zawadi (Gift)",
                                culturalNote = "'Zawadi' means 'gift' in Kiswahili — a cherished East African name.",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "sw_ke_tz_greetings_005.wav",
                                dialectTag = "Standard Kiswahili"
                            ),
                            options = listOf("Ninaitwa Zawadi", "Unaitwa nani?", "Shikamoo Zawadi", "Habari gani?"),
                            correctOption = "Ninaitwa Zawadi",
                            hint = "Swaps 'U-' (you) for 'Ni-' (I)."
                        )
                    )
                )
            )
        ),
        CurriculumModule(
            id = "mod_sw_2",
            languageId = "sw",
            orderIndex = 2,
            title = "Module 2: Hospitality & Market Swahili",
            description = "Warm welcomes (Karibu), gratitude (Asante), and everyday news greetings.",
            topicTag = "Hospitality",
            lessons = listOf(
                Lesson(
                    id = "les_sw_2_1",
                    moduleId = "mod_sw_2",
                    languageId = "sw",
                    orderIndex = 1,
                    title = "Karibu & Asante",
                    subtitle = "East African warmth in shops and homes",
                    estimatedMinutes = 3,
                    xpReward = 30,
                    exercises = listOf(
                        Exercise(
                            id = "ex_sw_6",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and match the Swahili phrase for 'What is the news?'",
                            targetPhrase = PhraseItem(
                                id = "phr_sw_006",
                                languageId = "sw",
                                nativeText = "Habari gani?",
                                phoneticGuide = "hah-BAH-ree GAH-nee",
                                englishMeaning = "How are you? / What's the news?",
                                literalBreakdown = "Habari (news) + gani (what kind of?)",
                                culturalNote = "Reply 'Nzuri!' (Good!) or 'Salama!' (Peaceful!).",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "sw_ke_tz_hospitality_006.wav",
                                dialectTag = "Standard Kiswahili"
                            ),
                            options = listOf("How are you? / What's the news?", "Welcome inside", "How much is this?", "Good night"),
                            correctOption = "How are you? / What's the news?",
                            hint = "Often answered with 'Nzuri!'."
                        ),
                        Exercise(
                            id = "ex_sw_7",
                            type = ExerciseType.TRANSLATE,
                            prompt = "How do you say 'Welcome / You are welcome' in Kiswahili?",
                            targetPhrase = PhraseItem(
                                id = "phr_sw_007",
                                languageId = "sw",
                                nativeText = "Karibu sana",
                                phoneticGuide = "kah-REE-boo SAH-nah",
                                englishMeaning = "You are very welcome",
                                literalBreakdown = "Karibu (near/welcome) + sana (very)",
                                culturalNote = "Used both to welcome guests at the door and to respond to 'Asante' (Thank you).",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "sw_ke_tz_hospitality_007.wav",
                                dialectTag = "Standard Kiswahili"
                            ),
                            options = listOf("Karibu sana", "Asante sana", "Sijambo", "Kwaheri"),
                            correctOption = "Karibu sana",
                            hint = "Literally means 'come near'."
                        )
                    )
                )
            )
        ),

        // ==================== HAUSA — WEST & SAHEL AFRICA ====================
        CurriculumModule(
            id = "mod_ha_1",
            languageId = "ha",
            orderIndex = 1,
            title = "Module 1: Sahelian Greetings",
            description = "Master Hausa time-of-day greetings, hooked consonants, and warm replies.",
            topicTag = "Greetings",
            lessons = listOf(
                Lesson(
                    id = "les_ha_1_1",
                    moduleId = "mod_ha_1",
                    languageId = "ha",
                    orderIndex = 1,
                    title = "Sannu & Ina Kwana",
                    subtitle = "Essential Hausa greetings across West Africa",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_ha_1",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and match this classic Hausa morning greeting.",
                            targetPhrase = PhraseItem(
                                id = "phr_ha_001",
                                languageId = "ha",
                                nativeText = "Ina kwana?",
                                phoneticGuide = "ee-NAH KWAH-nah",
                                englishMeaning = "Good morning (How did you sleep?)",
                                literalBreakdown = "Ina (how) + kwana (spending the night)",
                                culturalNote = "The traditional response is 'Lafiya lau!' ('In complete health/peace!').",
                                tonePattern = listOf(ToneLevel.HIGH, ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID),
                                audioFileName = "ha_ng_ne_greetings_001.wav",
                                dialectTag = "Standard Hausa"
                            ),
                            options = listOf("Good morning (How did you sleep?)", "Thank you", "My name is Musa", "Goodbye"),
                            correctOption = "Good morning (How did you sleep?)",
                            hint = "'Kwana' relates to passing the night."
                        ),
                        Exercise(
                            id = "ex_ha_2",
                            type = ExerciseType.TRANSLATE,
                            prompt = "How do you reply 'Everything is well / Fine' in Hausa?",
                            targetPhrase = PhraseItem(
                                id = "phr_ha_002",
                                languageId = "ha",
                                nativeText = "Lafiya lau",
                                phoneticGuide = "LAH-fee-yah low",
                                englishMeaning = "I am very well / In peace",
                                literalBreakdown = "Lafiya (health/peace) + lau (completely)",
                                culturalNote = "Saying 'Lafiya lau' carries gratitude and warmth throughout Nigeria and Niger.",
                                tonePattern = listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.HIGH),
                                audioFileName = "ha_ng_ne_greetings_002.wav",
                                dialectTag = "Standard Hausa"
                            ),
                            options = listOf("Lafiya lau", "Sannu", "Na gode", "Yaya sunanka?"),
                            correctOption = "Lafiya lau",
                            hint = "Contains 'Lafiya' (health/peace)."
                        ),
                        Exercise(
                            id = "ex_ha_3",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Practice saying 'Thank you' in Hausa.",
                            targetPhrase = PhraseItem(
                                id = "phr_ha_003",
                                languageId = "ha",
                                nativeText = "Na gode",
                                phoneticGuide = "nah GOH-deh",
                                englishMeaning = "Thank you",
                                literalBreakdown = "Na (I) + gode (thank/appreciate)",
                                culturalNote = "Add 'sosai' ('Na gode sosai') for 'Thank you very much'.",
                                tonePattern = listOf(ToneLevel.HIGH, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "ha_ng_ne_greetings_003.wav",
                                dialectTag = "Standard Hausa"
                            ),
                            options = listOf("Thank you", "Good evening", "See you tomorrow"),
                            correctOption = "Thank you",
                            hint = "Simple and warm: Na gode."
                        )
                    )
                )
            )
        ),

        // ==================== ISIZULU — SOUTHERN AFRICA ====================
        CurriculumModule(
            id = "mod_zu_1",
            languageId = "zu",
            orderIndex = 1,
            title = "Module 1: Ubuntu & Click Greetings",
            description = "Learn Sawubona, Unjani, and Nguni click etiquette in isiZulu.",
            topicTag = "Greetings",
            lessons = listOf(
                Lesson(
                    id = "les_zu_1_1",
                    moduleId = "mod_zu_1",
                    languageId = "zu",
                    orderIndex = 1,
                    title = "Sawubona & Yebo",
                    subtitle = "Seeing each other with Ubuntu",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_zu_1",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and choose the meaning of 'Sawubona'.",
                            targetPhrase = PhraseItem(
                                id = "phr_zu_001",
                                languageId = "zu",
                                nativeText = "Sawubona!",
                                phoneticGuide = "sah-woo-BOH-nah",
                                englishMeaning = "Hello! (I see you)",
                                literalBreakdown = "Si-ya-ku-bona -> Sawubona = We see you",
                                culturalNote = "Rooted in Ubuntu philosophy — greeting someone means truly seeing and honoring their humanity. Reply 'Yebo!' (Yes, I see you too!).",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "zu_za_greetings_001.wav",
                                dialectTag = "Standard isiZulu"
                            ),
                            options = listOf("Hello! (I see you)", "Thank you", "Goodbye", "What is your name?"),
                            correctOption = "Hello! (I see you)",
                            hint = "Contains '-bona' (to see)."
                        ),
                        Exercise(
                            id = "ex_zu_2",
                            type = ExerciseType.TRANSLATE,
                            prompt = "How do you say 'I am well / fine' in isiZulu?",
                            targetPhrase = PhraseItem(
                                id = "phr_zu_002",
                                languageId = "zu",
                                nativeText = "Ngikhona",
                                phoneticGuide = "ngee-KOH-nah",
                                englishMeaning = "I am fine (I am present)",
                                literalBreakdown = "Ngi- (I) + khona (am here/present)",
                                culturalNote = "Ask 'Unjani?' ('How are you?') and reply 'Ngikhona' or 'Ngiyaphila' ('I am living/well').",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "zu_za_greetings_002.wav",
                                dialectTag = "Standard isiZulu"
                            ),
                            options = listOf("Ngikhona", "Ngiyabonga", "Unjani?", "Sanibonani"),
                            correctOption = "Ngikhona",
                            hint = "Means 'I am present/well'."
                        ),
                        Exercise(
                            id = "ex_zu_3",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Practice saying 'Thank you' in isiZulu.",
                            targetPhrase = PhraseItem(
                                id = "phr_zu_003",
                                languageId = "zu",
                                nativeText = "Ngiyabonga",
                                phoneticGuide = "ngee-yah-BOHN-gah",
                                englishMeaning = "Thank you",
                                literalBreakdown = "Ngi-ya-bonga = I give thanks",
                                culturalNote = "For multiple people, say 'Siyabonga' ('We thank you').",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "zu_za_greetings_003.wav",
                                dialectTag = "Standard isiZulu"
                            ),
                            options = listOf("Thank you", "See you later", "Excuse me"),
                            correctOption = "Thank you",
                            hint = "Stress falls on '-BOHN-'."
                        )
                    )
                )
            )
        ),

        // ==================== AMHARIC — ETHIOPIA / HORN OF AFRICA ====================
        CurriculumModule(
            id = "mod_am_1",
            languageId = "am",
            orderIndex = 1,
            title = "Module 1: Fidäl & Warm Greetings",
            description = "Read Ge'ez Fidäl script with phonetic guides and greet politely in Amharic.",
            topicTag = "Greetings",
            lessons = listOf(
                Lesson(
                    id = "les_am_1_1",
                    moduleId = "mod_am_1",
                    languageId = "am",
                    orderIndex = 1,
                    title = "Selam & Ameseginalehu",
                    subtitle = "First steps in Amharic script & hospitality",
                    estimatedMinutes = 4,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_am_1",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen and match this universal Ethiopian greeting.",
                            targetPhrase = PhraseItem(
                                id = "phr_am_001",
                                languageId = "am",
                                nativeText = "ሰላም! (Selam!)",
                                phoneticGuide = "seh-LAHM",
                                englishMeaning = "Peace / Hello!",
                                literalBreakdown = "ሰላም (Selam) = Peace",
                                culturalNote = "Ethiopians also bow slightly or touch shoulders warmly when greeting close friends.",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH),
                                audioFileName = "am_et_greetings_001.wav",
                                dialectTag = "Addis Amharic"
                            ),
                            options = listOf("Peace / Hello!", "Thank you", "What is your name?", "Good night"),
                            correctOption = "Peace / Hello!",
                            hint = "Literally means 'Peace'."
                        ),
                        Exercise(
                            id = "ex_am_2",
                            type = ExerciseType.TRANSLATE,
                            prompt = "How do you ask 'How are you?' politely in Amharic?",
                            targetPhrase = PhraseItem(
                                id = "phr_am_002",
                                languageId = "am",
                                nativeText = "እንደምን ነህ / ነሽ? (Endemin neh / nesh?)",
                                phoneticGuide = "en-deh-MIN neh (m) / nesh (f)",
                                englishMeaning = "How are you?",
                                literalBreakdown = "Endemin (how) + neh (are you, m.) / nesh (are you, f.)",
                                culturalNote = "For elders, use the polite form 'እንደምን ነዎት?' (Endemin newot?).",
                                tonePattern = listOf(ToneLevel.LOW, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID),
                                audioFileName = "am_et_greetings_002.wav",
                                dialectTag = "Addis Amharic"
                            ),
                            options = listOf("እንደምን ነህ / ነሽ? (Endemin neh / nesh?)", "ደህና ነኝ (Dehna negn)", "አመሰግናለሁ (Ameseginalehu)", "ሰላም! (Selam!)"),
                            correctOption = "እንደምን ነህ / ነሽ? (Endemin neh / nesh?)",
                            hint = "Changes ending '-neh' vs '-nesh' for masculine/feminine."
                        ),
                        Exercise(
                            id = "ex_am_3",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Practice saying 'Thank you' in Amharic.",
                            targetPhrase = PhraseItem(
                                id = "phr_am_003",
                                languageId = "am",
                                nativeText = "አመሰግናለሁ (Ameseginalehu)",
                                phoneticGuide = "ah-meh-seh-gee-NAH-leh-hoo",
                                englishMeaning = "Thank you",
                                literalBreakdown = "A-mesegin-alehu = I praise / thank",
                                culturalNote = "Often used during Ethiopia's beloved Buna (coffee) ceremony.",
                                tonePattern = listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW),
                                audioFileName = "am_et_greetings_003.wav",
                                dialectTag = "Addis Amharic"
                            ),
                            options = listOf("Thank you", "Welcome", "My name is"),
                            correctOption = "Thank you",
                            hint = "Break into gentle syllables: a-me-se-gi-na-le-hu."
                        )
                    )
                )
            )
        )
    )
}
