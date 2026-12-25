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
- Run sheet: last night's list — tomato/roast-pepper/basil relish (40 min),
  tahini ranch dressing (10 min), coconut rice pudding (30 min), and baked
  pears with cinnamon (35 min, oven)

See `MainActivity.kt` (Christmas Lunch UI) and `TodayPlan.kt` (run-sheet
tasks). The diagnostic collectors (`DiagnosticEngine.kt`,
`CapabilityManager.kt`) remain in the codebase but are not shown in the
Christmas Lunch app.
