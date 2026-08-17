package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain

/**
 * Data holder for bilingual text with graceful single-language fallback.
 */
data class IntroLocalizedText(
    val english: String,
    val native: String = ""
) {
    val hasNative: Boolean get() = native.isNotBlank() && !native.equals(english, ignoreCase = true)
}

/**
 * Resolves localized strings for Real-Life English scenario introductions
 * across supported languages: Bengali (bn), Hindi (hi), Spanish (es),
 * Arabic (ar), French (fr), German (de), and graceful English fallback.
 */
object IntroLocalizationResolver {

    fun resolveTitle(scenario: RealLifeScenarioDomain, langCode: String): IntroLocalizedText {
        val en = scenario.title
        val id = scenario.id.lowercase()

        val translations = mapOf(
            "scenario_restaurant" to mapOf(
                "bn" to "রেস্টুরেন্টে খাবার অর্ডার ও ইংরেজি কথোপকথন",
                "hi" to "रेस्तरां में खाना ऑर्डर करना और बातचीत",
                "es" to "Cómo pedir comida y comunicarse en un restaurante",
                "ar" to "كيفية طلب الطعام والتحدث في المطعم بالإنجليزية",
                "fr" to "Comment commander et parler au restaurant en anglais",
                "de" to "Essen bestellen und Gespräche im Restaurant führen"
            ),
            "scenario_airport" to mapOf(
                "bn" to "বিমানবন্দরে চেক-ইন, নিরাপত্তা ও ফ্লাইট যোগাযোগ",
                "hi" to "हवाई अड्डे पर चेक-इन, सुरक्षा और यात्रा बातचीत",
                "es" to "Cómo comunicarse en el aeropuerto y vuelos",
                "ar" to "إجراءات المطار وتسجيل الوصول والتواصل بالإنجليزية",
                "fr" to "Comment communiquer à l'aéroport et lors des vols",
                "de" to "Kommunikation am Flughafen und beim Flug"
            ),
            "scenario_hotel" to mapOf(
                "bn" to "হোটেলে রুম বুকিং, চেক-ইন ও অতিথি সেবা",
                "hi" to "होटल में चेक-इन, सेवाएं और रूम बुकिंग",
                "es" to "Registrarse y pedir servicios en un hotel",
                "ar" to "تسجيل الوصول وطلب الخدمات في الفندق",
                "fr" to "Séjour, enregistrement et services à l'hôtel",
                "de" to "Einchecken und Gästeservice im Hotel"
            ),
            "scenario_doctor" to mapOf(
                "bn" to "ডাক্তারের কাছে শারীরিক সমস্যা ও লক্ষণ প্রকাশ",
                "hi" to "डॉक्टर से स्वास्थ्य समस्या और लक्षण बताना",
                "es" to "Cómo explicar síntomas y hablar con el médico",
                "ar" to "شرح الأعراض والتحدث مع الطبيب بالإنجليزية",
                "fr" to "Décrire ses symptômes et parler au médecin",
                "de" to "Symptome beschreiben und mit dem Arzt sprechen"
            ),
            "scenario_bank" to mapOf(
                "bn" to "ব্যাংকে অ্যাকাউন্ট খোলা, লেনদেন ও আর্থিক সেবা",
                "hi" to "बैंक में खाता खोलना और वित्तीय लेनदेन",
                "es" to "Abrir cuentas y hacer transacciones bancarias",
                "ar" to "فتح الحسابات والمعاملات المصرفية بالإنجليزية",
                "fr" to "Ouvrir un compte et effectuer des opérations bancaires",
                "de" to "Kontoeröffnung und Bankgeschäfte auf Englisch"
            ),
            "scenario_shopping" to mapOf(
                "bn" to "দোকানে কেনাকাটা, সাইজ পছন্দ ও দাম পরিশোধ",
                "hi" to "दुकान में खरीदारी, साइज पूछना और बिलिंग",
                "es" to "Hacer compras, pedir tallas y pagar en tiendas",
                "ar" to "التسوق وطلب المقاسات والدفع في المتاجر",
                "fr" to "Faire des achats, choisir des tailles et payer",
                "de" to "Einkaufen, Größen anfragen und bezahlen"
            ),
            "scenario_workplace" to mapOf(
                "bn" to "কর্মক্ষেত্রে পেশাদার মিটিং ও সহকর্মীদের সাথে যোগাযোগ",
                "hi" to "कार्यस्थल पर पेशेवर बातचीत और मीटिंग्स",
                "es" to "Comunicación profesional y reuniones en el trabajo",
                "ar" to "التواصل المهني والاجتماعات في بيئة العمل",
                "fr" to "Communication professionnelle et réunions au travail",
                "de" to "Professionelle Kommunikation und Meetings am Arbeitsplatz"
            ),
            "scenario_postoffice" to mapOf(
                "bn" to "পোস্ট অফিসে পার্সেল পাঠানো ও ডাক সেবা",
                "hi" to "डाकघर में पार्सल और डाक सेवाएं",
                "es" to "Enviar paquetes y cartas en la oficina de correos",
                "ar" to "إرسال الطرود والرسائل في مكتب البريد",
                "fr" to "Envoyer des colis et du courrier à la poste",
                "de" to "Pakete und Briefe auf der Post aufgeben"
            ),
            "scenario_transportation" to mapOf(
                "bn" to "বাস, ট্যাক্সি ও গণপরিবহনে যাতায়াত",
                "hi" to "बस, टैक्सी और सार्वजनिक परिवहन में यात्रा",
                "es" to "Moverse en autobús, taxi y transporte público",
                "ar" to "استخدام الحافلات وسيارات الأجرة والمواصلات العامة",
                "fr" to "Prendre le bus, le taxi et les transports en commun",
                "de" to "Bus, Taxi und öffentliche Verkehrsmittel nutzen"
            ),
            "scenario_trainstation" to mapOf(
                "bn" to "ট্রেন স্টেশনে টিকিট কেনা ও প্ল্যাটফর্ম তথ্য",
                "hi" to "रेलवे स्टेशन पर टिकट बुकिंग और पूछताछ",
                "es" to "Comprar boletos e informarse en la estación de tren",
                "ar" to "شراء التذاكر والاستفسار في محطة القطار",
                "fr" to "Acheter des billets et s'orienter à la gare",
                "de" to "Fahrkartenkauf und Orientierung am Bahnhof"
            ),
            "scenario_immigration" to mapOf(
                "bn" to "আন্তর্জাতিক ইমিগ্রেশন ও কাস্টমস যাচাই",
                "hi" to "अंतर्राष्ट्रीय इमिग्रेशन और सीमा शुल्क साक्षात्कार",
                "es" to "Entrevista de inmigración y aduanas en el aeropuerto",
                "ar" to "مقابلة الجوازات والجمارك في المطار الدولي",
                "fr" to "Passage de l'immigration et de la douane à l'aéroport",
                "de" to "Einreise- und Zollkontrolle am Flughafen"
            )
        )

        val nativeText = translations[id]?.get(langCode) ?: ""
        return IntroLocalizedText(english = en, native = nativeText)
    }

