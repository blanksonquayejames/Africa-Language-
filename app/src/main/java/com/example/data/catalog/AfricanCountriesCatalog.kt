package com.example.data.catalog

import com.example.domain.model.AfricaRegion
import com.example.domain.model.AfricanCountry

/**
 * Complete catalog of all 54 recognized sovereign African nations grouped by region,
 * mapped to shared regional lingua francas and national languages.
 */
object AfricanCountriesCatalog {
    val allCountries: List<AfricanCountry> = listOf(
        // ==================== WEST AFRICA (16) ====================
        AfricanCountry(
            isoCode = "GH",
            name = "Ghana",
            region = AfricaRegion.WEST,
            capital = "Accra",
            flagEmoji = "🇬🇭",
            primaryLanguageIds = listOf("ak", "ha"),
            otherLanguagesSummary = "Twi, Fante, Ewe, Ga, Dagbani, Kusaal",
            linguisticHighlight = "Home of Akan (Twi/Fante) tonal honorifics and GhanaNLP-supported languages."
        ),
        AfricanCountry(
            isoCode = "NG",
            name = "Nigeria",
            region = AfricaRegion.WEST,
            capital = "Abuja",
            flagEmoji = "🇳🇬",
            primaryLanguageIds = listOf("yo", "ha", "ff"),
            otherLanguagesSummary = "Yorùbá, Hausa, Igbo, Fulfulde, Kanuri, Tiv",
            linguisticHighlight = "Over 500 living languages led by major regional lingua francas Yorùbá and Hausa."
        ),
        AfricanCountry(
            isoCode = "SN",
            name = "Senegal",
            region = AfricaRegion.WEST,
            capital = "Dakar",
            flagEmoji = "🇸🇳",
            primaryLanguageIds = listOf("wo", "ff"),
            otherLanguagesSummary = "Wolof, Pulaar, Serer, Jola, Mandinka",
            linguisticHighlight = "Wolof serves as the warm everyday bridge across Dakar and coastal markets."
        ),
        AfricanCountry(
            isoCode = "CI",
            name = "Côte d'Ivoire",
            region = AfricaRegion.WEST,
            capital = "Yamoussoukro",
            flagEmoji = "🇨🇮",
            primaryLanguageIds = listOf("ak", "ff"),
            otherLanguagesSummary = "Baoulé (Akan), Dioula, Bété, Sénoufo",
            linguisticHighlight = "Eastern regions share Akan roots with Ghana alongside Mandé trade speech."
        ),
        AfricanCountry(
            isoCode = "ML",
            name = "Mali",
            region = AfricaRegion.WEST,
            capital = "Bamako",
            flagEmoji = "🇲🇱",
            primaryLanguageIds = listOf("ff", "wo"),
            otherLanguagesSummary = "Bambara, Fulfulde, Songhay, Tamasheq",
            linguisticHighlight = "Historic griot storytelling traditions across Mandé and Fulfulde communities."
        ),
        AfricanCountry(
            isoCode = "BF",
            name = "Burkina Faso",
            region = AfricaRegion.WEST,
            capital = "Ouagadougou",
            flagEmoji = "🇧🇫",
            primaryLanguageIds = listOf("ff", "ha"),
            otherLanguagesSummary = "Mooré, Fulfulde, Dioula, Gurunsi",
            linguisticHighlight = "Mooré and Fulfulde anchor civic life alongside Sahelian trade tongues."
        ),
        AfricanCountry(
            isoCode = "NE",
            name = "Niger",
            region = AfricaRegion.WEST,
            capital = "Niamey",
            flagEmoji = "🇳🇪",
            primaryLanguageIds = listOf("ha", "ff"),
            otherLanguagesSummary = "Hausa, Zarma-Songhay, Fulfulde, Tamajaq",
            linguisticHighlight = "Hausa connects over half the population across trans-Saharan trade routes."
        ),
        AfricanCountry(
            isoCode = "GN",
            name = "Guinea",
            region = AfricaRegion.WEST,
            capital = "Conakry",
            flagEmoji = "🇬🇳",
            primaryLanguageIds = listOf("ff", "wo"),
            otherLanguagesSummary = "Pular (Fulfulde), Maninka, Susu, Kissi",
            linguisticHighlight = "Fouta Djallon Pular poetry and coastal Susu greeting customs."
        ),
        AfricanCountry(
            isoCode = "BJ",
            name = "Benin",
            region = AfricaRegion.WEST,
            capital = "Porto-Novo",
            flagEmoji = "🇧🇯",
            primaryLanguageIds = listOf("yo", "ff"),
            otherLanguagesSummary = "Fon, Yorùbá (Nago), Bariba, Dendi",
            linguisticHighlight = "Yorùbá thrives across southern and central Benin alongside Fon."
        ),
        AfricanCountry(
            isoCode = "TG",
            name = "Togo",
            region = AfricaRegion.WEST,
            capital = "Lomé",
            flagEmoji = "🇹🇬",
            primaryLanguageIds = listOf("ak", "yo"),
            otherLanguagesSummary = "Ewe, Kabiyè, Mina, Kotokoli, Yorùbá",
            linguisticHighlight = "Shares tonal Volta-Niger and Kwa linguistic patterns with Ghana and Benin."
        ),
        AfricanCountry(
            isoCode = "SL",
            name = "Sierra Leone",
            region = AfricaRegion.WEST,
            capital = "Freetown",
            flagEmoji = "🇸🇱",
            primaryLanguageIds = listOf("kea", "ff"),
            otherLanguagesSummary = "Krio, Mende, Temne, Fula",
            linguisticHighlight = "Krio serves as a vibrant national lingua franca linking coastal and interior towns."
        ),
        AfricanCountry(
            isoCode = "LR",
            name = "Liberia",
            region = AfricaRegion.WEST,
            capital = "Monrovia",
            flagEmoji = "🇱🇷",
            primaryLanguageIds = listOf("kea", "ak"),
            otherLanguagesSummary = "Kpelle, Bassa, Vai, Kru, Liberian Kreyol",
            linguisticHighlight = "Home to the indigenous Vai syllabary and rich Kru maritime traditions."
        ),
        AfricanCountry(
            isoCode = "GM",
            name = "The Gambia",
            region = AfricaRegion.WEST,
            capital = "Banjul",
            flagEmoji = "🇬🇲",
            primaryLanguageIds = listOf("wo", "ff"),
            otherLanguagesSummary = "Mandinka, Wolof, Fula, Jola, Serer",
            linguisticHighlight = "Wolof and Mandinka weave seamlessly through Banjul's riverfront hospitality."
        ),
        AfricanCountry(
            isoCode = "GW",
            name = "Guinea-Bissau",
            region = AfricaRegion.WEST,
            capital = "Bissau",
            flagEmoji = "🇬🇼",
            primaryLanguageIds = listOf("kea", "ff"),
            otherLanguagesSummary = "Kriol (Upper Guinea Creole), Balanta, Fula",
            linguisticHighlight = "Kriol unites diverse Atlantic communities from the Bijagós islands inland."
        ),
        AfricanCountry(
            isoCode = "CV",
            name = "Cabo Verde",
            region = AfricaRegion.WEST,
            capital = "Praia",
            flagEmoji = "🇨🇻",
            primaryLanguageIds = listOf("kea"),
            otherLanguagesSummary = "Kabuverdianu (Kriolu), Portuguese",
            linguisticHighlight = "Melodic Kriolu expresses sodade and island morna musical traditions."
        ),
        AfricanCountry(
            isoCode = "MR",
            name = "Mauritania",
            region = AfricaRegion.WEST,
            capital = "Nouakchott",
            flagEmoji = "🇲🇷",
            primaryLanguageIds = listOf("ar", "wo", "ff"),
            otherLanguagesSummary = "Hassaniya Arabic, Pulaar, Soninke, Wolof",
            linguisticHighlight = "Crossroads of Sahara Hassaniya Arabic and Senegal River Valley Pulaar & Wolof."
        ),

        // ==================== EAST AFRICA (14) ====================
        AfricanCountry(
            isoCode = "KE",
            name = "Kenya",
            region = AfricaRegion.EAST,
            capital = "Nairobi",
            flagEmoji = "🇰🇪",
            primaryLanguageIds = listOf("sw", "om", "so"),
            otherLanguagesSummary = "Kiswahili, Kikuyu, Luo, Kamba, Kalenjin",
            linguisticHighlight = "Coastal and national Kiswahili unites over 40 Kenyan communities."
        ),
        AfricanCountry(
            isoCode = "TZ",
            name = "Tanzania",
            region = AfricaRegion.EAST,
            capital = "Dodoma",
            flagEmoji = "🇹🇿",
            primaryLanguageIds = listOf("sw"),
            otherLanguagesSummary = "Kiswahili, Sukuma, Chagga, Haya, Nyamwezi",
            linguisticHighlight = "Heartland of standard Kiunguja Kiswahili from Zanzibar across the mainland."
        ),
        AfricanCountry(
            isoCode = "UG",
            name = "Uganda",
            region = AfricaRegion.EAST,
            capital = "Kampala",
            flagEmoji = "🇺🇬",
            primaryLanguageIds = listOf("sw", "rw"),
            otherLanguagesSummary = "Luganda, Kiswahili, Runyankole, Acholi",
            linguisticHighlight = "Great Lakes Bantu expressions shared between Luganda and Kiswahili."
        ),
        AfricanCountry(
            isoCode = "ET",
            name = "Ethiopia",
            region = AfricaRegion.EAST,
            capital = "Addis Ababa",
            flagEmoji = "🇪🇹",
            primaryLanguageIds = listOf("am", "om", "so"),
            otherLanguagesSummary = "Amharic (አማርኛ), Afaan Oromoo, Tigrinya, Somali",
            linguisticHighlight = "Preserves the ancient Ge'ez Fidäl abugida script alongside Cushitic tongues."
        ),
        AfricanCountry(
            isoCode = "RW",
            name = "Rwanda",
            region = AfricaRegion.EAST,
            capital = "Kigali",
            flagEmoji = "🇷🇼",
            primaryLanguageIds = listOf("rw", "sw"),
            otherLanguagesSummary = "Kinyarwanda, Kiswahili, French, English",
            linguisticHighlight = "Nearly 100% shared national fluency in poetic tonal Kinyarwanda."
        ),
        AfricanCountry(
            isoCode = "BI",
            name = "Burundi",
            region = AfricaRegion.EAST,
            capital = "Gitega",
            flagEmoji = "🇧🇮",
            primaryLanguageIds = listOf("rw", "sw"),
            otherLanguagesSummary = "Kirundi, Kiswahili, French",
            linguisticHighlight = "Kirundi is mutually intelligible with Kinyarwanda across the hills."
        ),
        AfricanCountry(
            isoCode = "SO",
            name = "Somalia",
            region = AfricaRegion.EAST,
            capital = "Mogadishu",
            flagEmoji = "🇸🇴",
            primaryLanguageIds = listOf("so", "ar"),
            otherLanguagesSummary = "Af-Soomaali, Maay, Arabic",
            linguisticHighlight = "Renowned as the 'Nation of Poets' with rich Somali oral verse."
        ),
        AfricanCountry(
            isoCode = "ER",
            name = "Eritrea",
            region = AfricaRegion.EAST,
            capital = "Asmara",
            flagEmoji = "🇪🇷",
            primaryLanguageIds = listOf("am", "ar"),
            otherLanguagesSummary = "Tigrinya, Tigre, Arabic, Saho, Kunama",
            linguisticHighlight = "Red Sea crossroads using Ge'ez Fidäl and Arabic scripts."
        ),
        AfricanCountry(
            isoCode = "DJ",
            name = "Djibouti",
            region = AfricaRegion.EAST,
            capital = "Djibouti City",
            flagEmoji = "🇩🇯",
            primaryLanguageIds = listOf("so", "ar"),
            otherLanguagesSummary = "Af-Soomaali, Afar, Arabic, French",
            linguisticHighlight = "Strategic Horn of Africa port blending Somali, Afar, and Arabic greetings."
        ),
        AfricanCountry(
            isoCode = "SS",
            name = "South Sudan",
            region = AfricaRegion.EAST,
            capital = "Juba",
            flagEmoji = "🇸🇸",
            primaryLanguageIds = listOf("ar", "sw"),
            otherLanguagesSummary = "Juba Arabic, Dinka, Nuer, Bari, Zande",
            linguisticHighlight = "Juba Arabic and Nilotic languages link Nile communities with East Africa."
        ),
        AfricanCountry(
            isoCode = "MG",
            name = "Madagascar",
            region = AfricaRegion.EAST,
            capital = "Antananarivo",
            flagEmoji = "🇲🇬",
            primaryLanguageIds = listOf("mg"),
            otherLanguagesSummary = "Malagasy (Merina & Coastal dialects), French",
            linguisticHighlight = "Unique Austronesian-Bantu heritage spoken across the Great Red Island."
        ),
        AfricanCountry(
            isoCode = "MU",
            name = "Mauritius",
            region = AfricaRegion.EAST,
            capital = "Port Louis",
            flagEmoji = "🇲🇺",
            primaryLanguageIds = listOf("kea"),
            otherLanguagesSummary = "Morisien (Mauritian Creole), Bhojpuri, French",
            linguisticHighlight = "Warm Indian Ocean Creole blending African, French, and Asian roots."
        ),
        AfricanCountry(
            isoCode = "SC",
            name = "Seychelles",
            region = AfricaRegion.EAST,
            capital = "Victoria",
            flagEmoji = "🇸🇨",
            primaryLanguageIds = listOf("kea"),
            otherLanguagesSummary = "Seselwa (Seychellois Creole), English, French",
            linguisticHighlight = "Seselwa serves as an official national language across 115 islands."
        ),
        AfricanCountry(
            isoCode = "KM",
            name = "Comoros",
            region = AfricaRegion.EAST,
            capital = "Moroni",
            flagEmoji = "🇰🇲",
            primaryLanguageIds = listOf("sw", "ar"),
            otherLanguagesSummary = "Shikomori (Comorian Swahili), Arabic, French",
            linguisticHighlight = "Shikomori shares deep Sabaki Bantu grammar and vocabulary with Kiswahili."
        ),

        // ==================== CENTRAL AFRICA (8) ====================
        AfricanCountry(
            isoCode = "CD",
            name = "DR Congo",
            region = AfricaRegion.CENTRAL,
            capital = "Kinshasa",
            flagEmoji = "🇨🇩",
            primaryLanguageIds = listOf("ln", "sw"),
            otherLanguagesSummary = "Lingala, Kingwana Swahili, Kikongo, Tshiluba",
            linguisticHighlight = "Kinshasa Lingala powers Central Africa's music, river trade, and culture."
        ),
        AfricanCountry(
            isoCode = "CG",
            name = "Republic of the Congo",
            region = AfricaRegion.CENTRAL,
            capital = "Brazzaville",
            flagEmoji = "🇨🇬",
            primaryLanguageIds = listOf("ln"),
            otherLanguagesSummary = "Lingala, Kituba (Munukutuba), French",
            linguisticHighlight = "Twin capitals Brazzaville and Kinshasa share vibrant Lingala across the Congo River."
        ),
        AfricanCountry(
            isoCode = "CM",
            name = "Cameroon",
            region = AfricaRegion.CENTRAL,
            capital = "Yaoundé",
            flagEmoji = "🇨🇲",
            primaryLanguageIds = listOf("ff", "ha", "ln"),
            otherLanguagesSummary = "Fulfulde, Ewondo, Duala, Bamileke, Camfranglais",
            linguisticHighlight = "'Africa in Miniature' spanning over 250 languages from Chad basin to Gulf of Guinea."
        ),
        AfricanCountry(
            isoCode = "CF",
            name = "Central African Republic",
            region = AfricaRegion.CENTRAL,
            capital = "Bangui",
            flagEmoji = "🇨🇫",
            primaryLanguageIds = listOf("ln", "ff"),
            otherLanguagesSummary = "Sango, Lingala, Gbaya, Banda, Fulfulde",
            linguisticHighlight = "Sango and riverine Lingala bridge Central African savanna communities."
        ),
        AfricanCountry(
            isoCode = "TD",
            name = "Chad",
            region = AfricaRegion.CENTRAL,
            capital = "N'Djamena",
            flagEmoji = "🇹🇩",
            primaryLanguageIds = listOf("ar", "ha", "ff"),
            otherLanguagesSummary = "Chadian Arabic, Sara, Kanembu, Fulfulde",
            linguisticHighlight = "Chadian Arabic and Sahelian languages connect Central and North Africa."
        ),
        AfricanCountry(
            isoCode = "GA",
            name = "Gabon",
            region = AfricaRegion.CENTRAL,
            capital = "Libreville",
            flagEmoji = "🇬🇦",
            primaryLanguageIds = listOf("ln"),
            otherLanguagesSummary = "Fang, Myene, Nzebi, Punu, Lingala",
            linguisticHighlight = "Equatorial Bantu languages share melodic noun-class structures with Lingala."
        ),
        AfricanCountry(
            isoCode = "GQ",
            name = "Equatorial Guinea",
            region = AfricaRegion.CENTRAL,
            capital = "Malabo",
            flagEmoji = "🇬🇶",
            primaryLanguageIds = listOf("ln", "kea"),
            otherLanguagesSummary = "Fang, Bubi, Annobonese Creole, Spanish",
            linguisticHighlight = "Blends Bantu Fang and Bubi with Bioko Island Creole heritage."
        ),
        AfricanCountry(
            isoCode = "ST",
            name = "São Tomé and Príncipe",
            region = AfricaRegion.CENTRAL,
            capital = "São Tomé",
            flagEmoji = "🇸🇹",
            primaryLanguageIds = listOf("kea"),
            otherLanguagesSummary = "Forro Creole, Angolar, Lunguyê, Portuguese",
            linguisticHighlight = "Atlantic island Creoles preserving deep Gulf of Guinea Bantu vocabulary."
        ),

        // ==================== SOUTHERN AFRICA (10) ====================
        AfricanCountry(
            isoCode = "ZA",
            name = "South Africa",
            region = AfricaRegion.SOUTHERN,
            capital = "Pretoria",
            flagEmoji = "🇿🇦",
            primaryLanguageIds = listOf("zu", "tn"),
            otherLanguagesSummary = "isiZulu, isiXhosa, Setswana, Sesotho, Sepedi, Afrikaans",
            linguisticHighlight = "Famous Nguni click consonants ('c', 'q', 'x') and Ubuntu greeting ethos."
        ),
        AfricanCountry(
            isoCode = "ZW",
            name = "Zimbabwe",
            region = AfricaRegion.SOUTHERN,
            capital = "Harare",
            flagEmoji = "🇿🇼",
            primaryLanguageIds = listOf("sn", "zu"),
            otherLanguagesSummary = "ChiShona, isiNdebele, Tonga, Kalanga",
            linguisticHighlight = "ChiShona and Nguni isiNdebele greet with heartfelt family honor."
        ),
        AfricanCountry(
            isoCode = "ZM",
            name = "Zambia",
            region = AfricaRegion.SOUTHERN,
            capital = "Lusaka",
            flagEmoji = "🇿🇲",
            primaryLanguageIds = listOf("ny", "sw"),
            otherLanguagesSummary = "ChiNyanja, Bemba, Tonga, Lozi",
            linguisticHighlight = "ChiNyanja connects Lusaka and Eastern Province with Malawi and Mozambique."
        ),
        AfricanCountry(
            isoCode = "MW",
            name = "Malawi",
            region = AfricaRegion.SOUTHERN,
            capital = "Lilongwe",
            flagEmoji = "🇲🇼",
            primaryLanguageIds = listOf("ny"),
            otherLanguagesSummary = "Chichewa, Tumbuka, Yao, Lomwe",
            linguisticHighlight = "Known as the 'Warm Heart of Africa' with gracious Chichewa hospitality."
        ),
        AfricanCountry(
            isoCode = "BW",
            name = "Botswana",
            region = AfricaRegion.SOUTHERN,
            capital = "Gaborone",
            flagEmoji = "🇧🇼",
            primaryLanguageIds = listOf("tn"),
            otherLanguagesSummary = "Setswana, Kalanga, Kgalagadi, Khoesan languages",
            linguisticHighlight = "Setswana greets with 'Dumela!' and honors rain ('Pula!') as a blessing."
        ),
        AfricanCountry(
            isoCode = "LS",
            name = "Lesotho",
            region = AfricaRegion.SOUTHERN,
            capital = "Maseru",
            flagEmoji = "🇱🇸",
            primaryLanguageIds = listOf("tn"),
            otherLanguagesSummary = "Sesotho, isiZulu, English",
            linguisticHighlight = "Mountain Kingdom unified by expressive Sesotho proverbs and greetings."
        ),
        AfricanCountry(
            isoCode = "SZ",
            name = "Eswatini",
            region = AfricaRegion.SOUTHERN,
            capital = "Mbabane",
            flagEmoji = "🇸🇿",
            primaryLanguageIds = listOf("zu"),
            otherLanguagesSummary = "siSwati, isiZulu, English",
            linguisticHighlight = "siSwati is a close Nguni sister language to isiZulu ('Sawubona!')."
        ),
        AfricanCountry(
            isoCode = "MZ",
            name = "Mozambique",
            region = AfricaRegion.SOUTHERN,
            capital = "Maputo",
            flagEmoji = "🇲🇿",
            primaryLanguageIds = listOf("sw", "ny", "sn"),
            otherLanguagesSummary = "Makhuwa, Tsonga, Sena, Chinyanja, Kimwani",
            linguisticHighlight = "Indian Ocean coast bridges Swahili-related Kimwani with Southern Bantu."
        ),
        AfricanCountry(
            isoCode = "NA",
            name = "Namibia",
            region = AfricaRegion.SOUTHERN,
            capital = "Windhoek",
            flagEmoji = "🇳🇦",
            primaryLanguageIds = listOf("tn", "zu"),
            otherLanguagesSummary = "Oshiwambo, Khoekhoegowab, Otjiherero, Setswana",
            linguisticHighlight = "Rich tapestry of Bantu Oshiwambo and click-rich Khoekhoe heritage."
        ),
        AfricanCountry(
            isoCode = "AO",
            name = "Angola",
            region = AfricaRegion.SOUTHERN,
            capital = "Luanda",
            flagEmoji = "🇦🇴",
            primaryLanguageIds = listOf("ln", "ny"),
            otherLanguagesSummary = "Umbundu, Kimbundu, Kikongo, Chokwe, Portuguese",
            linguisticHighlight = "Northern Kikongo and Bantu roots bridge Angola with the Congo basin."
        ),

        // ==================== NORTH AFRICA (6) ====================
        AfricanCountry(
            isoCode = "EG",
            name = "Egypt",
            region = AfricaRegion.NORTH,
            capital = "Cairo",
            flagEmoji = "🇪🇬",
            primaryLanguageIds = listOf("ar"),
            otherLanguagesSummary = "Egyptian Arabic (Masri), Sa'idi, Nubian",
            linguisticHighlight = "Egyptian Arabic is widely understood across North Africa and the Nile Valley."
        ),
        AfricanCountry(
            isoCode = "MA",
            name = "Morocco",
            region = AfricaRegion.NORTH,
            capital = "Rabat",
            flagEmoji = "🇲🇦",
            primaryLanguageIds = listOf("ar"),
            otherLanguagesSummary = "Darija Arabic, Tamazight (Amazigh), Tashelhit",
            linguisticHighlight = "Celebrates both Amazigh Tifinagh heritage and melodic Maghrebi Arabic."
        ),
        AfricanCountry(
            isoCode = "DZ",
            name = "Algeria",
            region = AfricaRegion.NORTH,
            capital = "Algiers",
            flagEmoji = "🇩🇿",
            primaryLanguageIds = listOf("ar"),
            otherLanguagesSummary = "Algerian Arabic, Tamazight (Kabyle/Chaoui), Tuareg",
            linguisticHighlight = "Africa's largest country spanning Mediterranean coasts and Saharan Tamahaq."
        ),
        AfricanCountry(
            isoCode = "TN",
            name = "Tunisia",
            region = AfricaRegion.NORTH,
            capital = "Tunis",
            flagEmoji = "🇹🇳",
            primaryLanguageIds = listOf("ar"),
            otherLanguagesSummary = "Tunisian Arabic (Derja), Chelha Amazigh",
            linguisticHighlight = "Warm Mediterranean hospitality expressed through Derja and Arabic."
        ),
        AfricanCountry(
            isoCode = "LY",
            name = "Libya",
            region = AfricaRegion.NORTH,
            capital = "Tripoli",
            flagEmoji = "🇱🇾",
            primaryLanguageIds = listOf("ar"),
            otherLanguagesSummary = "Libyan Arabic, Tamazight (Nafusi), Tuareg, Tedaga",
            linguisticHighlight = "Oasis and coastal Arabic dialects paired with Amazigh desert traditions."
        ),
        AfricanCountry(
            isoCode = "SD",
            name = "Sudan",
            region = AfricaRegion.NORTH,
            capital = "Khartoum",
            flagEmoji = "🇸🇩",
            primaryLanguageIds = listOf("ar", "am"),
            otherLanguagesSummary = "Sudanese Arabic, Nubian, Beja, Fur",
            linguisticHighlight = "Nile confluence blending Sudanese Arabic with ancient Nubian heritage."
        )
    )

    fun getByRegion(region: AfricaRegion): List<AfricanCountry> {
        return if (region == AfricaRegion.ALL) allCountries
        else allCountries.filter { it.region == region }
    }

    fun getCountriesForLanguage(languageId: String): List<AfricanCountry> {
        return allCountries.filter { languageId in it.primaryLanguageIds }
    }
}
