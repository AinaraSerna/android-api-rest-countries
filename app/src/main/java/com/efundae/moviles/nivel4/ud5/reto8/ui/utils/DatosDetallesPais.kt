package com.efundae.moviles.nivel4.ud5.reto8.ui.utils


fun booleanATexto(boolean: Boolean): String {
    return if (boolean) "Sí" else "No"
}

fun numerosConPuntos(numero: Long): String {
    val sb = StringBuilder()
    val numString = numero.toString()
    for (i in numString.length - 1 downTo 0) {
        sb.append(numString[i])
        if ((numString.length - i) % 3 == 0 && i > 0
            && (i == numString.length - 1 || numString[i - 1] != '.')
        ) {
            sb.append('.')
        }
    }
    return sb.reverse().toString()
}

fun numerosConPuntos(numero: Double): String {
    val sb = StringBuilder()
    val numString = numero.toInt().toString()
    for (i in numString.length - 1 downTo 0) {
        sb.append(numString[i])
        if ((numString.length - i) % 3 == 0 && i > 0
            && (i == numString.length - 1 || numString[i - 1] != '.')
        ) {
            sb.append('.')
        }
    }
    return sb.reverse().toString()
}

fun idiomaPorCodigo(codigo: String): String {
    return when (codigo.lowercase()) {
        "ara" -> "Árabe"
        "bre" -> "Hebreo"
        "ces" -> "Checo"
        "cym" -> "Inglés"
        "eng" -> "Inglés"
        "deu" -> "Alemán"
        "est" -> "Estonio"
        "fin" -> "Finlandés"
        "fra" -> "Francés"
        "hrv" -> "Croata"
        "hun" -> "Húngaro"
        "ind" -> "Indonesio"
        "ita" -> "Italiano"
        "jpn" -> "Japonés"
        "kor" -> "Coreano"
        "nld" -> "Neerlandés"
        "per" -> "Persa"
        "pol" -> "Polaco"
        "por" -> "Portugués"
        "rus" -> "Ruso"
        "slk" -> "Eslovaco"
        "spa" -> "Español"
        "srp" -> "Serbio"
        "swe" -> "Sueco"
        "tur" -> "Turco"
        "urd" -> "Urdu"
        "zho" -> "Chino"
        else -> codigo.uppercase()
    }
}

val listaTraduccionesIdiomas = listOf(
    "lenguaje de señas zimbabwean" to "lenguaje de señas zimbabuense",
    "northern sotho" to "sotho del norte",
    "southern sotho" to "sotho del sur",
    "upper guinea criole" to "guinea criollo superior",
    "swahili" to "suajili",
    "comorian" to "comoriano",
    "seychellois criollo" to "criollo seychellense",
    "malay" to "malayo",
    "birmanos" to "birmano",
    "corea" to "coreano",
    "filipinos" to "filipino",
    "khmer" to "jemer",
    "lao" to "laosiano",
    "indonesia" to "indonesio",
    "kirguisa" to "kirguís",
    "lengua de signo de nueva zelanda" to "lenguaje de signos neozelandés",
    "samoa" to "samoano",
    "niuean" to "niueano",
    "tongan" to "tongano",
    "tuvaluan" to "tuvaluano",
    "la isla de man" to "manés",
    "estonia" to "estonio",
    "guernésiais" to "guernés",
    "islas feroe" to "feroés",
    "bokmål noruego" to "noruego bokmål",
    "américa" to "latín",
    "holandés" to "neerlandés",
    "romansh" to "romanche",
    "checa" to "checo",
    "bosnia" to "bosnio",
    "tokelauan" to "tokelauno"
)