    fun resolveMission(scenario: RealLifeScenarioDomain, langCode: String): IntroLocalizedText {
        val id = scenario.id.lowercase()
        val defaultEn = "Master authentic English communication for this real-life situation."

        val missions = mapOf(
            "scenario_restaurant" to mapOf(
                "en" to "Order food confidently and handle any dining situation in English.",
                "bn" to "রেস্টুরেন্টে আত্মবিশ্বাসের সাথে খাবার অর্ডার করুন এবং যেকোনো পরিস্থিতি সহজে সামলান।",
                "hi" to "रेस्तरां में आत्मविश्वास से खाना ऑर्डर करें और हर स्थिति को संभालें।",
                "es" to "Pide comida con total confianza y desenvuélvete en cualquier restaurante.",
                "ar" to "اطلب طعامك بثقة وتحدث بكل سلاسة في أي مطعم.",
                "fr" to "Commandez votre repas en toute confiance dans n'importe quel restaurant.",
                "de" to "Bestelle selbstbewusst Speisen und meistere jeden Restaurantbesuch."
            ),
            "scenario_airport" to mapOf(
                "en" to "Navigate check-in, security, flight gates, and transit smoothly in English.",
                "bn" to "বিমানবন্দরের চেক-ইন, সিকিউরিটি, গেট এবং ট্রানজিট সহজে সম্পন্ন করুন।",
                "hi" to "हवाई अड्डे पर चेक-इन, सुरक्षा और बोर्डिंग को आसानी से पूरा करें।",
                "es" to "Realiza el check-in, seguridad y embarque de vuelos con total fluidez.",
                "ar" to "تجاوز إجراءات السفر والتفتيش وبوابات الصعود بكل سهولة بالإنجليزية.",
                "fr" to "Gérez l'enregistrement, la sécurité et les portes d'embarquement facilement.",
                "de" to "Meistere Check-in, Sicherheitskontrolle und Boarding mühelos auf Englisch."
            ),
            "scenario_hotel" to mapOf(
                "en" to "Check in, request room services, report issues, and settle your bill smoothly.",
                "bn" to "হোটেলে চেক-ইন করুন, রুম সার্ভিস নিন এবং যেকোনো সমস্যা সুন্দরভাবে জানান।",
                "hi" to "होटल में चेक-इन करें, रूम सर्विस मांगें और समस्याओं की रिपोर्ट करें।",
                "es" to "Haz el check-in, solicita servicios de habitación y resuelve inconvenientes.",
                "ar" to "سجل الدخول واطلب خدمات الغرف وحل أي مشكلة بسهولة.",
                "fr" to "Enregistrez-vous, demandez le service d'étage et réglez la note sans stress.",
                "de" to "Checke ein, bestelle Zimmerservice und kläre Anliegen souverän."
            ),
            "scenario_doctor" to mapOf(
                "en" to "Describe symptoms, understand medical advice, and ask about prescriptions clearly.",
                "bn" to "আপনার শারীরিক লক্ষণ বলুন, ডাক্তারের পরামর্শ বুঝুন এবং ওষুধের নিয়ম জেনে নিন।",
                "hi" to "अपने लक्षण बताएं, डॉक्टर की सलाह समझें और दवाओं के बारे में पूछें।",
                "es" to "Describe tus síntomas, comprende las indicaciones del médico y consulta sobre medicamentos.",
                "ar" to "اشرح أعراضك المرضية وافهم نصائح الطبيب وتناول الأدوية بدقة.",
                "fr" to "Décrivez vos symptômes, comprenez les conseils du médecin et posez des questions sur l'ordonnance.",
                "de" to "Beschreibe Symptome, verstehe ärztlichen Rat und frage nach Medikamenten."
            ),
            "scenario_bank" to mapOf(
                "en" to "Open accounts, transfer funds, exchange currency, and handle banking transactions.",
                "bn" to "অ্যাকাউন্ট খুলুন, টাকা স্থানান্তর করুন, কারেন্সি এক্সচেঞ্জ করুন এবং ব্যাংকিং কাজ সারুন।",
                "hi" to "खाता खोलें, पैसे ट्रांसफर करें, मुद्रा बदलें और बैंकिंग काम आसानी से करें।",
                "es" to "Abre cuentas, transfiere dinero y realiza transacciones bancarias en inglés.",
                "ar" to "افتح حسابات وحوّل الأموال وصرّف العملات وقم بالمعاملات البنكية بسلاسة.",
                "fr" to "Ouvrez des comptes, transférez des fonds et réalisez vos opérations bancaires.",
                "de" to "Eröffne Konten, überweise Geld und führe Bankgeschäfte sicher durch."
            ),
            "scenario_shopping" to mapOf(
                "en" to "Ask for sizes, inquire about discounts, try on clothes, and complete purchases.",
                "bn" to "সাইজ ও রঙের খোঁজ নিন, ডিসকাউন্ট সম্পর্কে জানুন এবং সহজে কেনাকাটা সম্পন্ন করুন।",
                "hi" to "साइज़ और रंग पूछें, छूट के बारे में जानें और खरीदारी पूरी करें।",
                "es" to "Pregunta por tallas, consulta ofertas, pruébate ropa y paga sin problemas.",
                "ar" to "استفسر عن المقاسات والخصومات وجرب الملابس وأكمل عمليات الشراء.",
                "fr" to "Demandez des tailles, renseignez-vous sur les remises et faites vos achats.",
                "de" to "Frage nach Größen, Rabatten, probiere Kleidung an und bezahle bequem."
            ),
            "scenario_workplace" to mapOf(
                "en" to "Participate in professional meetings, present updates, and collaborate with colleagues.",
                "bn" to "পেশাদার মিটিংয়ে অংশ নিন, কাজের আপডেট দিন এবং সহকর্মীদের সাথে যোগাযোগ রাখুন।",
                "hi" to "व्यावसायिक मीटिंग में भाग लें, प्रोजेक्ट अपडेट दें और सहकर्मियों से सहयोग करें।",
                "es" to "Participa en reuniones profesionales, presenta avances y colabora con colegas.",
                "ar" to "شارك في الاجتماعات المهنية وقدم التحديثات وتعاون مع زملائك بالإنجليزية.",
                "fr" to "Participez à des réunions, présentez vos projets et échangez avec vos collègues.",
                "de" to "Nimm an Meetings teil, präsentiere Fortschritte und arbeite effektiv im Team."
            )
        )

        val missionMap = missions[id]
        val en = missionMap?.get("en") ?: scenario.content.situationIntro.description.takeIf { it.isNotBlank() } ?: defaultEn
        val native = missionMap?.get(langCode) ?: ""

        return IntroLocalizedText(english = en, native = native)
    }

