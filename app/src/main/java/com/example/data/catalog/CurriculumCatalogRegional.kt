package com.example.data.catalog

import com.example.domain.model.CurriculumModule
import com.example.domain.model.Exercise
import com.example.domain.model.ExerciseType
import com.example.domain.model.Lesson
import com.example.domain.model.PhraseItem
import com.example.domain.model.ToneLevel

object CurriculumCatalogRegional {

    fun buildRegionalModules(): List<CurriculumModule> = listOf(
        quickModule(
            languageId = "ln",
            title = "Module 1: Congo River Greetings",
            description = "Everyday Lingala warmth across Kinshasa, Brazzaville, and Central Africa.",
            p1 = PhraseItem("phr_ln_001", "ln", "Mbɔ́tɛ!", "mm-BOH-teh", "Hello!", "Mbɔ́tɛ = Peace / Hello", "Used at any time of day across both Congos.", listOf(ToneLevel.HIGH, ToneLevel.LOW), "ln_cd_greetings_001.wav", "Kinshasa Lingala"),
            p2 = PhraseItem("phr_ln_002", "ln", "Sango nini?", "SAHN-goh NEE-nee", "How are you? / What's new?", "Sango (news) + nini (what?)", "Reply 'Sango te!' (No bad news — all is well!).", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "ln_cd_greetings_002.wav", "Kinshasa Lingala"),
            p3 = PhraseItem("phr_ln_003", "ln", "Matɔ́ndi mingi", "mah-TOHN-dee MEEN-gee", "Thank you very much", "Matɔ́ndi (thanks) + mingi (much)", "Paired warmly with a handshake.", listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID), "ln_cd_greetings_003.wav", "Kinshasa Lingala")
        ),
        quickModule(
            languageId = "ar",
            title = "Module 1: North African Arabic Greetings",
            description = "Essential greetings understood from Cairo and Khartoum to Rabat and Tunis.",
            p1 = PhraseItem("phr_ar_001", "ar", "السلام عليكم (As-salāmu ʿalaykum)", "as-sah-LAH-moo ah-LAY-koom", "Peace be upon you (Hello)", "As-salām (peace) + ʿalaykum (upon you)", "The universal reply is 'Wa ʿalaykum as-salām'.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.MID, ToneLevel.LOW), "ar_na_greetings_001.wav", "Pan-African Arabic"),
            p2 = PhraseItem("phr_ar_002", "ar", "صباح الخير (Ṣabāḥ al-khayr)", "sah-BAH al-KHAYR", "Good morning", "Ṣabāḥ (morning) + al-khayr (of goodness)", "Reply warmly with 'Ṣabāḥ an-nūr' ('Morning of light').", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.HIGH), "ar_na_greetings_002.wav", "Pan-African Arabic"),
            p3 = PhraseItem("phr_ar_003", "ar", "شكراً (Shukran)", "SHOOK-rahn", "Thank you", "Shukran = Gratitude", "Widely paired with 'ʿAfwan' (You're welcome).", listOf(ToneLevel.HIGH, ToneLevel.LOW), "ar_na_greetings_003.wav", "Pan-African Arabic")
        ),
        quickModule(
            languageId = "wo",
            title = "Module 1: Teranga & Wolof Greetings",
            description = "Experience Senegambian hospitality ('Teranga') through everyday Wolof.",
            p1 = PhraseItem("phr_wo_001", "wo", "Nanga def?", "NAHN-gah def", "How are you?", "Na-nga (how you) + def (do)", "Often followed by asking about family ('Sa waa kër?').", listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID), "wo_sn_greetings_001.wav", "Dakar Wolof"),
            p2 = PhraseItem("phr_wo_002", "wo", "Maa ngi fi rekk", "MAH ngee fee rek", "I am fine (I am right here)", "Maa ngi fi (I am here) + rekk (only/just)", "Warm everyday reply to 'Nanga def?'.", listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.MID), "wo_sn_greetings_002.wav", "Dakar Wolof"),
            p3 = PhraseItem("phr_wo_003", "wo", "Jërëjëf", "juh-ruh-JEF", "Thank you", "Rooted in gratitude for goodwill", "Add 'bu baax' for 'Thank you very much'.", listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH), "wo_sn_greetings_003.wav", "Dakar Wolof")
        ),
        quickModule(
            languageId = "so",
            title = "Module 1: Horn of Africa Somali",
            description = "Poetic Somali greetings and everyday politeness.",
            p1 = PhraseItem("phr_so_001", "so", "Iska warran?", "EES-kah wahr-RAHN", "How are you? (What's the news?)", "Iska (self) + warran (give news)", "Reply 'Waa nabad' ('It is peace').", listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.HIGH), "so_so_greetings_001.wav", "Standard Somali"),
            p2 = PhraseItem("phr_so_002", "so", "Waa nabad", "wah nah-BAHD", "I am well (It is peace)", "Waa (is) + nabad (peace)", "Somali greetings emphasize peace ('nabad') above all.", listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.LOW), "so_so_greetings_002.wav", "Standard Somali"),
            p3 = PhraseItem("phr_so_003", "so", "Mahadsanid", "mah-hahd-sah-NEED", "Thank you", "Mahad (thanks) + sanid (you are well)", "Used warmly in markets and homes.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "so_so_greetings_003.wav", "Standard Somali")
        ),
        quickModule(
            languageId = "om",
            title = "Module 1: Afaan Oromoo Essentials",
            description = "Greet warmly in Oromia and northern Kenya with Qubee phonetics.",
            p1 = PhraseItem("phr_om_001", "om", "Akkam jirta?", "AHK-kahm JEER-tah", "How are you?", "Akkam (how) + jirta (do you live/exist)", "Use 'Akkam jirtu?' when addressing elders or groups.", listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.LOW), "om_et_greetings_001.wav", "Central Oromo"),
            p2 = PhraseItem("phr_om_002", "om", "Nagaa dha", "nah-GAA dah", "I am fine (It is peace)", "Nagaa (peace) + dha (is)", "Peace ('Nagaa') anchors every Oromo greeting.", listOf(ToneLevel.LOW, ToneLevel.HIGH, ToneLevel.MID), "om_et_greetings_002.wav", "Central Oromo"),
            p3 = PhraseItem("phr_om_003", "om", "Galatoomi", "gah-lah-TOH-mee", "Thank you", "Galata (thanks/praise)", "Use 'Galatoomaa' for elders or multiple people.", listOf(ToneLevel.LOW, ToneLevel.MID, ToneLevel.HIGH), "om_et_greetings_003.wav", "Central Oromo")
        ),
        quickModule(
            languageId = "ff",
            title = "Module 1: Fulfulde / Pulaar Peace Greetings",
            description = "Connect across 15+ Sahel and West African countries with Pulaaku courtesy.",
            p1 = PhraseItem("phr_ff_001", "ff", "Jam waali?", "jahm WAH-lee", "Good morning (Did you sleep in peace?)", "Jam (peace) + waali (slept)", "The greeting sequence often asks about family and work too.", listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.LOW), "ff_wa_greetings_001.wav", "Pan-Fulfulde"),
            p2 = PhraseItem("phr_ff_002", "ff", "Jam tan!", "jahm tahn", "Peace only! (I am fine)", "Jam (peace) + tan (only)", "A classic reply showing calm and wellbeing.", listOf(ToneLevel.HIGH, ToneLevel.MID), "ff_wa_greetings_002.wav", "Pan-Fulfulde"),
            p3 = PhraseItem("phr_ff_003", "ff", "A jaaraama", "ah jah-RAH-mah", "Thank you", "Plural/respectful: 'On jaaraama'", "Expresses deep appreciation across Pulaar & Fulfulde.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "ff_wa_greetings_003.wav", "Pan-Fulfulde")
        ),
        quickModule(
            languageId = "ny",
            title = "Module 1: Chichewa / ChiNyanja",
            description = "Warm greetings from the heart of Malawi, Zambia, and Mozambique.",
            p1 = PhraseItem("phr_ny_001", "ny", "Muli bwanji?", "MOO-lee BWAHN-jee", "How are you?", "Mu-li (you are, respectful) + bwanji (how?)", "Uses plural 'Mu-' for respect even when greeting one person.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "ny_mw_greetings_001.wav", "Standard Chichewa"),
            p2 = PhraseItem("phr_ny_002", "ny", "Ndili bwino", "ndee-lee BWEE-noh", "I am fine", "Ndi-li (I am) + bwino (good/careful)", "Often followed by 'Kaya inu?' ('And you?').", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "ny_mw_greetings_002.wav", "Standard Chichewa"),
            p3 = PhraseItem("phr_ny_003", "ny", "Zikomo kwambiri", "zee-KOH-moh kwahm-BEE-ree", "Thank you very much", "Zikomo (thank you / excuse me) + kwambiri (much)", "'Zikomo' is also used politely to say 'Excuse me'.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "ny_mw_greetings_003.wav", "Standard Chichewa")
        ),
        quickModule(
            languageId = "sn",
            title = "Module 1: ChiShona Courtesy",
            description = "Greet with respectful plural forms in Zimbabwe and Mozambique.",
            p1 = PhraseItem("phr_sn_001", "sn", "Makadii?", "mah-kah-DEE", "How are you?", "Ma- (plural respect) + kadii (how are)", "Used throughout the day as a warm check-in.", listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH), "sn_zw_greetings_001.wav", "Zezuru Shona"),
            p2 = PhraseItem("phr_sn_002", "sn", "Ndiripo, makadiiwo?", "ndee-REE-poh mah-kah-DEE-woh", "I am well, and you?", "Ndi-ripo (I am here/well) + makadiiwo (how are you too?)", "Returning the question shows thoughtful attentiveness.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "sn_zw_greetings_002.wav", "Zezuru Shona"),
            p3 = PhraseItem("phr_sn_003", "sn", "Maita basa", "mah-EE-tah BAH-sah", "Thank you (You did good work)", "Maita (you did) + basa (work)", "Or simply 'Tatenda' ('We thank you').", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "sn_zw_greetings_003.wav", "Zezuru Shona")
        ),
        quickModule(
            languageId = "tn",
            title = "Module 1: Setswana & Sesotho",
            description = "Southern African greetings of agreement, peace, and goodwill.",
            p1 = PhraseItem("phr_tn_001", "tn", "Dumela!", "doo-MEH-lah", "Hello!", "Dumela = I agree / greet in goodwill", "Add 'rra' (sir) or 'mma' (ma'am) to show respect.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "tn_bw_greetings_001.wav", "Setswana"),
            p2 = PhraseItem("phr_tn_002", "tn", "Ke teng", "keh teng", "I am fine (I am here)", "Ke (I) + teng (here/present)", "Natural reply after 'O kae?' ('How are you?').", listOf(ToneLevel.MID, ToneLevel.HIGH), "tn_bw_greetings_002.wav", "Setswana"),
            p3 = PhraseItem("phr_tn_003", "tn", "Ke a leboga", "keh ah leh-BOH-gah", "Thank you", "Ke a leboga = I give thanks", "In Sesotho you will also hear 'Kea leboha'.", listOf(ToneLevel.MID, ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "tn_bw_greetings_003.wav", "Setswana")
        ),
        quickModule(
            languageId = "rw",
            title = "Module 1: Kinyarwanda / Kirundi",
            description = "Poetic greetings across the Great Lakes hills of Rwanda and Burundi.",
            p1 = PhraseItem("phr_rw_001", "rw", "Muraho!", "moo-RAH-hoh", "Hello!", "Mu-raho = You are alive / well", "A timeless greeting celebrating presence.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "rw_rw_greetings_001.wav", "Kinyarwanda"),
            p2 = PhraseItem("phr_rw_002", "rw", "Ni meza", "nee MEH-zah", "I am fine (The news is good)", "Ni (it is) + meza (good)", "Reply to 'Amakuru?' ('What is the news?').", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "rw_rw_greetings_002.wav", "Kinyarwanda"),
            p3 = PhraseItem("phr_rw_003", "rw", "Murakoze cyane", "moo-rah-KOH-zeh CHAH-neh", "Thank you very much", "Murakoze (thank you) + cyane (very much)", "'Cy-' sounds close to 'ch' in 'church'.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "rw_rw_greetings_003.wav", "Kinyarwanda")
        ),
        quickModule(
            languageId = "mg",
            title = "Module 1: Malagasy Island Warmth",
            description = "Distinctive Austronesian-African greetings from Madagascar.",
            p1 = PhraseItem("phr_mg_001", "mg", "Manao ahoana!", "mah-NOW ah-OH-nah", "Hello / How are you?", "Manao (doing) + ahoana (how)", "Universal friendly greeting across Madagascar.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "mg_mg_greetings_001.wav", "Merina Malagasy"),
            p2 = PhraseItem("phr_mg_002", "mg", "Tsara fa misaotra", "TSAH-rah fah mee-SOW-trah", "I am fine, thank you", "Tsara (good) + fa (because) + misaotra (thank)", "Note the soft final '-tra' syllable.", listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.LOW), "mg_mg_greetings_002.wav", "Merina Malagasy"),
            p3 = PhraseItem("phr_mg_003", "mg", "Misaotra betsaka", "mee-SOW-trah beh-TSAH-kah", "Thank you very much", "Misaotra (thanks) + betsaka (many)", "Essential island expression of gratitude.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "mg_mg_greetings_003.wav", "Merina Malagasy")
        ),
        quickModule(
            languageId = "kea",
            title = "Module 1: African Creoles (Kriolu & Krio)",
            description = "Bridge Atlantic islands and coastal cities from Cabo Verde to Sierra Leone and Seychelles.",
            p1 = PhraseItem("phr_kea_001", "kea", "Modi ki bu sta?", "MOH-dee kee boo stah", "How are you? (Kriolu)", "Modi (how) + ki (that) + bu sta (you are)", "In Freetown Krio, ask 'Aw di bɔdi?'.", listOf(ToneLevel.HIGH, ToneLevel.MID, ToneLevel.LOW), "kea_cv_greetings_001.wav", "Kabuverdianu"),
            p2 = PhraseItem("phr_kea_002", "kea", "N sta dretu", "nn stah DREH-too", "I am fine", "N (I) + sta (am) + dretu (straight/well)", "Warm, upbeat coastal expression.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "kea_cv_greetings_002.wav", "Kabuverdianu"),
            p3 = PhraseItem("phr_kea_003", "kea", "Obrigadu / Tɛnki", "oh-bree-GAH-doo / TEN-kee", "Thank you", "Cabo Verde Kriolu / Sierra Leone Krio", "Reflects shared Atlantic maritime crossroads.", listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW), "kea_cv_greetings_003.wav", "Atlantic Creole")
        )
    )

    private fun quickModule(
        languageId: String,
        title: String,
        description: String,
        p1: PhraseItem,
        p2: PhraseItem,
        p3: PhraseItem
    ): CurriculumModule {
        val modId = "mod_${languageId}_1"
        return CurriculumModule(
            id = modId,
            languageId = languageId,
            orderIndex = 1,
            title = title,
            description = description,
            topicTag = "Greetings",
            lessons = listOf(
                Lesson(
                    id = "les_${languageId}_1_1",
                    moduleId = modId,
                    languageId = languageId,
                    orderIndex = 1,
                    title = "Essential Greetings & Gratitude",
                    subtitle = "First conversation toolkit",
                    estimatedMinutes = 3,
                    xpReward = 25,
                    exercises = listOf(
                        Exercise(
                            id = "ex_${languageId}_1",
                            type = ExerciseType.LISTEN_MATCH,
                            prompt = "Listen to the greeting and choose its English meaning.",
                            targetPhrase = p1,
                            options = listOf(p1.englishMeaning, p2.englishMeaning, p3.englishMeaning, "What is your name?"),
                            correctOption = p1.englishMeaning,
                            hint = p1.phoneticGuide
                        ),
                        Exercise(
                            id = "ex_${languageId}_2",
                            type = ExerciseType.TRANSLATE,
                            prompt = "Select the natural phrase for '${p2.englishMeaning}'.",
                            targetPhrase = p2,
                            options = listOf(p2.nativeText, p1.nativeText, p3.nativeText),
                            correctOption = p2.nativeText,
                            hint = p2.literalBreakdown
                        ),
                        Exercise(
                            id = "ex_${languageId}_3",
                            type = ExerciseType.SPEAK_PHRASE,
                            prompt = "Practice saying '${p3.englishMeaning}' aloud.",
                            targetPhrase = p3,
                            options = listOf(p3.englishMeaning, p1.englishMeaning, p2.englishMeaning),
                            correctOption = p3.englishMeaning,
                            hint = p3.phoneticGuide
                        )
                    )
                )
            )
        )
    }
}
