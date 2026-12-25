package com.ianwest.rdis

/**
 * Today's plan.
 *
 * These four Christmas lunch tasks were on yesterday's list and were not
 * done, so they have been moved to today. Timings and methods have been
 * updated for an air fryer where that helps (roast peppers and baked
 * pears); the coconut rice pudding still needs a stovetop because it
 * simmers in liquid.
 *
 * The coconut ice-cream is also still to do today. Its preparation is
 * done — the condensed coconut mixture is finished and the coconut milk
 * is chilled — so only assembling it and freezing it remain.
 *
 * Order matters, not just the list: the make-ahead items (pudding,
 * relish, ice-cream to freeze) are done in the morning so they can
 * cool/rest/freeze, and the fresh items (pears, tahini dressing) are
 * done just before lunch.
 */

enum class PlanPhase(val heading: String, val caption: String) {
    MORNING_MAKE_AHEAD(
        heading = "Morning — make ahead",
        caption = "Cooling and resting time included"
    ),
    JUST_BEFORE_LUNCH(
        heading = "Just before lunch",
        caption = "Fresh and warm, served straight away"
    )
}

data class PlanTask(
    val id: String,
    val title: String,
    /** Updated duration in minutes, badge shown in the list. */
    val durationMinutes: Int,
    /**
     * Badge text override for tasks whose elapsed time matters more than
     * the hands-on minutes (the ice-cream, which mostly waits in the
     * freezer). Falls back to "<durationMinutes> min" when null.
     */
    val durationLabel: String? = null,
    /** Duration on yesterday's list, kept for reference in the detail line. */
    val previousDurationMinutes: Int? = null,
    val category: String,
    val detail: String,
    val phase: PlanPhase
)

object TodayPlan {

    val tasks: List<PlanTask> = listOf(
        PlanTask(
            id = "coconut_rice_pudding",
            title = "Coconut rice pudding — simmer rice in coconut milk, cool",
            durationMinutes = 30,
            category = "HANDS-ON · STOVETOP",
            detail = "Do first: it needs to cool completely, then refrigerate. " +
                "Stays on the stovetop — an air fryer can't simmer in liquid.",
            phase = PlanPhase.MORNING_MAKE_AHEAD
        ),
        PlanTask(
            id = "tomato_roast_pepper_relish",
            title = "Tomato, roast pepper & basil relish",
            durationMinutes = 25,
            previousDurationMinutes = 40,
            category = "HANDS-ON · COUNTER + AIR FRYER",
            detail = "Peppers: 200°C, 10–12 min skin-side up until blistered; " +
                "steam covered 10 min, then peel and chop. Fresh tomato as planned, " +
                "basil torn in last. Rest chilled.",
            phase = PlanPhase.MORNING_MAKE_AHEAD
        ),
        PlanTask(
            id = "coconut_ice_cream",
            title = "Make coconut ice-cream (condensed coconut done, coconut milk chilled — not done yet)",
            durationMinutes = 15,
            durationLabel = "4+ hr",
            category = "FREEZER · ASSEMBLE + FREEZE",
            detail = "Still to do: assemble the ice-cream from the prepared condensed coconut " +
                "and the chilled coconut milk, then freeze until firm — at least 4–6 hours " +
                "to freeze (churn first if using a machine). Preparation is done; only " +
                "assembly and freezing remain.",
            phase = PlanPhase.MORNING_MAKE_AHEAD
        ),
        PlanTask(
            id = "baked_pears_cinnamon",
            title = "Bake pears with cinnamon until very soft",
            durationMinutes = 20,
            previousDurationMinutes = 35,
            category = "AIR FRYER · 180°C",
            detail = "Halved and cored, cut-side up on parchment with cinnamon. " +
                "Check with a skewer at 12–15 min; add 5 min if needed, then rest 5 min.",
            phase = PlanPhase.JUST_BEFORE_LUNCH
        ),
        PlanTask(
            id = "tahini_ranch_dressing",
            title = "Make tahini ranch dressing (tahini, lemon, herbs) — keep chilled",
            durationMinutes = 10,
            category = "HANDS-ON · COUNTER · KEEP CHILLED",
            detail = "Do last, just before serving, so the lemon and herbs stay fresh. " +
                "Straight into the fridge until needed.",
            phase = PlanPhase.JUST_BEFORE_LUNCH
        )
    )

    fun tasksFor(phase: PlanPhase): List<PlanTask> =
        tasks.filter { it.phase == phase }
}