    fun resolveSituationDescription(scenario: RealLifeScenarioDomain, langCode: String): IntroLocalizedText {
        val en = scenario.content.situationIntro.description
        val id = scenario.id.lowercase()

        val descriptions = mapOf(
            "scenario_restaurant" to mapOf(
                "bn" to "রেস্টুরেন্টে গিয়ে টেবিল বুকিং, স্পেশাল খাবার সম্পর্কে জানা, অ্যালার্জি বা বিশেষ অনুরোধ জানানো এবং সুন্দরভাবে বিল পরিশোধ করার নির্দেশিকা।",
                "hi" to "रेस्तरां में टेबल बुक करना, खास व्यंजनों के बारे में पूछना, भोजन संबंधी जरूरतें बताना और बिल का भुगतान करना।",
                "es" to "Guía práctica para pedir mesa, consultar recomendaciones del chef, indicar alergias y pagar la cuenta.",
                "ar" to "دليل شامل لطلب الطاولات والاستفسار عن الأطباق وطلب الوجبات ودفع الفاتورة.",
                "fr" to "Guide pratique pour réserver une table, demander les spécialités du chef et régler la note.",
                "de" to "Praktischer Leitfaden für Tischreservierung, Menüabfragen, Sonderwünsche und Rechnungsbezahlung."
            ),
            "scenario_airport" to mapOf(
                "bn" to "বিমানবন্দরে লাগেজ চেক-ইন করা, সিকিউরিটি স্ক্রিনিং পার হওয়া, বোর্ডিং গেট খুঁজে পাওয়া এবং ট্রানজিট ফ্লাইটের তথ্য জানার সম্পূর্ণ নির্দেশিকা।",
                "hi" to "सामान का चेक-इन, सुरक्षा जांच से गुजरना, बोर्डिंग गेट ढूंढना और कनेक्टिंग फ्लाइट की जानकारी प्राप्त करना।",
                "es" to "Aprende a facturar equipaje, pasar seguridad, encontrar tu puerta de embarque y gestionar vuelos de conexión.",
                "ar" to "تسجيل الأمتعة واجتياز الفحص الأمني والعثور على بوابة الصعود ومتابعة رحلات الترانزيت.",
                "fr" to "Enregistrer vos bagages, passer la sécurité, trouver votre porte et gérer vos correspondances.",
                "de" to "Gepäckabgabe, Sicherheitskontrolle, Gate-Suche und Anschlussflüge sicher bewältigen."
            ),
            "scenario_hotel" to mapOf(
                "bn" to "আন্তর্জাতিক হোটেলে ফটো আইডি ও রিজার্ভেশন দেখিয়ে চেক-ইন করা, বিভিন্ন সুবিধা সম্পর্কে জানা এবং নির্ভুলভাবে চেক-আউট সম্পন্ন করার গাইড।",
                "hi" to "होटल में बुकिंग कन्फर्मेशन के साथ चेक-इन करना, अतिरिक्त सुविधाएं मांगना और चेक-आउट पूरा करना।",
                "es" to "Presentar tu reserva, consultar servicios del hotel, pedir artículos para la habitación y pagar el saldo final.",
                "ar" to "تسجيل الوصول بالهوية والحجز، والاستفسار عن المرافق وطلب لوازم الغرفة والدفع عند المغادرة.",
                "fr" to "Présenter votre réservation, vous renseigner sur les services de l'hôtel et régler la note finale.",
                "de" to "Einchecken mit Buchungsbestätigung, Serviceangebote nutzen und Auschecken ohne Probleme."
            )
        )

        val nativeText = descriptions[id]?.get(langCode) ?: ""
        return IntroLocalizedText(english = en, native = nativeText)
    }

