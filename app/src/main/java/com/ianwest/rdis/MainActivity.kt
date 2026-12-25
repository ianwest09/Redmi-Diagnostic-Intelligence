package com.ianwest.rdis

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cream = androidx.compose.ui.graphics.Color(0xFFFBF3E9)
private val CreamDark = androidx.compose.ui.graphics.Color(0xFFF6EBDD)
private val BrownDark = androidx.compose.ui.graphics.Color(0xFF3E1E0F)
private val BrownMid = androidx.compose.ui.graphics.Color(0xFF6B2E16)
private val Rust = androidx.compose.ui.graphics.Color(0xFFB23A22)
private val RustText = androidx.compose.ui.graphics.Color(0xFF9C3A22)
private val Gold = androidx.compose.ui.graphics.Color(0xFFD9A441)
private val Ink = androidx.compose.ui.graphics.Color(0xFF2B1B12)
private val Muted = androidx.compose.ui.graphics.Color(0xFF7A6A5E)
private val FaintDivider = androidx.compose.ui.graphics.Color(0xFFE3D5C3)

private enum class ChristmasTab(val label: String) {
    HOME("Home"),
    RUN_SHEET("Run sheet"),
    COOK_MODE("Cook mode"),
    RECIPES("Recipes"),
    SHOPPING("Shopping")
}

private data class MenuEntry(val title: String, val imageRes: Int)

private val onArrivalMenu = listOf(
    MenuEntry(
        title = "Lemon–herb white bean dip",
        imageRes = R.drawable.menu_lemon_herb_white_bean_dip
    ),
    MenuEntry(
        title = "Rosemary roasted almonds & pumpkin seeds",
        imageRes = R.drawable.menu_rosemary_almonds_pumpkin_seeds
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val lightBars = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = lightBars, navigationBarStyle = lightBars)
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Cream
                ) {
                    ChristmasLunchApp()
                }
            }
        }
    }
}

@Composable
private fun ChristmasLunchApp() {
    var guests by remember { mutableIntStateOf(10) }
    var selectedTab by remember { mutableStateOf(ChristmasTab.HOME) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .background(Cream)
        ) {
            item {
                ChristmasHeader(
                    guests = guests,
                    onGuestsChange = { guests = it },
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it },
                    onCopySummary = {
                        val clipboardManager =
                            context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        clipboardManager.setPrimaryClip(
                            ClipData.newPlainText(
                                "Christmas Lunch summary",
                                "Christmas Lunch — Port Alfred · $guests at the table · alcohol-free grazing table"
                            )
                        )
                    }
                )
            }

            when (selectedTab) {
                ChristmasTab.HOME -> {
                    item { HeroCard(guests = guests) }
                    item { StatsRow() }
                    item { MenuSectionHeading() }
                    item { CourseHeading("ON ARRIVAL") }
                    items(onArrivalMenu) { entry ->
                        MenuItemRow(entry = entry)
                        HorizontalDivider(
                            color = FaintDivider,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }

                ChristmasTab.RUN_SHEET -> {
                    item {
                        TabHeading(title = "Run sheet", subtitle = "Today")
                    }
                    items(TodayPlan.tasks) { task ->
                        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                            PlanTaskRow(task = task)
                        }
                        HorizontalDivider(
                            color = FaintDivider,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }

                ChristmasTab.COOK_MODE -> {
                    item {
                        TabHeading(
                            title = "Cook mode",
                            subtitle = "Choose a dish to cook"
                        )
                    }
                    itemsIndexed(TodayPlan.tasks) { index, task ->
                        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                            CookStepRow(step = index + 1, task = task)
                        }
                        HorizontalDivider(
                            color = FaintDivider,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }

                ChristmasTab.RECIPES -> {
                    item {
                        TabHeading(
                            title = "Recipes",
                            subtitle = "All 17 recipes · Christmas Grazing Lunch — For 10"
                        )
                    }
                    item { CourseHeading("THE FULL MENU — 17 RECIPES") }
                    itemsIndexed(allRecipes) { index, recipe ->
                        Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                            RecipeRow(number = index + 1, recipe = recipe)
                        }
                        HorizontalDivider(
                            color = FaintDivider,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }

                ChristmasTab.SHOPPING -> {
                    item {
                        TabHeading(
                            title = "Shopping",
                            subtitle = "46 shopping items · 87% priced"
                        )
                    }
                    item { ShoppingSummary() }
                    item { CourseHeading("KNOWN INGREDIENTS FROM THE MENU") }
                    items(knownIngredients) { ingredient ->
                        ShoppingIngredientRow(ingredient = ingredient)
                    }
                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }
            }
        }
    }
}

private val knownIngredients = listOf(
    "White beans, lemons & herbs",
    "Almonds, pumpkin seeds & rosemary",
    "Tomatoes, peppers & basil",
    "Tahini & lemon",
    "Coconut milk & rice",
    "Pears & cinnamon"
)

@Composable
private fun ChristmasHeader(
    guests: Int,
    onGuestsChange: (Int) -> Unit,
    selectedTab: ChristmasTab,
    onTabSelected: (ChristmasTab) -> Unit,
    onCopySummary: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    colors = listOf(BrownDark, BrownMid)
                )
            )
    ) {
        Column(modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "✦",
                    color = Gold,
                    fontFamily = FontFamily.Serif,
                    fontSize = 20.sp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Christmas Lunch",
                        color = androidx.compose.ui.graphics.Color.White,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Port Alfred · $guests at the table · alcohol-free",
                        color = Cream.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(androidx.compose.ui.graphics.Color.White.copy(alpha = 0.12f))
                        .border(
                            width = 1.dp,
                            color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(50)
                        )
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "−",
                        color = androidx.compose.ui.graphics.Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clickable { if (guests > 1) onGuestsChange(guests - 1) }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                    Text(
                        text = "$guests guests",
                        color = androidx.compose.ui.graphics.Color.White,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 6.dp)
                    )
                    Text(
                        text = "+",
                        color = androidx.compose.ui.graphics.Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clickable { onGuestsChange(guests + 1) }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(androidx.compose.ui.graphics.Color.White.copy(alpha = 0.12f))
                        .border(
                            width = 1.dp,
                            color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(50)
                        )
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = "$guests AT THE TABLE · 87% PRICED",
                        color = Cream,
                        style = MaterialTheme.typography.labelMedium,
                        letterSpacing = 1.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(androidx.compose.ui.graphics.Color.White.copy(alpha = 0.12f))
                        .border(
                            width = 1.dp,
                            color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.35f),
                            shape = CircleShape
                        )
                        .clickable { onCopySummary() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "⧉",
                        color = androidx.compose.ui.graphics.Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ChristmasTab.entries.forEach { tab ->
                val selected = tab == selectedTab
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (selected) Rust
                            else androidx.compose.ui.graphics.Color.Transparent
                        )
                        .clickable { onTabSelected(tab) }
                        .padding(horizontal = 18.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = tab.label,
                        color = if (selected) {
                            androidx.compose.ui.graphics.Color.White
                        } else {
                            Cream.copy(alpha = 0.75f)
                        },
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroCard(guests: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        androidx.compose.ui.graphics.Color(0xFF4A2410),
                        androidx.compose.ui.graphics.Color(0xFF8F3A18),
                        androidx.compose.ui.graphics.Color(0xFFA84A22)
                    )
                )
            )
            .padding(horizontal = 24.dp, vertical = 42.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "✦",
                color = Gold,
                fontFamily = FontFamily.Serif,
                fontSize = 28.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Christmas Lunch",
                color = androidx.compose.ui.graphics.Color.White,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Port Alfred · $guests at the table",
                color = Cream,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(androidx.compose.ui.graphics.Color.White.copy(alpha = 0.08f))
                    .border(
                        width = 1.dp,
                        color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(50)
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "ALCOHOL-FREE GRAZING TABLE",
                    color = Cream,
                    style = MaterialTheme.typography.labelMedium,
                    letterSpacing = 1.5.sp
                )
            }
        }
    }
}

