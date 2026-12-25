package com.example.data

data class DhikrItem(
    val id: Int,
    val category: String,
    val arabic: String,
    val latin: String,
    val amharicTranslit: String,
    val amharicMeaning: String,
    val englishMeaning: String,
    val assetPath: String,
    val durationSec: Int = 15,
    val recommendedCount: Int = 33
)

/**
 * 40 Authentic Hisn al-Muslim Azkar paired 1-to-1 with bundled real human-voice
 * Arabic MP3 recordings in app/src/main/assets/dhikr/ (100% offline, zero TTS).
 */
object DhikrLibrary {

    val categories = listOf(
        "All",
        "Tasbih",
        "Istighfar",
        "Salawat",
        "After Prayer",
        "Morning/Evening",
        "Protection",
        "Distress",
        "Daily",
        "Quranic"
    )

    val allDhikr: List<DhikrItem> = listOf(
        // 1–5: Core Short Tasbih, Istighfar, Salawat, Tahlil
        DhikrItem(
            id = 1,
            category = "Tasbih",
            arabic = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
            latin = "Subhanallahi wa bihamdihi",
            amharicTranslit = "ሱብሐነላሂ ወቢሐምዲሂ",
            amharicMeaning = "ጥራት ለአላህ ይገባው ምስጋናም ለእርሱ ይሁን",
            englishMeaning = "Glory be to Allah and praise be to Him",
            assetPath = "dhikr/dhikr_91.mp3",
            durationSec = 5,
            recommendedCount = 100
        ),
        DhikrItem(
            id = 2,
            category = "Tasbih",
            arabic = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، عَدَدَ خَلْقِهِ، وَرِضَا نَفْسِهِ، وَزِنَةَ عَرْشِهِ، وَمِدَادَ كَلِمَاتِهِ",
            latin = "Subhanallahi wa bihamdihi: adada khalqihi, wa rida nafsihi, wa zinata arshihi, wa midada kalimatihi",
            amharicTranslit = "ሱብሐነላሂ ወቢሐምዲሂ ዐደደ ኸልቂሂ ወሪዳ ነፍሲሂ ወዚነተ ዐርሺሂ ወሚዳደ ከሊማቲሂ",
            amharicMeaning = "በፍጥረቱ ብዛት፣ በራሱ ውዴታ፣ በዐርሹ ክብደትና በቃላቱ ቀለም መጠን ጥራትና ምስጋና ለአላህ ይገባው",
            englishMeaning = "Glory and praise be to Allah, as much as His creation, His pleasure, the weight of His Throne, and the ink of His words",
            assetPath = "dhikr/dhikr_94.mp3",
            durationSec = 16,
            recommendedCount = 3
        ),
        DhikrItem(
            id = 3,
            category = "Istighfar",
            arabic = "أَسْتَغْفِرُ اللَّهَ وَأَتُوبُ إِلَيْهِ",
            latin = "Astaghfirullah wa atubu ilayh",
            amharicTranslit = "አስተግፊሩላህ ወአቱቡ ኢለይህ",
            amharicMeaning = "አላህን ምሕረት እጠይቃለሁ ወደ እርሱም እመለሳለሁ",
            englishMeaning = "I seek forgiveness from Allah and repent to Him",
            assetPath = "dhikr/dhikr_96.mp3",
            durationSec = 8,
            recommendedCount = 100
        ),
        DhikrItem(
            id = 4,
            category = "Salawat",
            arabic = "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى نَبِيِّنَا مُحَمَّدٍ",
            latin = "Allahumma salli wa sallim ala nabiyyina Muhammad",
            amharicTranslit = "አላሁመ ሰሊ ወሰሊም ዐላ ነቢዪና ሙሐመድ",
            amharicMeaning = "አላህ ሆይ! በነቢያችን ሙሐመድ ላይ ሰላትና ሰላም አውርድ",
            englishMeaning = "O Allah, send peace and blessings upon our Prophet Muhammad",
            assetPath = "dhikr/dhikr_98.mp3",
            durationSec = 10,
            recommendedCount = 10
        ),
        DhikrItem(
            id = 5,
            category = "Tasbih",
            arabic = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            latin = "La ilaha illallahu wahdahu la sharika lah, lahul mulku wa lahul hamd, wa huwa ala kulli shay'in qadeer",
            amharicTranslit = "ላ ኢላሀ ኢለላሁ ወሕደሁ ላ ሸሪከ ለህ ለሁል ሙልኩ ወለሁል ሐምዱ ወሁወ ዐላ ኩሊ ሸይኢን ቀዲር",
            amharicMeaning = "ከአላህ በቀር አምላክ የለም፤ አንድ ነው አጋር የለውም፤ ንግሥናና ምስጋና ለእርሱ ነው፤ በሁሉም ላይ ቻይ ነው",
            englishMeaning = "None has the right to be worshipped but Allah alone, with no partner; His is the dominion and praise, and He is able to do all things",
            assetPath = "dhikr/dhikr_93.mp3",
            durationSec = 15,
            recommendedCount = 100
        ),
        // 6–14: Morning/Evening Essentials & Sayyidul Istighfar
        DhikrItem(
            id = 6,
            category = "Istighfar",
            arabic = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ",
            latin = "Allahumma anta rabbi la ilaha illa ant, khalaqtani wa ana abduk...",
            amharicTranslit = "አላሁመ አንተ ረቢ ላ ኢላሀ ኢላ አንት ኸለቅተኒ ወአነ ዐብዱክ (ሰይዱል ኢስቲግፋር)",
            amharicMeaning = "ሰይዱል ኢስቲግፋር — አላህ ሆይ! አንተ ጌታዬ ነህ ከአንተ በቀር አምላክ የለም፤ ወንጀሌን ማረኝ",
            englishMeaning = "Sayyidul Istighfar — The master supplication for seeking Allah's forgiveness",
            assetPath = "dhikr/dhikr_79.mp3",
            durationSec = 27,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 7,
            category = "Protection",
            arabic = "حَسْبِيَ اللَّهُ لَا إِلَهَ إِلَّا هُوَ عَلَيْهِ تَوَكَّلْتُ وَهُوَ رَبُّ الْعَرْشِ الْعَظِيمِ",
            latin = "Hasbiyallahu la ilaha illa huwa alayhi tawakkaltu wa huwa rabbul arshil azeem",
            amharicTranslit = "ሐስቢየላሁ ላ ኢላሀ ኢላ ሁወ ዐለይሂ ተወከልቱ ወሁወ ረቡል ዐርሺል ዐዚም",
            amharicMeaning = "አላህ ይበቃኛል ከእርሱ በቀር አምላክ የለም፤ በእርሱ ላይ ተመካሁ፤ እርሱም የታላቁ ዐርሽ ጌታ ነው",
            englishMeaning = "Allah is sufficient for me; there is no deity except Him. On Him I rely, Lord of the Great Throne",
            assetPath = "dhikr/dhikr_83.mp3",
            durationSec = 10,
            recommendedCount = 7
        ),
        DhikrItem(
            id = 8,
            category = "Protection",
            arabic = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            latin = "Bismillahil lazi la yadurru ma'asmihi shay'un fil ardi wa la fis sama'i wa huwas sami'ul aleem",
            amharicTranslit = "ቢስሚላሂል ለዚ ላ የዱሩ መዐስሚሂ ሸይኡን ፊል አርዲ ወላ ፊሰማኢ ወሁወ ሰሚዑል ዐሊም",
            amharicMeaning = "ስሙ ከተጠቀሰ በምድርም በሰማይም ምንም ነገር በማይጎዳው በአላህ ስም፤ እርሱ ሰሚው አዋቂው ነው",
            englishMeaning = "In the name of Allah, with whose name nothing on earth or heaven harms, the All-Hearing, All-Knowing",
            assetPath = "dhikr/dhikr_86.mp3",
            durationSec = 12,
            recommendedCount = 3
        ),
        DhikrItem(
            id = 9,
            category = "Morning/Evening",
            arabic = "رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ نَبِيًّا",
            latin = "Raditu billahi rabban wa bil islami deenan wa bi Muhammadin nabiyya",
            amharicTranslit = "ረዲቱ ቢላሂ ረበን ወቢል ኢስላሚ ዲነን ወቢሙሐመዲን ነቢየን",
            amharicMeaning = "አላህን ጌታዬ፣ ኢስላምን ሃይማኖቴ፣ ሙሐመድንም ነቢዬ በመሆን ተደስቻለሁ",
            englishMeaning = "I am pleased with Allah as my Lord, Islam as my religion, and Muhammad as my Prophet",
            assetPath = "dhikr/dhikr_87.mp3",
            durationSec = 13,
            recommendedCount = 3
        ),
        DhikrItem(
            id = 10,
            category = "Protection",
            arabic = "يَا حَيُّ يَا قَيُّومُ بِرَحْمَتِكَ أَسْتَغِيثُ أَصْلِحْ لِي شَأْنِي كُلَّهُ وَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ",
            latin = "Ya Hayyu ya Qayyum birahmatika astagheeth, aslih li sha'ni kullah...",
            amharicTranslit = "ያ ሐዩ ያ ቀዩም ቢረሕመቲከ አስተጊስ አስሊሕ ሊ ሸእኒ ኩለሁ",
            amharicMeaning = "አንተ ሕያው ራስህን ቻይ ሆይ! በእዝነትህ እርዳታ እለምናለሁ፤ ነገሬን ሁሉ አስተካክልልኝ",
            englishMeaning = "O Ever-Living, O Sustainer, in Your mercy I seek relief; set right all my affairs",
            assetPath = "dhikr/dhikr_88.mp3",
            durationSec = 15,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 11,
            category = "Protection",
            arabic = "اللَّهُمَّ عَافِنِي فِي بَدَنِي، اللَّهُمَّ عَافِنِي فِي سَمْعِي، اللَّهُمَّ عَافِنِي فِي بَصَرِي، لَا إِلَهَ إِلَّا أَنْتَ",
            latin = "Allahumma afini fi badani, Allahumma afini fi sam'i, Allahumma afini fi basari",
            amharicTranslit = "አላሁመ ዓፊኒ ፊ በደኒ አላሁመ ዓፊኒ ፊ ሰምዒ አላሁመ ዓፊኒ ፊ በሰሪ",
            amharicMeaning = "አላህ ሆይ! በሰውነቴ፣ በመስማቴ እና በማየቴ ጤንነትን ስጠኝ፤ ከአንተ በቀር አምላክ የለም",
            englishMeaning = "O Allah, grant me health in my body, hearing, and sight, and refuge from disbelief and poverty",
            assetPath = "dhikr/dhikr_82.mp3",
            durationSec = 32,
            recommendedCount = 3
        ),
        DhikrItem(
            id = 12,
            category = "Daily",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا",
            latin = "Allahumma inni as'aluka ilman nafi'an wa rizqan tayyiban wa amalan mutaqabbala",
            amharicTranslit = "አላሁመ ኢኒ አስአሉከ ዒልመን ናፊዐን ወሪዝቀን ጠይበን ወዐመለን ሙተቀበላ",
            amharicMeaning = "አላህ ሆይ! ጠቃሚ ዕውቀት፣ ንጹሕ ሲሳይና ተቀባይነት ያለው ሥራ እጠይቅሃለሁ",
            englishMeaning = "O Allah, I ask You for beneficial knowledge, pure provision, and accepted deeds",
            assetPath = "dhikr/dhikr_95.mp3",
            durationSec = 12,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 13,
            category = "Protection",
            arabic = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ",
            latin = "A'uzu bikalimatillahit tammati min sharri ma khalaq",
            amharicTranslit = "አዑዙ ቢከሊማቲላሂት ታማቲ ሚን ሸሪ ማ ኸለቅ",
            amharicMeaning = "ከፈጠረው ፍጡር ክፋት ሁሉ በአላህ ሙሉ ቃላት እጠበቃለሁ",
            englishMeaning = "I seek refuge in the perfect words of Allah from the evil of what He created",
            assetPath = "dhikr/dhikr_97.mp3",
            durationSec = 10,
            recommendedCount = 3
        ),
        DhikrItem(
            id = 14,
            category = "Protection",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي الدُّنْيَا وَالْآخِرَةِ",
            latin = "Allahumma inni as'alukal afwa wal afiyata fid dunya wal akhirah",
            amharicTranslit = "አላሁመ ኢኒ አስአሉከል ዐፍወ ወልዓፊየተ ፊዱንያ ወልአኺረህ",
            amharicMeaning = "አላህ ሆይ! በዱንያም በአኺራም ይቅርታንና ጤናማ ሰላምን እጠይቅሃለሁ",
            englishMeaning = "O Allah, I ask You for pardon and well-being in this world and the Hereafter",
            assetPath = "dhikr/dhikr_84.mp3",
            durationSec = 36,
            recommendedCount = 1
        ),
        // 15–19: Morning & Evening Adhkar
        DhikrItem(
            id = 15,
            category = "Morning/Evening",
            arabic = "أَصْبَحْنَا وَأَصْبَحَ الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ",
            latin = "Asbahna wa asbahal mulku lillah, walhamdulillah, la ilaha illallah...",
            amharicTranslit = "አስበሕና ወአስበሐል ሙልኩ ሊላህ ወልሐምዱሊላህ",
            amharicMeaning = "ንግሥና ሁሉ የአላህ ሆኖ ነጋልን፤ ምስጋናም ለአላህ ይገባው",
            englishMeaning = "We have reached the morning and all sovereignty belongs to Allah, all praise is due to Allah",
            assetPath = "dhikr/dhikr_77.mp3",
            durationSec = 54,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 16,
            category = "Morning/Evening",
            arabic = "اللَّهُمَّ بِكَ أَصْبَحْنَا، وَبِكَ أَمْسَيْنَا، وَبِكَ نَحْيَا، وَبِكَ نَمُوتُ، وَإِلَيْكَ النُّشُورُ",
            latin = "Allahumma bika asbahna, wa bika amsayna, wa bika nahya, wa bika namut, wa ilaykan nushur",
            amharicTranslit = "አላሁመ ቢከ አስበሕና ወቢከ አምሰይና ወቢከ ነሕያ ወቢከ ነሙቱ ወኢለይከኑሹር",
            amharicMeaning = "አላህ ሆይ! በአንተ ነጋልን፣ በአንተ አመሸን፣ በአንተ እንኖራለን፣ በአንተ እንሞታለን፣ መመለሻችንም ወደ አንተ ነው",
            englishMeaning = "O Allah, by You we enter morning and evening, by You we live and die, and to You is the resurrection",
            assetPath = "dhikr/dhikr_78.mp3",
            durationSec = 23,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 17,
            category = "Morning/Evening",
            arabic = "اللَّهُمَّ مَا أَصْبَحَ بِي مِنْ نِعْمَةٍ أَوْ بِأَحَدٍ مِنْ خَلْقِكَ فَمِنْكَ وَحْدَكَ لَا شَرِيكَ لَكَ، فَلَكَ الْحَمْدُ وَلَكَ الشُّكْرُ",
            latin = "Allahumma ma asbaha bi min ni'matin... faminka wahdaka la sharika lak",
            amharicTranslit = "አላሁመ ማ አስበሐ ቢ ሚን ኒዕመቲን ፈሚንከ ወሕደከ ላ ሸሪከ ለክ",
            amharicMeaning = "አላህ ሆይ! ከአንተ የደረሰኝ ጸጋ ሁሉ ከአንተ ብቻ ነው፤ ምስጋናና ውዳሴ ለአንተ ይገባው",
            englishMeaning = "O Allah, whatever blessing I or any of Your creation have received this morning is from You alone",
            assetPath = "dhikr/dhikr_81.mp3",
            durationSec = 11,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 18,
            category = "Morning/Evening",
            arabic = "اللَّهُمَّ عَالِمَ الْغَيْبِ وَالشَّهَادَةِ، فَاطِرَ السَّمَاوَاتِ وَالْأَرْضِ، رَبَّ كُلِّ شَيْءٍ وَمَلِيكَهُ",
            latin = "Allahumma alimal ghaybi wash-shahadah, fatiras samawati wal ard...",
            amharicTranslit = "አላሁመ ዓሊመል ገይቢ ወሸሃደህ ፋጢረ ሰማዋቲ ወልአርድ",
            amharicMeaning = "የሩቁንም የቅርቡንም አዋቂ፣ የሰማያትና የምድር ፈጣሪ አላህ ሆይ! ከነፍሴ ክፋት በአንተ እጠበቃለሁ",
            englishMeaning = "O Allah, Knower of the unseen and seen, Creator of heavens and earth, protect me from the evil of myself",
            assetPath = "dhikr/dhikr_85.mp3",
            durationSec = 28,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 19,
            category = "Morning/Evening",
            arabic = "أَصْبَحْنَا عَلَى فِطْرَةِ الْإِسْلَامِ، وَعَلَى كَلِمَةِ الْإِخْلَاصِ، وَعَلَى دِينِ نَبِيِّنَا مُحَمَّدٍ",
            latin = "Asbahna ala fitratil Islam, wa ala kalimatil ikhlas, wa ala deeni nabiyyina Muhammad",
            amharicTranslit = "አስበሕና ዐላ ፊጥረቲል ኢስላም ወዐላ ከሊመቲል ኢኽላስ",
            amharicMeaning = "በኢስላም ተፈጥሮ፣ በተውሒድ ቃልና በነቢያችን ሙሐመድ ሃይማኖት ላይ ነጋልን",
            englishMeaning = "We have reached the morning upon the natural religion of Islam and the word of pure devotion",
            assetPath = "dhikr/dhikr_90.mp3",
            durationSec = 23,
            recommendedCount = 1
        ),
        // 20–24: After Prayer Adhkar
        DhikrItem(
            id = 20,
            category = "After Prayer",
            arabic = "أَسْتَغْفِرُ اللَّهَ (ثَلَاثًا) اللَّهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ",
            latin = "Astaghfirullah (3x). Allahumma antas salam wa minkas salam, tabarakta ya zal jalali wal ikram",
            amharicTranslit = "አስተግፊሩላህ (3×) አላሁመ አንተ ሰላም ወሚንከ ሰላም ተባረክተ ያ ዘልጀላሊ ወልኢክራም",
            amharicMeaning = "አላህን ምሕረት እጠይቃለሁ (3×)፤ አላህ ሆይ አንተ ሰላም ነህ ሰላምም ከአንተ ነው",
            englishMeaning = "I seek Allah's forgiveness (3x). O Allah, You are Peace and from You is peace, Blessed are You",
            assetPath = "dhikr/dhikr_66.mp3",
            durationSec = 21,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 21,
            category = "After Prayer",
            arabic = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، اللَّهُمَّ لَا مَانِعَ لِمَا أَعْطَيْتَ",
            latin = "La ilaha illallahu wahdahu la sharika lah... Allahumma la mani'a lima a'tayt",
            amharicTranslit = "ላ ኢላሀ ኢለላሁ ወሕደሁ... አላሁመ ላ ማኒዐ ሊማ አዕጠይት",
            amharicMeaning = "አላህ ሆይ! አንተ የሰጠኸውን ከልካይ፣ የከለከልከውንም ሰጪ የለም",
            englishMeaning = "None has the right to be worshipped but Allah alone; O Allah, none can withhold what You give",
            assetPath = "dhikr/dhikr_67.mp3",
            durationSec = 23,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 22,
            category = "Tasbih",
            arabic = "سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَاللَّهُ أَكْبَرُ",
            latin = "Subhanallah, Alhamdulillah, Allahu Akbar",
            amharicTranslit = "ሱብሐነላህ፣ አልሐምዱሊላህ፣ አላሁ አክበር",
            amharicMeaning = "ጥራት ለአላህ፣ ምስጋና ለአላህ፣ አላህ ታላቅ ነው (ከሰላት በኋላ 33×)",
            englishMeaning = "Glory be to Allah, Praise be to Allah, Allah is the Greatest (33x each after prayer)",
            assetPath = "dhikr/dhikr_69.mp3",
            durationSec = 24,
            recommendedCount = 33
        ),
        DhikrItem(
            id = 23,
            category = "Quranic",
            arabic = "اللَّهُ لَا إِلَهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ (آيَةُ الْكُرْسِيِّ)",
            latin = "Ayat al-Kursi — Allahu la ilaha illa huwal hayyul qayyum",
            amharicTranslit = "አያተል ኩርሲ — አላሁ ላ ኢላሀ ኢላ ሁወል ሐዩል ቀዩም",
            amharicMeaning = "አያተል ኩርሲ — ከሰላት በኋላ፣ ጠዋትና ማታ የሚነበብ ታላቅ የቁርኣን አንቀጽ",
            englishMeaning = "Ayat al-Kursi (Al-Baqarah 2:255) — The Verse of the Throne",
            assetPath = "dhikr/dhikr_71.mp3",
            durationSec = 59,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 24,
            category = "After Prayer",
            arabic = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، يُحْيِي وَيُمِيتُ، وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            latin = "La ilaha illallahu wahdahu... yuhyi wa yumeet, wa huwa ala kulli shay'in qadeer",
            amharicTranslit = "ላ ኢላሀ ኢለላሁ ወሕደሁ... ዩሕዪ ወዩሚቱ ወሁወ ዐላ ኩሊ ሸይኢን ቀዲር",
            amharicMeaning = "ሕያው የሚያደርግና የሚገድል፣ በሁሉም ነገር ላይ ቻይ የሆነ አንድ አላህ ነው",
            englishMeaning = "He gives life and causes death, and He is over all things competent",
            assetPath = "dhikr/dhikr_72.mp3",
            durationSec = 19,
            recommendedCount = 10
        ),
        // 25–31: Daily Adhkar (Waking, Wudu, Home, Salawat Ibrahimiyah)
        DhikrItem(
            id = 25,
            category = "Daily",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            latin = "Alhamdulillahil lazi ahyana ba'da ma amatana wa ilayhin nushur",
            amharicTranslit = "አልሐምዱሊላሂል ለዚ አሕያና በዕደ ማ አማተና ወኢለይሂ ኑሹር",
            amharicMeaning = "ከሞት (እንቅልፍ) በኋላ ሕያው ላደረገን አላህ ምስጋና ይገባው፤ መመለሻችንም ወደ እርሱ ነው",
            englishMeaning = "All praise is for Allah who gave us life after death (sleep), and to Him is the resurrection",
            assetPath = "dhikr/dhikr_1.mp3",
            durationSec = 13,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 26,
            category = "Daily",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي عَافَانِي فِي جَسَدِي، وَرَدَّ عَلَيَّ رُوحِي، وَأَذِنَ لِي بِذِكْرِهِ",
            latin = "Alhamdulillahil lazi afani fi jasadi, wa radda alayya ruhi, wa azina li bizikrih",
            amharicTranslit = "አልሐምዱሊላሂል ለዚ ዓፋኒ ፊ ጀሰዲ ወረደ ዐለየ ሩሒ ወአዚነ ሊ ቢዚክሪህ",
            amharicMeaning = "በአካሌ ጤናን ለሰጠኝ፣ ነፍሴንም ለመለሰልኝና እንዳወሳው ለፈቀደልኝ አላህ ምስጋና ይገባው",
            englishMeaning = "Praise be to Allah who restored my health, returned my soul, and allowed me to remember Him",
            assetPath = "dhikr/dhikr_3.mp3",
            durationSec = 11,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 27,
            category = "Daily",
            arabic = "أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            latin = "Ash-hadu alla ilaha illallahu wahdahu la sharika lah, wa ash-hadu anna Muhammadan abduhu wa rasuluh",
            amharicTranslit = "አሽሀዱ አንላ ኢላሀ ኢለላሁ ወሕደሁ ላ ሸሪከ ለህ ወአሽሀዱ አነ ሙሐመደን ዐብዱሁ ወረሱሉህ",
            amharicMeaning = "ከውዱእ በኋላ የሚባል የሸሃዳ ዚክር",
            englishMeaning = "Shahadah after Wudu — I testify none is worthy of worship but Allah and Muhammad is His messenger",
            assetPath = "dhikr/dhikr_13.mp3",
            durationSec = 17,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 28,
            category = "Daily",
            arabic = "اللَّهُمَّ اجْعَلْنِي مِنَ التَّوَّابِينَ وَاجْعَلْنِي مِنَ الْمُتَطَهِّرِينَ",
            latin = "Allahummaj'alni minat tawwabeena waj'alni minal mutatahhireen",
            amharicTranslit = "አላሁመጅዐልኒ ሚነተዋቢነ ወጅዐልኒ ሚነል ሙተጠሂሪን",
            amharicMeaning = "አላህ ሆይ! ከተውባ አድራጊዎችና ከንጹሐን አድርገኝ",
            englishMeaning = "O Allah, make me among those who constantly repent and purify themselves",
            assetPath = "dhikr/dhikr_14.mp3",
            durationSec = 8,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 29,
            category = "Daily",
            arabic = "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            latin = "Bismillahi tawakkaltu alallah, wa la hawla wa la quwwata illa billah",
            amharicTranslit = "ቢስሚላሂ ተወከልቱ ዐለላህ ወላ ሐውለ ወላ ቁወተ ኢላ ቢላህ",
            amharicMeaning = "ከቤት ሲወጡ — በአላህ ስም በአላህ ላይ ተመካሁ፤ ኃይልም ብልሃትም በአላህ እንጂ የለም",
            englishMeaning = "Leaving home — In Allah's name, I trust in Allah; there is no power or strength except through Allah",
            assetPath = "dhikr/dhikr_16.mp3",
            durationSec = 15,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 30,
            category = "Daily",
            arabic = "بِسْمِ اللَّهِ وَلَجْنَا، وَبِسْمِ اللَّهِ خَرَجْنَا، وَعَلَى رَبِّنَا تَوَكَّلْنَا",
            latin = "Bismillahi walajna, wa bismillahi kharajna, wa ala rabbina tawakkalna",
            amharicTranslit = "ቢስሚላሂ ወለጅና ወቢስሚላሂ ኸረጅና ወዐላ ረቢና ተወከልና",
            amharicMeaning = "ወደ ቤት ሲገቡ — በአላህ ስም ገባን፣ በአላህ ስም ወጣን፣ በጌታችንም ላይ ተመካን",
            englishMeaning = "Entering home — In Allah's name we enter and leave, and upon our Lord we rely",
            assetPath = "dhikr/dhikr_18.mp3",
            durationSec = 20,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 31,
            category = "Salawat",
            arabic = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ... (الصَّلَاةُ الْإِبْرَاهِيمِيَّةُ)",
            latin = "Salawat Ibrahimiyah — Allahumma salli ala Muhammad wa ala ali Muhammad...",
            amharicTranslit = "ሰላተል ኢብራሂሚያ — አላሁመ ሰሊ ዐላ ሙሐመዲን ወዐላ አሊ ሙሐመድ",
            amharicMeaning = "በነቢያችን ሙሐመድና በቤተሰቦቻቸው ላይ ሰላትና በረከት አውርድ (ሙሉ ሰላዋት)",
            englishMeaning = "Salawat Ibrahimiyah — Complete blessings and peace upon Prophet Muhammad and his family",
            assetPath = "dhikr/dhikr_53.mp3",
            durationSec = 37,
            recommendedCount = 1
        ),
        // 32–40: Relief, Distress, Debt, Ease, Kaffaratul Majlis & 3 Quls
        DhikrItem(
            id = 32,
            category = "Distress",
            arabic = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْهَمِّ وَالْحَزَنِ، وَالْعَجْزِ وَالْكَسَلِ، وَالْبُخْلِ وَالْجُبْنِ",
            latin = "Allahumma inni a'uzu bika minal hammi wal hazan, wal ajzi wal kasal...",
            amharicTranslit = "አላሁመ ኢኒ አዑዙ ቢከ ሚነል ሀሚ ወልሐዘኒ ወልዐጅዚ ወልከሰል",
            amharicMeaning = "አላህ ሆይ! ከጭንቀት፣ ከሐዘን፣ ከድክመት፣ ከስንፍናና ከዕዳ ጫና በአንተ እጠበቃለሁ",
            englishMeaning = "O Allah, I seek refuge in You from worry, grief, weakness, laziness, and burden of debt",
            assetPath = "dhikr/dhikr_121.mp3",
            durationSec = 15,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 33,
            category = "Distress",
            arabic = "لَا إِلَهَ إِلَّا اللَّهُ الْعَظِيمُ الْحَلِيمُ، لَا إِلَهَ إِلَّا اللَّهُ رَبُّ الْعَرْشِ الْعَظِيمِ",
            latin = "La ilaha illallahul azeemul haleem, la ilaha illallahu rabbul arshil azeem",
            amharicTranslit = "ላ ኢላሀ ኢለላሁል ዐዚሙል ሐሊም ላ ኢላሀ ኢለላሁ ረቡል ዐርሺል ዐዚም",
            amharicMeaning = "ከታላቁና ታጋሹ አላህ በቀር አምላክ የለም፤ የታላቁ ዐርሽና የሰማያትና ምድር ጌታ",
            englishMeaning = "None is worthy of worship but Allah, the Mighty, the Forbearing, Lord of the Great Throne",
            assetPath = "dhikr/dhikr_122.mp3",
            durationSec = 27,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 34,
            category = "Distress",
            arabic = "اللَّهُمَّ رَحْمَتَكَ أَرْجُو فَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ، وَأَصْلِحْ لِي شَأْنِي كُلَّهُ، لَا إِلَهَ إِلَّا أَنْتَ",
            latin = "Allahumma rahmataka arju fala takilni ila nafsi tarfata ayn...",
            amharicTranslit = "አላሁመ ረሕመተከ አርጁ ፈላ ተኪልኒ ኢላ ነፍሲ ጠርፈተ ዐይን",
            amharicMeaning = "አላህ ሆይ! እዝነትህን እከጅላለሁ፤ ለአንድ ቅጽበት እንኳን ለራሴ አትተወኝ",
            englishMeaning = "O Allah, it is Your mercy I hope for; do not leave me to myself for even the blink of an eye",
            assetPath = "dhikr/dhikr_123.mp3",
            durationSec = 13,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 35,
            category = "Distress",
            arabic = "لَا إِلَهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ",
            latin = "La ilaha illa anta subhanaka inni kuntu minaz zalimeen",
            amharicTranslit = "ላ ኢላሀ ኢላ አንተ ሱብሐነከ ኢኒ ኩንቱ ሚነዝ ዛሊሚን",
            amharicMeaning = "ከአንተ በቀር አምላክ የለም፤ ጥራት ይገባህ፤ እኔ ከበዳዮች ነበርኩ (የነቢዩ ዩኑስ ዱዓ)",
            englishMeaning = "Dua of Yunus — There is no deity except You; exalted are You, I was of the wrongdoers",
            assetPath = "dhikr/dhikr_124.mp3",
            durationSec = 7,
            recommendedCount = 40
        ),
        DhikrItem(
            id = 36,
            category = "Distress",
            arabic = "اللَّهُ اللَّهُ رَبِّي لَا أُشْرِكُ بِهِ شَيْئًا",
            latin = "Allahu Allahu rabbi la ushriku bihi shay'a",
            amharicTranslit = "አላሁ አላሁ ረቢ ላ ኡሽሪኩ ቢሂ ሸይአ",
            amharicMeaning = "አላህ አላህ ጌታዬ ነው፤ በእርሱ ምንም ነገር አላጋራም",
            englishMeaning = "Allah, Allah is my Lord; I do not associate anything with Him",
            assetPath = "dhikr/dhikr_125.mp3",
            durationSec = 7,
            recommendedCount = 7
        ),
        DhikrItem(
            id = 37,
            category = "Daily",
            arabic = "اللَّهُمَّ اكْفِنِي بِحَلَالِكَ عَنْ حَرَامِكَ، وَأَغْنِنِي بِفَضْلِكَ عَمَّنْ سِوَاكَ",
            latin = "Allahummakfini bihalalika an haramik, wa aghnini bifadlika amman siwak",
            amharicTranslit = "አላሁመክፊኒ ቢሐላሊከ ዐን ሐራሚክ ወአግኒኒ ቢፈድሊከ ዐመን ሲዋክ",
            amharicMeaning = "አላህ ሆይ! በሐላልህ ከሐራምህ አብቃቃኝ፤ በችሮታህም ከሌሎች አብቃቃኝ",
            englishMeaning = "O Allah, suffice me with what You have made lawful over what is forbidden, and enrich me by Your grace",
            assetPath = "dhikr/dhikr_136.mp3",
            durationSec = 14,
            recommendedCount = 3
        ),
        DhikrItem(
            id = 38,
            category = "Distress",
            arabic = "اللَّهُمَّ لَا سَهْلَ إِلَّا مَا جَعَلْتَهُ سَهْلًا، وَأَنْتَ تَجْعَلُ الْحَزْنَ إِذَا شِئْتَ سَهْلًا",
            latin = "Allahumma la sahla illa ma ja'altahu sahla, wa anta taj'alul hazna iza shi'ta sahla",
            amharicTranslit = "አላሁመ ላ ሰህለ ኢላ ማ ጀዐልተሁ ሰህላ ወአንተ ተጅዐሉል ሐዝነ ኢዛ ሺእተ ሰህላ",
            amharicMeaning = "አላህ ሆይ! አንተ ቀላል ካደረግከው በቀር ቀላል የለም፤ አንተ ከሻህ አስቸጋሪውን ቀላል ታደርጋለህ",
            englishMeaning = "O Allah, nothing is easy except what You make easy, and You make the difficult easy if You will",
            assetPath = "dhikr/dhikr_139.mp3",
            durationSec = 17,
            recommendedCount = 3
        ),
        DhikrItem(
            id = 39,
            category = "After Prayer",
            arabic = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا أَنْتَ، أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ",
            latin = "Subhanakallahumma wa bihamdika, ash-hadu alla ilaha illa ant, astaghfiruka wa atubu ilayk",
            amharicTranslit = "ሱብሐነከላሁመ ወቢሐምዲከ አሽሀዱ አንላ ኢላሀ ኢላ አንተ አስተግፊሩከ ወአቱቡ ኢለይክ",
            amharicMeaning = "ከፋረቱል መጅሊስ — ጥራትና ምስጋና ይገባህ አላህ ሆይ፤ ምሕረትህን እጠይቃለሁ ወደ አንተም እመለሳለሁ",
            englishMeaning = "Expiation of a gathering — Glory and praise be to You, O Allah; I seek Your forgiveness and repent",
            assetPath = "dhikr/dhikr_196.mp3",
            durationSec = 15,
            recommendedCount = 1
        ),
        DhikrItem(
            id = 40,
            category = "Quranic",
            arabic = "الْمُعَوِّذَاتُ: قُلْ هُوَ اللَّهُ أَحَدٌ، قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ، قُلْ أَعُوذُ بِرَبِّ النَّاسِ",
            latin = "3 Quls — Surah Al-Ikhlas, Al-Falaq & An-Nas",
            amharicTranslit = "ሶስቱ ቁሎች — አል-ኢኽላስ፣ አል-ፈለቅ እና አን-ናስ",
            amharicMeaning = "ለጥበቃ ጠዋት፣ ማታና ከሰላት በኋላ የሚነበቡት ሶስቱ የቁርኣን ምዕራፎች",
            englishMeaning = "The Three Protecting Surahs — Al-Ikhlas, Al-Falaq, and An-Nas",
            assetPath = "dhikr/dhikr_70.mp3",
            durationSec = 90,
            recommendedCount = 1
        )
    )

    fun findById(id: Int): DhikrItem? = allDhikr.find { it.id == id }

    fun findByName(name: String): DhikrItem? {
        val clean = name.trim().lowercase()
        // Explicit mappings for the default Tasbih names to the closest authentic human-voice MP3
        return when {
            clean == "subhanallahi wa bihamdihi" -> findById(1)
            clean == "subhanallah" || clean == "alhamdulillah" || clean == "allahu akbar" -> findById(22)
            clean.contains("astaghfir") -> findById(3)
            clean.contains("salli") || clean.contains("salawat") -> findById(4)
            clean.contains("la ilaha illa allah") || clean.contains("la ilaha illallah") -> findById(5)
            clean.contains("la hawla") -> findById(29)
            else -> allDhikr.find {
                it.latin.lowercase() == clean ||
                    it.amharicTranslit.lowercase() == clean ||
                    it.arabic == name.trim() ||
                    (it.latin.lowercase().contains(clean) && clean.length >= 5)
            }
        }
    }
}