    fun resolveGoalItem(goalEn: String, langCode: String): IntroGoalItem {
        val lower = goalEn.lowercase().trim()

        val translation = when {
            lower.contains("table") || lower.contains("seating") || lower.contains("reservation") -> mapOf(
                "bn" to "টেবিল চাইতে ও বুকিং যাচাই করতে",
                "hi" to "टेबल मांगना और आरक्षण की जांच करना",
                "es" to "Pedir una mesa y confirmar reservaciones",
                "ar" to "طلب طاولة والتحقق من تفاصيل الحجز",
                "fr" to "Demander une table et vérifier la réservation",
                "de" to "Einen Tisch anfragen und Reservierung prüfen"
            )
            lower.contains("menu") || lower.contains("special") || lower.contains("recommend") || lower.contains("ingredient") -> mapOf(
                "bn" to "মেনু ও স্পেশাল খাবার সম্পর্কে জানতে",
                "hi" to "मेन्यू और खास व्यंजनों के बारे में पूछना",
                "es" to "Preguntar por el menú y especialidades del día",
                "ar" to "الاستفسار عن قائمة الطعام والأطباق الخاصة",
                "fr" to "Se renseigner sur le menu et les spécialités",
                "de" to "Nach der Speisekarte und Spezialitäten fragen"
            )
            lower.contains("dietary") || lower.contains("allerg") || lower.contains("vegan") || lower.contains("gluten") -> mapOf(
                "bn" to "খাবারের অ্যালার্জি বা বিশেষ পছন্দের কথা জানাতে",
                "hi" to "एलर्जी और विशेष भोजन संबंधी जरूरतें बताना",
                "es" to "Indicar alergias o restricciones alimentarias",
                "ar" to "التعبير عن الحساسية الغذائية والتفضيلات الخاصة",
                "fr" to "Indiquer les allergies et préférences alimentaires",
                "de" to "Allergien und Ernährungswünsche höflich äußern"
            )
            lower.contains("order") && (lower.contains("food") || lower.contains("course") || lower.contains("appetizer") || lower.contains("beverage") || lower.contains("meal")) -> mapOf(
                "bn" to "খাবার ও পানীয় নির্ভুলভাবে অর্ডার করতে",
                "hi" to "खाना और पेय पदार्थ सही तरीके से ऑर्डर करना",
                "es" to "Ordenar platos y bebidas educadamente",
                "ar" to "طلب وجبات الطعام والمشروبات بطريقة صحيحة",
                "fr" to "Commander les plats et boissons poliment",
                "de" to "Speisen und Getränke höflich bestellen"
            )
            lower.contains("server") || lower.contains("refill") || lower.contains("napkin") || lower.contains("condiment") -> mapOf(
                "bn" to "খাবারের সময় ওয়েটারের সাথে কথা বলতে",
                "hi" to "भोजन के दौरान अतिरिक्त चीजें मांगना",
                "es" to "Pedir servilletas, salsas o cubiertos al mesero",
                "ar" to "التواصل مع النادل لطلب أدوات أو أشياء إضافية",
                "fr" to "S'adresser au serveur pour des besoins particuliers",
                "de" to "Bitten an das Servicepersonal höflich formulieren"
            )
            lower.contains("mistake") || lower.contains("issue") || lower.contains("wrong") || lower.contains("problem") -> mapOf(
                "bn" to "অর্ডারে ভুল বা সমস্যা হলে মার্জিতভাবে জানাতে",
                "hi" to "गलत ऑर्डर या समस्या की विनम्रता से शिकायत करना",
                "es" to "Reportar errores en la orden con amabilidad y firmeza",
                "ar" to "الإبلاغ عن أي خطأ في الطلب بأسلوب مهذب",
                "fr" to "Signaler poliment une erreur dans la commande",
                "de" to "Fehler bei der Bestellung höflich reklamieren"
            )
            lower.contains("bill") || lower.contains("check") || lower.contains("pay") || lower.contains("tip") || lower.contains("receipt") -> mapOf(
                "bn" to "বিল চাইতে, ভাগ করতে ও পেমেন্ট করতে",
                "hi" to "बिल मांगना, बांटना और भुगतान करना",
                "es" to "Pedir la cuenta, dividir el pago y pedir recibo",
                "ar" to "طلب الحساب وتقسيم الفاتورة والدفع بالبطاقة",
                "fr" to "Demander l'addition, partager la note et payer",
                "de" to "Die Rechnung verlangen, aufteilen und bezahlen"
            )
            lower.contains("check-in") || lower.contains("passport") || lower.contains("counter") || lower.contains("document") -> mapOf(
                "bn" to "চেক-ইন কাউন্টার খুঁজে পাসপোর্ট ও টিকিট দেখাতে",
                "hi" to "चेक-इन काउंटर पर पासपोर्ट और टिकट दिखाना",
                "es" to "Presentar pasaporte y boletos en el mostrador",
                "ar" to "تقديم جواز السفر والتذاكر في مكتب تسجيل الوصول",
                "fr" to "Présenter passeport et billets au comptoir",
                "de" to "Reisedokumente am Check-in-Schalter vorlegen"
            )
            lower.contains("baggage") || lower.contains("luggage") || lower.contains("weight") -> mapOf(
                "bn" to "লাগেজের ওজন সীমা জানতে ও ব্যাগ জমা দিতে",
                "hi" to "सामान का वजन जानना और बैग जमा करना",
                "es" to "Facturar equipaje y consultar límites de peso",
                "ar" to "شحن الأمتعة والاستفسار عن حدود الوزن المسموح",
                "fr" to "Enregistrer les bagages et vérifier le poids",
                "de" to "Gepäck aufgeben und Gewichtsgrenzen erfragen"
            )
            lower.contains("seat") || lower.contains("window") || lower.contains("aisle") -> mapOf(
                "bn" to "পছন্দের সিট (জানালা বা আইল) বেছে নিতে",
                "hi" to "पसंदीदा सीट (खिड़की या गलियारा) चुनना",
                "es" to "Elegir asiento (ventana o pasillo) educadamente",
                "ar" to "اختيار المقعد المفضل (بجانب النافذة أو الممر)",
                "fr" to "Choisir son siège (fenêtre ou couloir)",
                "de" to "Sitzplatzwunsch (Fenster oder Gang) äußern"
            )
            lower.contains("security") || lower.contains("screen") || lower.contains("laptop") -> mapOf(
                "bn" to "সিকিউরিটি স্ক্রিনিংয়ের নির্দেশাবলী সহজে বুঝতে",
                "hi" to "सुरक्षा जांच के निर्देशों को समझना और पालन करना",
                "es" to "Comprender instrucciones en los controles de seguridad",
                "ar" to "فهم تعليمات التفتيش الأمني في المطار",
                "fr" to "Comprendre les consignes de sécurité",
                "de" to "Anweisungen der Sicherheitskontrolle verstehen"
            )
            lower.contains("gate") || lower.contains("direction") || lower.contains("board") || lower.contains("delay") -> mapOf(
                "bn" to "বোর্ডিং গেট ও ফ্লাইটের স্ট্যাটাস জানতে",
                "hi" to "बोर्डिंग गेट और उड़ान की स्थिति की जानकारी लेना",
                "es" to "Ubicar la puerta de embarque y consultar retrasos",
                "ar" to "معرفة بوابة الصعود وحالة الرحلة وأوقات التأخير",
                "fr" to "Localiser la porte d'embarquement et suivre le vol",
                "de" to "Boarding-Gate finden und Flugstatus ablesen"
            )
            lower.contains("amenit") || lower.contains("wi-fi") || lower.contains("breakfast") || lower.contains("gym") -> mapOf(
                "bn" to "ওয়াই-ফাই, সকালের নাস্তা ও হোটেলের সুবিধা জানতে",
                "hi" to "वाई-फाई, नाश्ता और होटल सुविधाओं की जानकारी लेना",
                "es" to "Consultar sobre Wi-Fi, desayuno y servicios del hotel",
                "ar" to "الاستفسار عن الواي فاي والإفطار ومرافق الفندق",
                "fr" to "Se renseigner sur le Wi-Fi, le petit-déjeuner et les équipements",
                "de" to "Nach WLAN, Frühstück und Hoteleinrichtungen fragen"
            )
            lower.contains("symptom") || lower.contains("pain") || lower.contains("ache") || lower.contains("fever") -> mapOf(
                "bn" to "ব্যথা, জ্বর বা শারীরিক অসুস্থতা বর্ণনা করতে",
                "hi" to "दर्द, बुखार या बीमारी के लक्षण बताना",
                "es" to "Explicar dolores, fiebre o malestares al médico",
                "ar" to "وصف الألم أو الحمى أو الأعراض المرضية",
                "fr" to "Décrire la douleur, la fièvre ou les symptômes",
                "de" to "Schmerzen, Fieber oder Beschwerden genau schildern"
            )
            else -> emptyMap()
        }

        val nativeText = translation[langCode] ?: ""
        return IntroGoalItem(english = goalEn, native = nativeText)
    }

