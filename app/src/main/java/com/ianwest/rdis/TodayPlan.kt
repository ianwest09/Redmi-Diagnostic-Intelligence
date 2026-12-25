package com.ianwest.rdis

/**
 * Christmas lunch run sheet — the four tasks from the uploaded
 * last-night screenshot, restored in their original order and with
 * their original titles, with air-fryer methods added:
 *
 * 1. Tomato, roast pepper & basil relish — peppers now roasted in
 *    the air fryer (200C, 10-12 min + 10 min steaming), so the
 *    hands-on time drops from 40 to 25 minutes.
 * 2. Tahini ranch dressing — unchanged, no cooking needed.
 * 3. Coconut rice pudding — unchanged on the stovetop; an air
 *    fryer cannot simmer in liquid.
 * 4. Bake pears with cinnamon — now in the air fryer at 180C
 *    (about 20 minutes total) instead of a 35-minute oven bake.
 */

data class PlanTask(
    val id: String,
    val title: String,
    val durationMinutes: Int,
    val category: String,
    val detail: String = ""
)

object TodayPlan {

    val tasks: List<PlanTask> = listOf(
        PlanTask(
            id = "tomato_roast_pepper_relish",
            title = "Tomato, roast pepper & basil relish",
            durationMinutes = 25,
            category = "HANDS-ON · COUNTER + AIR FRYER",
            detail = "Air fryer peppers: halve, remove seeds/stalks, skin-side up at 200°C for 10–12 min until blistered. Steam covered 10 min, peel and chop. Tomato stays fresh; tear basil in last."
        ),
        PlanTask(
            id = "tahini_ranch_dressing",
            title = "Make tahini ranch dressing (tahini, lemon, herbs) — keep chilled",
            durationMinutes = 10,
            category = "HANDS-ON · COUNTER",
            detail = "No air fryer needed — whisk together and keep chilled."
        ),
        PlanTask(
            id = "coconut_rice_pudding",
            title = "Coconut rice pudding — simmer rice in coconut milk, cool",
            durationMinutes = 30,
            category = "HANDS-ON · STOVETOP",
            detail = "Stays on the stovetop — an air fryer won't simmer in liquid. Cool completely, then refrigerate."
        ),
        PlanTask(
            id = "baked_pears_cinnamon",
            title = "Bake pears with cinnamon until very soft",
            durationMinutes = 20,
            category = "UNATTENDED · AIR FRYER",
            detail = "Air fryer instead of oven: halve pears, cut-side up on parchment, sprinkle cinnamon. 180°C for 12–15 min, check with a skewer and give +5 min if needed until very soft. Rest 5 min."
        )
    )
}
