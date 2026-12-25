package com.ianwest.rdis

/**
 * Last night's Christmas lunch list, restored as it was before this
 * morning's changes (air-fryer timings, re-sequencing into phases, and
 * the coconut ice-cream addition).
 *
 * Titles, durations, categories and order match the list as it was:
 * relish first, then tahini ranch, coconut rice pudding, and pears
 * baked in the oven.
 */

data class PlanTask(
    val id: String,
    val title: String,
    val durationMinutes: Int,
    val category: String
)

object TodayPlan {

    val tasks: List<PlanTask> = listOf(
        PlanTask(
            id = "tomato_roast_pepper_relish",
            title = "Tomato, roast pepper & basil relish",
            durationMinutes = 40,
            category = "HANDS-ON · COUNTER"
        ),
        PlanTask(
            id = "tahini_ranch_dressing",
            title = "Make tahini ranch dressing (tahini, lemon, herbs) — keep chilled",
            durationMinutes = 10,
            category = "HANDS-ON · COUNTER"
        ),
        PlanTask(
            id = "coconut_rice_pudding",
            title = "Coconut rice pudding — simmer rice in coconut milk, cool",
            durationMinutes = 30,
            category = "HANDS-ON · STOVETOP"
        ),
        PlanTask(
            id = "baked_pears_cinnamon",
            title = "Bake pears with cinnamon until very soft",
            durationMinutes = 35,
            category = "UNATTENDED · OVEN"
        )
    )
}