    fun resolveSkillItem(skill: IntroSkillItem, langCode: String): IntroSkillItem {
        val labelEn = skill.labelEn.lowercase().trim()

        val translations = when {
            labelEn.contains("speak") -> mapOf(
                "bn" to "কথা বলা",
                "hi" to "बोलना",
                "es" to "Hablar",
                "ar" to "التحدث",
                "fr" to "Parler",
                "de" to "Sprechen"
            )
            labelEn.contains("listen") -> mapOf(
                "bn" to "শোনা ও বোঝা",
                "hi" to "सुनना और समझना",
                "es" to "Escuchar",
                "ar" to "الاستماع",
                "fr" to "Écouter",
                "de" to "Hören"
            )
            labelEn.contains("expression") -> mapOf(
                "bn" to "প্রয়োজনীয় বাক্য",
                "hi" to "महत्वपूर्ण वाक्य",
                "es" to "Expresiones",
                "ar" to "عبارات شائعة",
                "fr" to "Expressions",
                "de" to "Ausdrücke"
            )
            labelEn.contains("sentence") || labelEn.contains("pattern") -> mapOf(
                "bn" to "বাক্য গঠন",
                "hi" to "वाक्य निर्माण",
                "es" to "Estructura",
                "ar" to "تركيب الجمل",
                "fr" to "Structure",
                "de" to "Satzbau"
            )
            labelEn.contains("vocab") || labelEn.contains("word") -> mapOf(
                "bn" to "শব্দভাণ্ডার",
                "hi" to "शब्दावली",
                "es" to "Vocabulario",
                "ar" to "المفردات",
                "fr" to "Vocabulaire",
                "de" to "Wortschatz"
            )
            else -> emptyMap()
        }

        val labelNative = translations[langCode] ?: ""
        return skill.copy(labelNative = labelNative)
    }

