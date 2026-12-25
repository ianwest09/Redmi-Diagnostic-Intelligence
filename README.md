# Redmi-Diagnostic-Intelligence
Android diagnostic and system intelligence application for Redmi devices

## Christmas Lunch app

This repository also builds the standalone **Christmas Lunch** app
(package `za.co.portalfred.christmaslunch.debug`) — a separate app from
Redmi Diagnostic, recreated to match the last-night version:

- Home: Port Alfred · guest count stepper · "10 at the table · 87% priced",
  alcohol-free grazing table hero, stats (18 recipes · 46 shopping items ·
  R1,896.84 estimated cost), and The Menu (On arrival: lemon–herb white
  bean dip, rosemary roasted almonds & pumpkin seeds)
- Tabs: Home · Run sheet · Cook mode · Recipes · Shopping
- Recipes: the full menu — all 18 dishes from "Christmas Grazing Lunch —
  For 10" (lemon–herb white bean dip, rosemary roasted almonds & pumpkin
  seeds, chilled fennel/cucumber/avocado salad, roast chicken, lemon &
  parsley gravy, roast baby potatoes, brown rice & lentil pilaf,
  cauliflower purée, roasted green beans/carrots/courgettes, mushroom
  "stuffing" bake, tomato/pepper/basil relish, slow-poached tongue,
  parsley salsa, smoked gammon, ice-cream bombe, cinnamon pears,
  coconut rice pudding, and Christmas pudding), each with its
  ingredients and notes — see `ChristmasRecipes.kt`
- Run sheet: last night's restored list, with air-fryer methods added —
  tomato/roast-pepper/basil relish (25 min; peppers in the air fryer at
  200°C for 10–12 min, then steamed), tahini ranch dressing (10 min,
  counter, keep chilled), coconut rice pudding (30 min, stovetop), and
  baked pears with cinnamon (20 min in the air fryer at 180°C instead
  of the oven)

See `MainActivity.kt` (Christmas Lunch UI) and `TodayPlan.kt` (run-sheet
tasks). The diagnostic collectors (`DiagnosticEngine.kt`,
`CapabilityManager.kt`) remain in the codebase but are not shown in the
Christmas Lunch app.
