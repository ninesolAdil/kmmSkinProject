package com.example.kmmapplication.domain.appModels

import com.example.kmmapplication.data.remote.model.productReport.ProductRecommendation


fun generateProductDetail(foundProduct: ProductRecommendation): String =
    "product_id:${foundProduct.productId}," +
            "product_description:${foundProduct.productDescription}," +
            "product_attributes:${foundProduct.productAttributes.toString()}"


fun medicalDermatologicalHistoryModel(answers: Map<String, List<String>>): String {
    val result = mutableListOf<String>()

    answers.forEach { (key, values) ->
        values.forEach { value ->
            val formatted = when (key) {
                "gender" -> formatGenderResponse(value)
                "pregnancy" -> formatPregnancyResponse(value)
                "ageBracket" -> formatAgeBracketResponse(value)
                "ethnicity" -> formatEthnicityResponse(value)
                "skinConcerns" -> formatSkinConcernsResponse(value)
                "skinSensitivity" -> formatSkinSensitivityResponse(value)
                "sunExposure" -> formatSunExposureResponse(value)
                "routinePreference" -> formatRoutinePreferenceResponse(value)
                "ingredientsToAvoid" -> formatIngredientsToAvoidResponse(value)
                "effortLevel" -> formatEffortLevelResponse(value)
                "benefitsDesired" -> formatBenefitsDesiredResponse(value)
                "skinTodayConcerns" -> formatSkinTodayConcernsResponse(value)
                "skinTodaySensitivity" -> formatSkinTodaySensitivityResponse(value)
                "skinTodayTiredness" -> formatSkinTodayTirednessResponse(value)
                "skinTodayStressLevel" -> formatSkinTodayStressLevelResponse(value)
//                "selfie" -> "I uploaded a selfie: $value"
                else -> if (key!="selfie") "$key: $value" else ""
            }
            result.add(formatted)
        }
    }

    return result.joinToString(".")
}

private fun formatGenderResponse(gender: String): String {
    return when (gender.lowercase()) {
        "male" -> "I am male."
        "female" -> "I am female."
        "other" -> "I identify as other."
        else -> "I am ${gender.lowercase()}."
    }
}

private fun formatPregnancyResponse(status: String): String {
    return when (status.lowercase()) {
        "yes" -> "Yes, I am currently pregnant or nursing."
        "no" -> "No, I am not pregnant or nursing."
        else -> "I'm not sure if I am pregnant or nursing."
    }
}

private fun formatAgeBracketResponse(ageBracket: String): String {
    return when (ageBracket) {
        "Under 20" -> "I am under 20 years old."
        "20s" -> "I am in my 20s."
        "30s" -> "I am in my 30s."
        "40s" -> "I am in my 40s."
        "50s" -> "I am in my 50s or older."
        else -> "I am in the $ageBracket age bracket."
    }
}

private fun formatEthnicityResponse(ethnicity: String): String {
    return when (ethnicity) {
        "East Asian" -> "I identify as East Asian."
        "South Asian" -> "I identify as South Asian."
        "Black / African Descent" -> "I identify as Black/African Descent."
        "Middle Eastern / North African" -> "I identify as Middle Eastern/North African."
        "Latino / Hispanic" -> "I identify as Latino/Hispanic."
        "White / Caucasian" -> "I identify as White/Caucasian."
        "Prefer not to say" -> "I prefer not to say my ethnicity."
        "Other" -> "I identify as other ethnicity."
        else -> "I identify as $ethnicity."
    }
}

private fun formatSkinConcernsResponse(concern: String): String {
    return when (concern) {
        "Not sure, I just want better skin" -> "I'm not sure about my specific concerns, I just want better skin overall."
        "Acne" -> "I have acne concerns."
        "Wrinkles & fine lines" -> "I have wrinkles and fine lines."
        "Dry, flaky skin" -> "I have dry, flaky skin."
        "Greasy, oily skin" -> "I have greasy, oily skin."
        "Enlarged pores" -> "I have enlarged pores."
        "Redness, irritation and sensitivity" -> "I have redness, irritation and sensitivity."
        "Dark spots/hyperpigmentation" -> "I have dark spots and hyperpigmentation."
        "Sagging & Ageing" -> "I have sagging and aging concerns."
        "Scarring" -> "I have scarring concerns."
        "Uneven skin tone" -> "I have uneven skin tone."
        else -> "I have ${concern.lowercase()} concerns."
    }
}

private fun formatSkinSensitivityResponse(sensitivity: String): String {
    return when (sensitivity) {
        "Very sensitive" -> "My skin is very sensitive."
        "Somewhat sensitive" -> "My skin is somewhat sensitive."
        "Not sensitive" -> "My skin is not sensitive."
        "Not sure" -> "I'm not sure about my skin sensitivity level."
        else -> "My skin sensitivity is ${sensitivity.lowercase()}."
    }
}

private fun formatSunExposureResponse(exposure: String): String {
    return when (exposure) {
        "Rarely (0-1 hours a day)" -> "I rarely get sun exposure, typically 0-1 hours per day."
        "Somewhat (2-3 hours a day)" -> "I get moderate sun exposure, typically 2-3 hours per day."
        "Often (3+ hours a day)" -> "I get frequent sun exposure, typically 3 or more hours per day."
        "Not sure" -> "I'm not sure how much sun exposure I get daily."
        else -> "My sun exposure level is ${exposure.lowercase()}."
    }
}

