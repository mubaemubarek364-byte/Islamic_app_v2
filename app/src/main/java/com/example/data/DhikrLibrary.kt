package com.example.data

data class DhikrItem(
    val id: Int,
    val category: String,
    val arabic: String,
    val latin: String,
    val amharicTranslit: String,
    val amharicMeaning: String,
    val englishMeaning: String,
    val recommendedCount: Int = 33
)

object DhikrLibrary {

    val categories = listOf("All", "Tasbih", "Istighfar", "Salawat", "Tahlil", "Protection", "Gratitude", "Quranic")

    val allDhikr: List<DhikrItem> = listOf(
        // 1–8: Core Tasbih / Tahmid / Takbir / Tahlil
        DhikrItem(
            id = 1,
            category = "Tasbih",
            arabic = "سُبْحَانَ اللَّهِ",
            latin = "Subhanallah",
            amharicTranslit = "ሱብሐነላህ",
            amharicMeaning = "ጥራት ለአላህ ይገባው",
            englishMeaning = "Glory be to Allah",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 2,
            category = "Gratitude",
            arabic = "الْحَمْدُ لِلَّهِ",
            latin = "Alhamdulillah",
            amharicTranslit = "አልሐምዱሊላህ",
            amharicMeaning = "ምስጋና ለአላህ ይገባው",
            englishMeaning = "Praise be to Allah",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 3,
            category = "Tasbih",
            arabic = "اللَّهُ أَكْبَرُ",
            latin = "Allahu Akbar",
            amharicTranslit = "አላሁ አክበር",
            amharicMeaning = "አላህ ታላቅ ነው",
            englishMeaning = "Allah is the Greatest",
            recommendedCount = 34
        ),
        DhikrItem(
            id = 4,
            category = "Tahlil",
            arabic = "لَا إِلَٰهَ إِلَّا اللَّهُ",
            latin = "La ilaha illallah",
            amharicTranslit = "ላ ኢላሀ ኢለላህ",
            amharicMeaning = "ከአላህ በስተቀር በእውነት የሚመለክ አምላክ የለም",
            englishMeaning = "There is no deity worthy of worship except Allah",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 5,
            category = "Istighfar",
            arabic = "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ وَأَتُوبُ إِلَيْهِ",
            latin = "Astaghfirullahal Azeem wa atubu ilayh",
            amharicTranslit = "አስተግፊሩላሀል ዐዚም ወአቱቡ ኢለይህ",
            amharicMeaning = "ታላቁን አላህ ምሕረት እጠይቃለሁ ወደ እርሱም እመለሳለሁ",
            englishMeaning = "I seek forgiveness from Allah the Almighty and repent to Him",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 6,
            category = "Tasbih",
            arabic = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
            latin = "Subhanallahi wa bihamdihi",
            amharicTranslit = "ሱብሐነላሂ ወቢሐምዲሂ",
            amharicMeaning = "ጥራት ለአላህ ይገባው ምስጋናም ለእርሱ ይሁን",
            englishMeaning = "Glory be to Allah and praise be to Him",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 7,
            category = "Tasbih",
            arabic = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ",
            latin = "Subhanallahi wa bihamdihi, Subhanallahil Azeem",
            amharicTranslit = "ሱብሐነላሂ ወቢሐምዲሂ ሱብሐነላሂል ዐዚም",
            amharicMeaning = "ጥራትና ምስጋና ለአላህ፤ ጥራት ለታላቁ አላህ ይገባው",
            englishMeaning = "Glory be to Allah and praise Him; Glory be to Allah the Supreme",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 8,
            category = "Protection",
            arabic = "لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            latin = "La hawla wa la quwwata illa billah",
            amharicTranslit = "ላ ሐውለ ወላ ቁወተ ኢላ ቢላህ",
            amharicMeaning = "ብልሃትም ኃይልም በአላህ ቢሆን እንጂ የለም",
            englishMeaning = "There is no power nor strength except through Allah",
            recommendedCount = 100
        ),
        // 9–14: Salawat & Great Praise
        DhikrItem(
            id = 9,
            category = "Salawat",
            arabic = "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَىٰ نَبِيِّنَا مُحَمَّدٍ",
            latin = "Allahumma salli wa sallim ala nabiyyina Muhammad",
            amharicTranslit = "አላሁመ ሰሊ ወሰሊም ዐላ ነቢዪና ሙሐመድ",
            amharicMeaning = "አላህ ሆይ! በነቢያችን ሙሐመድ ላይ ሰላትና ሰላም አውርድ",
            englishMeaning = "O Allah, send peace and blessings upon our Prophet Muhammad",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 10,
            category = "Salawat",
            arabic = "صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ",
            latin = "Sallallahu alayhi wa sallam",
            amharicTranslit = "ሰለላሁ ዐለይሂ ወሰለም",
            amharicMeaning = "የአላህ እዝነትና ሰላም በእርሳቸው ላይ ይሁን",
            englishMeaning = "May the peace and blessings of Allah be upon him",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 11,
            category = "Tasbih",
            arabic = "سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَلَا إِلَٰهَ إِلَّا اللَّهُ، وَاللَّهُ أَكْبَرُ",
            latin = "Subhanallah walhamdulillah wa la ilaha illallah wallahu Akbar",
            amharicTranslit = "ሱብሐነላህ ወልሐምዱሊላህ ወላ ኢላሀ ኢለላህ ወላሁ አክበር",
            amharicMeaning = "ጥራት ለአላህ፣ ምስጋና ለአላህ፣ ከአላህ በቀር አምላክ የለም፣ አላህ ታላቅ ነው",
            englishMeaning = "Glory be to Allah, praise be to Allah, none is worthy of worship but Allah, Allah is Greatest",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 12,
            category = "Tahlil",
            arabic = "لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ",
            latin = "La ilaha illallahu wahdahu la sharika lah, lahul mulku wa lahul hamd, wa huwa ala kulli shay'in qadeer",
            amharicTranslit = "ላ ኢላሀ ኢለላሁ ወሕደሁ ላ ሸሪከ ለህ ለሁል ሙልኩ ወለሁል ሐምዱ ወሁወ ዐላ ኩሊ ሸይኢን ቀዲር",
            amharicMeaning = "ከአላህ በቀር አምላክ የለም፤ አንድ ነው አጋር የለውም፤ ንግሥናና ምስጋና ለእርሱ ነው፤ በሁሉም ላይ ቻይ ነው",
            englishMeaning = "None has the right to be worshipped but Allah alone, with no partner; His is the dominion and praise, and He is able to do all things",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 13,
            category = "Protection",
            arabic = "حَسْبُنَا اللَّهُ وَنِعْمَ الْوَكِيلُ",
            latin = "Hasbunallahu wa ni'mal wakeel",
            amharicTranslit = "ሐስቡነላሁ ወኒዕመል ወኪል",
            amharicMeaning = "አላህ ይበቃናል፤ ምንኛ ያማረ መመኪያ ነው!",
            englishMeaning = "Allah is sufficient for us, and the best Disposer of affairs",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 14,
            category = "Protection",
            arabic = "حَسْبِيَ اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ عَلَيْهِ تَوَكَّلْتُ وَهُوَ رَبُّ الْعَرْشِ الْعَظِيمِ",
            latin = "Hasbiyallahu la ilaha illa huwa alayhi tawakkaltu wa huwa rabbul arshil azeem",
            amharicTranslit = "ሐስቢየላሁ ላ ኢላሀ ኢላ ሁወ ዐለይሂ ተወከልቱ ወሁወ ረቡል ዐርሺል ዐዚም",
            englishMeaning = "Allah is sufficient for me; there is no deity except Him. On Him I rely, and He is the Lord of the Great Throne",
            amharicMeaning = "አላህ ይበቃኛል ከእርሱ በቀር አምላክ የለም፤ በእርሱ ላይ ተመካሁ፤ እርሱም የታላቁ ዐርሽ ጌታ ነው",
            recommendedCount = 7
        ),
        // 15–22: Istighfar & Forgiveness
        DhikrItem(
            id = 15,
            category = "Istighfar",
            arabic = "أَسْتَغْفِرُ اللَّهَ",
            latin = "Astaghfirullah",
            amharicTranslit = "አስተግፊሩላህ",
            amharicMeaning = "አላህን ምሕረት እጠይቃለሁ",
            englishMeaning = "I seek forgiveness from Allah",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 16,
            category = "Istighfar",
            arabic = "رَبِّ اغْفِرْ لِي وَتُبْ عَلَيَّ إِنَّكَ أَنْتَ التَّوَّابُ الرَّحِيمُ",
            latin = "Rabbighfir li wa tub alayya innaka antat tawwabur raheem",
            amharicTranslit = "ረቢግፊር ሊ ወቱብ ዐለየ ኢነከ አንተት ተዋቡር ረሒም",
            amharicMeaning = "ጌታዬ ሆይ! ማረኝ፤ ተውባዬንም ተቀበል፤ አንተ ተውባን ተቀባይ አዛኝ ነህና",
            englishMeaning = "My Lord, forgive me and accept my repentance, for You are the Ever-Accepting of repentance, the Merciful",
            recommendedCount = 100
        ),
        DhikrItem(
            id = 17,
            category = "Istighfar",
            arabic = "اللَّهُمَّ إِنَّكَ عَفُوٌّ تُحِبُّ الْعَفْوَ فَاعْفُ عَنِّي",
            latin = "Allahumma innaka afuwwun tuhibbul afwa fa'fu anni",
            amharicTranslit = "አላሁመ ኢነከ ዐፉዉን ቱሒቡል ዐፍወ ፋዕፉ ዐኒ",
            amharicMeaning = "አላህ ሆይ! አንተ ይቅር ባይ ነህ፤ ይቅርታንም ትወዳለህ፤ ስለዚህ ይቅር በለኝ",
            englishMeaning = "O Allah, You are Pardoning and You love to pardon, so pardon me",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 18,
            category = "Istighfar",
            arabic = "لَا إِلَٰهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ",
            latin = "La ilaha illa anta subhanaka inni kuntu minaz zalimeen",
            amharicTranslit = "ላ ኢላሀ ኢላ አንተ ሱብሐነከ ኢኒ ኩንቱ ሚነዝ ዛሊሚን",
            amharicMeaning = "ከአንተ በቀር አምላክ የለም፤ ጥራት ይገባህ፤ እኔ ከበዳዮች ነበርኩ",
            englishMeaning = "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers",
            recommendedCount = 40
        ),
        DhikrItem(
            id = 19,
            category = "Istighfar",
            arabic = "اللَّهُمَّ اغْفِرْ لِي وَلِوَالِدَيَّ وَلِلْمُؤْمِنِينَ وَالْمُؤْمِنَاتِ",
            latin = "Allahummaghfir li wa liwalidayya wa lil mu'mineena wal mu'minat",
            amharicTranslit = "አላሁመግፊር ሊ ወሊዋሊደየ ወሊልሙእሚኒነ ወልሙእሚናት",
            amharicMeaning = "አላህ ሆይ! ለእኔ፣ ለወላጆቼና ለምእመናን ሁሉ ምሕረት አድርግ",
            englishMeaning = "O Allah, forgive me, my parents, and all believing men and women",
            recommendedCount = 10
        ),
        DhikrItem(
            id = 20,
            category = "Istighfar",
            arabic = "أَسْتَغْفِرُ اللَّهَ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ الْحَيَّ الْقَيُّومَ وَأَتُوبُ إِلَيْهِ",
            latin = "Astaghfirullahal lazi la ilaha illa huwal hayyul qayyum wa atubu ilayh",
            amharicTranslit = "አስተግፊሩላሀል ለዚ ላ ኢላሀ ኢላ ሁወል ሐዩል ቀዩም ወአቱቡ ኢለይህ",
            amharicMeaning = "ከእርሱ በቀር አምላክ የሌለውን፣ ሕያውና ራሱን ቻይ የሆነውን አላህ ምሕረት እጠይቃለሁ",
            englishMeaning = "I seek forgiveness from Allah, besides whom there is none worthy of worship, the Ever-Living, the Sustainer",
            recommendedCount = 3
        ),
        // 21–28: Protection & Morning/Evening Adhkar
        DhikrItem(
            id = 21,
            category = "Protection",
            arabic = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            latin = "Bismillahil lazi la yadurru ma'asmihi shay'un fil ardi wa la fis sama'i wa huwas sami'ul aleem",
            amharicTranslit = "ቢስሚላሂል ለዚ ላ የዱሩ መዐስሚሂ ሸይኡን ፊል አርዲ ወላ ፊሰማኢ ወሁወ ሰሚዑል ዐሊም",
            amharicMeaning = "ስሙ ከተጠቀሰ በምድርም በሰማይም ምንም ነገር በማይጎዳው በአላህ ስም፤ እርሱ ሰሚው አዋቂው ነው",
            englishMeaning = "In the name of Allah, with whose name nothing on earth or in heaven harms, and He is the All-Hearing, All-Knowing",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 22,
            category = "Protection",
            arabic = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ",
            latin = "A'uzu bikalimatillahit tammati min sharri ma khalaq",
            amharicTranslit = "አዑዙ ቢከሊማቲላሂት ታማቲ ሚን ሸሪ ማ ኸለቅ",
            amharicMeaning = "ከፈጠረው ፍጡር ክፋት ሁሉ በአላህ ሙሉ ቃላት እጠበቃለሁ",
            englishMeaning = "I seek refuge in the perfect words of Allah from the evil of what He created",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 23,
            category = "Protection",
            arabic = "يَا حَيُّ يَا قَيُّومُ بِرَحْمَتِكَ أَسْتَغِيثُ",
            latin = "Ya Hayyu ya Qayyum birahmatika astagheeth",
            amharicTranslit = "ያ ሐዩ ያ ቀዩም ቢረሕመቲከ አስተጊስ",
            amharicMeaning = "አንተ ሕያው አንተ ራስህን ቻይ ሆይ! በእዝነትህ እርዳታ እለምናለሁ",
            englishMeaning = "O Ever-Living, O Sustainer, in Your mercy I seek relief",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 24,
            category = "Protection",
            arabic = "اللَّهُمَّ عَافِنِي فِي بَدَنِي، اللَّهُمَّ عَافِنِي فِي سَمْعِي، اللَّهُمَّ عَافِنِي فِي بَصَرِي",
            latin = "Allahumma afini fi badani, Allahumma afini fi sam'i, Allahumma afini fi basari",
            amharicTranslit = "አላሁመ ዓፊኒ ፊ በደኒ አላሁመ ዓፊኒ ፊ ሰምዒ አላሁመ ዓፊኒ ፊ በሰሪ",
            amharicMeaning = "አላህ ሆይ! በሰውነቴ፣ በመስማቴ እና በማየቴ ጤንነትን ስጠኝ",
            englishMeaning = "O Allah, grant me health in my body, hearing, and sight",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 25,
            category = "Protection",
            arabic = "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            latin = "Bismillahi tawakkaltu alallah wa la hawla wa la quwwata illa billah",
            amharicTranslit = "ቢስሚላሂ ተወከልቱ ዐለላህ ወላ ሐውለ ወላ ቁወተ ኢላ ቢላህ",
            amharicMeaning = "በአላህ ስም በአላህ ላይ ተመካሁ፤ ኃይልም ብልሃትም በአላህ እንጂ የለም",
            englishMeaning = "In the name of Allah, I place my trust in Allah; there is no power or strength except through Allah",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 26,
            category = "Protection",
            arabic = "رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ نَبِيًّا",
            latin = "Raditu billahi rabban wa bil islami deenan wa bi Muhammadin nabiyya",
            amharicTranslit = "ረዲቱ ቢላሂ ረበን ወቢል ኢስላሚ ዲነን ወቢሙሐመዲን ነቢየን",
            amharicMeaning = "አላህን ጌታዬ፣ ኢስላምን ሃይማኖቴ፣ ሙሐመድንም ነቢዬ በመሆን ተደስቻለሁ",
            englishMeaning = "I am pleased with Allah as my Lord, Islam as my religion, and Muhammad as my Prophet",
            recommendedCount = 3
        ),
        // 27–33: Gratitude & Guidance
        DhikrItem(
            id = 27,
            category = "Gratitude",
            arabic = "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ",
            latin = "Alhamdulillahi rabbil alameen",
            amharicTranslit = "አልሐምዱሊላሂ ረቢል ዓለሚን",
            amharicMeaning = "ምስጋና ለዓለማት ጌታ ለአላህ ይገባው",
            englishMeaning = "All praise is due to Allah, Lord of the worlds",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 28,
            category = "Gratitude",
            arabic = "الْحَمْدُ لِلَّهِ حَمْدًا كَثِيرًا طَيِّبًا مُبَارَكًا فِيهِ",
            latin = "Alhamdulillahi hamdan katheeran tayyiban mubarakan feeh",
            amharicTranslit = "አልሐምዱሊላሂ ሐምደን ከሲረን ጠይበን ሙባረከን ፊህ",
            amharicMeaning = "ብዙ፣ ንጹሕ እና የተባረከ ምስጋና ለአላህ ይገባው",
            englishMeaning = "Abundant, pure, and blessed praise be to Allah",
            recommendedCount = 10
        ),
        DhikrItem(
            id = 29,
            category = "Gratitude",
            arabic = "اللَّهُمَّ أَعِنِّي عَلَىٰ ذِكْرِكَ وَشُكْرِكَ وَحُسْنِ عِبَادَتِكَ",
            latin = "Allahumma a'inni ala zikrika wa shukrika wa husni ibadatik",
            amharicTranslit = "አላሁመ አዒኒ ዐላ ዚክሪከ ወሹክሪከ ወሑስኒ ዒባደቲክ",
            amharicMeaning = "አላህ ሆይ! አንተን በማውሳት፣ በማመስገንና በማምለክ ላይ እርዳኝ",
            englishMeaning = "O Allah, help me to remember You, thank You, and worship You well",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 30,
            category = "Gratitude",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي بِنِعْمَتِهِ تَتِمُّ الصَّالِحَاتُ",
            latin = "Alhamdulillahil lazi bini'matihi tatimmus salihat",
            amharicTranslit = "አልሐምዱሊላሂል ለዚ ቢኒዕመቲሂ ተቲሙስ ሳሊሓት",
            amharicMeaning = "በጸጋው መልካም ነገሮች ሁሉ ለሚፈጸሙት አላህ ምስጋና ይገባው",
            englishMeaning = "Praise be to Allah by whose favor good deeds are accomplished",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 31,
            category = "Quranic",
            arabic = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
            latin = "Rabbana atina fid dunya hasanatan wa fil akhirati hasanatan wa qina azaban nar",
            amharicTranslit = "ረበና አቲና ፊዱንያ ሐሰነተን ወፊል አኺረቲ ሐሰነተን ወቂና ዐዛበናር",
            amharicMeaning = "ጌታችን ሆይ! በዱንያም በአኺራም መልካምን ስጠን፤ ከእሳት ቅጣትም ጠብቀን",
            englishMeaning = "Our Lord, grant us good in this world and the Hereafter, and protect us from the Fire",
            recommendedCount = 7
        ),
        DhikrItem(
            id = 32,
            category = "Quranic",
            arabic = "رَبِّ زِدْنِي عِلْمًا",
            latin = "Rabbi zidni ilma",
            amharicTranslit = "ረቢ ዚድኒ ዒልማ",
            amharicMeaning = "ጌታዬ ሆይ! ዕውቀትን ጨምርልኝ",
            englishMeaning = "My Lord, increase me in knowledge",
            recommendedCount = 7
        ),
        DhikrItem(
            id = 33,
            category = "Quranic",
            arabic = "رَبَّنَا لَا تُزِغْ قُلُوبَنَا بَعْدَ إِذْ هَدَيْتَنَا",
            latin = "Rabbana la tuzigh qulubana ba'da iz hadaytana",
            amharicTranslit = "ረበና ላ ቱዚግ ቁሉበና በዕደ ኢዝ ሀደይተና",
            amharicMeaning = "ጌታችን ሆይ! ቀጥተኛውን መንገድ ከመራኸን በኋላ ልቦቻችንን አታዘምብል",
            englishMeaning = "Our Lord, let not our hearts deviate after You have guided us",
            recommendedCount = 3
        ),
        // 34–40: Guidance, Heart, Rizq & Comprehensive Adhkar
        DhikrItem(
            id = 34,
            category = "Quranic",
            arabic = "رَّبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            latin = "Rabbir hamhuma kama rabbayani sagheera",
            amharicTranslit = "ረቢር ሐምሁማ ከማ ረበያኒ ሰጊራ",
            amharicMeaning = "ጌታዬ ሆይ! ወላጆቼን በሕፃንነቴ እንዳሳደጉኝ እዘንላቸው",
            englishMeaning = "My Lord, have mercy upon my parents as they raised me when I was small",
            recommendedCount = 7
        ),
        DhikrItem(
            id = 35,
            category = "Quranic",
            arabic = "رَبِّ اشْرَحْ لِي صَدْرِي وَيَسِّرْ لِي أَمْرِي",
            latin = "Rabbish rahli sadri wa yassirli amri",
            amharicTranslit = "ረቢሽረሕ ሊ ሰድሪ ወየሲር ሊ አምሪ",
            amharicMeaning = "ጌታዬ ሆይ! ልቤን አስፋልኝ፤ ነገሬንም አቅልልኝ",
            englishMeaning = "My Lord, expand my chest for me and ease my task for me",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 36,
            category = "Tahlil",
            arabic = "يَا مُقَلِّبَ الْقُلُوبِ ثَبِّتْ قَلْبِي عَلَىٰ دِينِكَ",
            latin = "Ya muqallibal qulub thabbit qalbi ala deenik",
            amharicTranslit = "ያ ሙቀሊበል ቁሉብ ሰቢት ቀልቢ ዐላ ዲኒክ",
            amharicMeaning = "ልቦችን ገልባጭ ሆይ! ልቤን በሃይማኖትህ ላይ አጽናው",
            englishMeaning = "O Turner of hearts, keep my heart firm upon Your religion",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 37,
            category = "Tasbih",
            arabic = "سُبْحَانَ رَبِّيَ الْعَظِيمِ",
            latin = "Subhana rabbiyal azeem",
            amharicTranslit = "ሱብሐነ ረቢየል ዐዚም",
            amharicMeaning = "ታላቁ ጌታዬ ጥራት ይገባው",
            englishMeaning = "Glory be to my Lord, the Almighty",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 38,
            category = "Tasbih",
            arabic = "سُبْحَانَ رَبِّيَ الْأَعْلَىٰ",
            latin = "Subhana rabbiyal a'la",
            amharicTranslit = "ሱብሐነ ረቢየል አዕላ",
            amharicMeaning = "ከፍ ያለው ጌታዬ ጥራት ይገባው",
            englishMeaning = "Glory be to my Lord, the Most High",
            recommendedCount = 33
        ),
        DhikrItem(
            id = 39,
            category = "Gratitude",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا",
            latin = "Allahumma inni as'aluka ilman nafi'an wa rizqan tayyiban wa amalan mutaqabbala",
            amharicTranslit = "አላሁመ ኢኒ አስአሉከ ዒልመን ናፊዐን ወሪዝቀን ጠይበን ወዐመለን ሙተቀበላ",
            amharicMeaning = "አላህ ሆይ! ጠቃሚ ዕውቀት፣ ንጹሕ ሲሳይና ተቀባይነት ያለው ሥራ እጠይቅሃለሁ",
            englishMeaning = "O Allah, I ask You for beneficial knowledge, pure provision, and accepted deeds",
            recommendedCount = 3
        ),
        DhikrItem(
            id = 40,
            category = "Tahlil",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْهُدَىٰ وَالتُّقَىٰ وَالْعَفَافَ وَالْغِنَىٰ",
            latin = "Allahumma inni as'alukal huda wat tuqa wal afafa wal ghina",
            amharicTranslit = "አላሁመ ኢኒ አስአሉከል ሁዳ ወቱቃ ወልዐፋፈ ወልጊና",
            amharicMeaning = "አላህ ሆይ! ቅን መንገድን፣ ፈሪሃ አላህነትን፣ ጥብቅነትንና ብልጽግናን እጠይቅሃለሁ",
            englishMeaning = "O Allah, I ask You for guidance, piety, chastity, and self-sufficiency",
            recommendedCount = 3
        )
    )

    fun findById(id: Int): DhikrItem? = allDhikr.find { it.id == id }

    fun findByName(name: String): DhikrItem? {
        val clean = name.trim().lowercase()
        return allDhikr.find {
            it.latin.lowercase() == clean ||
                it.amharicTranslit.lowercase() == clean ||
                it.arabic == name.trim() ||
                it.latin.lowercase().contains(clean) && clean.length >= 5
        }
    }
}