@Composable
private fun StatsRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(CreamDark)
            .padding(vertical = 18.dp)
    ) {
        StatItem(value = "17", label = "RECIPES", modifier = Modifier.weight(1f))
        StatItem(value = "46", label = "SHOPPING ITEMS", modifier = Modifier.weight(1f))
        StatItem(
            value = "R1,896.84",
            label = "ESTIMATED COST (WED)",
            modifier = Modifier.weight(1.2f)
        )
    }
}

@Composable
private fun StatItem(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            color = RustText,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            color = Muted,
            style = MaterialTheme.typography.labelSmall,
            letterSpacing = 1.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun MenuSectionHeading() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = FaintDivider)
        Text(
            text = "The Menu",
            color = Ink,
            fontFamily = FontFamily.Serif,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(horizontal = 14.dp)
        )
        HorizontalDivider(modifier = Modifier.weight(1f), color = FaintDivider)
    }
}

@Composable
private fun CourseHeading(heading: String) {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text(
            text = heading,
            color = RustText,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelLarge,
            letterSpacing = 1.5.sp,
            modifier = Modifier.padding(top = 10.dp, bottom = 8.dp)
        )
        HorizontalDivider(color = FaintDivider)
    }
}

@Composable
private fun MenuItemRow(entry: MenuEntry) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = entry.imageRes),
            contentDescription = entry.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = entry.title,
            color = Ink,
            fontFamily = FontFamily.Serif,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun TabHeading(title: String, subtitle: String) {
    Column(modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 8.dp)) {
        Text(
            text = title,
            color = Ink,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = subtitle,
            color = Muted,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
private fun RecipeRow(number: Int, recipe: RecipeEntry) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Rust),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$number",
                color = androidx.compose.ui.graphics.Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = recipe.title,
                color = Ink,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = recipe.ingredients,
                color = Muted,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
            if (recipe.note.isNotBlank()) {
                Text(
                    text = recipe.note,
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun PlanTaskRow(task: PlanTask) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Box(
                modifier = Modifier
                    .width(64.dp)
                    .background(
                        color = androidx.compose.ui.graphics.Color(0xFF1E4D36),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${task.durationMinutes} min",
                    color = androidx.compose.ui.graphics.Color.White,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = task.title,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
        }
        Text(
            text = task.category,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = Muted,
            modifier = Modifier.padding(top = 6.dp)
        )
        if (task.detail.isNotBlank()) {
            Text(
                text = task.detail,
                style = MaterialTheme.typography.bodySmall,
                color = Muted,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun CookStepRow(step: Int, task: PlanTask) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Rust),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$step",
                color = androidx.compose.ui.graphics.Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = task.title,
                color = Ink,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = "${task.durationMinutes} min · ${task.category}",
                color = Muted,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
            if (task.detail.isNotBlank()) {
                Text(
                    text = task.detail,
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun ShoppingSummary() {
    Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
        Text(
            text = "R1,896.84",
            color = RustText,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineSmall
        )
        Text(
            text = "Estimated cost (Wed) · 87% priced",
            color = Muted,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
private fun ShoppingIngredientRow(ingredient: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "•", color = RustText, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = ingredient,
            color = Ink,
            fontFamily = FontFamily.Serif,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.weight(1f)
        )
    }
}