private fun formatRoutinePreferenceResponse(preference: String): String {
    return when (preference) {
        "Common products" -> "I prefer common skincare products."
        "All natural only" -> "I prefer all-natural products only."
        "Medical-grade products" -> "I prefer medical-grade skincare products."
        "I don't know" -> "I don't know my routine preference yet."
        else -> "My routine preference is ${preference.lowercase()}."
    }
}

private fun generateRoutineDescription(preference: String): String {
    return when (preference) {
        "Common products" -> "I prefer a straightforward routine using widely available, well-tested skincare products."
        "All natural only" -> "I prefer a gentle routine with natural ingredients and minimal synthetic chemicals."
        "Medical-grade products" -> "I prefer a clinical approach using medical-grade products with proven active ingredients."
        "I don't know" -> "I'm open to exploring different types of skincare products to find what works best for me."
        else -> "I prefer a personalized routine that matches my specific skincare philosophy and needs."
    }
}

private fun formatIngredientsToAvoidResponse(ingredient: String): String {
    return when (ingredient) {
        "Not sure" -> "I'm not sure which ingredients I want to avoid."
        "Parabens" -> "I want to avoid parabens in my skincare products."
        "Synthetic fragrances" -> "I want to avoid synthetic fragrances in my skincare products."
        "Sulphates (SLS & SLES)" -> "I want to avoid sulphates like SLS and SLES in my skincare products."
        "Phthalates" -> "I want to avoid phthalates in my skincare products."
        "Formaldehyde" -> "I want to avoid formaldehyde in my skincare products."
        "Retinol (during pregnancy)" -> "I want to avoid retinol during pregnancy in my skincare products."
        "Oxybenzone" -> "I want to avoid oxybenzone in my skincare products."
        "Triclosan" -> "I want to avoid triclosan in my skincare products."
        "Hydroquinone" -> "I want to avoid hydroquinone in my skincare products."
        "Talc" -> "I want to avoid talc in my skincare products."
        "Alcohol-based ingredients" -> "I want to avoid alcohol-based ingredients in my skincare products."
        else -> "I want to avoid ${ingredient.lowercase()} in my skincare products."
    }
}

private fun formatEffortLevelResponse(effort: String): String {
    return when (effort) {
        "Minimalist (1-3 steps, quick and easy)" -> "I prefer a minimalist routine with 1-3 steps that is quick and easy."
        "Moderate (3-5 steps, reasonable effort)" -> "I prefer a moderate routine with 3-5 steps requiring reasonable effort."
        "Enthusiast (5+ steps, reasonable routine)" -> "I enjoy a detailed routine with 5 or more steps and don't mind the extra effort."
        "Not sure - decide for me" -> "I'm not sure about my effort preference, please decide the best routine length for me."
        else -> "My preferred effort level for skincare is ${effort.lowercase()}."
    }
}

private fun formatBenefitsDesiredResponse(benefit: String): String {
    return when (benefit) {
        "Anti-aging" -> "I want anti-aging benefits from my skincare routine."
        "Brightening" -> "I want skin brightening benefits from my skincare routine."
        "Hydration" -> "I want better hydration from my skincare routine."
        "Oil control" -> "I want oil control benefits from my skincare routine."
        "Acne prevention" -> "I want acne prevention from my skincare routine."
        "Even skin tone" -> "I want to achieve an even skin tone from my skincare routine."
        "Pore minimizing" -> "I want to minimize my pores through my skincare routine."
        "Soothing" -> "I want soothing and calming effects from my skincare routine."
        else -> "I want ${benefit.lowercase()} benefits from my skincare routine."
    }
}

private fun formatSkinTodayConcernsResponse(concern: String): String {
    return "Today my skin shows ${concern.lowercase()} concerns."
}

private fun formatSkinTodaySensitivityResponse(sensitivity: String): String {
    return when (sensitivity.lowercase()) {
        "very sensitive" -> "Today my skin feels very sensitive."
        "somewhat sensitive" -> "Today my skin feels somewhat sensitive."
        "not sensitive" -> "Today my skin feels not sensitive."
        else -> "Today my skin sensitivity level is ${sensitivity.lowercase()}."
    }
}

private fun formatSkinTodayTirednessResponse(tiredness: String): String {
    return when (tiredness.lowercase()) {
        "very tired" -> "Today my skin looks very tired."
        "slightly tired" -> "Today my skin looks slightly tired."
        "not tired" -> "Today my skin looks fresh and not tired."
        "refreshed" -> "Today my skin looks refreshed and energized."
        else -> "Today my skin tiredness level is ${tiredness.lowercase()}."
    }
}

private fun formatSkinTodayStressLevelResponse(stressLevel: String): String {
    return when (stressLevel.lowercase()) {
        "stressed" -> "Today my skin feels stressed and reactive."
        "somewhat stressed" -> "Today my skin feels somewhat stressed."
        "calm" -> "Today my skin feels calm and balanced."
        "very calm" -> "Today my skin feels very calm and peaceful."
        else -> "Today my skin stress level is ${stressLevel.lowercase()}."
    }
}


