package com.ianwest.rdis

/**
 * The full Christmas Grazing Lunch menu for 10 — all 18 dishes from
 * the "Christmas Grazing Lunch — For 10" presentation, in slide
 * order, with their ingredients and notes.
 *
 * Two entries (relish and pears) also carry the air-fryer method
 * added to today's run sheet.
 */

data class RecipeEntry(
    val title: String,
    val ingredients: String,
    val note: String
)

val allRecipes: List<RecipeEntry> = listOf(
    RecipeEntry(
        title = "Lemon–herb white bean dip",
        ingredients = "White beans, lemon, garlic, olive oil, parsley",
        note = "Served with soft vegetable batons, lettuce cups, and plain rice cakes or 100%-rice crackers"
    ),
    RecipeEntry(
        title = "Rosemary roasted almonds and pumpkin seeds",
        ingredients = "Almonds, pumpkin seeds, rosemary, olive oil, sea salt",
        note = "Finely chopped for easy chewing"
    ),
    RecipeEntry(
        title = "Chilled fennel, cucumber & avocado salad",
        ingredients = "Baby leaves, fennel, cucumber, avocado, radish, dill, toasted sunflower seeds",
        note = "Dressed with lemon juice, extra-virgin olive oil, black pepper, sea salt"
    ),
    RecipeEntry(
        title = "Rosemary, lemon & garlic roast chicken",
        ingredients = "10 boneless chicken thighs or supremes (~180 g each); rosemary, lemon, garlic, olive oil",
        note = "No sugar glaze, no wine, no charred edges"
    ),
    RecipeEntry(
        title = "Lemon & parsley pan gravy",
        ingredients = "Homemade chicken stock, lemon, parsley; thickened with cornflour (Maizena)",
        note = "No flour, yeast extract, wine or cream"
    ),
    RecipeEntry(
        title = "Olive oil & rosemary roast baby potatoes",
        ingredients = "Baby potatoes (1.5 kg), olive oil, rosemary, sea salt",
        note = "No butter, no duck fat"
    ),
    RecipeEntry(
        title = "Brown rice & lentil pilaf",
        ingredients = "Brown rice (400 g), lentils (200 g); herbs, lemon zest, spring onion",
        note = "Cooked in homemade vegetable stock"
    ),
    RecipeEntry(
        title = "Silky cauliflower purée",
        ingredients = "Cauliflower (2 heads), garlic, olive oil, nutmeg",
        note = "Blended until creamy. No cream, butter or cheese"
    ),
    RecipeEntry(
        title = "Roasted green beans, baby carrots & courgettes",
        ingredients = "Green beans, baby carrots, courgettes (400 g each); thyme, lemon",
        note = "Cooked until tender rather than al dente"
    ),
    RecipeEntry(
        title = "Mushroom, leek & celery \"stuffing\" bake",
        ingredients = "Mushrooms (400 g), leeks (3), celery (1 head)",
        note = "Bound with rice, baked in its own dish. No bread, yeast, sausage, bacon or suet"
    ),
    RecipeEntry(
        title = "Fresh tomato, roast pepper & basil relish",
        ingredients = "Tomatoes (600 g), red peppers (3), basil (1 bunch); olive oil, black pepper",
        note = "Sugar-free, vinegar-free. Air fryer: peppers at 200°C for 10–12 min, steam 10 min, peel and chop (see Run sheet)"
    ),
    RecipeEntry(
        title = "Slow-poached beef/ox tongue",
        ingredients = "Beef/ox tongue (~1.5 kg), bay leaves, peppercorns, onion, celery",
        note = "Simmered ~4 hours, sliced paper-thin. Separate platter with own utensils — for 3 guests"
    ),
    RecipeEntry(
        title = "Parsley, lemon & olive oil salsa",
        ingredients = "Fresh parsley, lemon zest, garlic, olive oil",
        note = "No vinegar, no mustard, no brined capers"
    ),
    RecipeEntry(
        title = "Smoked gammon",
        ingredients = "Cured/processed pork",
        note = "Separate labelled platter with own board, knife and tongs. Not for Host A or Guest B. Quantity and preparation to be supplied"
    ),
    RecipeEntry(
        title = "Homemade ice-cream bombe",
        ingredients = "Heavy whipping cream, sweetened condensed milk; fruit mince, chopped pecans, glacé cherries",
        note = "Dietary clearance pending"
    ),
    RecipeEntry(
        title = "Cinnamon-baked pears with finely chopped toasted pecans",
        ingredients = "Pears (10 small), cinnamon, pecans (finely chopped)",
        note = "Baked until very soft — now in the air fryer at 180°C for 12–15 min, +5 min if needed (see Run sheet). Sweetened only by the fruit itself"
    ),
    RecipeEntry(
        title = "Coconut rice pudding",
        ingredients = "Rice, coconut milk, cinnamon, vanilla pod",
        note = "Berries, toasted coconut. Host A clearance pending"
    ),
    RecipeEntry(
        title = "Christmas pudding made without brandy or rum",
        ingredients = "Fruit pudding moistened with rooibos or orange juice",
        note = "Suet-free (butter-based). Served with custard"
    )
)
