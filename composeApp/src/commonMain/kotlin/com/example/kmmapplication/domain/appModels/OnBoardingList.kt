package com.example.kmmapplication.domain.appModels

data class OnBoardingList(
    val listName: String,
    val question: String,
    val questionDesc: String,
    val options: List<String>,
    val isMultiOptionEnable: Boolean = false
)

fun getOnBoardingList(skipPregnantItem: Boolean = true): List<OnBoardingList> {
    return listOfNotNull(
        OnBoardingList(
            listName = "gender",
            question = "What is your gender?",
            questionDesc = "Let's personalize your skincare journey from the\nstart; we’ll get to know one another!",
            options = listOf("Male", "Female", "Other")
        ),
        OnBoardingList(
            listName = "isPregnant",
            question = "Are you pregnant or nursing?",
            questionDesc = "Pregnancy can change your skin, we’ll adapt\naccordingly.",
            options = listOf("Yes", "No")
        ).takeIf { skipPregnantItem },
        OnBoardingList(
            listName = "ageBracket",
            question = "Select your age bracket?",
            questionDesc = "Skin changes with time - we’ll adapt to your\nneeds.",
            options = listOf("Under 20", "20s", "30s", "40s", "50s")
        ),
        OnBoardingList(
            listName = "ethnicity",
            question = "What is your ethnicity?",
            questionDesc = "Different skin types have unique attributes-we’ve\ngot you covered no matter what.",
            options = listOf(
                "East Asian",
                "South Asian",
                "Black / African Descent",
                "Latino / Hispanic",
                "Middle Eastern / North African",
                "White / Caucasian",
                "Prefer not to say",
                "Other"
            ),
            isMultiOptionEnable = true
        ),
        OnBoardingList(
            listName = "skinConcerns",
            question = "What are your skin concerns?",
            questionDesc = "Focus on what matters most to you, we'll build on\nas you progress over time. Not sure, I just want better skin",
            options = listOf(
                "Acne",
                "Wrinkles & fine lines",
                "Dry, flaky skin",
                "Greasy, oily skin",
                "Enlarged pores",
                "Redness, irritation, and sensitivity",
                "Dark spots/hyperpigmentation",
                "Sagging & Aging",
                "Scarring",
                "Uneven skin tone"
            ),
            isMultiOptionEnable = true
        ),
        OnBoardingList(
            listName = "skinSensitivity",
            question = "How sensitive is your skin?",
            questionDesc = "We do our best to match products to your sensitivity\nlevel - don't want any surprise!",
            options = listOf("Very sensitive", "Somewhat sensitive", "Not sensitive", "Not sure")
        ),
        OnBoardingList(
            listName = "sunExposure",
            question = "How much sun exposure do you get?",
            questionDesc = "We love sunny days too, but it's important to protect\nyour skin.",
            options = listOf(
                "Rarely (0-1 hours a day)",
                "Somewhat (2-3 hours a day)",
                "Often (3+ hours a day)",
                "Not sure"
            )
        ),
        OnBoardingList(
            listName = "routinePreference",
            question = "Routine preference",
            questionDesc = "If you had to pick one, how would you describe your\nideal skincare routine?",
            options = listOf(
                "Common products",
                "All Natural only",
                "Medical grade products",
                "I don't know",
                "Other"
            ),
        ),
        OnBoardingList(
            listName = "ingredientsToAvoid",
            question = "Which ingredients do you want to avoid?",
            questionDesc = "We'll help you steer clear of these in your routine\nand recommend accordingly.",
            options = listOf(
                "Not sure",
                "Parabens",
                "Synthetic fragrances",
                "Sulphates (SLS & SLES)",
                "Phthalates",
                "Formaldehyde",
                "Retinol (during pregnancy)",
                "Oxybenzone",
                "Triclosan",
                "Hydroquinone",
                "Talc",
                "Alcohol-based ingredients",
                "Other"
            ),
            isMultiOptionEnable = true
        ),
        OnBoardingList(
            listName = "effortLevel",
            question = "How much effort do you want to put in?",
            questionDesc = "Think about how much time you want to spend on\nyour routine, ideally.",
            options = listOf(
                "Minimalist (1-3 steps, quick and easy)",
                "Moderate (3-5 steps, reasonable effort)",
                "Enthusiast (5+ steps, reasonable routine)",
                "Not sure - decide for me"
            )
        ),
        OnBoardingList(
            listName = "benefitsDesired",
            question = "What benefits are you looking for?",
            questionDesc = "Imagine your perfect skincare routine",
            options = listOf(
                "Anti-aging",
                "Brightening",
                "Hydration",
                "Oil control",
                "Acne prevention",
                "Even skin tone",
                "Pore minimizing",
                "Soothing",
                "Other"
            ),
            isMultiOptionEnable = true
        )
    )
}


val skinTodayOnboardingData = listOf(
    OnBoardingList(
        listName = "skinTodayConcerns",
        question = "What concerns do you notice?",
        questionDesc = "Select all that apply",
        options = listOf(
            "Acne",
            "Aging",
            "Blackheads",
            "Dark circles",
            "Dark spots",
            "Dryness",
            "Inflammation",
            "Large pores",
            "Oiliness",
            "Redness",
            "Rough texture",
            "Sensitivity",
            "Uneven tone"
        ),
        isMultiOptionEnable = true
    ),
    OnBoardingList(
        listName = "skinTodaySensitivity",
        question = "How sensitive does your skin feel?",
        questionDesc = "Select one",
        options = listOf(
            "Not sensitive",
            "Slightly sensitive",
            "Moderately sensitive",
            "Very sensitive"
        ),

        ),
    OnBoardingList(
        listName = "skinTodayTiredness",
        question = "How tired are you feeling?",
        questionDesc = "Select one",
        options = listOf(
            "Well rested",
            "Slightly tired",
            "Moderately tired",
            "Very tired"
        ),

        ),
    OnBoardingList(
        listName = "skinTodayStressLevel",
        question = "What’s your stress level?",
        questionDesc = "Select one",
        options = listOf(
            "Calm",
            "Slightly stressed",
            "Moderately stressed",
            "Very stressed"
        ),

        )
)


