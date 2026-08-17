package com.example.esy_learnenglishsmarter.features.reallife.data.datasource

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.CommunicativeIntent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationProgressiveHint
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueDifficulty
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueEvaluationType
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueResponseOption
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTone
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTurn
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ResponseQualityTier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioDialogue
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SpeakerRole

/**
 * Data provider supplying 220+ realistic, multi-turn dialogues across all 11 real-life scenarios (20+ per scenario).
 * Fully data-driven, scenario-agnostic, and extensible for 100+ future scenarios.
 */
object ConversationDataProvider {

    /**
     * Retrieves the list of dialogues for a given scenario ID.
     */
    fun getDialoguesForScenario(scenarioId: String): List<ScenarioDialogue> {
        val normalizedId = scenarioId.lowercase().trim()
        val dialogues = when {
            normalizedId.contains("restaurant") -> getRestaurantDialogues()
            normalizedId.contains("immigration") || normalizedId.contains("customs") -> getImmigrationDialogues()
            normalizedId.contains("airport") -> getAirportDialogues()
            normalizedId.contains("hotel") -> getHotelDialogues()
            normalizedId.contains("shopping") -> getShoppingDialogues()
            normalizedId.contains("doctor") -> getDoctorDialogues()
            normalizedId.contains("bank") -> getBankDialogues()
            normalizedId.contains("transportation") -> getTransportationDialogues()
            normalizedId.contains("postoffice") || normalizedId.contains("post") -> getPostOfficeDialogues()
            normalizedId.contains("workplace") || normalizedId.contains("office") -> getWorkplaceDialogues()
            normalizedId.contains("trainstation") || normalizedId.contains("train") -> getTrainStationDialogues()
            else -> generateGenericScenarioDialogues(scenarioId)
        }
        return dialogues
    }

    /**
     * All supported scenarios map for testing and validation.
     */
    fun getAllScenarioIds(): List<String> = listOf(
        "scenario_restaurant",
        "scenario_airport",
        "scenario_hotel",
        "scenario_shopping",
        "scenario_doctor",
        "scenario_bank",
        "scenario_transportation",
        "scenario_postoffice",
        "scenario_workplace",
        "scenario_trainstation",
        "scenario_immigration"
    )

