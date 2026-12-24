package com.example.data

object IslamicData {
    val surahs: List<QuranVerse> = listOf(
        QuranVerse(1, "Al-Fatihah", "الفاتحة", "አል-ፋቲሀ", 1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "In the name of Allah, the Entirely Merciful, the Especially Merciful.", "በአላህ ስም እጅግ በጣም ሩኅሩህ በጣም አዛኝ በሆነው።"),
        QuranVerse(1, "Al-Fatihah", "الفاتحة", "አል-ፋቲሀ", 2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "[All] praise is [due] to Allah, Lord of the worlds -", "ምስጋና ለአላህ ይገባው የዓለማት ጌታ ለሆነው፤"),
        QuranVerse(1, "Al-Fatihah", "الفاتحة", "አል-ፋቲሀ", 3, "الرَّحْمَٰنِ الرَّحِيمِ", "The Entirely Merciful, the Especially Merciful,", "እጅግ በጣም ሩኅሩህ በጣም አዛኝ ለሆነው፤"),
        QuranVerse(1, "Al-Fatihah", "الفاتحة", "አል-ፋቲሀ", 4, "مَالِكِ يَوْمِ الدِّينِ", "Sovereign of the Day of Recompense.", "የፍርድ ቀን ባለቤት ለሆነው፤"),
        QuranVerse(1, "Al-Fatihah", "الفاتحة", "አል-ፋቲሀ", 5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "It is You we worship and You we ask for help.", "አንተን ብቻ እንገዛለን፤ አንተንም ብቻ እርዳታ እንለምናለን፤"),
        QuranVerse(1, "Al-Fatihah", "الفاتحة", "አል-ፋቲሀ", 6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "Guide us to the straight path -", "ቀጥተኛውን መንገድ ምራን፤"),
        QuranVerse(1, "Al-Fatihah", "الفاتحة", "አል-ፋቲሀ", 7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", "The path of those upon whom You have bestowed favor, not of those who have earned [Your] anger or of those who are astray.", "የእነዚያ በነሱ ላይ ጸጋን የለገስክላቸውን መንገድ፤ በነሱ ላይ ቁጣ ያልተቆጣህባቸውንና ያልተሳሳቱትንም መንገድ ምራን።"),
        
        QuranVerse(103, "Al-Asr", "العصر", "አል-ዐስር", 1, "وَالْعَصْرِ", "By time,", "በጊዜያቱ እምላለሁ፡፡"),
        QuranVerse(103, "Al-Asr", "العصر", "አል-ዐስር", 2, "إِنَّ الْإِنْسَانَ لَفِي خُسْرٍ", "Indeed, mankind is in loss,", "ሰው ሁሉ በእርግጥ በኪሳራ ውስጥ ነው፡፡"),
        QuranVerse(103, "Al-Asr", "العصر", "አል-ዐስር", 3, "إِلَّا الَّذِينَ آمَنُوا وَعَمِلُوا الصَّالِحَاتِ وَتَوَاصَوْا بِالْحَقِّ وَتَوَاصَوْا بِالصَّبْرِ", "Except for those who have believed and done righteous deeds and advised each other to truth and advised each other to patience.", "እነዚያ ያመኑትና መልካሞችን የሠሩት፣ በእውነትም አደራ የተባባሉት፣ በትዕግሥትም አደራ የተባባሉት ብቻ ሲቀሩ።"),

        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 1, "وَيْلٌ لِكُلِّ هُمَزَةٍ لُمَزَةٍ", "Woe to every scorner and mocker", "ለሚነቅፍ፣ በሰዎችም ላይ ለሚያሾፍ ሁሉ ወዮለት!"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 2, "الَّذِي جَمَعَ مَالًا وَعَدَّدَهُ", "Who collects wealth and [continuously] counts it.", "ለዚያ ገንዘብን ለሰበሰበና ለቆጠረው፤"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 3, "يَحْسَبُ أَنَّ مَالَهُ أَخْلَدَهُ", "He thinks that his wealth will make him immortal.", "ገንዘቡ ዘላቂ የሚያደርገው ይመስለዋል።"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 4, "كَلَّا لَيُنْبَذَنَّ فِي الْحُطَمَةِ", "No! He will surely be thrown into the Crusher.", "እንዳይደል! በእርግጥ በሁጠማህ (አደቃቂ እሳት) ውስጥ ይጣላል።"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 5, "وَمَا أَدْرَاكَ مَا الْحُطَمَةُ", "And what can make you know what is the Crusher?", "ሁጠማህም ምን እንደሆነች ምን አሳወቀህ?"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 6, "نَارُ اللَّهِ الْمُوقَدَةُ", "It is the fire of Allah, [eternally] fueled,", "እሷ የተቀጣጠለችው የአላህ እሳት ናት፤"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 7, "الَّتِي تَطَّلِعُ عَلَى الْأَفْئِدَةِ", "Which mounts directed at the hearts.", "ያቺ ልቦችን የምትሸፍነው፤"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 8, "إِنَّهَا عَلَيْهِمْ مُؤْصَدَةٌ", "Indeed, Hellfire will be closed down upon them", "እሷ በእነሱ ላይ ተዘግቶባት የተሸፈነች ናት፤"),
        QuranVerse(104, "Al-Humazah", "الهمزة", "አል-ሁመዛህ", 9, "فِي عَمَدٍ مُمَدَّدَةٍ", "In extended columns.", "በተዘረጉ ምሰሶዎች ላይ ሆነው።"),

        QuranVerse(105, "Al-Fil", "الفيل", "አል-ፊል", 1, "أَلَمْ تَرَ كَيْفَ فَعَلَ رَبُّكَ بِأَصْحَابِ الْفِيلِ", "Have you not considered how your Lord dealt with the companions of the elephant?", "ጌታህ በዝሆን ባለቤቶች ላይ እንዴት እንደሠራ አላየህምን?"),
        QuranVerse(105, "Al-Fil", "الفيل", "አል-ፊል", 2, "أَلَمْ يَجْعَلْ كَيْدَهُمْ فِي تَضْلِيلٍ", "Did He not make their plan into misguidance?", "ተንኮላቸውን በከንቱ ውስጥ አላደረገምንም?"),
        QuranVerse(105, "Al-Fil", "الفيل", "አል-ፊል", 3, "وَأَرْسَلَ عَلَيْهِمْ طَيْرًا أَبَابِيلَ", "And He sent against them birds in flocks,", "በእነሱም ላይ መንጋ ወፎችን ላከባቸው፤"),
        QuranVerse(105, "Al-Fil", "الفيل", "አል-ፊል", 4, "تَرْمِيهِمْ بِحِجَارَةٍ مِنْ سِجِّيلٍ", "Striking them with stones of hard clay,", "በደረቅ ጭቃ በተሠራ ድንጋይ የሚወረውሩባቸው የሆኑትን፤"),
        QuranVerse(105, "Al-Fil", "الفيل", "አል-ፊል", 5, "فَجَعَلَهُمْ كَعَصْفٍ مَأْكُولٍ", "And He made them like eaten straw.", "ልክ እንደ ተበላ አሰርም (ገለባ) አደረጋቸው።"),

        QuranVerse(106, "Quraish", "قريش", "ቁረይሽ", 1, "لِإِيلَافِ قُرَيْشٍ", "For the accustomed security of the Quraysh -", "ቁረይሾችን በማላመዱ ሰበብ፤"),
        QuranVerse(106, "Quraish", "قريش", "ቁረይሽ", 2, "إِيلَافِهِمْ رِحْلَةَ الشِّتَاءِ وَالصَّيْفِ", "Their accustomed security in the caravan of winter and summer -", "በክረምትና በበጋ ጉዞ ማላመዱን፤"),
        QuranVerse(106, "Quraish", "قريش", "ቁረይሽ", 3, "فَلْيَعْبُدُوا رَبَّ هَٰذَا الْبَيْتِ", "Let them worship the Lord of this House,", "ስለዚህ የዚህን ቤት (የካዕባን) ጌታ ይመልኩ፤"),
        QuranVerse(106, "Quraish", "قريش", "ቁረይሽ", 4, "الَّذِي أَطْعَمَهُمْ مِنْ جُوعٍ وَآمَنَهُمْ مِنْ خَوْفٍ", "Who has fed them, [saving them] from hunger, and made them safe, [saving them] from fear.", "ያንን ከራብ ያበላቸውንና ከፍርሃትም ያሳረፋቸውን ጌታ።"),

        QuranVerse(107, "Al-Ma'un", "الماعون", "አል-ማዑን", 1, "أَرَأَيْتَ الَّذِي يُكَذِّبُ بِالدِّينِ", "Have you seen the one who denies the Recompense?", "ያንን በሃይማኖት (በፍርዱ ቀን) የሚያስተባብለውን አየህን?"),
        QuranVerse(107, "Al-Ma'un", "الماعون", "አል-ማዑን", 2, "فَذَٰلِكَ الَّذِي يَدُعُّ الْيَتِيمَ", "For that is the one who drives away the orphan", "ያማ ያ ወላጅ አልባውን የሚገፋው ነው፤"),
        QuranVerse(107, "Al-Ma'un", "الماعون", "አል-ማዑን", 3, "وَلَا يَحُضُّ عَلَىٰ طَعَامِ الْمِسْكِينِ", "And does not encourage the feeding of the poor.", "በድሆችም ምግብ ላይ የማያበረታታው ነው፤"),
        QuranVerse(107, "Al-Ma'un", "الماعون", "አል-ማዑን", 4, "فَوَيْلٌ لِلْمُصَلِّينَ", "So woe to those who pray", "ለሰጋጆች ወዮላቸው፤"),
        QuranVerse(107, "Al-Ma'un", "الماعون", "አል-ማዑን", 5, "الَّذِينَ هُمْ عَنْ صَلَاتِهِمْ سَاهُونَ", "[But] who are heedless of their prayer -", "ለእነዚያ እነሱ ከስግደታቸው ዘንጊዎች ለሆኑት፤"),
        QuranVerse(107, "Al-Ma'un", "الماعون", "አል-ማዑን", 6, "الَّذِينَ هُمْ يُرَاءُونَ", "Those who make show [of their deeds]", "ለእነዚያ እነሱ ይዩልኝ ለሚሉት፤"),
        QuranVerse(107, "Al-Ma'un", "الماعون", "አል-ማዑን", 7, "وَيَمْنَعُونَ الْمَاعُونَ", "And withhold simple assistance.", "ቀላል ዕቃዎችንም (እርዳታን) የሚከለክሉት ለሆኑት።"),

        QuranVerse(108, "Al-Kawthar", "الكوثر", "አል-ከውሠር", 1, "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ", "Indeed, We have granted you, [O Muhammad], al-Kawthar.", "እኛ ከውሠርን (ብዙ በጎ ነገሮችን) ሰጠንህ።"),
        QuranVerse(108, "Al-Kawthar", "الكوثر", "አል-ከውሠር", 2, "فَصَلِّ لِرَبِّكَ وَانْحَرْ", "So pray to your Lord and sacrifice [to Him alone].", "ስለዚህ ለጌታህ ስገድ፤ ሰዋም (እረድ)።"),
        QuranVerse(108, "Al-Kawthar", "الكوثر", "አል-ከውሠር", 3, "إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ", "Indeed, your enemy is the one cut off.", "ጠላትህ እርሱ ጅራተ አልባው (መልካም ዝናው የተቆረጠው) ነው።"),

        QuranVerse(109, "Al-Kafirun", "الكافرون", "አል-ካፊሩን", 1, "قُلْ يَا أَيُّهَا الْكَافِرُونَ", "Say, \"O disbelievers,", "በል፤ እናንተ ከሐዲዎች ሆይ!"),
        QuranVerse(109, "Al-Kafirun", "الكافرون", "አል-ካፊሩን", 2, "لَا أَعْبُدُ مَا تَعْبُدُونَ", "I do not worship what you worship.", "የምትገዙትን (ጣዖት) አልገዛም፤"),
        QuranVerse(109, "Al-Kafirun", "الكافرون", "አል-ካፊሩን", 3, "وَلَا أَنْتُمْ عَابِدُونَ مَا أَعْبُدُ", "Nor are you worshippers of what I worship.", "እናንተም እኔ የምገዛውን የምትገዙ አይደላችሁም፤"),
        QuranVerse(109, "Al-Kafirun", "الكافرون", "አል-ካፊሩን", 4, "وَلَا أَنَا عَابِدٌ مَا عَبَدْتُمْ", "Nor will I be a worshipper of what you worship.", "እኔም የተገዛችሁትን የምገዛ አይደለሁም፤"),
        QuranVerse(109, "Al-Kafirun", "الكافرون", "አል-ካፊሩን", 5, "وَلَا أَنْتُمْ عَابِدُونَ مَا أَعْبُدُ", "Nor will you be worshippers of what I worship.", "እናንተም እኔ የምገዛውን የምትገዙ አይደላችሁም፤"),
        QuranVerse(109, "Al-Kafirun", "الكافرون", "አል-ካፊሩን", 6, "لَكُمْ دِينُكُمْ وَلِيَ دِينِ", "For you is your religion, and for me is my religion.\"", "ለእናንተ ሃይማኖታችሁ አላችሁ፤ ለእኔም ሃይማኖቴ አለኝ።"),

        QuranVerse(110, "An-Nasr", "النصر", "አን-ነስር", 1, "إِذَا جَاءَ نَصْرُ اللَّهِ وَالْفَتْحُ", "When the victory of Allah has come and the conquest,", "የአላህ እርዳታና ድል መክፈት በመጣ ጊዜ፤"),
        QuranVerse(110, "An-Nasr", "النصر", "አን-ነስር", 2, "وَرَأَيْتَ النَّاسَ يَدْخُلُونَ فِي دِينِ اللَّهِ أَفْوَاجًا", "And you see the people entering into the religion of Allah in multitudes,", "ሰዎችም በአላህ ሃይማኖት ውስጥ በሰልፍ ሲገቡ ባየህ ጊዜ፤"),
        QuranVerse(110, "An-Nasr", "النصر", "አን-ነስር", 3, "فَسَبِّحْ بِحَمْدِ رَبِّكَ وَاسْتَغْفِرْهُ ۚ إِنَّهُ كَانَ تَوَّابًا", "Then exalt [Him] with praise of your Lord and ask forgiveness of Him. Indeed, He is ever Accepting of repentance.", "በጌታህ ምስጋና አወድስ፤ ምሕረትም ለምነው፤ እርሱ ጸጸትን በጣም ተቀባይ ነውና።"),

        QuranVerse(111, "Al-Masad", "المسد", "አል-መሰድ", 1, "تَبَّتْ يَدَا أَبِي لَهَبٍ وَتَبَّ", "May the hands of Abu Lahab be ruined, and ruined is he.", "የአቡ ለሀብ ሁለት እጆች ጠፉ፤ እርሱም ጠፋ።"),
        QuranVerse(111, "Al-Masad", "المسد", "አል-መሰድ", 2, "مَا أَغْنَىٰ عَنْهُ مَالُهُ وَمَا كَسَبَ", "His wealth will not avail him or that which he gained.", "ገንዘቡና የሠራውም (ሁሉ) ለእርሱ አልጠቀመውም።"),
        QuranVerse(111, "Al-Masad", "المسد", "አል-መሰድ", 3, "سَيَصْلَىٰ نَارًا ذَاتَ لَهَبٍ", "He will [enter to] burn in a Fire of [blazing] flame", "ልምልም እሳትን ይገባል፤"),
        QuranVerse(111, "Al-Masad", "المسد", "አል-መሰድ", 4, "وَامْرَأَتُهُ حَمَّالَةَ الْحَطَبِ", "And his wife [as well] - the carrier of firewood.", "ሚስቱም እንጨት ተሸካሚ ሆና (ትገባለች)፤"),
        QuranVerse(111, "Al-Masad", "المسد", "አል-መሰድ", 5, "فِي جِيدِهَا حَبْلٌ مِنْ مَسَدٍ", "Around her neck is a rope of [twisted] fiber.", "በአንገቷ ላይ ከፋይበር (ከቃጫ) የሆነ ገመድ ያለባት ስትሆን።"),

        QuranVerse(112, "Al-Ikhlas", "الإخلاص", "አል-ኢኽላስ", 1, "قُلْ هُوَ اللَّهُ أَحَدٌ", "Say, 'He is Allah, [who is] One,", "በል፤ እርሱ አላህ አንድ ነው፤"),
        QuranVerse(112, "Al-Ikhlas", "الإخلاص", "አል-ኢኽላስ", 2, "اللَّهُ الصَّمَدُ", "Allah, the Eternal Refuge.", "አላህ የሁሉ መጠጊያ ነው፤"),
        QuranVerse(112, "Al-Ikhlas", "الإخلاص", "አል-ኢኽላስ", 3, "لَمْ يَلِدْ وَلَمْ يُوَلَدْ", "He neither begets nor is born,", "አልወለደም አልተወለደምም፤"),
        QuranVerse(112, "Al-Ikhlas", "الإخلاص", "አል-ኢኽላስ", 4, "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ", "Nor is there to Him any equivalent.'", "ለእርሱም አንድም አምሳያ የለውም።"),
        
        QuranVerse(113, "Al-Falaq", "الفلق", "አል-ፋላቅ", 1, "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "Say, 'I seek refuge in the Lord of daybreak", "በል፤ በጎህ ጌታ እጠበቃለሁ፤"),
        QuranVerse(113, "Al-Falaq", "الفلق", "አል-ፋላቅ", 2, "مِن شَرِّ مَا خَلَقَ", "From the evil of whatever He created", "ከፈጠረው ፍጡር ሁሉ ክፋት፤"),
        QuranVerse(113, "Al-Falaq", "الفلق", "አል-ፋላቅ", 3, "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "And from the evil of darkness when it settles", "ከጨለማም ክፋት በገባ ጊዜ፤"),
        QuranVerse(113, "Al-Falaq", "الفلق", "አል-ፋላቅ", 4, "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "And from the evil of the blowers in knots", "በማሰሪያዎች ላይ ተፍተው ደጋሚዎች ከሆኑት ሴቶች ክፋት፤"),
        QuranVerse(113, "Al-Falaq", "الفلق", "አል-ፋላቅ", 5, "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", "And from the evil of an envier when he envies.'", "ከምቀኛም ክፋት በምቀኝነት ጊዜ እጠበቃለሁ፤"),
        
        QuranVerse(114, "An-Nas", "الناس", "አን-ናስ", 1, "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "Say, 'I seek refuge in the Lord of mankind,", "በል፤ በሰዎች ጌታ እጠበቃለሁ፤"),
        QuranVerse(114, "An-Nas", "الناس", "አን-ናስ", 2, "مَلِكِ النَّاسِ", "The Sovereign of mankind,", "በሰዎች ንጉሥ፤"),
        QuranVerse(114, "An-Nas", "الناس", "አን-ናስ", 3, "إِلَٰهِ النَّاسِ", "The God of mankind,", "በሰዎች አምላክ፤"),
        QuranVerse(114, "An-Nas", "الناس", "አን-ናስ", 4, "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "From the evil of the retreating whisperer -", "ከዚያ አፈግፋጊ ከሆነው ጎሳጓሽ ክፋት፤"),
        QuranVerse(114, "An-Nas", "الناس", "አን-ናስ", 5, "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "Who whispers [evil] into the breasts of mankind -", "ከዚያ በሰዎች ልቦች ውስጥ የሚጎሰጉሰው፤"),
        QuranVerse(114, "An-Nas", "الناس", "አን-ናስ", 6, "مِنَ الْجِنَّةِ وَالنَّاسِ", "From among the jinn and mankind.'", "ከጋኔኖችም ከሰዎችም ከሆኑት እጠበቃለሁ።")
    )

    val duas: List<Dua> = listOf(
        Dua(1, "Morning", "Morning Azkar (Praise)", "أذكار الصباح", "የጧት አዝካር", "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ", "Praise is to Allah Who gave us life after He had caused us to die, and unto Him is the resurrection.", "ምስጋና ለአላህ ይሁን ከገደለን (ካስተኛን) በኋላ ሕያው ላደረገን (ላነቃን)፤ መመለሻም ወደ እርሱ ብቻ ነው።", "To be recited upon waking up.", "ከእንቅልፍ ሲነቁ የሚባል ዚክር።"),
        Dua(2, "Protection", "Seeking Protection", "دُعَاءُ الحِمَايَةِ", "የጥበቃ ዱዓ", "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ", "In the name of Allah, with Whose name nothing on earth or in heaven can cause harm, and He is the All-Hearing, the All-Knowing.", "በአላህ ስም፤ ያ ስሙ ከተጠቀሰ በምድርም ሆነ በሰማይ ምንም ነገር የማይጎዳው፤ እርሱም ሰሚው አዋቂው ነው።", "Recite 3 times in morning and evening for complete protection.", "በጧትና በማታ 3 ጊዜ የሚባል ለሙሉ ጥበቃ。"),
        Dua(3, "Forgiveness", "Seeking Forgiveness", "طَلَبُ المَغْفِرَةِ", "ምሕረትን መለመን", "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ خَلَقْتَنِي وَأَنَا عَبْدُكَ وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ", "O Allah, You are my Lord, there is no deity except You. You created me and I am Your servant, and I abide by Your covenant and promise as much as I can.", "አላህ ሆይ! አንተ ጌታዬ ነህ፤ ከአንተ በቀር ሌላ አምላክ የለም። ፈጠርኸኝ እኔም ባሪያህ ነኝ፤ በቃል ኪዳንህና በገባሁልህ ተስፋ ላይም በቻልኩት አቅም እጸናለሁ።", "The master of seeking forgiveness (Sayyidul Istighfar).", "የምሕረት ጸሎቶች ሁሉ አለቃ (ሰይዱል ኢስቲግፋር)።"),
        Dua(4, "Parents", "Dua for Parents", "دُعَاءُ لِلْوَالِدَيْنِ", "ለወላጆች የሚደረግ ዱዓ", "رَّبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا", "My Lord, have mercy upon them as they brought me up [when I was] small.", "ጌታዬ ሆይ! በሕፃንነቴ እንደኮተኮቱኝ እዘንላቸው።", "From Surah Al-Isra (17:24).", "ከሱረቱል ኢስራ የተወሰደ (17:24)።")
    )
}