val listaTraduccionesDivisas = listOf(
    "West African CFA franc" to "Franco CFA de África Occidental",
    "British pound" to "Libra británica",
    "Ganado de Corea del Norte" to "Won norcoreano",
    "Ganado de Corea del Sur" to "Won surcoreano",
    "Cedi ghana" to "Cedi de Ghana",
    "Seychellois rupia" to "Rupia de Seychelles",
    "Eritrea Nakfa" to "Nakfa de Eritrea",
    "Angolan Kwanza" to "Kwanza angoleño",
    "Shilling Uganda" to "Shilling ugandés",
    "Lesotho Loti" to "Loti de Lesotho",
    "Mauritania Ougguiya" to "Ouguiya de Mauritania",
    "Botswana Pula" to "Pula de Botswana",
    "Chelín Kenia" to "Chelín keniata",
    "Kwacha de Malawian" to "Kwacha de Malawi",
    "Zambia Kwacha" to "Kwacha de Zambia",
    "Saint Helena Libra" to "Libra de Santa Helena",
    "Swazi Lilangeni" to "Lilangeni de Suazilandia",
    "São Tomé y Príncipe Dobra" to "Dobra de Santo Tomé y Príncipe",
    "Malagasía ariary" to "Ariary de Madagascar",
    "Mozambiqueño Mético" to "Mético mozambiqueño",
    "Cabo Verdeano Escuño" to "Escuño de Cabo Verde",
    "Dinar túnez" to "Dinar tunecino",
    "Krone" to "Corona",
    "Króna" to "Corona",
    "Costa Rica Colón" to "Colón costarricense",
    "Hondureño lempira" to "Lempira hondureña",
    "Nicaragua Córdoba" to "Córdoba nicaragüense",
    "Islas Malvinas libras" to "Libra de Islas Malvinas",
    "Dólar de Surinamese" to "Dólar surimanés",
    "Venezolano Bolívar Soberano" to "Bolívar Soberano venezolano",
    "Trinidad y Tobago Dólar" to "Dólar de Trinidad y Tobago",
    "Aruban florin" to "Florín arubano",
    "Guilder Antillero Países Bajos" to "Guilder antillano neerlandés",
    "Bhutanese Ngultrum" to "Ngultrum de Bhutan",
    "Bangladeshi Taka" to "Taka de Bangladesh",
    "Maldivian Rufiyaa" to "Rufiyaa de Maldivas",
    "Qatari riyal" to "Riyal catarí",
    "Emiratos Árabes Unidos Dirham" to "Dirham emiratí",
    "Azerbaiyáni Manat" to "Manat azerí",
    "Dinario jordano" to "Dinar jordano",
    "NUEVO SHEKEL israelí" to "Nuevo Shekel israelí",
    "DRAM ARMENIANO" to "Dram armenio",
    "Birmano Kyat" to "Kyat birmano",
    "Vietnamita đồng" to "Đồng vietnamita",
    "Mongolian Tögrög" to "Tögrög mongol",
    "Camboya Riel" to "Riel camboyano",
    "Uzbekistani asi (so'm)" to "Som uzbeko",
    "Tayikistani Somoni" to "Somoni tajiko",
    "Turkmenistán Manat" to "Manat turcomano",
    "Kazajstani tenge" to "Tenge kazajo",
    "Kirguistani som" to "Som kirguís",
    "Króna islandess" to "Corona islandesa",
    "Libra de guerrillas" to "Libra de Guernsey",
    "Gibraltar libra" to "Libra gibraltareña",
    "LEU MOLDOVANO" to "Leu moldavo",
    "Polaco Złoty" to "Złoty polaco",
    "Bosnia y Herzegovina Mark Convertible" to "Mark Convertible bosnio",
    "Dinario serbio" to "Dinar serbio",
    "Papua Nueva Guine Kina" to "Kina de Papua Nueva Guinea",
    "Dólar de fuego" to "Dólar fiyiano",
    "Vanuatu vatu" to "Vatu vanuatense",
    "Dólar de los Estados Unidos" to "Dólar estadounidense",
    "Cocinero Dólar de Islas" to "Dólar de Islas Cook",
    "PA'ANGA TONGAN" to "Pa'anga tongano",
    "Samoan tālā" to "Tālā samoana",
    "Dólar tuvaluan" to "Dólar tuvaluano"
)