package com.example.esy_learnenglishsmarter.features.home.presentation.model

data class RecommendedVideo(
    val id: String,
    val videoId: String,
    val title: String,
    val thumbnailUrl: String = "https://i.ytimg.com/vi/$videoId/hqdefault.jpg",
    val description: String = "In this English lesson, we will focus on improving your pronunciation, vocabulary, and grammar. This interactive session is designed to help you become more fluent and confident in everyday conversations. Watch the video, practice along, and take notes!"
)

val RecommendedVideosList = listOf(
    RecommendedVideo(
        id = "1",
        videoId = "F41zOSj7XzQ",
        title = "Speak English Fluently - 5 Steps",
        description = "Learn the 5 critical steps to improve your English fluency and speak confidently in any conversation."
    ),
    RecommendedVideo(
        id = "2",
        videoId = "JnuZq9fUSgg",
        title = "100 Daily Questions Native Speakers Ask",
        description = "Master 100 common English questions used every day by native speakers, along with natural response patterns for real-world interactions."
    ),
    RecommendedVideo(
        id = "3",
        videoId = "Z3gr0s7B10Y",
        title = "Essential English Grammar in Use",
        description = "Build a solid foundation in core English grammar rules, sentence structures, and key verb tenses for clearer communication."
    ),
    RecommendedVideo(
        id = "4",
        videoId = "aCCsUhprP5E",
        title = "Speak English Fluently & Confidently",
        description = "Discover practical techniques to overcome speaking anxiety, improve pronunciation flow, and express your thoughts with confidence."
    ),
    RecommendedVideo(
        id = "5",
        videoId = "U3TydMwR0Js",
        title = "Stop Translating & Think in English",
        description = "Train your mind to think directly in English without translating from your native language, boosting your speaking speed and fluency."
    ),
    RecommendedVideo(
        id = "6",
        videoId = "cgAQRLHhsCQ",
        title = "Don't Say 'I'm Fine'! 20 Better Phrases",
        description = "Upgrade your daily greetings with 20 natural English alternatives to \"I'm fine\" for casual, professional, and friendly conversations."
    ),
    RecommendedVideo(
        id = "7",
        videoId = "gjD_0jjA8ks",
        title = "Master English Idioms & Phrasal Verbs",
        description = "Learn essential phrasal verbs and expressions used by native speakers to make your English sound more natural and expressive."
    ),
    RecommendedVideo(
        id = "8",
        videoId = "4Rm6DKPDpHI",
        title = "Everyday English Conversation Practice",
        description = "Practice listening and speaking along with realistic everyday dialogues covering shopping, dining, and social situations."
    ),
    RecommendedVideo(
        id = "9",
        videoId = "4bO7DA6mB0I",
        title = "50 Daily Phrases Native Speakers Use",
        description = "Learn 50 essential phrases for daily life, workplace communication, expressing sympathy, and politely ending conversations."
    ),
    RecommendedVideo(
        id = "10",
        videoId = "ZvRwwpUzdw",
        title = "Why Your English Sounds Like a Textbook",
        description = "Discover why textbook English sounds rigid, and learn how native reductions, connected speech, and register choices make you sound natural."
    ),
    RecommendedVideo(
        id = "11",
        videoId = "dlUGxzEQ2QM",
        title = "Master English Pronunciation & Intonation",
        description = "Improve your accent, word stress, and sentence rhythm to speak English clearly and be understood effortlessly."
    ),
    RecommendedVideo(
        id = "12",
        videoId = "WHHkJPfNW_Y",
        title = "English at Hotel Check-in",
        description = "Learn key vocabulary, polite requests, and realistic dialogues for smooth hotel check-ins, reservations, and customer service."
    ),
    RecommendedVideo(
        id = "13",
        videoId = "xhqiqJXuIlU",
        title = "English at the Pharmacy",
        description = "Practice medical terms, asking for medicine, explaining symptoms, and understanding dosage instructions at an English pharmacy."
    ),
    RecommendedVideo(
        id = "14",
        videoId = "4TnZ5-O4Jfg",
        title = "Speaking English Over the Phone",
        description = "Master phone etiquette, clarifying misheard information, leaving voicemails, and taking messages professionally in English."
    ),
    RecommendedVideo(
        id = "15",
        videoId = "IxRtZKLB_SA",
        title = "Why Do We Dream? English Podcast",
        description = "Sharpen your intermediate listening skills while exploring the science of sleep, brain activity, and theories behind dreaming."
    ),
    RecommendedVideo(
        id = "16",
        videoId = "HXL2WVLXsaQ",
        title = "English at the Coffee Shop",
        description = "Learn coffee ordering terms, customization requests, payment phrases, and casual café conversation in English."
    ),
    RecommendedVideo(
        id = "17",
        videoId = "XY6AIFtHT4g",
        title = "Job Interview English Masterclass",
        description = "Prepare for job interviews with self-introduction templates, professional vocabulary, answers to common questions, and etiquette."
    ),
    RecommendedVideo(
        id = "18",
        videoId = "noG9jugzSkE",
        title = "English at the Bank",
        description = "Understand essential financial terms, opening accounts, transferring funds, and interacting with bank tellers in English."
    ),
    RecommendedVideo(
        id = "19",
        videoId = "EKGKqWlFhIg",
        title = "English at the Airport & Immigration",
        description = "Navigate airport check-in, security checks, customs, and immigration officer questions with confidence."
    ),
    RecommendedVideo(
        id = "20",
        videoId = "n0TfS6pcgWA",
        title = "Doctor & Patient Conversation",
        description = "Learn how to describe illness, discuss symptoms, understand medical advice, and talk to doctors in English."
    ),
    RecommendedVideo(
        id = "21",
        videoId = "hSK0bETbAdQ",
        title = "Can AI Actually Be Your Friend?",
        description = "Practice advanced English listening while discussing human-AI relationships, technology, emotional intelligence, and ethics."
    ),
    RecommendedVideo(
        id = "22",
        videoId = "RNixn3Ojc4I",
        title = "How Food Secretly Rewires Your Brain",
        description = "Expand your vocabulary with a 10-minute English podcast on food engineering, neuroscience, and healthy living."
    ),
    RecommendedVideo(
        id = "23",
        videoId = "2KAJ46Ifq60",
        title = "English Vocabulary for Effective Communication",
        description = "Learn powerful adjectives, action verbs, and connecting words to articulate your ideas clearly in academic and work environments."
    ),
    RecommendedVideo(
        id = "24",
        videoId = "Rp_ctn8-vSM",
        title = "Why Happiness Fades | Science of Satisfaction",
        description = "Enhance your English comprehension through an engaging exploration of human psychology, neuroscience, and emotional well-being."
    ),
    RecommendedVideo(
        id = "25",
        videoId = "2J0KZsLUROU",
        title = "Why Intelligent People Observe More",
        description = "Explore communication psychology, active listening, and body language while developing your English vocabulary."
    ),
    RecommendedVideo(
        id = "26",
        videoId = "HwTO4vd9wSg",
        title = "The Dark Side of Virtual Reality",
        description = "Engage with tech-focused English listening practice covering virtual reality, privacy, biometrics, and future technology trends."
    )
)