    fun resolveCulturalTip(tipEn: String, langCode: String): IntroLocalizedText {
        val lower = tipEn.lowercase().trim()

        val translation = when {
            lower.contains("modal") || lower.contains("could i") || lower.contains("i'd like") || lower.contains("bring me") -> mapOf(
                "bn" to "সরাসরি নির্দেশ না দিয়ে 'Could I have...' বা 'I'd like...' ব্যবহার করে বিনয়ের সাথে বলুন।",
                "hi" to "सीधे आदेश देने के बजाय 'Could I have...' जैसे विनम्र शब्दों का प्रयोग करें।",
                "es" to "Usa frases corteses como 'Could I have...' en lugar de dar órdenes directas.",
                "ar" to "استخدم صيغ الطلب المهذبة مثل 'Could I have...' بدلاً من صيغة الأمر المباشرة.",
                "fr" to "Utilisez des formules de politesse comme 'Could I have...' plutôt que des ordres directs.",
                "de" to "Verwende höfliche Wendungen wie 'Could I have...' anstelle direkter Befehle."
            )
            lower.contains("excuse me") || lower.contains("attention") || lower.contains("snapping") -> mapOf(
                "bn" to "শব্দ বা ইশারা না করে ওয়েটারের দৃষ্টি আকর্ষণ করতে ভদ্রভাবে 'Excuse me' বলুন।",
                "hi" to "आवाज लगाने या उंगली चटकाने के बजाय विनम्रता से 'Excuse me' कहें।",
                "es" to "Di 'Excuse me' para llamar la atención del mesero de forma educada.",
                "ar" to "قل 'Excuse me' بأدب للفت انتباه النادل بدلاً من رفع الصوت.",
                "fr" to "Dites 'Excuse me' pour attirer poliment l'attention du serveur.",
                "de" to "Sage 'Excuse me', um die Aufmerksamkeit der Bedienung höflich zu wecken."
            )
            lower.contains("tip") || lower.contains("15-20%") || lower.contains("gratuity") -> mapOf(
                "bn" to "আমেরিকায় ১৫-২০% টিপ দেওয়ার প্রচলন রয়েছে, ইউরোপে সার্ভিসের ধরন অনুযায়ী ঐচ্ছিক।",
                "hi" to "अमेरिका में 15-20% टिप देना आम है, यूरोप में यह सेवा के आधार पर ऐच्छिक है।",
                "es" to "La propina habitual en Norteamérica es del 15 al 20%; en Europa es opcional.",
                "ar" to "الإكرامية المعتادة في أمريكا الشمالية بين 15-20%، وتكون اختيارية في أوروبا.",
                "fr" to "Le pourboire est de 15 à 20% en Amérique du Nord, facultatif en Europe.",
                "de" to "In Nordamerika sind 15-20% Trinkgeld üblich, in Europa oft optional."
            )
            lower.contains("water") || lower.contains("tap") || lower.contains("bottled") -> mapOf(
                "bn" to "আমেরিকায় রেস্টুরেন্টে সাধারণ ট্যাপের পানি (Tap water) সাধারণত ফ্রি দেওয়া হয়।",
                "hi" to "अमेरिका में नल का साधारण पानी (Tap water) आमतौर पर मुफ्त मिलता है।",
                "es" to "El agua de grifo (Tap water) suele ser gratuita en restaurantes de EE. UU.",
                "ar" to "ماء الصنبور (Tap water) يكون مجانياً عادةً في مطاعم أمريكا الشمالية.",
                "fr" to "L'eau du robinet (Tap water) est généralement gratuite aux États-Unis.",
                "de" to "Leitungswasser (Tap water) ist in Nordamerika meistens kostenlos."
            )
            lower.contains("concise") || lower.contains("directly") || lower.contains("airport") -> mapOf(
                "bn" to "বিমানবন্দরে সময় বাঁচাতে কর্মীদের কাছে আপনার প্রশ্ন সংক্ষেপে ও স্পষ্টভাবে বলুন।",
                "hi" to "हवाई अड्डे पर कर्मचारियों से अपनी बात संक्षिप्त और स्पष्ट रूप से कहें।",
                "es" to "En el aeropuerto, formula tus preguntas de manera clara, concisa y directa.",
                "ar" to "في المطار، اطرح استفساراتك بشكل واضح ومباشر ومختصر لتوفير الوقت.",
                "fr" to "À l'aéroport, formulez vos questions de manière claire, directe et concise.",
                "de" to "Stelle Fragen am Flughafen kurz, klar und direkt an das Personal."
            )
            lower.contains("passport") || lower.contains("boarding pass") || lower.contains("ticket") -> mapOf(
                "bn" to "কাউন্টারে যাওয়ার আগেই পাসপোর্ট ও বোর্ডিং পাস হাতে প্রস্তুত রাখুন।",
                "hi" to "काउंटर पर जाने से पहले अपना पासपोर्ट और टिकट हाथ में तैयार रखें।",
                "es" to "Ten a mano tu pasaporte y pase de abordar antes de llegar al mostrador.",
                "ar" to "جهّز جواز سفرك وبطاقة الصعود بيدك قبل الوصول إلى مكتب الفحص.",
                "fr" to "Gardez votre passeport et carte d'embarquement prêts avant le comptoir.",
                "de" to "Halte Reisepass und Bordkarte bereit, bevor du den Schalter erreichst."
            )
            else -> emptyMap()
        }

        val nativeText = translation[langCode] ?: ""
        return IntroLocalizedText(english = tipEn, native = nativeText)
    }
}