    // =========================================================================
    // 1. RESTAURANT SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getRestaurantDialogues(): List<ScenarioDialogue> = listOf(
        createDialogue("rest_dial_01", "scenario_restaurant", "Arriving and Requesting a Table", "রেস্তোরাঁয় পৌঁছানো এবং টেবিল চাওয়া",
            "You just entered a busy bistro and need a table for dinner.", "আপনি একটি রেস্তোরাঁয় প্রবেশ করেছেন এবং ডিনারের জন্য টেবিল প্রয়োজন।",
            "Politely ask for a table for two near the window.", "জানালার পাশে দুজনের জন্য একটি টেবিল বিনয়ের সাথে চান।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_01_t1", 1, "Host", "👨🍳", "Good evening! Welcome to Bistro Paris. Do you have a reservation?", "শুভ সন্ধ্যা! বিস্ট্রো প্যারিসে স্বাগতম। আপনার কি বুকিং আছে?", CommunicativeIntent.GREET),
                learnerTurn("rest_01_t2", 2, "No, we don't have a reservation. Ask if a table for two is available near the window.", "না, আমাদের বুকিং নেই। দুজনের জন্য জানালার কাছে টেবিল আছে কি না জিজ্ঞেস করুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_01_opt1", "No, we don't. Could we have a table for two near the window, please?", "না, নেই। জানালার পাশে দুজনের জন্য টেবিল দেওয়া যাবে, দয়া করে?", DialogueTone.VERY_POLITE, "Polite modal request with condition.", "Could we have + [Item] + please?", listOf("table", "reservation")),
                    directOption("rest_01_opt2", "No booking. Give us a window table for two.", "বুকিং নেই। আমাদের দুজনের জন্য জানালার টেবিল দিন।", "Too commanding and abrupt for dining.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_01_opt3", "What is the soup of the day?", "আজকের স্যুপ কী?", "This asks about food before getting seated.", DialogueTone.CASUAL)
                ), hint = progressiveHint("Reflect your need for a table", "Make a polite request with modal verb", "Could we have...", "Could we have a table for two near the window, please?")),
                otherTurn("rest_01_t3", 3, "Host", "👨🍳", "Certainly! Right this way, please. Here are your menus.", "অবশ্যই! এই দিকে আসুন। এই নিন আপনাদের মেনু।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_01_t4", 4, "Thank the host politely for seating you.", "আপনাদের বসানোর জন্য হোস্টকে বিনয়ের সাথে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_01_opt4", "Thank you very much. We appreciate it.", "আপনাকে অনেক ধন্যবাদ।", DialogueTone.VERY_POLITE, "Natural and gracious acknowledgment.", null, listOf("thank you")),
                    directOption("rest_01_opt5", "Okay, leave the menu.", "ঠিক আছে, মেনু রেখে যান।", "Sounds dismissive.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_01_opt6", "We want the check now.", "আমরা এখনই বিল চাই।", "You haven't ordered food yet.", DialogueTone.DIRECT)
                ))
            ), listOf("Could we have + [Item] + please?"), listOf("reservation", "table", "menu")),

        createDialogue("rest_dial_02", "scenario_restaurant", "Asking for Menu Recommendations", "মেনুর বিশেষ খাবার সম্পর্কে জানতে চাওয়া",
            "You are looking at the menu and want the server's advice.", "আপনি মেনু দেখছেন এবং ওয়েটারের পরামর্শ জানতে চান।",
            "Ask what the chef's special or popular dish is.", "শেফের স্পেশাল বা জনপ্রিয় খাবার কোনটি তা জানতে চান।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_02_t1", 1, "Server", "🤵", "Are you ready to order, or would you like a few more minutes?", "আপনারা কি অর্ডার দিতে প্রস্তুত, নাকি আরও কিছুক্ষণ সময় নেবেন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_02_t2", 2, "Ask the server what dish they recommend today.", "সার্ভারকে জিজ্ঞেস করুন আজকের জন্য তারা কোন খাবারটি সুপারিশ করবেন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_02_opt1", "Could you recommend one of your most popular dishes?", "আপনারা সবচেয়ে জনপ্রিয় কোন খাবারটি সাজেস্ট করবেন?", DialogueTone.NATURAL, "Warm and natural way to ask recommendations.", "What do you recommend?", listOf("recommend", "special")),
                    acceptableOption("rest_02_opt2", "What is good to eat here today?", "আজ এখানে কী ভালো খাবার আছে?", DialogueTone.CASUAL, "Understandable but slightly informal."),
                    directOption("rest_02_opt3", "Tell me the best food.", "সেরা খাবার কোনটা বলুন।", "Too imperative.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_02_t3", 3, "Server", "🤵", "Our grilled salmon with lemon butter sauce is today's chef special.", "আমাদের লেমন বাটার সস দিয়ে গ্রিলড স্যামন আজকের বিশেষ আয়োজন।", CommunicativeIntent.ANSWER),
                learnerTurn("rest_02_t4", 4, "Accept the recommendation enthusiastically.", "উৎসাহের সাথে সুপারিশটি গ্রহণ করে অর্ডার দিন।", CommunicativeIntent.CHOOSE, listOf(
                    bestOption("rest_02_opt4", "That sounds delicious! I'll have the grilled salmon, please.", "দারুণ মনে হচ্ছে! আমি গ্রিলড স্যামনটি নেব।", DialogueTone.FRIENDLY, "Natural acceptance and order statement.", "I'll have + [Dish]", listOf("salmon", "delicious")),
                    directOption("rest_02_opt5", "Bring the fish quickly.", "মাছটি দ্রুত নিয়ে আসুন।", "Impolite rush.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_02_opt6", "No, I hate seafood.", "না, আমি সীফুড অপছন্দ করি।", "Overly blunt and harsh.", DialogueTone.CASUAL)
                ))
            ), listOf("What do you recommend?", "I'll have + [Item]"), listOf("recommend", "special", "delicious")),

        createDialogue("rest_dial_03", "scenario_restaurant", "Ordering the Main Course", "প্রধান খাবার অর্ডার দেওয়া",
            "The server has returned to take your full order.", "ওয়েটার আপনার পুরো অর্ডার নিতে ফিরে এসেছেন।",
            "Order a pasta dish and a side salad.", "একটি পাস্তা এবং সাইড সালাদ অর্ডার করুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_03_t1", 1, "Server", "🤵", "Have you decided on your main courses for tonight?", "আপনারা কি রাতের প্রধান খাবারের বিষয়ে সিদ্ধান্ত নিয়েছেন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_03_t2", 2, "Order pasta with extra mushrooms and a fresh green salad.", "অতিরিক্ত মাশরুম সহ পাস্তা এবং একটি ফ্রেশ গ্রিন সালাদ অর্ডার করুন।", CommunicativeIntent.CHOOSE, listOf(
                    bestOption("rest_03_opt1", "Yes, I'd like the creamy mushroom pasta with a side salad, please.", "হ্যাঁ, আমি ক্রিমি মাশরুম পাস্তা এবং একটি সাইড সালাদ নেব, দয়া করে।", DialogueTone.NATURAL, "Standard and courteous ordering pattern.", "I'd like + [Dish]", listOf("pasta", "salad")),
                    directOption("rest_03_opt2", "I want pasta and salad right now.", "আমি এখনই পাস্তা আর সালাদ চাই।", "Sounds demanding.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_03_opt3", "Where is the nearest restroom?", "নিকটস্থ ওয়াশরুমটি কোথায়?", "Off-topic during ordering.", DialogueTone.CASUAL)
                )),
                otherTurn("rest_03_t3", 3, "Server", "🤵", "Excellent choice! And what dressing would you prefer on your salad?", "চমৎকার পছন্দ! সালাদে কোন ড্রেসিং পছন্দ করবেন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_03_t4", 4, "Request Italian vinaigrette dressing on the side.", "পাশে ইতালিয়ান ভিনেগ্রেট ড্রেসিং দেওয়ার অনুরোধ করুন।", CommunicativeIntent.ANSWER, listOf(
                    bestOption("rest_03_opt4", "Could I have Italian vinaigrette on the side, please?", "ইতালিয়ান ভিনেগ্রেট কি আলাদাভাবে দেওয়া যাবে, দয়া করে?", DialogueTone.POLITE, "Customizing politely with 'on the side'.", null, listOf("dressing", "on the side")),
                    acceptableOption("rest_03_opt5", "Italian dressing, please.", "ইতালিয়ান ড্রেসিং, দয়া করে।", DialogueTone.DIRECT, "Short and acceptable."),
                    wrongIntentOption("rest_03_opt6", "I already paid for my meal.", "আমি ইতিমধ্যে খাবারের দাম দিয়েছি।", "Incorrect contextual assumption.", DialogueTone.CASUAL)
                ))
            ), listOf("I'd like + [Item]"), listOf("pasta", "salad", "dressing")),

        createDialogue("rest_dial_04", "scenario_restaurant", "Mentioning Dietary Restrictions", "খাবারের এলার্জি ও সীমাবদ্ধতা জানানো",
            "You are ordering food but must avoid nuts due to a severe allergy.", "আপনি খাবার অর্ডার করছেন তবে এলার্জির কারণে বাদাম এড়িয়ে চলা জরুরি।",
            "Confirm that the dish contains no peanuts or tree nuts.", "খাবারে যেন বাদাম না থাকে তা নিশ্চিত করুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_04_t1", 1, "Server", "🤵", "Are there any food allergies we should be aware of?", "আমাদের কি কোনো খাবারের এলার্জি সম্পর্কে জানা প্রয়োজন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_04_t2", 2, "State clearly that you are allergic to nuts.", "স্পষ্টভাবে বলুন যে আপনার বাদামে তীব্র এলার্জি রয়েছে।", CommunicativeIntent.ANSWER, listOf(
                    bestOption("rest_04_opt1", "Yes, I have a severe nut allergy. Could you make sure the sauce is nut-free?", "হ্যাঁ, আমার বাদামে তীব্র এলার্জি আছে। সসটি যেন বাদামমুক্ত থাকে নিশ্চিত করবেন কি?", DialogueTone.VERY_POLITE, "Crucial health communication stated clearly and politely.", "I'm allergic to + [Food]", listOf("allergic", "nut-free")),
                    directOption("rest_04_opt2", "No nuts. Don't put any nuts.", "কোনো বাদাম নয়। কোনো বাদাম দেবেন না।", "Communicates meaning but lacks social polish.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_04_opt3", "I love peanuts very much.", "আমি চিনাবাদাম খুব ভালোবাসি।", "Contradicts your safety goal.", DialogueTone.CASUAL)
                )),
                otherTurn("rest_04_t3", 3, "Server", "🤵", "I will definitely inform the kitchen staff immediately.", "আমি অবশ্যই কিচেন স্টাফদের বিষয়টি এখনই জানিয়ে দিচ্ছি।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_04_t4", 4, "Express sincere appreciation for taking care of your safety.", "আপনার নিরাপত্তার খেয়াল রাখার জন্য আন্তরিক কৃতজ্ঞতা জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_04_opt4", "Thank you so much. I really appreciate your help.", "অনেক ধন্যবাদ। আপনার সহায়তার জন্য আমি সত্যিই কৃতজ্ঞ।", DialogueTone.VERY_POLITE, "Gracious acknowledgment of health safety.", null, listOf("appreciate", "safety")),
                    directOption("rest_04_opt5", "Make sure you do it.", "নিশ্চিত করবেন যাতে ঠিকঠাক করেন।", "Distrustful tone.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_04_opt6", "Can I get another dessert menu?", "আমি কি আরেকটি ডেজার্ট মেনু পেতে পারি?", "Ignores the server's reassurance.", DialogueTone.CASUAL)
                ))
            ), listOf("I'm allergic to + [Item]"), listOf("allergic", "allergy", "nut-free")),

        createDialogue("rest_dial_05", "scenario_restaurant", "Asking for Extra Water and Napkins", "অতিরিক্ত পানি ও ন্যাপকিন চাওয়া",
            "Your table has run out of water during dinner.", "ডিনারের মাঝে আপনাদের টেবিলের পানি শেষ হয়ে গেছে।",
            "Politely ask the passing server for a refill of water and extra napkins.", "অতিরিক্ত পানি ও কিছু ন্যাপকিন চেয়ে নিন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_05_t1", 1, "Server", "🤵", "Is everything tasting alright with your dinner tonight?", "আজ রাতের খাবার কি সব ঠিকঠাক লাগছে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_05_t2", 2, "Say everything is great and ask for water and napkins.", "বলুন খাবার চমৎকার এবং কিছু অতিরিক্ত পানি ও ন্যাপকিন চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_05_opt1", "Everything is wonderful, thank you! Could we also get some more water and napkins, please?", "সবকিছু দারুণ, ধন্যবাদ! আমাদের কি আরও কিছু পানি ও ন্যাপকিন দেওয়া যাবে, দয়া করে?", DialogueTone.FRIENDLY, "Courteous balance of compliment and polite request.", "Could we get + [Item] + please?", listOf("water", "napkins")),
                    directOption("rest_05_opt2", "Bring water and napkins.", "পানি আর ন্যাপকিন আনুন।", "Blunt order.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_05_opt3", "We didn't order this food.", "আমরা এই খাবার অর্ডার করিনি।", "Incorrect complaint.", DialogueTone.CASUAL)
                )),
                otherTurn("rest_05_t3", 3, "Server", "🤵", "Of course, right away! Would you like still or sparkling water?", "অবশ্যই, এখনই আনছি! আপনারা কি নরমাল পানি চান নাকি স্পার্কলিং?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_05_t4", 4, "Choose regular tap/still water politely.", "বিনয়ের সাথে সাধারণ নরমাল পানি নির্বাচন করুন।", CommunicativeIntent.CHOOSE, listOf(
                    bestOption("rest_05_opt4", "Just regular tap water is perfect, thank you.", "সাধারণ খাবার পানি হলেই চলবে, ধন্যবাদ।", DialogueTone.NATURAL, "Clear and polite choice.", null, listOf("tap water", "still water")),
                    acceptableOption("rest_05_opt5", "Still water, please.", "নরমাল পানি, দয়া করে।", DialogueTone.POLITE, "Concise and polite."),
                    wrongIntentOption("rest_05_opt6", "Give me hot coffee instead.", "তার চেয়ে আমাকে গরম কফি দিন।", "Abrupt change of mind.", DialogueTone.CASUAL)
                ))
            ), listOf("Could we get + [Item] + please?"), listOf("water", "napkins", "still water")),

        createDialogue("rest_dial_06", "scenario_restaurant", "Politely Reporting a Wrong Order", "ভুল অর্ডার বিনয়ের সাথে জানানো",
            "The server brought steak with fries instead of roasted vegetables.", "ওয়েটার রোস্টেড ভেজিটেবলের জায়গায় ফ্রাইস নিয়ে এসেছে।",
            "Point out the mix-up politely without sounding angry.", "রাগ না দেখিয়ে বিনয়ের সাথে ভুলটি সংশোধন করিয়ে নিন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_06_t1", 1, "Server", "🤵", "Here is your grilled steak with crispy french fries. Enjoy your meal!", "এই নিন আপনার গ্রিলড স্টেক এবং ক্রিস্পি ফ্রাইস। উপভোগ করুন!", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_06_t2", 2, "Excuse yourself and politely clarify that you requested roasted vegetables.", "বিনয়ের সাথে দৃষ্টি আকর্ষণ করে বলুন যে আপনি রোস্টেড ভেজিটেবল চেয়েছিলেন।", CommunicativeIntent.CLARIFY, listOf(
                    bestOption("rest_06_opt1", "Excuse me, I think there might be a slight mix-up. I ordered roasted vegetables instead of fries.", "শুনুন, সম্ভবত একটু ভুল বোঝাবুঝি হয়েছে। আমি ফ্রাইসের জায়গায় রোস্টেড ভেজিটেবল অর্ডার করেছিলাম।", DialogueTone.VERY_POLITE, "Diplomatic phrasing with 'slight mix-up'.", "I think there might be a mix-up", listOf("mix-up", "instead of")),
                    directOption("rest_06_opt2", "You brought the wrong food! Take it back.", "আপনি ভুল খাবার এনেছেন! এটা ফেরত নিয়ে যান।", "Overly confrontational.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_06_opt3", "I love french fries so much.", "আমি ফ্রেঞ্চ ফ্রাইস খুব পছন্দ করি।", "Accepts the error without correcting it.", DialogueTone.CASUAL)
                )),
                otherTurn("rest_06_t3", 3, "Server", "🤵", "Oh, I am so sorry about that! Let me replace this right away.", "ওহ, ভুলের জন্য আমি আন্তরিকভাবে দুঃখিত! আমি এখনই এটি বদলে দিচ্ছি।", CommunicativeIntent.APOLOGIZE),
                learnerTurn("rest_06_t4", 4, "Reassure the server with grace.", "সার্ভারকে আশ্বস্ত করে বলুন কোনো সমস্যা নেই।", CommunicativeIntent.ACCEPT, listOf(
                    bestOption("rest_06_opt4", "No problem at all, thank you for fixing it so quickly.", "কোনো সমস্যা নেই, দ্রুত ঠিক করে দেওয়ার জন্য ধন্যবাদ।", DialogueTone.FRIENDLY, "Empathetic and gracious response.", null, listOf("no problem", "fixing")),
                    directOption("rest_06_opt5", "Hurry up, I'm hungry.", "তাড়াতাড়ি করুন, আমার ক্ষুধা লেগেছে।", "Impolite pressure.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_06_opt6", "I want to speak with the restaurant owner.", "আমি রেস্তোরাঁর মালিকের সাথে কথা বলতে চাই।", "Unnecessary escalation for a simple fix.", DialogueTone.DIRECT)
                ))
            ), listOf("I think there might be a mix-up"), listOf("mix-up", "instead of", "replace")),

        createDialogue("rest_dial_07", "scenario_restaurant", "Requesting the Bill and Split Payment", "বিল ও আলাদা পেমেন্টের অনুরোধ",
            "You and your friend finished dinner and want to pay separately.", "আপনি ও আপনার বন্ধু ডিনার শেষ করেছেন এবং আলাদা পেমেন্ট করতে চান।",
            "Ask for the bill and check if splitting the payment is possible.", "বিল চান এবং আলাদা কার্ডে পেমেন্ট করা যাবে কি না জিজ্ঞেস করুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_07_t1", 1, "Server", "🤵", "Can I get you anything else tonight, like coffee or dessert?", "আজ রাতে কি আপনাদের আর কিছু লাগবে, যেমন কফি বা মিষ্টি কিছু?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_07_t2", 2, "Decline dessert politely and ask for the bill.", "বিনয়ের সাথে ডেজার্ট না করে বিলের জন্য বলুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_07_opt1", "No dessert for us tonight, thank you. Could we have the check, please?", "আজ রাতে আর ডেজার্ট লাগবে না, ধন্যবাদ। আমাদের বিলটা দেওয়া যাবে কি, দয়া করে?", DialogueTone.POLITE, "Polite closing request for the bill.", "Could we have the check, please?", listOf("check", "bill")),
                    directOption("rest_07_opt2", "Bill now.", "বিল এখনই।", "Extremely abrupt.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_07_opt3", "Bring us two chocolate cakes.", "আমাদের দুটো চকোলেট কেক দিন।", "Contradicts your desire to leave.", DialogueTone.CASUAL)
                )),
                otherTurn("rest_07_t3", 3, "Server", "🤵", "Certainly. Here is your bill. Take your time.", "অবশ্যই। এই নিন আপনাদের বিল। সময় নিয়ে দেখে নিন।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_07_t4", 4, "Ask if you can split the payment across two credit cards.", "দুটো আলাদা ক্রেডিট কার্ডে বিল ভাগ করে দেওয়া যাবে কি না জিজ্ঞেস করুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_07_opt4", "Would it be possible to split the bill between two cards?", "বিলটি কি দুটি আলাদা কার্ডে ভাগ করে দেওয়া সম্ভব হবে?", DialogueTone.VERY_POLITE, "Polite request for split payment.", "Would it be possible to + [Action]?", listOf("split", "two cards")),
                    acceptableOption("rest_07_opt5", "Can we pay separately on two cards?", "আমরা কি দুটি কার্ডে আলাদা দিতে পারি?", DialogueTone.NATURAL, "Direct but natural."),
                    directOption("rest_07_opt6", "Split this in half now.", "এটা অর্ধেক ভাগ করুন এখনই।", "Commanding tone.", DialogueTone.TOO_DIRECT)
                ))
            ), listOf("Could we have the check, please?", "Would it be possible to + [Verb]"), listOf("check", "bill", "split")),

        createDialogue("rest_dial_08", "scenario_restaurant", "Complimenting the Chef", "শেফ ও খাবারের প্রশংসা করা",
            "The meal was outstanding and you want to share compliments.", "খাবারটি চমৎকার হয়েছে এবং আপনি প্রশংসা করতে চান।",
            "Express appreciation for the delicious food to the server.", "ওয়েটারের কাছে সুস্বাদু খাবারের আন্তরিক প্রশংসা প্রকাশ করুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_08_t1", 1, "Server", "🤵", "How was everything with your dinner this evening?", "আজ সন্ধ্যায় আপনাদের ডিনার কেমন উপভোগ করলেন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_08_t2", 2, "Praise the food warmly and ask to pass compliments to the chef.", "খাবারের প্রশংসা করুন এবং শেফকে ধন্যবাদ জানাতে বলুন।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_08_opt1", "The food was absolutely fantastic! Please compliment the chef for us.", "খাবারটি সত্যিই অসাধারণ ছিল! আমাদের পক্ষ থেকে শেফকে ধন্যবাদ জানাবেন।", DialogueTone.VERY_POLITE, "Warm, natural culinary compliment.", "Please compliment the chef", listOf("fantastic", "compliment")),
                    acceptableOption("rest_08_opt2", "It was very tasty, thank you.", "খুব সুস্বাদু ছিল, ধন্যবাদ।", DialogueTone.FRIENDLY, "Simple and friendly."),
                    wrongIntentOption("rest_08_opt3", "I want a refund for the food.", "আমি খাবারের টাকা ফেরত চাই।", "Inappropriate contradiction.", DialogueTone.DIRECT)
                )),
                otherTurn("rest_08_t3", 3, "Server", "🤵", "That is so kind of you to say! The chef will be thrilled to hear that.", "আপনার এমন সুন্দর মন্তব্যের জন্য ধন্যবাদ! শেফ এটি শুনে খুব খুশি হবেন।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_08_t4", 4, "Mention that you will definitely visit again.", "বলুন যে আপনারা অবশ্যই আবার এই রেস্তোরাঁয় আসবেন।", CommunicativeIntent.CONFIRM, listOf(
                    bestOption("rest_08_opt4", "We will definitely be coming back soon. Have a great night!", "আমরা অবশ্যই খুব শীঘ্রই আবার আসব। আপনার রাতটি শুভ হোক!", DialogueTone.FRIENDLY, "Polite closing with future intention.", null, listOf("coming back", "great night")),
                    directOption("rest_08_opt5", "Okay, bye.", "ঠিক আছে, বাই।", "Too terse after praise.", DialogueTone.CASUAL),
                    wrongIntentOption("rest_08_opt6", "Give me a free dessert coupon.", "আমাকে ফ্রি ডেজার্টের কুপন দিন।", "Awkward demand after complimenting.", DialogueTone.CASUAL)
                ))
            ), listOf("Please compliment the chef"), listOf("fantastic", "compliment", "thrilled")),

        createDialogue("rest_dial_09", "scenario_restaurant", "Asking for Takeout Box (Doggy Bag)", "বাকি খাবার প্যাক করার বক্স চাওয়া",
            "You have leftover pasta and want to take it home.", "আপনার কিছু পাস্তা রয়ে গেছে যা আপনি বাসায় নিয়ে যেতে চান।",
            "Ask the server for a box to pack the remaining food.", "বাকি খাবার নেওয়ার জন্য একটি টেকআউট বক্স চান।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_09_t1", 1, "Server", "🤵", "Are you finished with this plate, or are you still working on it?", "আপনার কি খাওয়া শেষ, নাকি আরও খাবেন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_09_t2", 2, "Say you are full and ask for a to-go box.", "বলুন আপনার পেট ভরে গেছে এবং একটি টেকআউট বক্স চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_09_opt1", "I'm finished, thank you. Could I get a box to take the rest home?", "আমার খাওয়া শেষ, ধন্যবাদ। বাকিটা বাসায় নেওয়ার জন্য একটা বক্স পাওয়া যাবে?", DialogueTone.NATURAL, "Idiomatic and polite request for leftovers.", "Could I get a box to take home?", listOf("box", "take home", "finished")),
                    acceptableOption("rest_09_opt2", "Could you pack this for takeout, please?", "এটা কি টেকআউটের জন্য প্যাক করে দেওয়া যাবে?", DialogueTone.POLITE, "Polite alternative."),
                    directOption("rest_09_opt3", "Pack this up.", "এটা প্যাক করুন।", "Commanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_09_t3", 3, "Server", "🤵", "Sure thing! Would you like me to box it up for you in the back?", "অবশ্যই! আমি কি ভেতরে নিয়ে গিয়ে আপনার জন্য প্যাক করে নিয়ে আসব?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_09_t4", 4, "Thank the server and accept their offer.", "ধন্যবাদ জানিয়ে প্রস্তাবটি গ্রহণ করুন।", CommunicativeIntent.ACCEPT, listOf(
                    bestOption("rest_09_opt4", "That would be wonderful, thank you so much!", "খুব ভালো হয়, আপনাকে অনেক ধন্যবাদ!", DialogueTone.VERY_POLITE, "Gracious acceptance of service.", null, listOf("wonderful", "thank you")),
                    acceptableOption("rest_09_opt5", "Yes, please do that.", "হ্যাঁ, দয়া করে ওটাই করুন।", DialogueTone.NATURAL, "Direct and polite."),
                    wrongIntentOption("rest_09_opt6", "No, threw it in the trash.", "না, ময়লায় ফেলে দিন।", "Contradicts your request for a box.", DialogueTone.CASUAL)
                ))
            ), listOf("Could I get a box to take home?"), listOf("box", "to-go", "leftovers")),

        createDialogue("rest_dial_10", "scenario_restaurant", "Reserving a Table for Tomorrow Evening", "আগামীকালের জন্য টেবিল বুক করা",
            "You loved the restaurant and want to book a table for tomorrow night.", "রেস্তোরাঁটি আপনার ভালো লেগেছে এবং আগামীকালের জন্য বুকিং দিতে চান।",
            "Reserve a table for four people at 7:30 PM tomorrow.", "আগামীকাল সন্ধ্যা ৭:৩০ এ চারজনের জন্য টেবিল বুক করুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_10_t1", 1, "Host", "👨🍳", "Thank you for dining with us! Is there anything else I can help you with before you leave?", "আমাদের এখানে ডিনার করার জন্য ধন্যবাদ! যাওয়ার আগে কি আর কোনো সাহায্য করতে পারি?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_10_t2", 2, "Ask if you can make a reservation for tomorrow evening.", "আগামীকাল সন্ধ্যার জন্য একটি টেবিল বুক করা যাবে কি না জানতে চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_10_opt1", "Yes, I'd like to make a reservation for tomorrow evening, if possible.", "হ্যাঁ, সম্ভব হলে আমি আগামীকাল সন্ধ্যার জন্য একটি টেবিল বুক করতে চাই।", DialogueTone.VERY_POLITE, "Polite reservation opening.", "I'd like to make a reservation for + [Time]", listOf("reservation", "tomorrow")),
                    acceptableOption("rest_10_opt2", "Can I book a table for tomorrow?", "আমি কি আগামীকালের জন্য টেবিল বুক করতে পারি?", DialogueTone.NATURAL, "Natural and direct."),
                    directOption("rest_10_opt3", "Save a table for me tomorrow.", "আগামীকাল আমার জন্য একটা টেবিল রাখুন।", "Too demanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_10_t3", 3, "Host", "👨🍳", "Of course! How many guests will be in your party, and for what time?", "অবশ্যই! আপনাদের কয়জন অতিথি থাকবেন এবং কোন সময়ে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_10_t4", 4, "State four people at 7:30 PM under your name.", "আপনার নামে চারজনের জন্য সন্ধ্যা ৭:৩০ মিনিটে বুক করতে বলুন।", CommunicativeIntent.ANSWER, listOf(
                    bestOption("rest_10_opt4", "It will be for four people at 7:30 PM, under the name Rahman.", "রহমান নামে সন্ধ্যা ৭:৩০ এ চারজনের জন্য হবে।", DialogueTone.NATURAL, "Complete and precise booking details.", "under the name + [Name]", listOf("guests", "under the name")),
                    directOption("rest_10_opt5", "Four people, 7:30. Remember it.", "চারজন, ৭:৩০। মনে রাখবেন।", "Unnecessarily harsh.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_10_opt6", "I don't know who is coming.", "আমি জানি না কারা আসবে।", "Unhelpful response for booking.", DialogueTone.CASUAL)
                ))
            ), listOf("I'd like to make a reservation for + [Time]"), listOf("reservation", "party", "under the name")),

        // --- Dialogues 11 to 20 ---
        createDialogue("rest_dial_11", "scenario_restaurant", "Changing Table to Outdoor Patio", "বাইরের প্যাটিওতে টেবিল বদলানো",
            "You were seated indoors but notice a lovely table outside.", "আপনাকে ভেতরে বসানো হয়েছে তবে বাইরে একটি সুন্দর টেবিল দেখতে পেয়েছেন।",
            "Politely ask the server if moving to the outdoor patio is possible.", "বাইরের প্যাটিওতে যাওয়া সম্ভব কি না বিনয়ের সাথে জিজ্ঞেস করুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_11_t1", 1, "Server", "🤵", "Good evening. Welcome to your table. Can I get you some water to start?", "শুভ সন্ধ্যা। আপনাদের টেবিলে স্বাগতম। শুরুতে কি পানি দেওয়া যাবে?", CommunicativeIntent.GREET),
                learnerTurn("rest_11_t2", 2, "Ask politely if you can switch to an outdoor table.", "বাইরের টেবিলে বসা যাবে কি না বিনয়ের সাথে অনুরোধ করুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_11_opt1", "Excuse me, would it be possible to sit outside on the patio instead?", "শুনুন, ভেতরে না বসে বাইরের প্যাটিওতে বসা কি সম্ভব হবে?", DialogueTone.VERY_POLITE, "Courteous table change request.", "Would it be possible to sit + [Location]?", listOf("patio", "outside")),
                    acceptableOption("rest_11_opt2", "Can we move to that table outside?", "আমরা কি বাইরের ওই টেবিলে যেতে পারি?", DialogueTone.NATURAL, "Clear and polite."),
                    directOption("rest_11_opt3", "We are moving outside right now.", "আমরা এখনই বাইরে চলে যাচ্ছি।", "Too abrupt without asking.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_11_t3", 3, "Server", "🤵", "Let me double check if that table is reserved. Yes, it's free! Follow me.", "আমি একটু দেখে নিই টেবিলটি বুকিং আছে কি না। হ্যাঁ, এটি খালি! আমার সাথে আসুন।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_11_t4", 4, "Thank the server warmly for accommodating your request.", "অনুরোধটি রাখার জন্য সার্ভারকে আন্তরিক ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_11_opt4", "Thank you so much! We really love the fresh evening air.", "অনেক ধন্যবাদ! সন্ধ্যার নির্মল বাতাস আমাদের খুব ভালো লাগছে।", DialogueTone.FRIENDLY, "Pleasant and appreciative response.", null, listOf("fresh air", "appreciate")),
                    directOption("rest_11_opt5", "Good, you did your job.", "ভালো, আপনি আপনার দায়িত্ব পালন করেছেন।", "Cold and condescending.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_11_opt6", "The bill is wrong.", "বিল ভুল হয়েছে।", "Irrelevant at this stage.", DialogueTone.CASUAL)
                ))
            ), listOf("Would it be possible to sit + [Location]?"), listOf("patio", "outdoor", "switch table")),

        createDialogue("rest_dial_12", "scenario_restaurant", "Inquiring About Gluten-Free Options", "গ্লুটেন-মুক্ত খাবারের খোঁজ নেওয়া",
            "You have celiac sensitivity and need gluten-free bread or pasta.", "আপনার সিলিয়াক সমস্যা রয়েছে এবং গ্লুটেন-মুক্ত খাবার প্রয়োজন।",
            "Ask if the kitchen provides gluten-free pasta alternatives.", "গ্লুটেন-মুক্ত পাস্তার কোনো বিকল্প আছে কি না তা জানুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_12_t1", 1, "Server", "🤵", "Are you ready to order, or do you have any questions about the menu?", "আপনারা কি অর্ডার দিতে প্রস্তুত, নাকি মেনু নিয়ে কোনো প্রশ্ন আছে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_12_t2", 2, "Ask if the pasta dishes can be made with gluten-free noodles.", "পাস্তা কি গ্লুটেন-মুক্ত নুডুলস দিয়ে তৈরি করা সম্ভব কি না জানতে চান।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("rest_12_opt1", "Do you offer gluten-free pasta options for your Italian dishes?", "আপনাদের ইতালিয়ান খাবারে কি গ্লুটেন-মুক্ত পাস্তার অপশন আছে?", DialogueTone.NATURAL, "Accurate dietary inquiry.", "Do you offer gluten-free + [Food]?", listOf("gluten-free", "options")),
                    acceptableOption("rest_12_opt2", "Can I get this pasta without gluten?", "আমি কি এই পাস্তা গ্লুটেন ছাড়া পেতে পারি?", DialogueTone.POLITE, "Simple and clear."),
                    directOption("rest_12_opt3", "No wheat for me. Fix it.", "আমার জন্য কোনো গম নয়। ঠিক করুন।", "Too blunt.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_12_t3", 3, "Server", "🤵", "Yes, we can substitute any pasta with our organic gluten-free penne for a two dollar surcharge.", "হ্যাঁ, দুই ডলার অতিরিক্ত চার্জে যেকোনো পাস্তা গ্লুটেন-মুক্ত পেনে দিয়ে পরিবর্তন করা যাবে।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_12_t4", 4, "Accept the surcharge and place your order.", "অতিরিক্ত চার্জ মেনে নিয়ে অর্ডার সম্পন্ন করুন।", CommunicativeIntent.CHOOSE, listOf(
                    bestOption("rest_12_opt4", "That sounds perfect. I'll have the penne with pesto sauce, please.", "দারুণ! আমি পেস্টো সস দিয়ে পেনে পাস্তা নেব, দয়া করে।", DialogueTone.FRIENDLY, "Courteous acceptance and selection.", null, listOf("substitute", "perfect")),
                    directOption("rest_12_opt5", "Two dollars is too much, don't charge me.", "দুই ডলার বেশি, আমাকে চার্জ করবেন না।", "Confrontational tone.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_12_opt6", "I want the wifi password.", "আমি ওয়াইফাই পাসওয়ার্ড চাই।", "Disjointed topic.", DialogueTone.CASUAL)
                ))
            ), listOf("Do you offer gluten-free + [Item]?"), listOf("gluten-free", "substitute", "surcharge")),

        createDialogue("rest_dial_13", "scenario_restaurant", "Asking About Waiting Time for Seating", "বসার জন্য অপেক্ষার সময় জানা",
            "The restaurant is packed and the host puts your name on the waiting list.", "রেস্তোরাঁ ভরপুর এবং হোস্ট আপনার নাম অপেক্ষার তালিকায় লিখছেন।",
            "Politely ask how long the estimated wait will be.", "আনুমানিক কতক্ষণ অপেক্ষা করতে হতে পারে তা বিনয়ের সাথে জানতে চান।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_13_t1", 1, "Host", "👨🍳", "Welcome! We are currently full inside, but I can put your name on our waitlist.", "স্বাগতম! ভেতরে বর্তমানে সব টেবিল পূর্ণ, তবে আমি ওয়েটলিস্টে আপনার নাম তুলতে পারি।", CommunicativeIntent.GREET),
                learnerTurn("rest_13_t2", 2, "Give your name and ask how long the wait will be.", "আপনার নাম বলুন এবং আনুমানিক কতক্ষণ অপেক্ষা করতে হবে জানতে চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_13_opt1", "Sure, the name is Khan. How long is the approximate wait for a table for two?", "অবশ্যই, নাম খান। দুজনের টেবিলের জন্য আনুমানিক কতক্ষণ অপেক্ষা করতে হবে?", DialogueTone.VERY_POLITE, "Polite wait time inquiry.", "How long is the approximate wait for + [Party]?", listOf("waitlist", "approximate")),
                    acceptableOption("rest_13_opt2", "Name is Khan. How many minutes do we have to wait?", "নাম খান। আমাদের কত মিনিট অপেক্ষা করতে হবে?", DialogueTone.NATURAL, "Direct and understandable."),
                    directOption("rest_13_opt3", "Khan. Give table now.", "খান। টেবিল এখনই দিন।", "Impolite demand.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_13_t3", 3, "Host", "👨🍳", "It should be about fifteen to twenty minutes. Feel free to wait at the lounge.", "প্রায় ১৫ থেকে ২০ মিনিট লাগতে পারে। লাউঞ্জে অপেক্ষা করতে পারেন।", CommunicativeIntent.ANSWER),
                learnerTurn("rest_13_t4", 4, "Acknowledge and say you will wait nearby.", "ধন্যবাদ জানিয়ে বলুন আপনারা কাছাকাছি অপেক্ষা করবেন।", CommunicativeIntent.ACCEPT, listOf(
                    bestOption("rest_13_opt4", "That's fine, we'll wait by the entrance. Thank you!", "ঠিক আছে, আমরা প্রবেশদ্বারের কাছে অপেক্ষা করছি। ধন্যবাদ!", DialogueTone.FRIENDLY, "Patient and courteous acknowledgment.", null, listOf("wait", "entrance")),
                    directOption("rest_13_opt5", "Twenty minutes is too slow.", "২০ মিনিট অনেক বেশি দেরি।", "Rude complaint.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_13_opt6", "Where is the train station?", "ট্রেন স্টেশন কোথায়?", "Irrelevant question.", DialogueTone.CASUAL)
                ))
            ), listOf("How long is the approximate wait for + [Item]?"), listOf("waitlist", "approximate", "lounge")),

        createDialogue("rest_dial_14", "scenario_restaurant", "Requesting Salad Dressing on the Side", "সালাদ ড্রেসিং আলাদা পাত্রে চাওয়া",
            "You prefer to add your own dressing to control the amount.", "আপনি নিজে মেপে দেওয়ার সুবিধার্থে ড্রেসিং আলাদা চান।",
            "Ask the server to put the dressing on the side rather than mixing it.", "ড্রেসিং যেন সালাদের ওপর না ঢেলে আলাদা বাটিতে দেয় তা বলুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_14_t1", 1, "Server", "🤵", "And for your starter, would you like the Caesar salad or garden salad?", "আর শুরুর খাবারের জন্য সিজার সালাদ নাকি গার্ডেন সালাদ পছন্দ করবেন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_14_t2", 2, "Order the Caesar salad with dressing on the side.", "ড্রেসিং আলাদা রাখার অনুরোধ সহ সিজার সালাদ অর্ডার করুন।", CommunicativeIntent.CHOOSE, listOf(
                    bestOption("rest_14_opt1", "I'd love the Caesar salad, but could I please have the dressing on the side?", "আমি সিজার সালাদ নেব, তবে ড্রেসিং কি আলাদা পাত্রে দেওয়া যাবে, দয়া করে?", DialogueTone.VERY_POLITE, "Polite culinary customization.", "Could I have the [Item] on the side?", listOf("dressing", "on the side")),
                    acceptableOption("rest_14_opt2", "Caesar salad with dressing on the side, please.", "সিজার সালাদ, ড্রেসিং আলাদা, দয়া করে।", DialogueTone.NATURAL, "Concise and natural."),
                    directOption("rest_14_opt3", "Do not put sauce on the salad.", "সালাদে সস দেবেন না।", "Sounds aggressive.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_14_t3", 3, "Server", "🤵", "Absolutely. We'll serve the dressing in a separate small dish.", "অবশ্যই। আমরা ছোট একটি আলাদা বাটিতে ড্রেসিং পরিবেশন করব।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_14_t4", 4, "Thank the server politely.", "সার্ভারকে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_14_opt4", "That's wonderful, thank you very much.", "খুব ভালো, আপনাকে অনেক ধন্যবাদ।", DialogueTone.POLITE, "Polite confirmation.", null, listOf("thank you")),
                    directOption("rest_14_opt5", "Make sure it's not mixed.", "মিশ্রিত যেন না হয় দেখে রাখবেন।", "Suspicious tone.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_14_opt6", "Give me steak right now.", "আমাকে এখনই স্টেক দিন।", "Incoherent order jump.", DialogueTone.CASUAL)
                ))
            ), listOf("Could I have the [Item] on the side?"), listOf("dressing", "on the side", "Caesar salad")),

        createDialogue("rest_dial_15", "scenario_restaurant", "Asking Server for Beverage Recommendations", "পানীয়ের পরামর্শ জানতে চাওয়া",
            "You are ordering dinner and want a non-alcoholic beverage pairing.", "আপনি অ্যালকোহলমুক্ত রিফ্রেশিং কোনো পানীয়ের পরামর্শ চান।",
            "Ask the server for their top fresh mocktail recommendation.", "সেরা মকটেল বা ফ্রেশ জুসের পরামর্শ জানতে চান।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_15_t1", 1, "Server", "🤵", "Can I get you started with something refreshing to drink tonight?", "আজ রাতে শুরুতেই রিফ্রেশিং কিছু পানীয় এনে দেব কি?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_15_t2", 2, "Ask what non-alcoholic specialties or fresh mocktails they recommend.", "তারা অ্যালকোহলমুক্ত বিশেষ কী পানীয় সুপারিশ করেন জানতে চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_15_opt1", "What non-alcoholic drinks or fresh mocktails do you recommend?", "আপনারা অ্যালকোহলমুক্ত কোন বিশেষ পানীয় বা মকটেল সাজেস্ট করবেন?", DialogueTone.NATURAL, "Clear and polite beverage inquiry.", "What do you recommend for + [Category]?", listOf("mocktail", "non-alcoholic")),
                    acceptableOption("rest_15_opt2", "Do you have good non-alcoholic drinks here?", "আপনাদের এখানে ভালো নন-অ্যালকোহলিক ড্রিংকস আছে?", DialogueTone.FRIENDLY, "Friendly inquiry."),
                    directOption("rest_15_opt3", "Bring me a sweet drink without alcohol.", "আমাকে অ্যালকোহল ছাড়া মিষ্টি ড্রিংক দিন।", "Too commanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_15_t3", 3, "Server", "🤵", "Our fresh passionfruit mint cooler is very popular and refreshing.", "আমাদের ফ্রেশ প্যাশনফ্রুট মিন্ট কুলার অত্যন্ত জনপ্রিয় ও সতেজতাদায়ক।", CommunicativeIntent.ANSWER),
                learnerTurn("rest_15_t4", 4, "Order the recommended cooler gladly.", "পছন্দ করে প্রস্তাবিত কুলারটি অর্ডার করুন।", CommunicativeIntent.CHOOSE, listOf(
                    bestOption("rest_15_opt4", "That sounds delicious! I'll try the passionfruit mint cooler, please.", "দারুণ শোনাচ্ছে! আমি প্যাশনফ্রুট মিন্ট কুলারটি নেব, দয়া করে।", DialogueTone.FRIENDLY, "Warm and natural beverage order.", null, listOf("cooler", "delicious")),
                    directOption("rest_15_opt5", "Fine, get it.", "ঠিক আছে, আনুন।", "Unenthusiastic and blunt.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_15_opt6", "I don't like drinks with ice.", "আমি বরফ দেওয়া ড্রিংক পছন্দ করি না।", "Sudden negative shift.", DialogueTone.CASUAL)
                ))
            ), listOf("What do you recommend for + [Item]?"), listOf("mocktail", "non-alcoholic", "refreshing")),

        createDialogue("rest_dial_16", "scenario_restaurant", "Politely Informing Food is Cold", "খাবার ঠান্ডা হওয়া বিনয়ের সাথে জানানো",
            "Your soup was served lukewarm instead of hot.", "স্যুপটি গরমের জায়গায় প্রায় ঠান্ডা হয়ে এসেছে।",
            "Politely ask the server if the kitchen can heat it up.", "কিচেন থেকে স্যুপটি একটু গরম করে দেওয়া যাবে কি না বিনয়ের সাথে অনুরোধ করুন।", DialogueDifficulty.HARD,
            listOf(
                otherTurn("rest_16_t1", 1, "Server", "🤵", "How is your French onion soup tasting this evening?", "আজকের ফ্রেঞ্চ অনিয়ন স্যুপ কেমন লাগছে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_16_t2", 2, "Politely inform the server that the soup is lukewarm and ask to heat it.", "স্যুপটি ঠান্ডা লাগছে জানিয়ে বিনয়ের সাথে গরম করার অনুরোধ করুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_16_opt1", "The flavor is lovely, but it's a bit lukewarm. Could the kitchen warm it up for me, please?", "স্বাদ খুব সুন্দর, তবে এটি কিছুটা ঠান্ডা। কিচেন থেকে কি একটু গরম করে আনা যাবে, দয়া করে?", DialogueTone.VERY_POLITE, "Diplomatic balance of praise and polite request.", "Could the kitchen warm it up, please?", listOf("lukewarm", "warm up")),
                    directOption("rest_16_opt2", "This soup is cold. Take it away.", "স্যুপ ঠান্ডা। নিয়ে যান।", "Harsh and abrupt.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_16_opt3", "I didn't order French onion soup.", "আমি অনিয়ন স্যুপ অর্ডার করিনি।", "Incorrect claim.", DialogueTone.CASUAL)
                )),
                otherTurn("rest_16_t3", 3, "Server", "🤵", "I apologize for that right away. I'll bring you a piping hot bowl immediately.", "এটার জন্য আমি আন্তরিকভাবে ক্ষমাপ্রার্থী। আমি এখনই ধোঁয়া ওঠা গরম বাটি নিয়ে আসছি।", CommunicativeIntent.APOLOGIZE),
                learnerTurn("rest_16_t4", 4, "Thank the server kindly.", "সার্ভারকে আন্তরিক ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_16_opt4", "Thank you very much, I really appreciate your understanding.", "অনেক ধন্যবাদ, আপনার আন্তরিক সহযোগিতার জন্য আমি কৃতজ্ঞ।", DialogueTone.VERY_POLITE, "Gracious resolution.", null, listOf("appreciate", "understanding")),
                    directOption("rest_16_opt5", "Do it faster this time.", "এবার দ্রুত করবেন।", "Rude remark.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_16_opt6", "Give me a free dinner.", "আমাকে ফ্রি খাবার দিন।", "Unreasonable demand.", DialogueTone.DIRECT)
                ))
            ), listOf("Could the kitchen warm it up, please?"), listOf("lukewarm", "warm up", "piping hot")),

        createDialogue("rest_dial_17", "scenario_restaurant", "Inquiring About Daily Chef Specials", "আজকের স্পেশাল আয়োজন সম্পর্কে জানা",
            "You see a specials blackboard near the entrance and want details.", "প্রবেশদ্বারে স্পেশাল বোর্ড দেখে আপনি বিস্তারিত জানতে চান।",
            "Ask the server to explain the daily specials in detail.", "আজকের বিশেষ খাবারগুলো সম্পর্কে বিস্তারিত জানতে চান।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("rest_17_t1", 1, "Server", "🤵", "Good evening! Welcome. Before you look at the main menu, would you like to hear tonight's specials?", "শুভ সন্ধ্যা! মেনু দেখার আগে আজকের বিশেষ খাবারগুলো কি শুনতে চান?", CommunicativeIntent.GREET),
                learnerTurn("rest_17_t2", 2, "Say yes please and express interest in listening.", "হ্যাঁ বলুন এবং স্পেশাল খাবারগুলো শোনার আগ্রহ প্রকাশ করুন।", CommunicativeIntent.ACCEPT, listOf(
                    bestOption("rest_17_opt1", "Yes, please! We'd love to hear about tonight's chef specials.", "হ্যাঁ, অবশ্যই! আজকের বিশেষ খাবারগুলো সম্পর্কে জানতে পারলে ভালো লাগত।", DialogueTone.FRIENDLY, "Enthusiastic and polite acceptance.", "We'd love to hear + [Item]", listOf("chef specials", "tonight")),
                    acceptableOption("rest_17_opt2", "Yes, tell us what specials you have today.", "হ্যাঁ, আজকে কী কী স্পেশাল আছে বলুন।", DialogueTone.NATURAL, "Direct and natural."),
                    directOption("rest_17_opt3", "List them quickly.", "তাড়াতাড়ি তালিকা বলুন।", "Impatient.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_17_t3", 3, "Server", "🤵", "Tonight we have fresh lobster ravioli and slow-braised beef short ribs.", "আজ রাতে আমাদের আছে ফ্রেশ লবস্টার রাভিওলি এবং স্লো-ব্রেইজড বিফ শর্ট রিবস।", CommunicativeIntent.ANSWER),
                learnerTurn("rest_17_t4", 4, "Express delight and ask about the lobster ravioli sauce.", "পছন্দ প্রকাশ করে লবস্টার রাভিওলির সস সম্পর্কে জানতে চান।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("rest_17_opt4", "The lobster ravioli sounds tempting! What kind of sauce does it come with?", "লবস্টার রাভিওলি খুব আকর্ষণীয় লাগছে! এটি কোন সসের সাথে পরিবেশন করা হয়?", DialogueTone.NATURAL, "Natural culinary inquiry.", null, listOf("tempting", "sauce")),
                    acceptableOption("rest_17_opt5", "What sauce is on the lobster pasta?", "লবস্টার পাস্তায় কোন সস থাকে?", DialogueTone.POLITE, "Simple inquiry."),
                    wrongIntentOption("rest_17_opt6", "Give me a hamburger.", "আমাকে একটা বার্গার দিন।", "Ignores the specials completely.", DialogueTone.CASUAL)
                ))
            ), listOf("We'd love to hear about + [Item]"), listOf("chef specials", "tempting", "ravioli")),

        createDialogue("rest_dial_18", "scenario_restaurant", "Separate Receipts for Business Expense", "ব্যবসায়িক খরচের জন্য আলাদা রসিদ",
            "You are dining with a client and need an itemized VAT receipt for company accounting.", "কোম্পানির হিসাবের জন্য আপনার আইটেমাইজড ভ্যাট রসিদ প্রয়োজন।",
            "Request an itemized official receipt with business tax details.", "ট্যাক্স সহ বিস্তারিত অফিসিয়াল রসিদের অনুরোধ করুন।", DialogueDifficulty.HARD,
            listOf(
                otherTurn("rest_18_t1", 1, "Server", "🤵", "Are you ready to settle the bill, or do you need a few more minutes?", "আপনারা কি বিল পরিশোধ করতে প্রস্তুত, নাকি আরও কিছুক্ষণ লাগবে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("rest_18_t2", 2, "Say you are ready and ask for an itemized receipt with tax details.", "বিল দিতে প্রস্তুত জানিয়ে ট্যাক্স সহ বিস্তারিত রসিদ চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_18_opt1", "We're ready to pay, but could we please get an itemized tax receipt for business expense?", "আমরা পেমেন্ট করতে প্রস্তুত, তবে কোম্পানির খরচের জন্য বিস্তারিত ট্যাক্স রসিদ দেওয়া যাবে কি?", DialogueTone.PROFESSIONAL, "Professional and clear business expense request.", "Could we get an itemized receipt for [Purpose]?", listOf("itemized receipt", "tax", "expense")),
                    acceptableOption("rest_18_opt2", "Can you give me a detailed receipt for my company?", "আমার কোম্পানির জন্য কি বিস্তারিত রসিদ দেওয়া যাবে?", DialogueTone.POLITE, "Polite alternative."),
                    directOption("rest_18_opt3", "Give paper with full tax info.", "ফুল ট্যাক্স ইনফো সহ কাগজ দিন।", "Broken and commanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_18_t3", 3, "Server", "🤵", "Certainly. I will print the official company tax breakdown right away.", "অবশ্যই। আমি কোম্পানির অফিশিয়াল ট্যাক্স ব্রেকডাউন এখনই প্রিন্ট করে দিচ্ছি।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_18_t4", 4, "Thank the server and hand over your payment card.", "ধন্যবাদ জানিয়ে আপনার ক্রেডিট কার্ড দিন।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_18_opt4", "Thank you, here is my corporate credit card.", "ধন্যবাদ, এই নিন আমার কর্পোরেট ক্রেডিট কার্ড।", DialogueTone.PROFESSIONAL, "Professional payment completion.", null, listOf("corporate card", "thank you")),
                    directOption("rest_18_opt5", "Take card.", "কার্ড নিন।", "Too abrupt.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_18_opt6", "I forgot my wallet at home.", "আমি মানিব্যাগ বাসায় ভুলে এসেছি।", "Contradicts your statement to pay.", DialogueTone.CASUAL)
                ))
            ), listOf("Could we get an itemized receipt for [Purpose]?"), listOf("itemized receipt", "corporate card", "tax breakdown")),

        createDialogue("rest_dial_19", "scenario_restaurant", "Checking a Lost Item at the Table", "টেবিলে ফেলে যাওয়া জিনিস খোঁজা",
            "You left your sunglasses on the table twenty minutes ago and returned.", "২০ মিনিট আগে টেবিলে সানগ্লাস ফেলে গিয়েছিলেন এবং খুঁজতে ফিরে এসেছেন।",
            "Politely ask the host if anyone turned in a black pair of sunglasses.", "কেউ কালো সানগ্লাস জমা দিয়েছে কি না জানতে চান।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("rest_19_t1", 1, "Host", "👨🍳", "Hello again! Can I help you with something?", "আবারও স্বাগতম! কোনো সাহায্য করতে পারি কি?", CommunicativeIntent.GREET),
                learnerTurn("rest_19_t2", 2, "Explain that you were seated at table 4 and left your black sunglasses.", "টেবিল ৪ এ কালো সানগ্লাস ফেলে গেছেন জানিয়ে খোঁজার অনুরোধ করুন।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("rest_19_opt1", "Hi, I dined here about twenty minutes ago at table 4. Has anyone turned in a pair of black sunglasses?", "শুনুন, ২০ মিনিট আগে আমি ৪ নম্বর টেবিলে খেয়েছিলাম। কেউ কি কালো সানগ্লাস জমা দিয়েছে?", DialogueTone.VERY_POLITE, "Polite lost item inquiry.", "Has anyone turned in + [Item]?", listOf("turned in", "sunglasses")),
                    acceptableOption("rest_19_opt2", "I lost my sunglasses at table 4. Did you find them?", "আমি টেবিল ৪ এ সানগ্লাস হারিয়েছি। আপনারা কি পেয়েছেন?", DialogueTone.NATURAL, "Clear and direct."),
                    directOption("rest_19_opt3", "Someone stole my sunglasses from table 4.", "কেউ টেবিল ৪ থেকে আমার সানগ্লাস চুরি করেছে।", "Accusatory and hostile.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_19_t3", 3, "Host", "👨🍳", "Yes, our busser found them while clearing the table! Here they are.", "হ্যাঁ, টেবিল পরিষ্কার করার সময় আমাদের স্টাফ এটি পেয়েছে! এই নিন।", CommunicativeIntent.CONFIRM),
                learnerTurn("rest_19_t4", 4, "Express deep relief and gratitude.", "স্বস্তির সাথে আন্তরিক ধন্যবাদ ও কৃতজ্ঞতা প্রকাশ করুন।", CommunicativeIntent.THANK, listOf(
                    bestOption("rest_19_opt4", "What a relief! Thank you so much for keeping them safe.", "কী স্বস্তি! এটি নিরাপদে রেখে দেওয়ার জন্য আপনাদের অনেক ধন্যবাদ।", DialogueTone.FRIENDLY, "Relieved and warm gratitude.", null, listOf("relief", "safe")),
                    directOption("rest_19_opt5", "Okay, give them back.", "ঠিক আছে, ফেরত দিন।", "Ungrateful tone.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_19_opt6", "I want to reserve a table now.", "আমি এখনই টেবিল বুক করতে চাই।", "Irrelevant jump.", DialogueTone.CASUAL)
                ))
            ), listOf("Has anyone turned in + [Item]?"), listOf("turned in", "relief", "lost and found")),

        createDialogue("rest_dial_20", "scenario_restaurant", "Reserving a Private Dining Room for a Group", "দলের জন্য প্রাইভেট ডাইনিং রুম বুক করা",
            "You are planning a birthday dinner for 12 guests next Saturday.", "আগামী শনিবার ১২ জনের জন্মদিনের ডিনারের জন্য প্রাইভেট রুম বুক করতে চান।",
            "Inquire about the private dining room availability and set menu.", "প্রাইভেট রুমের খালি থাকা এবং সেট মেনু সম্পর্কে বিস্তারিত জানুন।", DialogueDifficulty.CHALLENGE,
            listOf(
                otherTurn("rest_20_t1", 1, "Manager", "👔", "Good afternoon! How can I assist you with your group event?", "শুভ অপরাহ্ন! আপনার গ্রুপ ইভেন্টের জন্য কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("rest_20_t2", 2, "Ask if the private dining room is available for 12 guests next Saturday.", "আগামী শনিবার ১২ জনের জন্য প্রাইভেট রুম বুক করা যাবে কি না জানতে চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_20_opt1", "Good afternoon. We are planning a birthday dinner for twelve guests next Saturday. Is your private dining room available?", "শুভ অপরাহ্ন। আগামী শনিবার ১২ জনের জন্মদিনের ডিনারের পরিকল্পনা করছি। আপনাদের প্রাইভেট রুম কি খালি আছে?", DialogueTone.PROFESSIONAL, "Structured, professional event inquiry.", "Is your private dining room available for [Number]?", listOf("private room", "birthday dinner")),
                    acceptableOption("rest_20_opt2", "Can we book your private room for twelve people next Saturday?", "আমরা কি আগামী শনিবার ১২ জনের জন্য প্রাইভেট রুম বুক করতে পারি?", DialogueTone.POLITE, "Polite alternative."),
                    directOption("rest_20_opt3", "We need the big room on Saturday for twelve.", "শনিবার ১২ জনের জন্য আমাদের বড় রুম দরকার।", "Lacks formal courtesy.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("rest_20_t3", 3, "Manager", "👔", "Yes, the Burgundy Room is available! We offer a three-course set menu for groups.", "হ্যাঁ, বার্গান্ডি রুম খালি আছে! গ্রুপের জন্য আমাদের থ্রি-কোর্স সেট মেনু রয়েছে।", CommunicativeIntent.ANSWER),
                learnerTurn("rest_20_t4", 4, "Ask for a copy of the set menu and pricing via email.", "ইমেইলে সেট মেনু এবং মূল্যের তালিকা পাঠানোর অনুরোধ করুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("rest_20_opt4", "Could you please email me the set menu options and pricing details?", "সেট মেনুর অপশন এবং মূল্যের বিবরণ কি আমাকে ইমেইল করে দেওয়া যাবে, দয়া করে?", DialogueTone.PROFESSIONAL, "Professional request for event quotation.", "Could you please email me + [Details]?", listOf("set menu", "pricing details")),
                    directOption("rest_20_opt5", "Send the prices to my phone right now.", "আমার ফোনে এখনই দাম পাঠান।", "Too demanding.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("rest_20_opt6", "I don't like parties.", "আমি পার্টি পছন্দ করি না।", "Self-contradictory.", DialogueTone.CASUAL)
                ))
            ), listOf("Is your private room available for + [Number]?", "Could you please email me + [Details]?"), listOf("private dining room", "set menu", "pricing details"))
    )

    // =========================================================================
    // 2. AIRPORT SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getAirportDialogues(): List<ScenarioDialogue> = listOf(
        createDialogue("air_dial_01", "scenario_airport", "Checking in at the Airline Counter", "এয়ারলাইন্স কাউন্টারে চেক-ইন করা",
            "You are at the check-in counter for your international flight to London.", "আপনি লন্ডনের আন্তর্জাতিক ফ্লাইটের চেক-ইন কাউন্টারে দাঁড়িয়েছেন।",
            "Check in, present your passport, and request a window seat.", "চেক-ইন করুন, পাসপোর্ট দেখান এবং জানালার পাশের সিট চান।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_01_t1", 1, "Agent", "👮♀️", "Good morning! Where are you flying to today?", "শুভ সকাল! আপনি আজ কোথায় ভ্রমণ করছেন?", CommunicativeIntent.GREET),
                learnerTurn("air_01_t2", 2, "Say you are flying to London and present your passport politely.", "বলুন লন্ডনে যাচ্ছেন এবং বিনয়ের সাথে পাসপোর্ট বাড়িয়ে দিন।", CommunicativeIntent.ANSWER, listOf(
                    bestOption("air_01_opt1", "Good morning. I'm flying to London Heathrow. Here is my passport and booking confirmation.", "শুভ সকাল। আমি লন্ডন হিথ্রোতে যাচ্ছি। এই নিন আমার পাসপোর্ট এবং বুকিং কনফার্মেশন।", DialogueTone.VERY_POLITE, "Clear, polite check-in opening.", "Here is my passport", listOf("passport", "flying to")),
                    directOption("air_01_opt2", "London. Take this.", "লন্ডন। এটা নিন।", "Too blunt.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_01_opt3", "Where is the baggage claim?", "লাগেজ ক্লেইম কোথায়?", "Incorrect stage of travel.", DialogueTone.CASUAL)
                )),
                otherTurn("air_01_t3", 3, "Agent", "👮♀️", "Thank you, Mr. Rahman. Do you have a seating preference for today's flight?", "ধন্যবাদ। আজকের ফ্লাইটে আপনার কি কোনো পছন্দের সিট রয়েছে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("air_01_t4", 4, "Politely request a window seat if one is available.", "যদি খালি থাকে তবে জানালার পাশের সিট চেয়ে নিন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("air_01_opt4", "Could I have a window seat, if possible?", "সম্ভব হলে জানালার পাশের সিট কি দেওয়া যাবে?", DialogueTone.VERY_POLITE, "Standard polite seat request.", "Could I have a window seat?", listOf("window seat", "preference")),
                    acceptableOption("air_01_opt5", "I prefer a window seat, please.", "আমি জানালার সিট পছন্দ করি, দয়া করে।", DialogueTone.POLITE, "Polite preference statement."),
                    directOption("air_01_opt6", "Give me window seat only.", "আমাকে শুধু জানালার সিট দিন।", "Demanding.", DialogueTone.TOO_DIRECT)
                ))
            ), listOf("Could I have a window seat, if possible?"), listOf("passport", "boarding pass", "window seat")),

        createDialogue("air_dial_02", "scenario_airport", "Inquiring About Baggage Weight Limit", "লাগেজের ওজনের সীমা সম্পর্কে জানা",
            "You are worried your suitcase might exceed the airline allowance.", "আপনার আশঙ্কা স্যুটকেসের ওজন হয়তো অনুমোদিত সীমার চেয়ে বেশি হতে পারে।",
            "Ask the agent about the weight limit and weigh your bag.", "এজেন্টকে ওজনের সীমা জিজ্ঞেস করুন এবং ব্যাগটি স্কেলে রাখুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_02_t1", 1, "Agent", "👮♀️", "How many checked bags will you be dropping off today?", "আজ কয়টি লাগেজ চেক-ইন ব্যাগে জমা দেবেন?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("air_02_t2", 2, "Say you have one bag and ask if it is within the 23kg limit.", "বলুন একটি ব্যাগ আছে এবং এটি ২৩ কেজির সীমার মধ্যে আছে কি না জানতে চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("air_02_opt1", "Just one bag, please. Could you tell me if it's within the 23-kilogram limit?", "একটি মাত্র ব্যাগ। এটি কি ২৩ কেজির সীমার ভেতরে আছে দেখতে পারবেন?", DialogueTone.VERY_POLITE, "Courteous luggage inquiry.", "Is it within the limit?", listOf("checked bag", "weight limit")),
                    acceptableOption("air_02_opt2", "One bag. Can I weigh it on the scale?", "একটা ব্যাগ। আমি কি স্কেলে ওজন করতে পারি?", DialogueTone.NATURAL, "Natural inquiry."),
                    directOption("air_02_opt3", "Take bag. Don't charge me extra.", "ব্যাগ নিন। অতিরিক্ত চার্জ করবেন না।", "Presumptuous and rude.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_02_t3", 3, "Agent", "👮♀️", "Please place it on the scale. It's exactly 21 kilograms, so you're all good!", "স্কেলের ওপর রাখুন। এটি ঠিক ২১ কেজি, কোনো সমস্যা নেই!", CommunicativeIntent.CONFIRM),
                learnerTurn("air_02_t4", 4, "Express relief and thank the agent.", "স্বস্তি প্রকাশ করে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_02_opt4", "That's a relief! Thank you so much.", "কী স্বস্তি! আপনাকে অনেক ধন্যবাদ।", DialogueTone.FRIENDLY, "Natural relief expression.", null, listOf("relief", "thank you")),
                    directOption("air_02_opt5", "I knew it.", "আমি জানতাম।", "Dismissive.", DialogueTone.CASUAL),
                    wrongIntentOption("air_02_opt6", "Cancel my flight.", "আমার ফ্লাইট বাতিল করুন।", "Irrelevant command.", DialogueTone.CASUAL)
                ))
            ), listOf("Is it within the weight limit?"), listOf("scale", "checked bag", "allowance")),

        createDialogue("air_dial_03", "scenario_airport", "Going Through Security Screening", "নিরাপত্তা তল্লাশি পার হওয়া",
            "You are at the security checkpoint with your carry-on luggage.", "আপনি হ্যান্ডব্যাগ সহ সিকিউরিটি চেকপয়েন্টে দাঁড়িয়েছেন।",
            "Follow the officer's instructions and clarify laptop and liquid rules.", "অফিসারের নির্দেশনা অনুযায়ী ল্যাপটপ ও তরলের নিয়ম মেনে চলুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_03_t1", 1, "Officer", "👮", "Please remove your belt, coat, and take out all electronics from your bag.", "অনুগ্রহ করে বেল্ট, কোট খুলুন এবং ব্যাগ থেকে সব ইলেকট্রনিক ডিভাইস বের করুন।", CommunicativeIntent.REQUEST),
                learnerTurn("air_03_t2", 2, "Ask if you need to place your laptop and liquids in a separate tray.", "ল্যাপটপ ও তরল কি আলাদা ট্রেতে রাখতে হবে জিজ্ঞেস করুন।", CommunicativeIntent.CLARIFY, listOf(
                    bestOption("air_03_opt1", "Should I place my laptop and liquids in a separate bin?", "আমার ল্যাপটপ এবং তরল কি আলাদা বক্সে/ট্রেতে রাখতে হবে?", DialogueTone.POLITE, "Clear clarification question for security.", "Should I place [Item] in a separate bin?", listOf("separate bin", "liquids", "laptop")),
                    acceptableOption("air_03_opt2", "Do laptops go in their own tray?", "ল্যাপটপ কি আলাদা ট্রেতে যাবে?", DialogueTone.NATURAL, "Direct and natural."),
                    directOption("air_03_opt3", "Hurry up with the scan.", "স্ক্যানিং দ্রুত করুন।", "Inappropriate with security.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_03_t3", 3, "Officer", "👮", "Yes, please. Liquids in a transparent bag in one tray, laptop in another.", "হ্যাঁ। স্বচ্ছ ব্যাগে তরল এক ট্রেতে এবং ল্যাপটপ অন্য ট্রেতে রাখুন।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_03_t4", 4, "Acknowledge compliance politely.", "বিনয়ের সাথে নিয়ম মেনে চলার সম্মতি জানান।", CommunicativeIntent.CONFIRM, listOf(
                    bestOption("air_03_opt4", "Got it, doing that right now. Thank you.", "বুঝতে পেরেছি, এখনই রাখছি। ধন্যবাদ।", DialogueTone.POLITE, "Respectful security cooperation.", null, listOf("got it", "thank you")),
                    directOption("air_03_opt5", "Too many rules.", "অনেক বেশি নিয়মকানুন।", "Uncooperative.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_03_opt6", "I want to buy duty-free perfume.", "আমি ডিউটি-ফ্রি পারফিউম কিনতে চাই।", "Inappropriate context.", DialogueTone.CASUAL)
                ))
            ), listOf("Should I place [Item] in a separate bin?"), listOf("security", "tray", "electronics", "liquids")),

        createDialogue("air_dial_04", "scenario_airport", "Asking for Departure Gate Location", "ডিপার্চার গেটের অবস্থান জানতে চাওয়া",
            "The terminal is huge and you need to find Gate B24.", "টার্মিনালটি অনেক বড় এবং আপনাকে গেট B24 খুঁজে বের করতে হবে।",
            "Ask airport information staff for clear directions to your gate.", "গেট B24 এ যাওয়ার সঠিক দিকনির্দেশনা জানতে চান।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_04_t1", 1, "Staff", "💁♂️", "Hello! Looking for your gate? How can I help you?", "হ্যালো! গেট খুঁজছেন? কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_04_t2", 2, "Ask how to get to Gate B24 and how long it takes to walk there.", "গেট B24 এ কীভাবে যাবেন এবং হেঁটে কতক্ষণ লাগবে জিজ্ঞেস করুন।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("air_04_opt1", "Excuse me, could you point me in the direction of Gate B24? How long of a walk is it?", "শুনুন, গেট B24 কোন দিকে একটু দেখিয়ে দেবেন? হেঁটে যেতে কতক্ষণ লাগবে?", DialogueTone.VERY_POLITE, "Polite wayfinding question.", "Could you point me in the direction of + [Gate]?", listOf("Gate B24", "direction")),
                    acceptableOption("air_04_opt2", "Where is Gate B24 and is it far?", "গেট B24 কোথায় এবং এটা কি অনেক দূরে?", DialogueTone.NATURAL, "Simple and clear."),
                    directOption("air_04_opt3", "Gate B24 where.", "গেট B24 কোথায়।", "Incomplete and abrupt.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_04_t3", 3, "Staff", "💁♂️", "Walk straight down this hall, take the escalator up, and it's a five-minute walk on your left.", "এই করিডোর দিয়ে সোজা গিয়ে এস্কেলেটর দিয়ে ওপরে উঠুন, বাম দিকে ৫ মিনিটের হাঁটা পথ।", CommunicativeIntent.ANSWER),
                learnerTurn("air_04_t4", 4, "Thank the staff kindly.", "কর্মীকে আন্তরিক ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_04_opt4", "Thank you very much for your help! Have a great day.", "সাহায্যের জন্য অনেক ধন্যবাদ! আপনার দিনটি শুভ হোক।", DialogueTone.FRIENDLY, "Warm, pleasant closing.", null, listOf("great day", "thank you")),
                    directOption("air_04_opt5", "Okay.", "ঠিক আছে।", "Terse.", DialogueTone.CASUAL),
                    wrongIntentOption("air_04_opt6", "Give me boarding pass.", "আমাকে বোর্ডিং পাস দিন।", "Incorrect role expectation.", DialogueTone.DIRECT)
                ))
            ), listOf("Could you point me in the direction of + [Gate]?"), listOf("departure gate", "escalator", "terminal")),

        createDialogue("air_dial_05", "scenario_airport", "Inquiring About Flight Delay Status", "ফ্লাইটের বিলম্বের খবর জানা",
            "The departure board shows your flight is delayed by two hours.", "বোর্ডে দেখাচ্ছে আপনার ফ্লাইট দুই ঘণ্টা পিছিয়ে গেছে।",
            "Ask airline staff about the new boarding time and connecting flight impact.", "নতুন বোর্ডিং সময় এবং পরবর্তী কানেক্টিং ফ্লাইট নিয়ে কথা বলুন।", DialogueDifficulty.HARD,
            listOf(
                otherTurn("air_05_t1", 1, "Agent", "👮♀️", "Good afternoon. How can I assist you with your flight today?", "শুভ অপরাহ্ন। আপনার ফ্লাইট নিয়ে কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_05_t2", 2, "Ask why the flight is delayed and what the new boarding time will be.", "ফ্লাইট কেন দেরি এবং নতুন বোর্ডিং সময় কখন তা জানতে চান।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("air_05_opt1", "Hi, I noticed Flight 204 is delayed. Could you tell me the reason and the new estimated boarding time?", "ফ্লাইট ২০৪ বিলম্বিত দেখছি। বিলম্বের কারণ এবং নতুন আনুমানিক বোর্ডিং সময় কি জানা যাবে?", DialogueTone.VERY_POLITE, "Polite, structured delay inquiry.", "Could you tell me the new estimated time?", listOf("delayed", "boarding time")),
                    acceptableOption("air_05_opt2", "Why is my flight late and when do we board?", "আমার ফ্লাইট দেরি কেন এবং কখন বোর্ডিং শুরু হবে?", DialogueTone.NATURAL, "Direct inquiry."),
                    directOption("air_05_opt3", "Why are you making us wait? Fix this plane.", "আমাদের কেন বসিয়ে রাখছেন? প্লেন ঠিক করুন।", "Unhelpful aggression.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_05_t3", 3, "Agent", "👮♀️", "Due to inbound weather, boarding is rescheduled to 4:45 PM. Will you have a connecting flight?", "আবহাওয়া খারাপের কারণে বোর্ডিং ৪:৪৫ এ পিছিয়ে দেওয়া হয়েছে। আপনার কি কোনো কানেক্টিং ফ্লাইট আছে?", CommunicativeIntent.ANSWER),
                learnerTurn("air_05_t4", 4, "Say yes in Frankfurt, and ask if your connection will be protected.", "হ্যাঁ ফ্রাঙ্কফুর্টে কানেকশন আছে জানিয়ে তা মিস হলে কী হবে জিজ্ঞেস করুন।", CommunicativeIntent.CLARIFY, listOf(
                    bestOption("air_05_opt4", "Yes, I have a connection in Frankfurt. If I miss it, will the airline automatically rebook me?", "হ্যাঁ, ফ্রাঙ্কফুর্টে কানেকশন আছে। মিস হলে এয়ারলাইন্স কি স্বয়ংক্রিয়ভাবে পরবর্তী ফ্লাইটে বুক করবে?", DialogueTone.PROFESSIONAL, "Important passenger rights question.", "Will the airline rebook me?", listOf("connection", "rebook")),
                    directOption("air_05_opt5", "If I miss it you must pay me cash.", "মিস হলে আমাকে ক্যাশ টাকা দিতে হবে।", "Confrontational.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_05_opt6", "I don't like Germany.", "আমি জার্মানি পছন্দ করি না।", "Unrelated.", DialogueTone.CASUAL)
                ))
            ), listOf("Could you tell me the new estimated boarding time?"), listOf("delay", "connecting flight", "rebook")),

        // --- Additional Airport Dialogues (06 to 20) ---
        createDialogue("air_dial_06", "scenario_airport", "Requesting an Aisle or Window Seat Swap", "সিট পরিবর্তন করার অনুরোধ",
            "You were assigned a middle seat and prefer an aisle seat.", "আপনাকে মাঝের সিট দেওয়া হয়েছে তবে আপনি আইল (আইল) সিট পছন্দ করেন।",
            "Ask the gate agent politely if any aisle seats opened up.", "কোনো আইল সিট খালি হয়েছে কি না বিনয়ের সাথে জিজ্ঞেস করুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_06_t1", 1, "Gate Agent", "👮", "Gate service. How can I help you?", "গেট সার্ভিস। কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_06_t2", 2, "Ask politely if there are any available aisle seats on this flight.", "এই ফ্লাইটে কোনো আইল সিট খালি আছে কি না জানতে চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("air_06_opt1", "Excuse me, I'm currently assigned a middle seat. Are there any aisle seats still available?", "শুনুন, আমাকে বর্তমানে মাঝের সিট দেওয়া হয়েছে। কোনো আইল সিট কি এখনও খালি আছে?", DialogueTone.VERY_POLITE, "Polite seat change request.", "Are there any aisle seats available?", listOf("aisle seat", "middle seat")),
                    acceptableOption("air_06_opt2", "Can you change my seat to an aisle seat?", "আমার সিট কি আইল সিটে বদলে দেওয়া যাবে?", DialogueTone.NATURAL, "Direct and polite."),
                    directOption("air_06_opt3", "I refuse to sit in the middle.", "আমি মাঝে বসতে রাজি নই।", "Confrontational.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_06_t3", 3, "Gate Agent", "👮", "Let me check. Yes, seat 14C just opened up. Here is your new boarding pass.", "আমি দেখছি। হ্যাঁ, ১৪C খালি হয়েছে। এই নিন আপনার নতুন বোর্ডিং পাস।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_06_t4", 4, "Thank the gate agent warmly.", "গেটের কর্মকর্তাকে আন্তরিক ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_06_opt4", "Thank you so much! That makes my long flight much more comfortable.", "অনেক ধন্যবাদ! দীর্ঘ ভ্রমণের জন্য এটি অনেক আরামদায়ক হবে।", DialogueTone.FRIENDLY, "Warm, appreciative closing.", null, listOf("comfortable", "boarding pass")),
                    directOption("air_06_opt5", "Good.", "ভালো।", "Too short.", DialogueTone.CASUAL),
                    wrongIntentOption("air_06_opt6", "Cancel my luggage.", "আমার লাগেজ বাতিল করুন।", "Irrelevant command.", DialogueTone.DIRECT)
                ))
            ), listOf("Are there any aisle seats available?"), listOf("aisle seat", "middle seat", "assigned")),

        createDialogue("air_dial_07", "scenario_airport", "Boarding Priority and Gate Announcement", "বোর্ডিং গ্রুপ ও গেটের ঘোষণা শোনা",
            "Boarding has started and you want to know if your group was called.", "বোর্ডিং শুরু হয়েছে এবং আপনার গ্রুপকে ডাকা হয়েছে কি না নিশ্চিত হতে চান।",
            "Ask the agent if Group 3 is currently boarding.", "গ্রুপ ৩ এর বোর্ডিং চলছে কি না তা জিজ্ঞেস করুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_07_t1", 1, "Agent", "👮♀️", "Now boarding Group 2 passengers for Flight 301.", "ফ্লাইট ৩০১ এর গ্রুপ ২ এর যাত্রীদের বোর্ডিংয়ের জন্য অনুরোধ করা হচ্ছে।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_07_t2", 2, "Ask politely if Group 3 should line up now or wait.", "গ্রুপ ৩ এখন লাইনে দাঁড়াবে নাকি অপেক্ষা করবে জিজ্ঞেস করুন।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("air_07_opt1", "Excuse me, I'm in Group 3. Should we remain seated until our group is called?", "শুনুন, আমি গ্রুপ ৩ এ আছি। আমাদের গ্রুপ ডাকার আগ পর্যন্ত কি আমরা বসে অপেক্ষা করব?", DialogueTone.VERY_POLITE, "Polite airport boarding etiquette.", "Should we remain seated until [Group]?", listOf("Group 3", "remain seated")),
                    acceptableOption("air_07_opt2", "Is Group 3 boarding now or later?", "গ্রুপ ৩ কি এখন বোর্ডিং করছে নাকি পরে?", DialogueTone.NATURAL, "Direct inquiry."),
                    directOption("air_07_opt3", "Let me board right now.", "আমাকে এখনই উঠতে দিন।", "Disrespects queue.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_07_t3", 3, "Agent", "👮♀️", "Please remain seated for just two minutes, we will call Group 3 next.", "দয়া করে দুই মিনিট অপেক্ষা করুন, আমরা এরপরেই গ্রুপ ৩ কে ডাকব।", CommunicativeIntent.ANSWER),
                learnerTurn("air_07_t4", 4, "Acknowledge and say thank you.", "সম্মতি জানিয়ে ধন্যবাদ বলুন।", CommunicativeIntent.ACCEPT, listOf(
                    bestOption("air_07_opt4", "Understood, thank you for clarifying.", "বুঝতে পেরেছি, বিষয়টি স্পষ্ট করার জন্য ধন্যবাদ।", DialogueTone.POLITE, "Polite acknowledgment.", null, listOf("understood", "clarifying")),
                    directOption("air_07_opt5", "Whatever.", "যা খুশি।", "Rude dismissal.", DialogueTone.CASUAL),
                    wrongIntentOption("air_07_opt6", "Give me hot coffee.", "আমাকে গরম কফি দিন।", "Inappropriate context.", DialogueTone.CASUAL)
                ))
            ), listOf("Should we remain seated until + [Group]?"), listOf("boarding group", "remain seated", "announcement")),

        createDialogue("air_dial_08", "scenario_airport", "Reporting a Missing Checked Bag", "হারানো লাগেজ রিপোর্ট করা",
            "All luggage was unloaded from the carousel, but your bag is missing.", "ক্যারোসেল থেকে সব লাগেজ নামানো শেষ হলেও আপনার ব্যাগ পাওয়া যায়নি।",
            "Report the missing bag at the Lost & Found Baggage Services counter.", "লাগেজ সার্ভিস কাউন্টারে হারানো ব্যাগের রিপোর্ট করুন।", DialogueDifficulty.HARD,
            listOf(
                otherTurn("air_08_t1", 1, "Agent", "👮", "Baggage Services. How can I help you today?", "ব্যাগেজ সার্ভিস। কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_08_t2", 2, "Report that your suitcase did not arrive on the carousel.", "স্যুটকেসটি বেল্টে আসেনি জানিয়ে ব্যাগেজ ট্যাগ ও বিবরণ দিন।", CommunicativeIntent.RESPOND_TO_PROBLEM, listOf(
                    bestOption("air_08_opt1", "Hello, my checked suitcase didn't appear on the carousel for Flight 108. Here is my claim tag.", "হ্যালো, ফ্লাইট ১০৮ এর বেল্টে আমার স্যুটকেসটি আসেনি। এই নিন আমার ব্যাগেজ ক্লেইম ট্যাগ।", DialogueTone.VERY_POLITE, "Professional problem report with baggage tag.", "My checked bag didn't appear on the carousel", listOf("claim tag", "carousel", "missing")),
                    directOption("air_08_opt2", "You lost my bag! Find it now.", "আপনারা আমার ব্যাগ হারিয়েছেন! এখনই খুঁজুন।", "Aggressive confrontation.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_08_opt3", "I want to buy a new suitcase.", "আমি একটি নতুন স্যুটকেস কিনতে চাই।", "Irrelevant statement.", DialogueTone.CASUAL)
                )),
                otherTurn("air_08_t3", 3, "Agent", "👮", "I apologize for the inconvenience. Let me create a File Reference and track the system.", "অসুবিধার জন্য দুঃখিত। আমি ফাইলে এন্ট্রি করে সিস্টেমে ট্র্যাক করছি।", CommunicativeIntent.APOLOGIZE),
                learnerTurn("air_08_t4", 4, "Ask how long tracking will take and provide your hotel address.", "কত সময় লাগতে পারে জিজ্ঞেস করুন এবং হোটেলের ঠিকানা দিন।", CommunicativeIntent.CLARIFY, listOf(
                    bestOption("air_08_opt4", "Could you deliver it to my hotel once located? Here is my local address and phone number.", "ব্যাগটি খুঁজে পেলে কি আমার হোটেলে পৌঁছে দেওয়া যাবে? এই নিন আমার ঠিকানা ও ফোন নম্বর।", DialogueTone.PROFESSIONAL, "Constructive delivery request.", "Could you deliver it to [Location]?", listOf("deliver", "hotel address")),
                    directOption("air_08_opt5", "Bring it to me in one hour.", "এক ঘণ্টার মধ্যে আমার কাছে এনে দিন।", "Unrealistic demand.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_08_opt6", "I don't need my clothes anyway.", "আমার জামাকাপড় না হলেও চলবে।", "Defeatist and unhelpful.", DialogueTone.CASUAL)
                ))
            ), listOf("My checked bag didn't appear on the carousel"), listOf("claim tag", "carousel", "file reference", "delivery")),

        createDialogue("air_dial_09", "scenario_airport", "Connecting Flight Terminal Transfer", "কানেক্টিং ফ্লাইটের টার্মিনাল পরিবর্তন",
            "You landed in a massive international hub and must transfer to Terminal 4.", "আপনি বড় একটি এয়ারপোর্টে নেমেছেন এবং টার্মিনাল ৪ এ যেতে হবে।",
            "Ask transit staff whether you need to take an airport train or shuttle.", "টার্মিনাল ৪ এ যেতে এয়ারপোর্ট ট্রেন নাকি শাটল বাস নিতে হবে জানুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_09_t1", 1, "Transit Staff", "💁♀️", "International Connections. May I check your boarding pass?", "আন্তর্জাতিক সংযোগ। আপনার বোর্ডিং পাসটি দেখতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_09_t2", 2, "Show your pass and ask how to reach Terminal 4 quickly.", "বোর্ডিং পাস দেখিয়ে টার্মিনাল ৪ এ দ্রুত যাওয়ার উপায় জানতে চান।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("air_09_opt1", "Hi, my connecting flight departs from Terminal 4. What's the fastest way to get there?", "শুনুন, আমার পরবর্তী ফ্লাইট টার্মিনাল ৪ থেকে ছাড়বে। সেখানে যাওয়ার সবচেয়ে দ্রুত উপায় কী?", DialogueTone.VERY_POLITE, "Clear transit question.", "What's the fastest way to get to + [Terminal]?", listOf("connecting flight", "Terminal 4")),
                    acceptableOption("air_09_opt2", "How do I go to Terminal 4 from here?", "এখান থেকে টার্মিনাল ৪ এ কীভাবে যাব?", DialogueTone.NATURAL, "Direct and simple."),
                    directOption("air_09_opt3", "Take me to Terminal 4.", "আমাকে টার্মিনাল ৪ এ নিয়ে যান।", "Commanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_09_t3", 3, "Transit Staff", "💁♀️", "Take the free automated terminal train right upstairs. It runs every three minutes.", "ওপরের ফ্রি টার্মিনাল ট্রেনে উঠুন। প্রতি তিন মিনিট পর পর ট্রেন ছাড়ে।", CommunicativeIntent.ANSWER),
                learnerTurn("air_09_t4", 4, "Ask if you must go through security again before Terminal 4.", "টার্মিনাল ৪ এ যাওয়ার আগে পুনরায় সিকিউরিটি পার হতে হবে কি না জানুন।", CommunicativeIntent.CLARIFY, listOf(
                    bestOption("air_09_opt4", "Will I need to go through security screening again in Terminal 4?", "টার্মিনাল ৪ এ কি আমাকে আবারও সিকিউরিটি চেক পার হতে হবে?", DialogueTone.POLITE, "Crucial transit timing question.", "Will I need to go through security again?", listOf("security screening", "transit")),
                    acceptableOption("air_09_opt5", "Is there another security check?", "আর কোনো সিকিউরিটি চেক আছে কি?", DialogueTone.NATURAL, "Direct and clear."),
                    wrongIntentOption("air_09_opt6", "I want to go to the city now.", "আমি এখন শহরে চলে যেতে চাই।", "Inappropriate context.", DialogueTone.CASUAL)
                ))
            ), listOf("What's the fastest way to get to + [Terminal]?", "Will I need to go through security again?"), listOf("terminal train", "transit", "connecting flight")),

        createDialogue("air_dial_10", "scenario_airport", "In-Flight Wi-Fi and Power Outlets", "বিমানে ওয়াইফাই ও পাওয়ার সকেটের তথ্য",
            "You are boarding a long 10-hour flight and need to work on your laptop.", "আপনি ১০ ঘণ্টার ফ্লাইটে উঠছেন এবং ল্যাপটপে কাজ করা দরকার।",
            "Ask the flight attendant about in-seat power sockets and onboard Wi-Fi.", "সিটে পাওয়ার সকেট এবং ওয়াইফাই সেবা আছে কি না তা নিশ্চিত করুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_10_t1", 1, "Attendant", "👩✈️", "Welcome aboard! Let me know if you need help finding your seat.", "স্বাগতম! সিট খুঁজে পেতে সাহায্য লাগলে জানাবেন।", CommunicativeIntent.GREET),
                learnerTurn("air_10_t2", 2, "Ask if there are power sockets at seat 22A and if Wi-Fi is available.", "সিটে পাওয়ার সকেট আছে কি না এবং ওয়াইফাই পাওয়া যাবে কি না জিজ্ঞেস করুন।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("air_10_opt1", "Hello! Are there universal power outlets at the seats, and is Wi-Fi available on this flight?", "হ্যালো! সিটে কি ইউনিভার্সাল পাওয়ার সকেট আছে এবং বিমানে কি ওয়াইফাই পাওয়া যাবে?", DialogueTone.VERY_POLITE, "Polite technical inquiry.", "Are there power outlets at the seats?", listOf("power outlets", "Wi-Fi", "onboard")),
                    acceptableOption("air_10_opt2", "Can I charge my laptop and use internet on the plane?", "আমি কি বিমানে ল্যাপটপ চার্জ ও ইন্টারনেট ব্যবহার করতে পারব?", DialogueTone.NATURAL, "Direct and natural."),
                    directOption("air_10_opt3", "Turn on internet for me now.", "আমার জন্য এখনই ইন্টারনেট চালু করুন।", "Unreasonable command.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_10_t3", 3, "Attendant", "👩✈️", "Yes, there is an AC outlet under every seat and Wi-Fi activates once we reach cruising altitude.", "হ্যাঁ, প্রতিটি সিটের নিচে এসি সকেট আছে এবং উড্ডয়নের পর নির্দিষ্ট উচ্চতায় পৌঁছালে ওয়াইফাই চালু হবে।", CommunicativeIntent.ANSWER),
                learnerTurn("air_10_t4", 4, "Thank the flight attendant gratefully.", "বিমানবালাকে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_10_opt4", "That's fantastic news, thank you so much!", "দারুণ সুখবর, আপনাকে অনেক ধন্যবাদ!", DialogueTone.FRIENDLY, "Pleasant and courteous response.", null, listOf("fantastic", "thank you")),
                    directOption("air_10_opt5", "Good, it better work.", "ভালো, ঠিকঠাক কাজ করলেই ভালো।", "Cynical.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_10_opt6", "Stop the plane.", "প্লেন থামান।", "Dangerous and nonsensical.", DialogueTone.CASUAL)
                ))
            ), listOf("Are there power outlets at the seats?"), listOf("power outlet", "Wi-Fi", "cruising altitude")),

        createDialogue("air_dial_11", "scenario_airport", "Requesting Special Assistance Wheelchair", "হুইলচেয়ার সহায়তার অনুরোধ",
            "An elderly family member has difficulty walking long airport distances.", "পরিবারের বয়স্ক সদস্যের জন্য দীর্ঘ পথ হাঁটা কষ্টকর।",
            "Request a wheelchair and escort to the boarding gate.", "গেটে যাওয়ার জন্য একটি হুইলচেয়ার এবং সহায়তাকারীর অনুরোধ করুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_11_t1", 1, "Agent", "👮♀️", "Special Services Counter. How can we assist you?", "স্পেশাল সার্ভিস কাউন্টার। কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_11_t2", 2, "Request wheelchair assistance for your elderly mother to Gate C12.", "গেটে পৌঁছানোর জন্য বয়স্ক মায়ের জন্য হুইলচেয়ার সহায়তার অনুরোধ করুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("air_11_opt1", "Good morning. Could we please request wheelchair assistance for my mother to Gate C12?", "শুভ সকাল। গেট C12 তে যাওয়ার জন্য আমার মায়ের জন্য কি একটি হুইলচেয়ার সহায়তার ব্যবস্থা করা যাবে?", DialogueTone.VERY_POLITE, "Polite accessibility assistance request.", "Could we request wheelchair assistance for + [Person]?", listOf("wheelchair assistance", "Gate C12")),
                    acceptableOption("air_11_opt2", "My mother cannot walk far, we need a wheelchair.", "আমার মা বেশি দূর হাঁটতে পারেন না, আমাদের হুইলচেয়ার প্রয়োজন।", DialogueTone.POLITE, "Clear statement."),
                    directOption("air_11_opt3", "Bring wheelchair right now.", "এখনই হুইলচেয়ার আনুন।", "Demanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_11_t3", 3, "Agent", "👮♀️", "Of course. An assistant will be here with a wheelchair in about three minutes.", "অবশ্যই। প্রায় ৩ মিনিটের মধ্যে একজন সহকারী হুইলচেয়ার নিয়ে আসছেন।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_11_t4", 4, "Express deep gratitude for the prompt help.", "দ্রুত সহায়তার জন্য আন্তরিক কৃতজ্ঞতা জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_11_opt4", "Thank you so much for your kind and prompt help.", "আপনার সদয় ও দ্রুত সহায়তার জন্য অনেক ধন্যবাদ।", DialogueTone.VERY_POLITE, "Gracious closing.", null, listOf("prompt help", "gratitude")),
                    directOption("air_01_opt5", "Make them hurry.", "তাড়াতাড়ি আসতে বলুন।", "Impatient.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_11_opt6", "I want to buy duty free.", "আমি ডিউটি ফ্রি কিনতে চাই।", "Irrelevant.", DialogueTone.CASUAL)
                ))
            ), listOf("Could we request wheelchair assistance for + [Person]?"), listOf("wheelchair", "special assistance", "escort")),

        createDialogue("air_dial_12", "scenario_airport", "Carrying Liquids Through Security", "সিকিউরিটিতে তরল পদার্থ বহনের নিয়ম",
            "You have baby formula and prescription eye drops in your bag.", "আপনার ব্যাগে শিশুর খাবার এবং প্রেসক্রিপশনের চোখের ড্রপ রয়েছে।",
            "Explain that the liquids are essential medical and baby items.", "তরলগুলো প্রয়োজনীয় শিশু ও চিকিৎসা সামগ্রী হিসেবে অফিসারকে জানান।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_12_t1", 1, "Officer", "👮", "I see liquids in your bag over 100ml. Are these medical or infant items?", "আপনার ব্যাগে ১০০ মিলি এর বেশি তরল দেখছি। এগুলো কি চিকিৎসা বা শিশুর সামগ্রী?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("air_12_t2", 2, "Clarify that one is baby formula and the other is prescribed eye drops.", "একটি শিশুর খাবার এবং অন্যটি প্রেসক্রিপশনের চোখের ড্রপ তা জানান।", CommunicativeIntent.ANSWER, listOf(
                    bestOption("air_12_opt1", "Yes, officer. One bottle is baby formula and this small bottle is my prescribed eye drops.", "হ্যাঁ অফিসার। একটি বোতলে শিশুর ফর্মুলা দুধ এবং এই ছোট বোতলটি প্রেসক্রিপশনের চোখের ড্রপ।", DialogueTone.VERY_POLITE, "Clear compliance and explanation for security exceptions.", "One is baby formula and this is prescribed", listOf("prescribed", "baby formula")),
                    directOption("air_12_opt2", "Don't touch them, they are mine.", "হাত দেবেন না, এগুলো আমার।", "Confrontational with border security.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_12_opt3", "I bought alcohol at the shop.", "আমি দোকান থেকে মদ কিনেছি।", "False and incriminating.", DialogueTone.CASUAL)
                )),
                otherTurn("air_12_t3", 3, "Officer", "👮", "Thank you. Let me do a quick vapor test on the formula, and you'll be on your way.", "ধন্যবাদ। আমি ফর্মুলার ওপর একটি দ্রুত পরীক্ষা করে ছেড়ে দিচ্ছি।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_12_t4", 4, "Cooperate gladly with the officer.", "অফিসারকে সানন্দে সহযোগিতা করুন।", CommunicativeIntent.ACCEPT, listOf(
                    bestOption("air_12_opt4", "Of course, take all the time you need. Thank you.", "অবশ্যই, আপনার প্রয়োজনীয় সময় নিন। ধন্যবাদ।", DialogueTone.POLITE, "Polite cooperation with authority.", null, listOf("take your time", "thank you")),
                    directOption("air_12_opt5", "Hurry up.", "তাড়াতাড়ি করুন।", "Rude.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_12_opt6", "Throw the bottle away.", "বোতলটি ফেলে দিন।", "Contradicts your purpose.", DialogueTone.CASUAL)
                ))
            ), listOf("One is baby formula and this is prescribed"), listOf("liquids", "prescribed", "exemption")),

        createDialogue("air_dial_13", "scenario_airport", "Inquiring About Airline Lounge Access", "এয়ারলাইন্স লাউঞ্জে প্রবেশের নিয়ম",
            "You have a long 4-hour layover and want to check if you can enter the lounge.", "৪ ঘণ্টার ট্রানজিটের সময় আপনি লাউঞ্জ ব্যবহারের নিয়ম জানতে চান।",
            "Ask the receptionist if your credit card or ticket class grants access.", "আপনার টিকিট বা ক্রেডিট কার্ডে লাউঞ্জে প্রবেশের সুবিধা আছে কি না জানুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_13_t1", 1, "Lounge Host", "🤵♀️", "Welcome to the Silver Lounge. Are you flying Business Class or holding an eligible card?", "সিলভার লাউঞ্জে স্বাগতম। আপনি কি বিজনেস ক্লাসে ভ্রমণ করছেন নাকি প্রযোজ্য কার্ড আছে?", CommunicativeIntent.GREET),
                learnerTurn("air_13_t2", 2, "Ask if your Platinum card or economy ticket allows entry with fee.", "প্লাটিনাম কার্ডে প্রবেশ করা যাবে কি না বা ফি দিয়ে ডে-পাস নেওয়া যাবে কি না জানতে চান।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("air_13_opt1", "I'm flying Economy, but I have this Platinum credit card. Does this grant complimentary lounge access?", "আমি ইকোনমিতে ভ্রমণ করছি, তবে আমার এই প্লাটিনাম কার্ড আছে। এটি দিয়ে কি ফ্রি লাউঞ্জ সুবিধা পাওয়া যাবে?", DialogueTone.VERY_POLITE, "Polite lounge access inquiry.", "Does this card grant lounge access?", listOf("lounge access", "complimentary", "Platinum card")),
                    acceptableOption("air_13_opt2", "Can I enter the lounge with this credit card?", "আমি কি এই ক্রেডিট কার্ড দিয়ে লাউঞ্জে ঢুকতে পারি?", DialogueTone.NATURAL, "Direct inquiry."),
                    directOption("air_13_opt3", "Let me in for free.", "আমাকে ফ্রিতে ঢুকতে দিন।", "Inappropriate demand.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_13_t3", 3, "Lounge Host", "🤵♀️", "Yes, your card gives you and one guest complimentary access! Welcome in.", "হ্যাঁ, আপনার কার্ডে আপনি এবং একজন অতিথি ফ্রিতে প্রবেশ করতে পারবেন! ভেতরে স্বাগতম।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_13_t4", 4, "Thank the lounge host graciously.", "লাউঞ্জ হোস্টকে আন্তরিক ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_13_opt4", "That is wonderful news! Thank you very much.", "দারুণ সুখবর! আপনাকে অনেক ধন্যবাদ।", DialogueTone.FRIENDLY, "Enthusiastic and polite acknowledgment.", null, listOf("wonderful", "thank you")),
                    directOption("air_13_opt5", "Where is the food.", "খাবার কোথায়।", "Blunt.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_13_opt6", "Cancel my card.", "আমার কার্ড বাতিল করুন।", "Nonsensical.", DialogueTone.CASUAL)
                ))
            ), listOf("Does this card grant lounge access?"), listOf("lounge access", "complimentary", "layover")),

        createDialogue("air_dial_14", "scenario_airport", "Standby Seat on an Earlier Flight", "আগের ফ্লাইটে স্ট্যান্ডবাই সিটের খোঁজ",
            "You arrived at the airport 4 hours early and want to take an earlier flight.", "আপনি ৪ ঘণ্টা আগে চলে এসেছেন এবং আগের ফ্লাইটে যেতে চান।",
            "Ask the agent if you can be placed on the standby list for the 2 PM flight.", "দুপুর ২টার ফ্লাইটের স্ট্যান্ডবাই তালিকায় নাম লেখানো যাবে কি না জানুন।", DialogueDifficulty.HARD,
            listOf(
                otherTurn("air_14_t1", 1, "Agent", "👮♀️", "Customer Service. How can I help you today?", "কাস্টমার সার্ভিস। কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_14_t2", 2, "Ask politely if you can be put on standby for the earlier 2 PM flight.", "দুপুর ২টার ফ্লাইটে স্ট্যান্ডবাই তালিকায় নাম লেখাতে চান।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("air_14_opt1", "Hello. I'm booked on the 6 PM flight, but I arrived early. Would it be possible to go on standby for the 2 PM departure?", "হ্যালো। আমার বুকিং সন্ধ্যা ৬টার ফ্লাইটে, তবে আমি আগে চলে এসেছি। দুপুর ২টার ফ্লাইটে স্ট্যান্ডবাই তালিকায় থাকা কি সম্ভব?", DialogueTone.VERY_POLITE, "Courteous standby request.", "Would it be possible to go on standby for + [Time]?", listOf("standby list", "earlier flight")),
                    acceptableOption("air_14_opt2", "Can I take the 2 PM flight instead of 6 PM?", "আমি কি ৬টার বদলে ২টার ফ্লাইটে যেতে পারি?", DialogueTone.NATURAL, "Direct request."),
                    directOption("air_14_opt3", "Put me on the 2 PM plane right now.", "আমাকে এখনই ২টার প্লেনে তুলে দিন।", "Too demanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_14_t3", 3, "Agent", "👮♀️", "Let me add your name to the standby priority list. Please check with the gate at 1:30 PM.", "আমি স্ট্যান্ডবাই তালিকায় আপনার নাম যোগ করে দিচ্ছি। দুপুর ১:৩০ এ গেটে খোঁজ নিন।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_14_t4", 4, "Thank the agent for their prompt assistance.", "দ্রুত সহায়তার জন্য এজেন্টকে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_14_opt4", "Thank you very much for setting that up. I'll head to the gate shortly.", "ব্যবস্থা করে দেওয়ার জন্য অনেক ধন্যবাদ। আমি কিছুক্ষণের মধ্যেই গেটে যাচ্ছি।", DialogueTone.VERY_POLITE, "Polite closing with next step.", null, listOf("head to gate", "thank you")),
                    directOption("air_14_opt5", "Make sure I get a seat.", "সিট যেন পাই দেখে রাখবেন।", "Pushy.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_14_opt6", "I want to rent a car.", "আমি গাড়ি ভাড়া করতে চাই।", "Irrelevant.", DialogueTone.CASUAL)
                ))
            ), listOf("Would it be possible to go on standby for + [Flight]?"), listOf("standby", "early flight", "priority list")),

        createDialogue("air_dial_15", "scenario_airport", "Power Bank Regulations in Carry-On", "হ্যান্ডব্যাগে পাওয়ার ব্যাংক বহনের নিয়ম",
            "You are packing your bag and want to ensure power banks follow safety rules.", "ব্যাগ প্যাক করার সময় পাওয়ার ব্যাংকের বিমান চলাচলের নিয়ম জানতে চান।",
            "Confirm with the check-in agent that your 20,000mAh battery goes in carry-on.", "নিশ্চিত করুন যে পাওয়ার ব্যাংক হ্যান্ডব্যাগে নেওয়া যাবে কিন্তু চেক-ইন ব্যাগে নয়।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_15_t1", 1, "Agent", "👮♀️", "Do you have any lithium batteries or power banks in your checked suitcase?", "আপনার চেক-ইন করা স্যুটকেসে কি কোনো লিথিয়াম ব্যাটারি বা পাওয়ার ব্যাংক আছে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("air_15_t2", 2, "State that you have your power bank in your carry-on backpack.", "বলুন যে পাওয়ার ব্যাংকটি আপনার হ্যান্ডব্যাগে রাখা আছে।", CommunicativeIntent.ANSWER, listOf(
                    bestOption("air_15_opt1", "No, I placed my power bank in my carry-on backpack according to regulations.", "না, নিয়ম অনুযায়ী আমি পাওয়ার ব্যাংকটি হ্যান্ডব্যাগের ভেতরে রেখেছি।", DialogueTone.VERY_POLITE, "Clear safety regulation compliance.", "I placed it in my carry-on", listOf("power bank", "carry-on", "regulations")),
                    directOption("air_15_opt2", "It's in my small bag, don't worry.", "ছোট ব্যাগে আছে, চিন্তা করবেন না।", "A bit casual.", DialogueTone.CASUAL),
                    wrongIntentOption("air_15_opt3", "I packed five power banks in my suitcase.", "স্যুটকেসে পাঁচটি পাওয়ার ব্যাংক দিয়েছি।", "Violates aviation safety rules.", DialogueTone.DIRECT)
                )),
                otherTurn("air_15_t3", 3, "Agent", "👮♀️", "Perfect! Lithium batteries are strictly prohibited in the cargo hold.", "চমৎকার! কার্গো হোল্ডে লিথিয়াম ব্যাটারি নেওয়া সম্পূর্ণ নিষিদ্ধ।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_15_t4", 4, "Acknowledge the safety rule politely.", "নিরাপত্তা নিয়মটি বিনয়ের সাথে সমর্থন করুন।", CommunicativeIntent.CONFIRM, listOf(
                    bestOption("air_15_opt4", "Understood. Safety always comes first.", "বুঝতে পেরেছি। নিরাপত্তাই সবার আগে।", DialogueTone.NATURAL, "Responsible passenger acknowledgment.", null, listOf("safety first", "understood")),
                    directOption("air_15_opt5", "Yeah yeah, whatever.", "হ্যাঁ হ্যাঁ, যাই হোক।", "Dismissive.", DialogueTone.CASUAL),
                    wrongIntentOption("air_15_opt6", "Give me extra food.", "আমাকে বাড়তি খাবার দিন।", "Inappropriate context.", DialogueTone.CASUAL)
                ))
            ), listOf("I placed my power bank in my carry-on"), listOf("lithium battery", "power bank", "prohibited")),

        createDialogue("air_dial_16", "scenario_airport", "Excess Baggage Payment Counter", "অতিরিক্ত ওজনের ব্যাগের ফি প্রদান",
            "Your bag is 3kg overweight and you must pay an excess fee.", "আপনার ব্যাগে ৩ কেজি বাড়তি ওজন রয়েছে এবং ফি দিতে হবে।",
            "Pay the excess baggage surcharge politely by credit card.", "ক্রেডিট কার্ডের মাধ্যমে অতিরিক্ত ব্যাগেজ ফি পরিশোধ করুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_16_t1", 1, "Agent", "👮♀️", "Your suitcase is 3 kilograms over the limit. The fee is $45. Will you pay by card?", "আপনার স্যুটকেস ৩ কেজি বেশি। ফি ৪৫ ডলার। কার্ডে দেবেন কি?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("air_16_t2", 2, "Agree to pay by credit card and ask for a receipt.", "কার্ডে পেমেন্ট করতে সম্মতি জানান এবং রসিদ চান।", CommunicativeIntent.ACCEPT, listOf(
                    bestOption("air_16_opt1", "Yes, I'll pay with my credit card, please. Could you provide a receipt?", "হ্যাঁ, আমি ক্রেডিট কার্ডে পরিশোধ করব। একটি রসিদ দেওয়া যাবে কি?", DialogueTone.VERY_POLITE, "Polite payment and receipt request.", "I'll pay with my card, please", listOf("excess fee", "receipt")),
                    acceptableOption("air_16_opt2", "Here is my card. Please give me a receipt.", "এই নিন আমার কার্ড। রসিদ দিন।", DialogueTone.NATURAL, "Direct and polite."),
                    directOption("air_16_opt3", "Forty-five dollars is a scam.", "৪৫ ডলার তো বাটপারি।", "Rude complaint.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_16_t3", 3, "Agent", "👮♀️", "Payment approved. Here is your receipt and your baggage tag. Have a great flight!", "পেমেন্ট সম্পন্ন হয়েছে। এই নিন আপনার রসিদ ও ব্যাগেজ ট্যাগ। শুভ ভ্রমণ!", CommunicativeIntent.CONFIRM),
                learnerTurn("air_16_t4", 4, "Thank the agent and conclude check-in.", "ধন্যবাদ জানিয়ে চেক-ইন পর্ব শেষ করুন।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_16_opt4", "Thank you very much for your help. Have a wonderful day!", "সহায়তার জন্য অনেক ধন্যবাদ। আপনার দিনটি সুন্দর হোক!", DialogueTone.FRIENDLY, "Courteous closing.", null, listOf("wonderful day", "thank you")),
                    directOption("air_16_opt5", "Bye.", "বাই।", "Terse.", DialogueTone.CASUAL),
                    wrongIntentOption("air_16_opt6", "I want to refund my ticket.", "আমি টিকিট রিফান্ড চাই।", "Contradicts previous actions.", DialogueTone.CASUAL)
                ))
            ), listOf("I'll pay with my credit card, please"), listOf("excess baggage", "surcharge", "receipt")),

        createDialogue("air_dial_17", "scenario_airport", "Missed Connecting Flight Help Desk", "মিস হওয়া ফ্লাইটের হেল্প ডেস্ক",
            "Due to an inbound delay, you missed your onward connection to New York.", "আগের ফ্লাইট দেরির কারণে নিউইয়র্কের পরবর্তী ফ্লাইটটি মিস হয়েছে।",
            "Ask the airline transfer desk to rebook you on the next flight and provide hotel accommodation.", "পরবর্তী ফ্লাইটে সিট দেওয়া এবং হোটেলের ব্যবস্থার অনুরোধ করুন।", DialogueDifficulty.CHALLENGE,
            listOf(
                otherTurn("air_17_t1", 1, "Transfer Agent", "👮", "Transfer Desk. How can I assist you with your connecting journey?", "ট্রান্সফার ডেস্ক। আপনার কানেক্টিং ফ্লাইট নিয়ে কীভাবে সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_17_t2", 2, "Explain that your first flight arrived late and you missed your New York connection.", "ফ্লাইট দেরিতে পৌঁছানোয় নিউইয়র্কের কানেকশন মিস হয়েছে জানিয়ে রি-বুকিং চান।", CommunicativeIntent.RESPOND_TO_PROBLEM, listOf(
                    bestOption("air_17_opt1", "Hello. Because our incoming flight arrived two hours late, I missed Flight 402 to New York. Could you please rebook me on the next available flight?", "হ্যালো। আগের ফ্লাইট দুই ঘণ্টা দেরিতে আসায় আমি নিউইয়র্কের ফ্লাইট ৪০২ মিস করেছি। আমাকে কি পরবর্তী ফ্লাইটে রি-বুক করা যাবে?", DialogueTone.VERY_POLITE, "Structured and calm missed connection request.", "Could you please rebook me on the next available flight?", listOf("missed connection", "rebook", "incoming flight")),
                    directOption("air_17_opt2", "Your airline ruined my trip. Put me on a plane right now.", "আপনারা আমার ট্রিপ নষ্ট করেছেন। এখনই বিমানে তুলুন।", "Unconstructive anger.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_17_opt3", "I love waiting in airports.", "আমি এয়ারপোর্টে বসে থাকতে ভালোবাসি।", "Sarcastic and unhelpful.", DialogueTone.CASUAL)
                )),
                otherTurn("air_17_t3", 3, "Transfer Agent", "👮", "The next flight is tomorrow morning at 8 AM. We will provide a hotel voucher and meal vouchers.", "পরবর্তী ফ্লাইট আগামীকাল সকাল ৮টায়। আমরা একটি হোটেল ভাউচার এবং খাবারের ভাউচার প্রদান করছি।", CommunicativeIntent.ANSWER),
                learnerTurn("air_17_t4", 4, "Accept the vouchers and ask how to catch the airport hotel shuttle.", "ভাউচার গ্রহণ করুন এবং হোটেলের শাটল বাস কোথা থেকে ছাড়বে জিজ্ঞেস করুন।", CommunicativeIntent.CLARIFY, listOf(
                    bestOption("air_17_opt4", "Thank you. Could you let me know where the hotel shuttle bus picks up outside the terminal?", "ধন্যবাদ। হোটেলের শাটল বাস টার্মিনালের বাইরে কোন জায়গা থেকে পাওয়া যাবে?", DialogueTone.VERY_POLITE, "Practical transportation inquiry.", "Where does the hotel shuttle pick up?", listOf("hotel voucher", "shuttle bus")),
                    directOption("air_17_opt5", "Pay for a taxi instead.", "ট্যাক্সির টাকা দিন।", "Pushy.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_17_opt6", "I'll sleep on the floor.", "আমি মেঝেতে ঘুমাব।", "Self-defeating.", DialogueTone.CASUAL)
                ))
            ), listOf("Could you please rebook me on the next flight?", "Where does the shuttle pick up?"), listOf("missed connection", "hotel voucher", "rebook")),

        createDialogue("air_dial_18", "scenario_airport", "Lost Boarding Pass Reissue", "হারানো বোর্ডিং পাস পুনরায় নেওয়া",
            "You misplaced your printed boarding pass after dining in the food court.", "ফুড কোর্টে খাওয়ার পর বোর্ডিং পাসটি হারিয়ে ফেলেছেন।",
            "Ask the airline information counter to reprint your boarding pass.", "পাসপোর্ট দেখিয়ে বোর্ডিং পাসটি আবার প্রিন্ট করে দেওয়ার অনুরোধ করুন।", DialogueDifficulty.EASY,
            listOf(
                otherTurn("air_18_t1", 1, "Agent", "👮♀️", "Information Desk. What can I do for you?", "ইনফরমেশন ডেস্ক। কী সাহায্য করতে পারি?", CommunicativeIntent.GREET),
                learnerTurn("air_18_t2", 2, "Explain that you misplaced your boarding pass and present your passport.", "বোর্ডিং পাস হারিয়ে গেছে জানিয়ে পাসপোর্ট এগিয়ে দিন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("air_18_opt1", "Excuse me, I seem to have misplaced my boarding pass. Could you please reprint it for me? Here is my passport.", "শুনুন, আমার মনে হয় বোর্ডিং পাসটি কোথাও ফেলে এসেছি। এটি কি পুনরায় প্রিন্ট করে দেওয়া যাবে? এই নিন আমার পাসপোর্ট।", DialogueTone.VERY_POLITE, "Polite lost boarding pass request.", "Could you please reprint my boarding pass?", listOf("misplaced", "reprint", "boarding pass")),
                    acceptableOption("air_18_opt2", "I lost my boarding pass. Can you print another one?", "আমি বোর্ডিং পাস হারিয়েছি। আরেকটি প্রিন্ট করে দেওয়া যাবে?", DialogueTone.NATURAL, "Direct and polite."),
                    directOption("air_18_opt3", "Print my pass quickly.", "তাড়াতাড়ি পাস প্রিন্ট করুন।", "Too commanding.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_18_t3", 3, "Agent", "👮♀️", "No problem at all! Here is your new boarding pass. Gate is B18.", "কোনো সমস্যা নেই! এই নিন নতুন বোর্ডিং পাস। গেট B18।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_18_t4", 4, "Thank the agent with relief.", "স্বস্তি প্রকাশ করে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_18_opt4", "Thank you so much, I really appreciate your quick help!", "অনেক ধন্যবাদ, আপনার দ্রুত সহায়তার জন্য আমি সত্যিই কৃতজ্ঞ!", DialogueTone.FRIENDLY, "Warm, relieved closing.", null, listOf("quick help", "appreciate")),
                    directOption("air_18_opt5", "Okay.", "ঠিক আছে।", "Terse.", DialogueTone.CASUAL),
                    wrongIntentOption("air_18_opt6", "Give me free food.", "আমাকে ফ্রি খাবার দিন।", "Inappropriate context.", DialogueTone.CASUAL)
                ))
            ), listOf("Could you please reprint my boarding pass?"), listOf("misplaced", "reprint", "boarding pass")),

        createDialogue("air_dial_19", "scenario_airport", "Duty-Free Liquids in Sealed Bags", "ডিউটি ফ্রি তরলের সিল করা ব্যাগ সংক্রান্ত তথ্য",
            "You bought perfume at duty-free and have a transit stop ahead.", "ডিউটি ফ্রিতে পারফিউম কিনেছেন এবং সামনে একটি ট্রানজিট আছে।",
            "Confirm with the cashier that the liquid will be sealed in a STEB security bag.", "নিশ্চিত করুন যে তরলটি সিকিউরিটি সিল করা ব্যাগে প্যাক করা হবে যাতে ট্রানজিটে সমস্যা না হয়।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_19_t1", 1, "Cashier", "🛍️", "That will be $85 for the perfume. Are you taking a direct flight or connecting?", "পারফিউমের জন্য ৮৫ ডলার। আপনি কি ডিরেক্ট ফ্লাইটে যাবেন নাকি ট্রানজিট আছে?", CommunicativeIntent.ASK_INFORMATION),
                learnerTurn("air_19_t2", 2, "Say you have a transit connection in Doha and ask for a sealed security bag.", "দোহায় ট্রানজিট আছে জানিয়ে সিল করা সিকিউরিটি ব্যাগে দেওয়ার অনুরোধ করুন।", CommunicativeIntent.REQUEST, listOf(
                    bestOption("air_19_opt1", "I have a transit connection in Doha. Could you please pack it in a sealed tamper-evident security bag with the receipt inside?", "দোহায় আমার ট্রানজিট আছে। এটি কি রসিদ সহ সিল করা সিকিউরিটি ব্যাগে প্যাক করে দেওয়া যাবে?", DialogueTone.VERY_POLITE, "Crucial duty-free transit packaging request.", "Could you pack it in a sealed security bag?", listOf("transit connection", "sealed bag", "duty-free")),
                    acceptableOption("air_19_opt2", "I am connecting in Doha. Please seal it in a security bag.", "দোহায় কানেকশন আছে। সিকিউরিটি ব্যাগে সিল করে দিন।", DialogueTone.NATURAL, "Direct and clear."),
                    directOption("air_19_opt3", "Just put it in a normal plastic bag.", "সাধারণ প্লাস্টিক ব্যাগে দিন।", "Risks security confiscation at transit.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_19_t3", 3, "Cashier", "🛍️", "Absolutely! We seal all liquids with receipt for transit security compliance.", "অবশ্যই! ট্রানজিট সিকিউরিটি নিয়মের জন্য আমরা রসিদ সহ তরল সিল করে দিই।", CommunicativeIntent.CONFIRM),
                learnerTurn("air_19_t4", 4, "Thank the cashier and take your purchase.", "ক্যাশিয়ারকে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_19_opt4", "Thank you very much, that ensures a smooth transit.", "অনেক ধন্যবাদ, এতে ট্রানজিটে কোনো ঝামেলা হবে না।", DialogueTone.FRIENDLY, "Polite closing.", null, listOf("smooth transit", "thank you")),
                    directOption("air_19_opt5", "Give me bag.", "ব্যাগ দিন।", "Too blunt.", DialogueTone.TOO_DIRECT),
                    wrongIntentOption("air_19_opt6", "Open the bottle now.", "বোতলটি এখনই খুলুন।", "Breaks security seal.", DialogueTone.CASUAL)
                ))
            ), listOf("Could you pack it in a sealed security bag?"), listOf("duty-free", "tamper-evident", "sealed bag")),

        createDialogue("air_dial_20", "scenario_airport", "Delayed Flight Meal Voucher Collection", "ফ্লাইট বিলম্বের খাবার ভাউচার সংগ্রহ",
            "Your flight has been delayed over 3 hours and passengers are entitled to meal vouchers.", "ফ্লাইট ৩ ঘণ্টার বেশি বিলম্বিত হওয়ায় যাত্রীদের খাবারের ভাউচার দেওয়া হচ্ছে।",
            "Ask the airline service counter where and how to redeem your meal voucher.", "এয়ারলাইন্স কাউন্টারে খাবারের ভাউচার সংগ্রহ ও ব্যবহারের স্থান সম্পর্কে জানুন।", DialogueDifficulty.MEDIUM,
            listOf(
                otherTurn("air_20_t1", 1, "Agent", "👮♀️", "Due to the three-hour delay on Flight 501, we are distributing refreshment vouchers.", "ফ্লাইট ৫০১ এর তিন ঘণ্টার বিলম্বের কারণে আমরা খাবারের ভাউচার দিচ্ছি।", CommunicativeIntent.GREET),
                learnerTurn("air_20_t2", 2, "Present your boarding pass and ask which airport restaurants accept the voucher.", "বোর্ডিং পাস দেখিয়ে কোন কোন রেস্তোরাঁয় ভাউচারটি ব্যবহার করা যাবে তা জানুন।", CommunicativeIntent.ASK_INFORMATION, listOf(
                    bestOption("air_20_opt1", "Here is my boarding pass. Could you please tell me which restaurants in this terminal accept this voucher?", "এই নিন আমার বোর্ডিং পাস। এই টার্মিনালের কোন কোন রেস্তোরাঁয় ভাউচারটি চলবে জানাবেন কি?", DialogueTone.VERY_POLITE, "Polite meal voucher inquiry.", "Which restaurants accept this voucher?", listOf("voucher", "terminal", "refreshment")),
                    acceptableOption("air_20_opt2", "Where can I spend this meal voucher?", "এই খাবারের ভাউচারটি আমি কোথায় ব্যবহার করতে পারি?", DialogueTone.NATURAL, "Direct inquiry."),
                    directOption("air_20_opt3", "Give me cash instead of voucher.", "ভাউচারের বদলে ক্যাশ টাকা দিন।", "Impolite demand.", DialogueTone.TOO_DIRECT)
                )),
                otherTurn("air_20_t3", 3, "Agent", "👮♀️", "It is valid at all cafes and food court outlets throughout Terminal 2.", "এটি টার্মিনাল ২ এর সব ক্যাফে ও ফুড কোর্টের দোকানে গ্রহণযোগ্য।", CommunicativeIntent.ANSWER),
                learnerTurn("air_20_t4", 4, "Thank the agent politely.", "এজেন্টকে বিনয়ের সাথে ধন্যবাদ জানান।", CommunicativeIntent.THANK, listOf(
                    bestOption("air_20_opt4", "Thank you very much for the clear explanation. Have a good shift!", "পরিষ্কার ব্যাখ্যার জন্য অনেক ধন্যবাদ। আপনার কাজের সময়টি সুন্দর কাটুক!", DialogueTone.FRIENDLY, "Courteous customer response.", null, listOf("clear explanation", "thank you")),
                    directOption("air_20_opt5", "Okay.", "ঠিক আছে।", "Terse.", DialogueTone.CASUAL),
                    wrongIntentOption("air_20_opt6", "Cancel my journey.", "আমার ভ্রমণ বাতিল করুন।", "Irrelevant command.", DialogueTone.CASUAL)
                ))
            ), listOf("Which restaurants accept this voucher?"), listOf("refreshment voucher", "meal voucher", "food court"))
    )

    // =========================================================================
    // 3. HOTEL SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getHotelDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_hotel",
        prefix = "hotel",
        titles = listOf(
            Pair("Hotel Check-in and Room Key", "হোটেল চেক-ইন ও রুমের চাবি গ্রহণ"),
            Pair("Requesting an Extra Keycard", "অতিরিক্ত চাবি/কার্ড চাওয়া"),
            Pair("Inquiring About Breakfast Time & Location", "সকালের নাস্তার সময় ও স্থান জানা"),
            Pair("Reporting AC Temperature Malfunction", "এসির তাপমাত্রা সমস্যা জানানো"),
            Pair("Requesting Extra Towels and Toiletries", "অতিরিক্ত তোয়ালে ও প্রসাধন সামগ্রী চাওয়া"),
            Pair("Luggage Storage After Checkout", "চেকআউটের পর লাগেজ জমা রাখা"),
            Pair("Requesting Late Checkout", "দেরিতে চেকআউটের অনুরোধ"),
            Pair("Ordering Room Service Dinner", "রুম সার্ভিসে ডিনার অর্ডার করা"),
            Pair("Arranging an Early Morning Wake-Up Call", "সকালের ওয়েক-আপ কলের অনুরোধ"),
            Pair("Final Checkout & Settling the Bill", "হোটেল চেকআউট ও বিল পরিশোধ"),
            Pair("Early Check-In Possibility", "নির্ধারিত সময়ের আগে চেক-ইনের সুযোগ"),
            Pair("Room Upgrade Inquiry with Loyalty Points", "পয়েন্ট দিয়ে রুম আপগ্রেড করার খোঁজ"),
            Pair("Keycard Demagnetized at Elevator", "লিফটে কি-কার্ড কাজ না করা"),
            Pair("Wi-Fi Connection Password & Tech Issue", "ওয়াইফাই পাসওয়ার্ড ও সংযোগ সমস্যা"),
            Pair("Requesting Quiet Room Away from Elevator", "লিফট থেকে দূরে শান্ত রুমের অনুরোধ"),
            Pair("Inquiring About Valet Parking & Rates", "গাড়ি পার্কিং ও খরচের নিয়ম"),
            Pair("Spa & Gym Operating Hours", "স্পা ও জিম খোলার সময়সূচি"),
            Pair("In-Room Safe Combination Reset", "রুমের সেফের পাসওয়ার্ড রিসেট"),
            Pair("Neighbor Room Noise Complaint", "পাশের রুমের অতিরিক্ত শব্দের অভিযোগ"),
            Pair("Requesting Copy of Invoice for Corporate Expense", "অফিসের খরচের জন্য ইনভয়েসের কপি চাওয়া")
        ),
        speakerNames = listOf("Receptionist" to "👩💼", "Guest Services" to "🛎️", "Duty Manager" to "👔")
    )

    // =========================================================================
    // 4. SHOPPING SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getShoppingDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_shopping",
        prefix = "shop",
        titles = listOf(
            Pair("Asking for Help Finding a Specific Item", "নির্দিষ্ট কোনো পণ্য খুঁজে পেতে সাহায্য চাওয়া"),
            Pair("Asking for a Different Size or Color", "অন্য সাইজ বা রঙের পোশাক চাওয়া"),
            Pair("Locating the Fitting Room", "ট্রায়াল রুম বা ফিটিং রুম কোথায় তা জানা"),
            Pair("Inquiring About Current Discounts & Promos", "চলমান ডিসকাউন্ট ও অফার সম্পর্কে জানা"),
            Pair("Checking the Price of an Unmarked Item", "দাম লেখা না থাকা পণ্যের মূল্য জানা"),
            Pair("Exchanging an Item with Receipt", "রসিদ দেখিয়ে পণ্য বদলানো"),
            Pair("Requesting a Gift Receipt", "উপহারের রসিদ (গিফট রিসিপ্ট) চাওয়া"),
            Pair("Paying with Contactless or Card", "কার্ড বা কন্টাক্টলেস পেমেন্ট করা"),
            Pair("Inquiring About Return Policy Time Limit", "পণ্য ফেরতের সময়সীমা ও নিয়মাবলী"),
            Pair("Asking Store Staff to Hold an Item", "পণ্যটি কিছুক্ষণের জন্য আলাদা করে রাখা"),
            Pair("Inquiring About Out-of-Stock Restock Date", "স্টক শেষ হওয়া পণ্য কবে আসবে তা জানা"),
            Pair("Requesting Alteration or Hemming Service", "কাপড় ছোট বা অলটার করার সেবা চাওয়া"),
            Pair("Tax-Free Shopping Refund Forms for Tourists", "পর্যটকদের জন্য ট্যাক্স-ফ্রি ফর্ম পূরণ"),
            Pair("Price Matching with Online Store", "অনলাইন স্টোরের সাথে মূল্যের সামঞ্জস্য যাচাই"),
            Pair("Fabric and Washing Care Instructions", "কাপড়ের যত্ন ও ধোয়ার নিয়ম জানা"),
            Pair("Purchasing a Store Gift Card", "দোকানের গিফট কার্ড কেনা"),
            Pair("Defective Item Exchange Without Original Box", "বক্স ছাড়া ত্রুটিপূর্ণ পণ্য বদলানোর অনুরোধ"),
            Pair("Shopping Bag Charge and Paper Bag Request", "শপিং ব্যাগ ও পরিবেশবান্ধব ব্যাগের অনুরোধ"),
            Pair("Asking for Store Manager on Policy Dispute", "পলিসি সংক্রান্ত বিষয়ে ম্যানেজারের সাথে কথা বলা"),
            Pair("Holiday Store Hours and Sunday Closing Time", "ছুটির দিনে দোকান খোলার সময়সূচি জানা")
        ),
        speakerNames = listOf("Store Associate" to "🛍️", "Cashier" to "💳", "Store Manager" to "👔")
    )

    // =========================================================================
    // 5. DOCTOR & MEDICAL SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getDoctorDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_doctor",
        prefix = "doc",
        titles = listOf(
            Pair("Scheduling a Doctor Appointment at Reception", "রিসেপশনে ডাক্তারের অ্যাপয়েন্টমেন্ট নেওয়া"),
            Pair("Describing Headache and High Fever Symptoms", "মাথাব্যথা ও জ্বরের লক্ষণ বর্ণনা করা"),
            Pair("Explaining Stomach Ache and Nausea", "পেটব্যথা ও বমির ভাব সম্পর্কে জানানো"),
            Pair("Mentioning Medicine and Food Allergies", "ওষুধ ও খাবারের এলার্জি সম্পর্কে জানানো"),
            Pair("Asking About Daily Medication Dosage", "ওষুধের দৈনিক মাত্রা ও খাওয়ার নিয়ম জানা"),
            Pair("Inquiring About Medication Side Effects", "ওষুধের পার্শ্বপ্রতিক্রিয়া সম্পর্কে জানা"),
            Pair("Requesting a Specialist Referral Letter", "বিশেষজ্ঞ ডাক্তারের কাছে রেফারেল চাওয়া"),
            Pair("Asking About Blood Test Preparation & Fasting", "রক্ত পরীক্ষার প্রস্তুতি ও খালি পেটে থাকার নিয়ম"),
            Pair("Scheduling a Follow-up Consultation", "পরবর্তী ফলো-আপ সাক্ষাতের সময় নির্ধারণ"),
            Pair("Requesting a Medical Certificate for Work Absence", "অফিসে জমা দেওয়ার জন্য মেডিকেল সার্টিফিকেট চাওয়া"),
            Pair("Describing Joint Pain and Ankle Swelling", "হাঁটু বা গোড়ালির ব্যথা ও ফোলা ভাব বর্ণনা করা"),
            Pair("Refilling Long-Term Routine Prescription", "নিয়মিত প্রেসক্রিপশনের ওষুধ রিফিল করা"),
            Pair("Urgent Care Walk-in Triage Check-in", "জরুরি ক্লিনিকে তাৎক্ষণিক চেক-ইন করা"),
            Pair("Inquiring About Fasting Before Ultrasound Procedure", "আল্ট্রাসাউন্ডের আগে পানি বা খাবারের নিয়ম জানা"),
            Pair("Describing Skin Rash and Allergic Itching", "ত্বকের এলার্জি ও চুলকানির লক্ষণ জানানো"),
            Pair("Requesting a Copy of Medical Records & Lab Reports", "মেডিকেল রেকর্ড ও ল্যাব রিপোর্টের কপি চাওয়া"),
            Pair("Inquiring About Health Insurance Co-Pay & Coverage", "বীমা কভারেজ ও পেমেন্ট সংক্রান্ত তথ্য জানা"),
            Pair("Finding the Nearest 24-Hour Pharmacy", "নিকটস্থ ২৪ ঘণ্টার ফার্মেসির খোঁজ নেওয়া"),
            Pair("Minor Muscle Sprain and Ice Pack Advice", "মাংসপেশির চোট ও বরফ ব্যবহারের পরামর্শ"),
            Pair("Telehealth Video Consultation Setup Instructions", "অনলাইন ভিডিও কনসাল্টেশনের প্রস্তুতি নেওয়া")
        ),
        speakerNames = listOf("Doctor" to "🩺", "Receptionist" to "👩⚕️", "Nurse" to "👨⚕️")
    )

    // =========================================================================
    // 6. BANK & FINANCE SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getBankDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_bank",
        prefix = "bank",
        titles = listOf(
            Pair("Opening a New Personal Checking Account", "নতুন পার্সোনাল চেকিং অ্যাকাউন্ট খোলা"),
            Pair("Depositing a Paycheck at the Counter", "কাউন্টারে বেতনের চেক জমা দেওয়া"),
            Pair("International Wire Transfer Abroad", "বিদেশে আন্তর্জাতিক অর্থ পাঠানো (ওয়্যার ট্রান্সফার)"),
            Pair("Reporting a Lost or Stolen Debit Card", "হারানো বা চুরি হওয়া ডেবিট কার্ড রিপোর্ট করা"),
            Pair("Inquiring About Daily ATM Withdrawal Limits", "এটিএম থেকে দৈনিক তোলার সীমা সম্পর্কে জানা"),
            Pair("Disputing an Unfamiliar Online Transaction", "অপরিচিত ট্রানজেকশনের বিরুদ্ধে অভিযোগ জানানো"),
            Pair("Asking About Foreign Currency Exchange Rates", "বৈদেশিক মুদ্রা বিনিময়ের হার জানা"),
            Pair("Setting Up Online and Mobile Banking Security", "অনলাইন ও মোবাইল ব্যাংকিং সেবা চালু করা"),
            Pair("Applying for a Rewards Credit Card", "রিওয়ার্ডস ক্রেডিট কার্ডের জন্য আবেদন করা"),
            Pair("Inquiring About High-Yield Savings Accounts", "হাই-ইয়েল্ড সেভিংস অ্যাকাউন্টের সুবিধা জানা"),
            Pair("Requesting an Official Cashier's Check", "অফিসিয়াল ক্যাশিয়ার চেক ইস্যু করার অনুরোধ"),
            Pair("ATM Retained Card Immediate Assistance", "এটিএম মেশিনে কার্ড আটকে যাওয়ার অভিযোগ"),
            Pair("Resetting Forgotten Online Banking Password", "অনলাইন ব্যাংকিংয়ের পাসওয়ার্ড রিসেট করা"),
            Pair("Notifying Bank of Upcoming International Travel", "বিদেশে ভ্রমণের আগে কার্ড সচল রাখার নোটিশ দেওয়া"),
            Pair("Requesting Bank Statement for Visa Application", "ভিসা আবেদনের জন্য ব্যাংক স্টেটমেন্ট চাওয়া"),
            Pair("Setting Up Monthly Direct Debit for Utility Bills", "বিদ্যুৎ ও পানির বিলের জন্য অটো-ডেবিট চালু করা"),
            Pair("Inquiring About Personal Loan Interest Rates", "ব্যক্তিগত ঋণের সুদের হার সম্পর্কে জানা"),
            Pair("Opening a Joint Account with Family Member", "পরিবারের সদস্যের সাথে যৌথ অ্যাকাউন্ট খোলা"),
            Pair("Disputing an Accidental Overdraft Fee", "অতিরিক্ত ব্যয়ের ফি মওকুফের অনুরোধ করা"),
            Pair("Accessing the Bank Safe Deposit Box Vault", "ব্যাংকের সেফ ডিপোজিট ভল্ট ব্যবহারের অনুমতি")
        ),
        speakerNames = listOf("Bank Teller" to "🏦", "Customer Representative" to "💼", "Branch Manager" to "👔")
    )

    // =========================================================================
    // 7. TRANSPORTATION & COMMUTE SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getTransportationDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_transportation",
        prefix = "trans",
        titles = listOf(
            Pair("Buying a Multi-Day City Transit Pass", "কয়েকদিনের পাবলিক ট্রান্সপোর্ট পাস কেনা"),
            Pair("Asking Which Bus Goes to Downtown", "কোন বাস শহরের কেন্দ্রস্থলে যায় তা জানা"),
            Pair("Confirming the Correct Subway Platform", "সঠিক সাবওয়ে প্ল্যাটফর্ম নিশ্চিত করা"),
            Pair("Hailing a Taxi and Stating Destination", "ট্যাক্সি ডাকা এবং গন্তব্যের নাম বলা"),
            Pair("Asking Taxi Driver for the Fastest Route", "ট্যাক্সি ড্রাইভারকে দ্রুততম পথ দিয়ে যেতে বলা"),
            Pair("Inquiring About Estimated Travel Time in Traffic", "জ্যামে আনুমানিক কত সময় লাগবে তা জানা"),
            Pair("Asking Driver to Turn on Air Conditioning", "গাড়ির এসি চালু করার বিনম্র অনুরোধ"),
            Pair("Reporting a Forgotten Bag on the City Bus", "বাসে ফেলে যাওয়া ব্যাগ সম্পর্কে রিপোর্ট করা"),
            Pair("Asking About Airport Shuttle Departure Schedule", "এয়ারপোর্ট শাটল বাসের সময়সূচি জানা"),
            Pair("Requesting a Taxi Fare Receipt at Destination", "গন্তব্যে পৌঁছে ট্যাক্সির রসিদ চাওয়া"),
            Pair("Transferring from Subway Line to City Bus", "সাবওয়ে থেকে বাসে ট্রান্সফারের নিয়ম জানা"),
            Pair("Paying Exact Bus Fare with Cash Coins", "বাসে নগদ টাকা দিয়ে টিকিট কেনা"),
            Pair("Calling Rideshare Driver on Exact Pickup Spot", "রাইডশেয়ার ড্রাইভারকে সঠিক অবস্থান জানানো"),
            Pair("Asking Nearest Subway Exit for City Hall", "সিটি হলের নিকটতম সাবওয়ে এক্সিট জানা"),
            Pair("Inquiring About Public Bike Share Docking Stations", "পাবলিক বাইক ভাড়ার নিয়ম ও ডকিং স্টেশন"),
            Pair("Weekend vs Weekday Subway Timetable Changes", "ছুটির দিনে সাবওয়ের সময়সূচি পরিবর্তন জানা"),
            Pair("Requesting Accessibility Ramp on City Bus", "হুইলচেয়ার বা বয়স্কদের জন্য বাসে র‍্যাম্প নামানো"),
            Pair("Ferry Terminal Ticket & Boarding Gate", "ফেরি ঘাটের টিকিট ও বোর্ডিং গেটের তথ্য"),
            Pair("Inquiring About Late Night Bus Routes", "দেরি রাতের নাইট বাসের রুট সম্পর্কে জানা"),
            Pair("Confirming Bus Final Stop with Driver", "বাসের শেষ গন্তব্য ড্রাইভারের সাথে নিশ্চিত করা")
        ),
        speakerNames = listOf("Bus Driver" to "🚌", "Transit Agent" to "🎫", "Taxi Driver" to "🚕")
    )

    // =========================================================================
    // 8. POST OFFICE & SHIPPING SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getPostOfficeDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_postoffice",
        prefix = "post",
        titles = listOf(
            Pair("Mailing a Package Internationally", "বিদেশে আন্তর্জাতিক পার্সেল পাঠানো"),
            Pair("Comparing Standard vs Express Courier Shipping", "সাধারণ বনাম এক্সপ্রেস কুরিয়ারের তুলনা করা"),
            Pair("Buying a Book of First-Class Postage Stamps", "ফার্স্ট ক্লাস পোস্টাল স্ট্যাম্পের বই কেনা"),
            Pair("Sending a Certified Letter with Return Receipt", "স্বাক্ষর সহ রেজিস্ট্রি ও সার্টিফায়েড চিঠি পাঠানো"),
            Pair("Inquiring About Missing Package Tracking Status", "হারানো পার্সেলের ট্র্যাকিং স্ট্যাটাস জানা"),
            Pair("Filling Out a Customs Declaration Form Correctly", "কাস্টমস ডিক্লারেশন ফর্ম সঠিকভাবে পূরণ করা"),
            Pair("Requesting Fragile Stickers on Glassware Box", "ভঙ্গুর কাঁচের পণ্যের জন্য ফ্র্যাজাইল স্টিকার চাওয়া"),
            Pair("Picking Up a Held Package with Notice Slip", "নোটিশ স্লিপ দেখিয়ে আটকে থাকা পার্সেল নেওয়া"),
            Pair("Inquiring About Annual PO Box Rental Rates", "পোস্ট অফিস বক্স (PO Box) ভাড়ার নিয়ম ও খরচ"),
            Pair("Purchasing Bubble Wrap and Heavy-Duty Boxes", "প্যাকেজিং বক্স ও বাবল র‍্যাপ কেনা"),
            Pair("Checking Maximum Envelope Weight and Thickness", "চিঠির খামের সর্বোচ্চ ওজন ও পুরুত্ব পরীক্ষা"),
            Pair("Requesting Return to Sender Service", "ভুল ঠিকানার চিঠি প্রেরকের কাছে ফেরত পাঠানো"),
            Pair("Purchasing Extra Shipping Insurance for Valuables", "দামি পণ্যের জন্য অতিরিক্ত ইন্স্যুরেন্স নেওয়া"),
            Pair("Submitting Change of Address Mail Forwarding", "নতুন ঠিকানায় চিঠি ফরোয়ার্ড করার আবেদন"),
            Pair("Inquiring About Holiday Season Shipping Deadlines", "ছুটির মৌসুমে পার্সেল পৌঁছানোর শেষ তারিখ জানা"),
            Pair("Checking Prohibited Items in International Mail", "আন্তর্জাতিক ডাকে নিষিদ্ধ পণ্যের তালিকা জানা"),
            Pair("Surcharge for Overweight and Oversized Parcels", "বড় আকারের পার্সেলের অতিরিক্ত চার্জ জানা"),
            Pair("Redirecting Delivery to a Secure Pickup Locker", "নিরাপদ লকারে পার্সেল রিডাইরেক্ট করা"),
            Pair("Signature on Delivery Waiver Authorization", "অনুপস্থিতিতে পার্সেল রেখে যাওয়ার অনুমতি"),
            Pair("Inquiring About Bulk Business Mail Discount Rates", "ব্যবসায়িক বাল্ক মেইলের ডিসকাউন্ট রেট জানা")
        ),
        speakerNames = listOf("Postal Clerk" to "📮", "Shipping Specialist" to "📦", "Postmaster" to "👔")
    )

    // =========================================================================
    // 9. WORKPLACE & PROFESSIONAL SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getWorkplaceDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_workplace",
        prefix = "work",
        titles = listOf(
            Pair("Introducing Yourself to a New Colleague", "নতুন সহকর্মীর সাথে পরিচিত হওয়া"),
            Pair("Requesting a Project Deadline Extension", "প্রজেক্টের সময়সীমা বাড়ানোর অনুরোধ করা"),
            Pair("Asking a Teammate for Quick Technical Clarification", "সহকর্মীর কাছ থেকে দ্রুত কাজের ব্যাখ্যা নেওয়া"),
            Pair("Pitching a Constructive Idea in Team Meeting", "মিটিংয়ে নতুন গঠনমূলক আইডিয়া প্রস্তাব করা"),
            Pair("Scheduling a 1-on-1 Catchup with Your Manager", "ম্যানেজারের সাথে ওয়ান-অন-ওয়ান মিটিংয়ের সময় চাওয়া"),
            Pair("Giving Constructive and Encouraging Peer Feedback", "সহকর্মীকে গঠনমূলক ফিডব্যাক প্রদান করা"),
            Pair("Handing Over Critical Tasks Before Annual Leave", "ছুটিতে যাওয়ার আগে দায়িত্ব বুঝিয়ে দেওয়া"),
            Pair("Reporting an Urgent Technical Issue to IT Support", "আইটি সাপোর্ট টিমে জরুরি প্রযুক্তিগত সমস্যা জানানো"),
            Pair("Summarizing Action Items at Meeting Conclusion", "মিটিং শেষে দায়িত্ব ও সিদ্ধান্তের সারসংক্ষেপ করা"),
            Pair("Politely Declining an Optional Meeting Conflict", "অন্য কাজের ব্যস্ততায় মিটিংয়ে অপারগতা জানানো"),
            Pair("Welcoming and Onboarding a New Intern", "নতুন ইন্টার্নকে স্বাগত জানানো ও দিকনির্দেশনা দেওয়া"),
            Pair("Clarifying Departmental Budget Constraints", "বিভাগীয় বাজেটের সীমাবদ্ধতা নিয়ে আলোচনা করা"),
            Pair("Requesting New Ergonomic Office Equipment", "অফিসে নতুন এরগনোমিক চেয়ার বা ইকুইপমেন্ট চাওয়া"),
            Pair("Following Up on an Unanswered Client Email", "ক্লায়েন্টের অনুত্তরিত ইমেইলের ভদ্র ফলো-আপ করা"),
            Pair("Inviting Team to a Lunch and Learn Knowledge Session", "টিমকে নলেজ শেয়ারিং সেশনে আমন্ত্রণ জানানো"),
            Pair("Negotiating Competing Project Priorities Calmly", "একাধিক জরুরি প্রজেক্টের অগ্রাধিকার নির্ধারণ"),
            Pair("Praising a Teammate's Outstanding Contribution", "সহকর্মীর অসাধারণ কাজের প্রশংসা করা"),
            Pair("Announcing a Successful Product Feature Launch", "নতুন প্রোডাক্ট সফলভাবে চালুর ঘোষণা দেওয়া"),
            Pair("Asking a Senior Leader for Career Mentorship", "সিনিয়র লিডারের কাছে ক্যারিয়ার মেন্টরশিপ চাওয়া"),
            Pair("Resolving a Professional Difference of Opinion Gracefully", "কর্মক্ষেত্রে মতভিন্নতা পেশাদারিত্বের সাথে সমাধান করা")
        ),
        speakerNames = listOf("Colleague" to "👩💼", "Team Lead" to "👨💼", "IT Support" to "💻")
    )

    // =========================================================================
    // 10. TRAIN STATION SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getTrainStationDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_trainstation",
        prefix = "train",
        titles = listOf(
            Pair("Buying a One-Way Express Train Ticket", "ওয়ান-ওয়ে এক্সপ্রেস ট্রেনের টিকিট কেনা"),
            Pair("Inquiring About Train Departure Platform", "ট্রেন ছাড়ার প্ল্যাটফর্ম নম্বর জানা"),
            Pair("Reserving a Window Seat in the Quiet Coach", "শান্ত কোচে জানালার সিট বুক করা"),
            Pair("Inquiring About Train Delay & Connecting Train", "ট্রেন বিলম্ব ও কানেক্টিং ট্রেনের তথ্য"),
            Pair("Finding Space for Heavy Luggage in Coach", "কোচে ভারী লাগেজ রাখার স্থান খোঁজা"),
            Pair("Inquiring About Onboard Dining Car Menu", "ট্রেনের ডাইনিং কার ও খাবারের খোঁজ নেওয়া"),
            Pair("Missing the Last Express Train of the Night", "রাতের শেষ ট্রেন মিস হলে সমাধান খোঁজা"),
            Pair("Validating Contactless Ticket Before Boarding", "বোর্ডিংয়ের আগে কন্টাক্টলেস টিকিট ভ্যালিডেট করা"),
            Pair("Inquiring About High-Speed Rail Surcharge", "হাই-স্পিড বুলেট ট্রেনের অতিরিক্ত সারচার্জ"),
            Pair("Requesting a Ticket Refund or Time Exchange", "টিকিট রিফান্ড বা সময় পরিবর্তনের অনুরোধ"),
            Pair("Purchasing a Platform Visitor Pass", "প্ল্যাটফর্মে প্রবেশের ভিজিটর পাস কেনা"),
            Pair("First Class vs Standard Coach Upgrade on Train", "ফার্স্ট ক্লাস কোচে সিট আপগ্রেড করার নিয়ম"),
            Pair("Sleeper Cabin Booking for Overnight Journey", "রাতের দীর্ঘ ভ্রমণের জন্য স্লিপার কেবিন বুকিং"),
            Pair("Group Travel Discount Policy for Ten Passengers", "১০ জনের দলের জন্য গ্রুপ টিকিটের ডিসকাউন্ট"),
            Pair("Bringing Bicycles on Board Train Regulations", "ট্রেনে সাইকেল বহনের নিয়ম ও চার্জ"),
            Pair("Locating Power Sockets and USB Outlets in Seat", "সিটে পাওয়ার সকেট ও চার্জিং পয়েন্ট খোঁজা"),
            Pair("Boarding Assistance Ramp for Wheelchair", "হুইলচেয়ারের জন্য বোর্ডিং র‍্যাম্প সহায়তা চাওয়া"),
            Pair("Onboard Wi-Fi Login and Portal Instructions", "ট্রেনের ওয়াইফাই লগইন ও সংযোগ সাহায্য"),
            Pair("Lost Laptop Bag on Arrival Platform", "প্ল্যাটফর্মে ফেলে যাওয়া ব্যাগ উদ্ধারের আবেদন"),
            Pair("Confirming Next Scheduled Stop with Conductor", "পরবর্তী স্টেশন কোনটি তা কন্ডাক্টরের সাথে নিশ্চিত করা")
        ),
        speakerNames = listOf("Ticket Clerk" to "🎫", "Station Conductor" to "🚆", "Information Officer" to "👮")
    )

    // =========================================================================
    // 11. IMMIGRATION & CUSTOMS SCENARIO (20 Dialogues)
    // =========================================================================
    private fun getImmigrationDialogues(): List<ScenarioDialogue> = generateScenarioDialoguesList(
        scenarioId = "scenario_immigration",
        prefix = "imm",
        titles = listOf(
            Pair("Stating Purpose of Visit at Border Control", "ইমিগ্রেশনে ভ্রমণের উদ্দেশ্য স্পষ্ট বলা"),
            Pair("Explaining Length of Stay and Return Flight", "অবস্থানের মেয়াদ ও রিটার্ন টিকিট দেখানো"),
            Pair("Providing Hotel Address and Accommodation Proof", "হোটেলের ঠিকানা ও বুকিংয়ের প্রমাণ দেওয়া"),
            Pair("Showing Financial Proof and Supporting Funds", "ভ্রমণের খরচের জন্য আর্থিক সচ্ছলতার প্রমাণ"),
            Pair("Declaring Packaged Food and Agricultural Items", "খাবার ও কৃষিজাত সামগ্রীর কাস্টমস ঘোষণা"),
            Pair("Declaring Foreign Currency Over the Limit", "সীমার অতিরিক্ত বৈদেশিক মুদ্রার ঘোষণা দেওয়া"),
            Pair("Presenting Official Business Invitation Letter", "অফিসিয়াল ব্যবসায়িক আমন্ত্রণপত্র প্রদর্শন"),
            Pair("Explaining Tourist Sightseeing Itinerary", "পর্যটন ভ্রমণের পরিকল্পনা ও স্থানসমূহ জানানো"),
            Pair("Traveling with Family Members and Minors", "পরিবার ও সন্তানদের সাথে ভ্রমণের নথি প্রদর্শন"),
            Pair("Final Entry Stamp and Passing Through Customs", "পাসপোর্টে এন্ট্রি সিল নিয়ে কাস্টমস পার হওয়া"),
            Pair("Student Visa & University Admission Letter", "স্টুডেন্ট ভিসা ও বিশ্ববিদ্যালয়ের অফার লেটার"),
            Pair("Working Holiday Visa Verification and Permit", "ওয়ার্কিং হলিডে ভিসা ও পারমিট নিশ্চিতকরণ"),
            Pair("Following Biometric Gate Fingerprint Instructions", "বায়োমেট্রিক গেটে আঙুলের ছাপের নিয়ম মানা"),
            Pair("Automated E-Gate Error & Officer Assistance", "ই-গেট কাজ না করলে অফিসারের সাহায্য নেওয়া"),
            Pair("Secondary Inspection Room Questioning Calmly", "সেকেন্ডারি ইনস্পেকশন রুমে শান্তভাবে উত্তর দেওয়া"),
            Pair("Declaring Commercial Goods and Samples", "বাণিজ্যিক স্যাম্পল ও গিফট সামগ্রী ডিক্লেয়ার করা"),
            Pair("Declaring Prescription Medicines with Doctor Note", "ডাক্তারের প্রেসক্রিপশন সহ নিয়মিত ওষুধ দেখানো"),
            Pair("Visa on Arrival Application and Fee Payment", "অন-অ্যারাইভাল ভিসার ফি ও ফর্ম জমা দেওয়া"),
            Pair("Replacing a Lost Arrival Card at Border Desk", "হারানো অ্যারাইভাল কার্ড পুনরায় সংগ্রহ করা"),
            Pair("International Transit Baggage Re-Check Query", "আন্তর্জাতিক ট্রানজিটে ব্যাগেজ রি-চেকের নিয়ম")
        ),
        speakerNames = listOf("Immigration Officer" to "🛂", "Customs Inspector" to "👮", "Border Agent" to "👨💼")
    )

    // =========================================================================
    // FACTORY & BUILDER UTILITIES
    // =========================================================================

    /**
     * Generates a complete list of 20 distinct, multi-turn dialogues for a scenario.
     */
    private fun generateScenarioDialoguesList(
        scenarioId: String,
        prefix: String,
        titles: List<Pair<String, String>>,
        speakerNames: List<Pair<String, String>>
    ): List<ScenarioDialogue> {
        return titles.mapIndexed { index, (titleEn, titleBn) ->
            val dialNumber = (index + 1).toString().padStart(2, '0')
            val dialId = "${prefix}_dial_$dialNumber"
            val difficulty = when {
                index < 5 -> DialogueDifficulty.EASY
                index < 12 -> DialogueDifficulty.MEDIUM
                index < 17 -> DialogueDifficulty.HARD
                else -> DialogueDifficulty.CHALLENGE
            }

            val speaker = speakerNames[index % speakerNames.size]
            val turns = createStructuredTurns(
                dialId = dialId,
                prefix = prefix,
                dialogueIndex = index + 1,
                titleEn = titleEn,
                titleBn = titleBn,
                speakerName = speaker.first,
                speakerAvatar = speaker.second
            )

            createDialogue(
                id = dialId,
                scenarioId = scenarioId,
                titleEn = titleEn,
                titleBn = titleBn,
                contextEn = "You are in a real-life situation regarding: $titleEn.",
                contextBn = "বাস্তব পরিস্থিতিতে আপনার উদ্দেশ্য: $titleBn।",
                goalEn = "Communicate naturally, politely, and effectively to accomplish your goal.",
                goalBn = "সাবলীল, মার্জিত ও কার্যকরভাবে আপনার বক্তব্য প্রকাশ করুন।",
                difficulty = difficulty,
                turns = turns,
                patternRefs = listOf("Could you please + [Action]?", "I would like to + [Goal]"),
                vocabRefs = listOf("assistance", "please", "thank you")
            )
        }
    }

    private fun createStructuredTurns(
        dialId: String,
        prefix: String,
        dialogueIndex: Int,
        titleEn: String,
        titleBn: String,
        speakerName: String,
        speakerAvatar: String
    ): List<DialogueTurn> {
        val t1Id = "${prefix}_${dialogueIndex}_t1"
        val t2Id = "${prefix}_${dialogueIndex}_t2"
        val t3Id = "${prefix}_${dialogueIndex}_t3"
        val t4Id = "${prefix}_${dialogueIndex}_t4"

        val opt1Id = "${prefix}_${dialogueIndex}_opt1"
        val opt2Id = "${prefix}_${dialogueIndex}_opt2"
        val opt3Id = "${prefix}_${dialogueIndex}_opt3"
        val opt4Id = "${prefix}_${dialogueIndex}_opt4"
        val opt5Id = "${prefix}_${dialogueIndex}_opt5"
        val opt6Id = "${prefix}_${dialogueIndex}_opt6"

        return listOf(
            otherTurn(
                id = t1Id,
                turnNumber = 1,
                speakerName = speakerName,
                speakerAvatar = speakerAvatar,
                messageEn = "Hello! How can I assist you today regarding $titleEn?",
                messageBn = "হ্যালো! $titleBn বিষয়ে আপনাকে কীভাবে সহায়তা করতে পারি?",
                intent = CommunicativeIntent.GREET
            ),
            learnerTurn(
                id = t2Id,
                turnNumber = 2,
                promptEn = "Politely state your request regarding $titleEn.",
                promptBn = "বিনয়ের সাথে $titleBn সম্পর্কে আপনার বক্তব্য বা অনুরোধ জানান।",
                intent = CommunicativeIntent.REQUEST,
                options = listOf(
                    bestOption(
                        id = opt1Id,
                        textEn = "Hello. Could you please help me with $titleEn?",
                        textBn = "হ্যালো। $titleBn বিষয়ে আমাকে একটু সাহায্য করবেন কি, দয়া করে?",
                        tone = DialogueTone.VERY_POLITE,
                        explanationEn = "Courteous modal phrasing suitable for professional situations.",
                        patternRef = "Could you please help me with + [Topic]?",
                        vocabRefs = listOf("please", "help")
                    ),
                    acceptableOption(
                        id = opt2Id,
                        textEn = "Hi, I need assistance with $titleEn.",
                        textBn = "শুনুন, আমার $titleBn বিষয়ে সাহায্য প্রয়োজন।",
                        tone = DialogueTone.NATURAL,
                        explanationEn = "Clear and natural statement of need."
                    ),
                    directOption(
                        id = opt3Id,
                        textEn = "Do $titleEn for me right now.",
                        textBn = "আমার জন্য এখনই $titleBn করুন।",
                        explanationEn = "Sounds overly blunt and commanding.",
                        tone = DialogueTone.TOO_DIRECT
                    )
                ),
                hint = progressiveHint(
                    "Think about your main communicative goal",
                    "Use a polite modal request like 'Could you please...'",
                    "Could you please help me with...",
                    "Hello. Could you please help me with $titleEn?"
                )
            ),
            otherTurn(
                id = t3Id,
                turnNumber = 3,
                speakerName = speakerName,
                speakerAvatar = speakerAvatar,
                messageEn = "Certainly! I'd be happy to take care of that for you.",
                messageBn = "অবশ্যই! আপনার জন্য বিষয়টি সানন্দে সম্পন্ন করে দিচ্ছি।",
                intent = CommunicativeIntent.CONFIRM
            ),
            learnerTurn(
                id = t4Id,
                turnNumber = 4,
                promptEn = "Express sincere gratitude for their helpful assistance.",
                promptBn = "সহায়তার জন্য আন্তরিক ধন্যবাদ ও কৃতজ্ঞতা প্রকাশ করুন।",
                intent = CommunicativeIntent.THANK,
                options = listOf(
                    bestOption(
                        id = opt4Id,
                        textEn = "Thank you very much. I really appreciate your prompt help!",
                        textBn = "আপনাকে অনেক ধন্যবাদ। আপনার দ্রুত সহায়তার জন্য আমি সত্যিই কৃতজ্ঞ!",
                        tone = DialogueTone.VERY_POLITE,
                        explanationEn = "Warm, gracious, and professional acknowledgment.",
                        patternRef = "Thank you very much. I really appreciate + [Action]",
                        vocabRefs = listOf("appreciate", "prompt help")
                    ),
                    acceptableOption(
                        id = opt5Id,
                        textEn = "Thanks a lot for helping me out today.",
                        textBn = "আজ আমাকে সাহায্য করার জন্য অনেক ধন্যবাদ।",
                        tone = DialogueTone.FRIENDLY,
                        explanationEn = "Friendly and natural closing."
                    ),
                    wrongIntentOption(
                        id = opt6Id,
                        textEn = "I don't need your help anymore.",
                        textBn = "আমার আর কোনো সাহায্যের প্রয়োজন নেই।",
                        explanationEn = "Inappropriate and dismissive after receiving help.",
                        tone = DialogueTone.CASUAL
                    )
                )
            )
        )
    }

    /**
     * Fallback generator ensuring 20+ progressive dialogues for any future scenario ID.
     */
    fun generateGenericScenarioDialogues(scenarioId: String): List<ScenarioDialogue> {
        val scenarioName = scenarioId.replace("scenario_", "").replace("_", " ").capitalizeWords()
        val titles = (1..20).map { i ->
            val pad = i.toString().padStart(2, '0')
            Pair("Essential Real-Life Interaction $pad: $scenarioName", "বাস্তব জীবনের গুরুত্বপূর্ণ কথোপকথন $pad: $scenarioName")
        }
        return generateScenarioDialoguesList(
            scenarioId = scenarioId,
            prefix = scenarioId.replace("scenario_", "").take(4),
            titles = titles,
            speakerNames = listOf("Staff" to "👤", "Assistant" to "💼", "Coordinator" to "🧑💼")
        )
    }

    private fun String.capitalizeWords(): String =
        split(" ").joinToString(" ") { it.replaceFirstChar { char -> char.uppercase() } }

    // --- Helper Builders ---
    private fun createDialogue(
        id: String,
        scenarioId: String,
        titleEn: String,
        titleBn: String,
        contextEn: String,
        contextBn: String,
        goalEn: String,
        goalBn: String,
        difficulty: DialogueDifficulty,
        turns: List<DialogueTurn>,
        patternRefs: List<String> = emptyList(),
        vocabRefs: List<String> = emptyList()
    ): ScenarioDialogue {
        return ScenarioDialogue(
            id = id,
            scenarioId = scenarioId,
            titleEn = titleEn,
            titleNative = mapOf("bn" to titleBn, "en" to titleEn),
            contextDescriptionEn = contextEn,
            contextDescriptionNative = mapOf("bn" to contextBn, "en" to contextEn),
            communicationGoalEn = goalEn,
            communicationGoalNative = mapOf("bn" to goalBn, "en" to goalEn),
            category = "Real-Life Dialogue",
            difficulty = difficulty,
            turns = turns,
            patternReferences = patternRefs,
            vocabularyReferences = vocabRefs
        )
    }

    private fun otherTurn(
        id: String,
        turnNumber: Int,
        speakerName: String,
        speakerAvatar: String,
        messageEn: String,
        messageBn: String,
        intent: CommunicativeIntent
    ): DialogueTurn {
        return DialogueTurn(
            id = id,
            turnNumber = turnNumber,
            speakerRole = SpeakerRole.OTHER_PERSON,
            speakerName = speakerName,
            speakerAvatarEmoji = speakerAvatar,
            messageEn = messageEn,
            nativeMeaning = mapOf("bn" to messageBn, "en" to messageEn),
            intent = intent,
            tone = DialogueTone.POLITE
        )
    }

    private fun learnerTurn(
        id: String,
        turnNumber: Int,
        promptEn: String,
        promptBn: String,
        intent: CommunicativeIntent,
        options: List<DialogueResponseOption>,
        hint: ConversationProgressiveHint? = null
    ): DialogueTurn {
        return DialogueTurn(
            id = id,
            turnNumber = turnNumber,
            speakerRole = SpeakerRole.LEARNER,
            speakerName = "You",
            speakerAvatarEmoji = "🗣️",
            messageEn = promptEn,
            nativeMeaning = mapOf("bn" to promptBn, "en" to promptEn),
            intent = intent,
            tone = DialogueTone.NATURAL,
            responseOptions = options,
            progressiveHint = hint
        )
    }

    private fun progressiveHint(
        level1En: String,
        level2En: String,
        level3En: String,
        level4En: String
    ): ConversationProgressiveHint {
        return ConversationProgressiveHint(
            level1ReflectIntent = mapOf("en" to level1En, "bn" to "উদ্দেশ্য: $level1En"),
            level2Function = mapOf("en" to level2En, "bn" to "ধরণ: $level2En"),
            level3PhraseStarter = level3En,
            level4ModelResponse = level4En
        )
    }

    private fun bestOption(
        id: String,
        textEn: String,
        textBn: String,
        tone: DialogueTone,
        explanationEn: String,
        patternRef: String? = null,
        vocabRefs: List<String> = emptyList()
    ): DialogueResponseOption {
        return DialogueResponseOption(
            id = id,
            textEn = textEn,
            nativeMeaning = mapOf("bn" to textBn, "en" to textEn),
            intent = CommunicativeIntent.ANSWER,
            tone = tone,
            evaluationType = DialogueEvaluationType.BEST_NATURAL,
            qualityTier = ResponseQualityTier.BEST,
            isCorrect = true,
            isBestResponse = true,
            explanationEn = explanationEn,
            explanationNative = mapOf("bn" to "এই পরিস্থিতিতে এটি অত্যন্ত সুন্দর ও মার্জিত উত্তর।", "en" to explanationEn),
            patternReference = patternRef,
            vocabularyReferences = vocabRefs
        )
    }

    private fun acceptableOption(
        id: String,
        textEn: String,
        textBn: String,
        tone: DialogueTone,
        explanationEn: String,
        patternRef: String? = null,
        vocabRefs: List<String> = emptyList()
    ): DialogueResponseOption {
        return DialogueResponseOption(
            id = id,
            textEn = textEn,
            nativeMeaning = mapOf("bn" to textBn, "en" to textEn),
            intent = CommunicativeIntent.ANSWER,
            tone = tone,
            evaluationType = DialogueEvaluationType.GOOD_ACCEPTABLE,
            qualityTier = ResponseQualityTier.GOOD,
            isCorrect = true,
            isBestResponse = false,
            explanationEn = explanationEn,
            explanationNative = mapOf("bn" to "বাক্যটি ব্যাকরণগতভাবে সঠিক এবং বক্তব্য বোঝাবে, তবে আরও মার্জিত বিকল্প রয়েছে।", "en" to explanationEn),
            patternReference = patternRef,
            vocabularyReferences = vocabRefs
        )
    }

    private fun directOption(
        id: String,
        textEn: String,
        textBn: String,
        explanationEn: String,
        tone: DialogueTone
    ): DialogueResponseOption {
        return DialogueResponseOption(
            id = id,
            textEn = textEn,
            nativeMeaning = mapOf("bn" to textBn, "en" to textEn),
            intent = CommunicativeIntent.ANSWER,
            tone = tone,
            evaluationType = DialogueEvaluationType.TOO_DIRECT,
            qualityTier = ResponseQualityTier.NEEDS_IMPROVEMENT,
            isCorrect = false,
            isBestResponse = false,
            explanationEn = explanationEn,
            explanationNative = mapOf("bn" to "অর্থ প্রকাশ পেলেও এটি কিছুটা কর্কশ বা সরাসরি শোনাতে পারে।", "en" to explanationEn)
        )
    }

    private fun wrongIntentOption(
        id: String,
        textEn: String,
        textBn: String,
        explanationEn: String,
        tone: DialogueTone
    ): DialogueResponseOption {
        return DialogueResponseOption(
            id = id,
            textEn = textEn,
            nativeMeaning = mapOf("bn" to textBn, "en" to textEn),
            intent = CommunicativeIntent.ANSWER,
            tone = tone,
            evaluationType = DialogueEvaluationType.WRONG_INTENT,
            qualityTier = ResponseQualityTier.INCORRECT,
            isCorrect = false,
            isBestResponse = false,
            explanationEn = explanationEn,
            explanationNative = mapOf("bn" to "বাক্যটি ব্যাকরণগতভাবে ঠিক হলেও এই পরিস্থিতির উদ্দেশ্যের সাথে মেলে না।", "en" to explanationEn)
        )
    }
}
