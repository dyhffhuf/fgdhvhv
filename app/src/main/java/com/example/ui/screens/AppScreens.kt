package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppealTemplate
import com.example.data.IssueDetail
import com.example.data.PlatformDatabase
import com.example.data.PlatformInfo
import com.example.data.SecurityGuide
import com.example.ui.theme.*
import kotlinx.coroutines.delay

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Security : Screen("security")
    object Privacy : Screen("privacy")
    data class PlatformDetail(val platformId: String) : Screen("detail/$platformId")
}

@Composable
fun ElegantTopAppBar() {
    Surface(
        color = Color(0xFF0A0A0A),
        border = BorderStroke(0.dp, Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0A0A0A))
            .drawBehind {
                drawLine(
                    color = BorderColor,
                    start = Offset(0f, size.height),
                    end = Offset(size.width, size.height),
                    strokeWidth = 1.dp.toPx()
                )
            }
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .height(48.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Notification button
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF141416))
                    .border(1.dp, BorderColor, CircleShape)
                    .clickable { /* Active effect visual feedback */ },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "التنبيهات",
                    tint = TextSecondary,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Brand Section on right (RTL layout)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.padding(end = 12.dp)
                ) {
                    Text(
                        text = "الهكر القيادة كنعان",
                        color = NeonCyan,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Right
                    )
                    Text(
                        text = "TECHNICAL SECURITY SOLUTIONS",
                        color = TextSecondary,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 0.5.sp,
                        textAlign = TextAlign.Right
                    )
                }

                // Cyber Emerald Box Logo
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFF22C55E), Color(0xFF047857)) // from-green-500 to-emerald-700
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "K",
                        color = Color.Black,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun AppNavigationContainer() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Dashboard) }
    val backStack = remember { mutableStateListOf<Screen>() }

    val navigateTo: (Screen) -> Unit = { screen ->
        backStack.add(currentScreen)
        currentScreen = screen
    }

    val navigateBack: () -> Unit = {
        if (backStack.isNotEmpty()) {
            currentScreen = backStack.removeAt(backStack.lastIndex)
        }
    }

    Scaffold(
        topBar = {
            if (currentScreen !is Screen.PlatformDetail) {
                ElegantTopAppBar()
            }
        },
        bottomBar = {
            if (currentScreen !is Screen.PlatformDetail) {
                CyberBottomNavigation(
                    currentScreen = currentScreen,
                    onTabSelected = { target ->
                        if (currentScreen.route != target.route) {
                            backStack.clear()
                            currentScreen = target
                        }
                    }
                )
            }
        },
        containerColor = DarkBg
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = {
                    slideInHorizontally { width -> if (targetState is Screen.PlatformDetail) width else -width } + fadeIn() togetherWith
                            slideOutHorizontally { width -> if (targetState is Screen.PlatformDetail) -width else width } + fadeOut()
                },
                label = "ScreenTransition"
            ) { screen ->
                when (screen) {
                    is Screen.Dashboard -> DashboardScreen(onPlatformClick = { platformId ->
                        navigateTo(Screen.PlatformDetail(platformId))
                    })
                    is Screen.Security -> SecurityScreen()
                    is Screen.Privacy -> PrivacyScreen()
                    is Screen.PlatformDetail -> {
                        val platform = PlatformDatabase.platforms.find { it.id == screen.platformId }
                        if (platform != null) {
                            PlatformDetailScreen(
                                platform = platform,
                                onBackClick = navigateBack
                            )
                        } else {
                            // Fallback if platform not found
                            currentScreen = Screen.Dashboard
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CyberBottomNavigation(
    currentScreen: Screen,
    onTabSelected: (Screen) -> Unit
) {
    Surface(
        color = CardBg,
        tonalElevation = 8.dp,
        border = BorderStroke(1.dp, BorderColor),
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val tabs = listOf(
                Triple("الرئيسية", Icons.Default.GridView, Screen.Dashboard),
                Triple("التأمين", Icons.Default.Shield, Screen.Security),
                Triple("مراقب الخصوصية", Icons.Default.PrivacyTip, Screen.Privacy)
            )

            for (tab in tabs) {
                val label = tab.first
                val icon = tab.second
                val targetScreen = tab.third
                val isSelected = currentScreen.route == targetScreen.route
                val colorState = if (isSelected) NeonCyan else TextSecondary
                val glowIntensity by animateFloatAsState(
                    targetValue = if (isSelected) 1f else 0f,
                    animationSpec = tween(durationMillis = 300),
                    label = "glowIntensity"
                )

                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onTabSelected(targetScreen) }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("tab_${targetScreen.route}"),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = colorState,
                        modifier = Modifier
                            .size(24.dp)
                            .drawBehind {
                                if (isSelected) {
                                    drawCircle(
                                        color = NeonCyan.copy(alpha = 0.2f * glowIntensity),
                                        radius = size.minDimension * 0.8f,
                                        center = center
                                    )
                                }
                            }
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = label,
                        color = colorState,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )

                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .marginKeyHeader(true)
                                .padding(top = 4.dp)
                                .width(12.dp)
                                .height(2.dp)
                                .background(NeonCyan, RoundedCornerShape(2.dp))
                        )
                    }
                }
            }
        }
    }
}

// Utility extension helper to match design guidelines
fun Modifier.marginKeyHeader(isSelected: Boolean) = this.then(Modifier)

@Composable
fun GlowingHeader() {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBg),
        border = BorderStroke(
            1.dp,
            Color(0x3310B981) // border-emerald-950 / emerald-900 30% alpha
        ),
        shape = RoundedCornerShape(24.dp), // rounded-3xl
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0x33064E3B), // from-emerald-950/40
                            CardBg             // to-zinc-900 / CardBg
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .background(CyberGreen.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
                            .border(1.dp, CyberGreen.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "نشط الآن",
                            color = NeonCyan,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = "دليل فك الحظر الرقمي",
                            color = TextPrimary,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Right
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "تعلم الطرق التقنية الصحيحة لاستعادة حساباتك المقيدة وتأمينها من الاختراق وبلاغات الرشق الكيدية.",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Right,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun SimulatedTerminalTicker() {
    val messages = listOf(
        "[نظام] درع الحماية الذاتي نشط ومتكامل.",
        "[اتصال] جدار كنعان متصل بخوادم الأمان.",
        "[إحصائيات] تم فك حظر أكثر من 15,310 رقم واتساب تليجرام بنجاح.",
        "[تنبيه أمان] انتشار سبليند وتصيد خطير يستهدف حسابات انستغرام.",
        "[تثقيف] تفعيل الـ 2FA يقيك بنسبة 99% من سحب البيانات."
    )

    var currentMsgIdx by remember { mutableStateOf(0) }
    var displayedText by remember { mutableStateOf("") }
    var charIdx by remember { mutableStateOf(0) }

    LaunchedEffect(currentMsgIdx) {
        displayedText = ""
        val fullMsg = messages[currentMsgIdx]
        charIdx = 0
        while (charIdx < fullMsg.length) {
            displayedText += fullMsg[charIdx]
            charIdx++
            delay(50)
        }
        delay(4000)
        currentMsgIdx = (currentMsgIdx + 1) % messages.size
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .background(Color(0xFF080808), RoundedCornerShape(8.dp))
            .border(0.5.dp, BorderColor, RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(CyberGreen)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = displayedText,
                color = CyberGreen,
                fontSize = 11.sp,
                fontFamily = FontFamily.Monospace,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 16.sp,
                textAlign = TextAlign.Right,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun DashboardScreen(onPlatformClick: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            GlowingHeader()
        }

        item {
            SimulatedTerminalTicker()
        }

        item {
            Text(
                text = "اختر منصتك لحل المشكلة",
                color = TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Right,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            )
        }

        items(PlatformDatabase.platforms) { platform ->
            PlatformRowItem(platform = platform, onClick = { onPlatformClick(platform.id) })
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            CyberStatBanner()
        }
    }
}

@Composable
fun PlatformRowItem(
    platform: PlatformInfo,
    onClick: () -> Unit
) {
    val accentColor = when (platform.id) {
        "whatsapp" -> CyberGreen
        "telegram" -> NeonCyan
        "instagram" -> PurpleNeon
        "facebook" -> ElectricBlue
        "tiktok" -> Color.White
        else -> NeonCyan
    }

    val platformIcon = when (platform.id) {
        "whatsapp" -> Icons.Default.Call
        "telegram" -> Icons.Default.Send
        "instagram" -> Icons.Default.CameraAlt
        "facebook" -> Icons.Default.Facebook
        "tiktok" -> Icons.Default.MusicNote
        else -> Icons.Default.Share
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = CardBg),
        border = BorderStroke(1.dp, BorderColor),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }
            .testTag("platform_card_${platform.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left Chevron indicator (English screen layout but designed RTL inside localized app)
            Icon(
                imageVector = Icons.Default.KeyboardArrowLeft,
                contentDescription = "عرض الحلول",
                tint = TextSecondary,
                modifier = Modifier.size(24.dp)
            )

            // Right column containing title and short desc
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp),
                horizontalAlignment = Alignment.End
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .background(accentColor.copy(alpha = 0.1f), RoundedCornerShape(6.dp))
                            .border(0.5.dp, accentColor.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = platform.badgeAr,
                            color = accentColor,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = platform.nameAr,
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = platform.descriptionAr,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Right,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // The Glowing Platform icon circle
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF141416))
                    .border(
                        1.dp,
                        Brush.linearGradient(listOf(accentColor, accentColor.copy(alpha = 0.3f))),
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = platformIcon,
                    contentDescription = platform.nameAr,
                    tint = accentColor,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
fun CyberStatBanner() {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardBg),
        border = BorderStroke(1.dp, BorderColor),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🛡️ درع كنعان للحماية الرقمية 🛡️",
                color = NeonCyan,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("الصيغ النشطة", color = TextSecondary, fontSize = 10.sp)
                    Text("14 نموذج", color = CyberGreen, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Box(modifier = Modifier.height(30.dp).width(1.dp).background(BorderColor))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("أرقام الحسابات المسترجعة", color = TextSecondary, fontSize = 10.sp)
                    Text("+15,000", color = NeonCyan, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Box(modifier = Modifier.height(30.dp).width(1.dp).background(BorderColor))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("أمان وشفافية", color = TextSecondary, fontSize = 10.sp)
                    Text("100% قانوني", color = PurpleNeon, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun PlatformDetailScreen(
    platform: PlatformInfo,
    onBackClick: () -> Unit
) {
    var selectedIssueType by remember { mutableStateOf("all") } // "all", "permanent", "temporary"
    var expandedIssueIdx by remember { mutableStateOf(-1) }

    val platformColor = when (platform.id) {
        "whatsapp" -> CyberGreen
        "telegram" -> NeonCyan
        "instagram" -> PurpleNeon
        "facebook" -> ElectricBlue
        "tiktok" -> Color.White
        else -> NeonCyan
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Back toolbar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Info Badge
                Box(
                    modifier = Modifier
                        .background(platformColor.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
                        .border(1.dp, platformColor.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "دليل الاسترجاع",
                        color = platformColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = platform.nameAr,
                        color = TextPrimary,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .background(CardBg, CircleShape)
                            .border(1.dp, BorderColor, CircleShape)
                            .testTag("back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "السابق",
                            tint = TextPrimary
                        )
                    }
                }
            }

            // Quick Support Info Banner
            Card(
                colors = CardDefaults.cardColors(containerColor = CardBg),
                border = BorderStroke(1.dp, BorderColor),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = platform.supportEmail,
                            color = NeonCyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            fontFamily = FontFamily.Monospace,
                            textAlign = TextAlign.Left,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "بريد الدعم الفني المباشر:",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Filters UI
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
            ) {
                val filters = listOf(
                    "all" to "كل المشكلات",
                    "permanent" to "حظر دائم",
                    "temporary" to "حظر مؤقت"
                )

                filters.forEach { (typeKey, label) ->
                    val isSelected = selectedIssueType == typeKey
                    val contentColor = if (isSelected) Color(0xFF030712) else TextSecondary
                    val bgBrush = if (isSelected) {
                        Brush.horizontalGradient(listOf(NeonCyan, CyberGreen))
                    } else {
                        Brush.linearGradient(listOf(CardBg, CardBg))
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(bgBrush)
                            .border(1.dp, if (isSelected) Color.Transparent else BorderColor, RoundedCornerShape(20.dp))
                            .clickable {
                                selectedIssueType = typeKey
                                expandedIssueIdx = -1 // Reset accordion expansion
                            }
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                            .testTag("filter_$typeKey")
                    ) {
                        Text(
                            text = label,
                            color = contentColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Filtered Issue cards
        val filteredIssues = platform.issues.filter {
            selectedIssueType == "all" || it.type == selectedIssueType
        }

        if (filteredIssues.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.DoneAll,
                            contentDescription = "No Issues",
                            tint = CyberGreen,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "لا توجد حظورات مخصصة من هذا النوع حالياً.",
                            color = TextSecondary,
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(filteredIssues.size) { index ->
                val issue = filteredIssues[index]
                val isExpanded = expandedIssueIdx == index

                IssueAccordionItem(
                    issue = issue,
                    platform = platform,
                    isExpanded = isExpanded,
                    onHeaderClick = {
                        expandedIssueIdx = if (isExpanded) -1 else index
                    }
                )
            }
        }

        // Security guidelines specifically for this platform
        if (platform.securityTipsAr.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "🔒 كيف تتفادى حظر الحساب مستقبلاً؟",
                    color = platformColor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Right,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 8.dp)
                )
            }

            items(platform.securityTipsAr) { tip ->
                PlatformProtectionTipItem(tip = tip)
            }
        }
    }
}

@Composable
fun IssueAccordionItem(
    issue: IssueDetail,
    platform: PlatformInfo,
    isExpanded: Boolean,
    onHeaderClick: () -> Unit
) {
    val typeColor = when (issue.type) {
        "permanent" -> RedAlert
        "temporary" -> AmberWarn
        "phone" -> NeonCyan
        else -> TextPrimary
    }

    val typeLabel = when (issue.type) {
        "permanent" -> "حظر دائم"
        "temporary" -> "حظر مؤقت"
        "phone" -> "حظر رقم الهاتف"
        else -> ""
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = CardBg),
        border = BorderStroke(1.dp, if (isExpanded) typeColor.copy(alpha = 0.5f) else BorderColor),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header clickable section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onHeaderClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = "أكورديون",
                    tint = TextSecondary
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .background(typeColor.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                            .border(0.5.dp, typeColor.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = typeLabel,
                            color = typeColor,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = issue.titleAr,
                        color = TextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Right
                    )
                }
            }

            // Expanded content dossier
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(BorderColor)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Symptoms
                    Text(
                        text = "🔎 العلامات والأعراض:",
                        color = typeColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Right
                    )
                    Text(
                        text = issue.symptomsAr,
                        color = TextPrimary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        textAlign = TextAlign.Right,
                        modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                    )

                    // Root Cause
                    Text(
                        text = "⚠️ مسببات الحظر لتجنبها:",
                        color = AmberWarn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Right
                    )
                    Text(
                        text = issue.rootCauseAr,
                        color = TextPrimary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        textAlign = TextAlign.Right,
                        modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                    )

                    // Steps Ar
                    Text(
                        text = "🚀 خطوات الحل من الصفر:",
                        color = CyberGreen,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Right
                    )

                    issue.solutionStepsAr.forEachIndexed { i, step ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Text(
                                text = step,
                                color = TextPrimary,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                textAlign = TextAlign.Right,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .background(CyberGreen.copy(alpha = 0.15f), CircleShape)
                                    .border(1.dp, CyberGreen, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = (i + 1).toString(),
                                    color = CyberGreen,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Ready correspondence templates
                    if (issue.templates.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "📨 صيغة المراسلة الجاهزة لفك الحظر (انسخ وأرسل):",
                            color = NeonCyan,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Right,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        issue.templates.forEach { template ->
                            AppealTemplateCard(template = template, supportEmail = platform.supportEmail)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AppealTemplateCard(
    template: AppealTemplate,
    supportEmail: String
) {
    val context = LocalContext.current
    var copied by remember { mutableStateOf(false) }

    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF03060E)),
        border = BorderStroke(1.dp, BorderColor),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "📌 " + template.titleAr,
                color = TextPrimary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Right
            )
            Text(
                text = template.descriptionAr,
                color = TextSecondary,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                textAlign = TextAlign.Right,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Terminal copy area (English content centered/left aligned for readability)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0C0E16), RoundedCornerShape(6.dp))
                    .border(0.5.dp, BorderColor, RoundedCornerShape(6.dp))
                    .padding(10.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "SUBJECT:",
                            color = CyberGreen,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )

                        IconButton(
                            onClick = {
                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                val clip = ClipData.newPlainText("Appeal Subject", template.englishSubject)
                                clipboard.setPrimaryClip(clip)
                                Toast.makeText(context, "تم نسخ موضوع الرسالة", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.size(20.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Copy subject",
                                tint = NeonCyan,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                    Text(
                        text = template.englishSubject,
                        color = TextPrimary,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .height(1.dp)
                            .background(BorderColor)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "MESSAGE BODY (Clipped):",
                            color = CyberGreen,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )

                        IconButton(
                            onClick = {
                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                val clip = ClipData.newPlainText("Appeal Message", template.englishMessage)
                                clipboard.setPrimaryClip(clip)
                                copied = true
                                Toast.makeText(context, "تم نسخ نص التظلم!", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.size(20.dp)
                        ) {
                            Icon(
                                imageVector = if (copied) Icons.Default.Done else Icons.Default.ContentCopy,
                                contentDescription = "Copy message",
                                tint = if (copied) CyberGreen else NeonCyan,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                    Text(
                        text = template.englishMessage,
                        color = TextPrimary,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 16.sp
                    )
                }
            }

            // Arabic explanation for what they copied
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .background(Color(0xFFFF9F0A).copy(alpha = 0.05f), RoundedCornerShape(4.dp))
                    .border(0.5.dp, Color(0xFFFF9F0A).copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                    .padding(8.dp)
            ) {
                Text(
                    text = "✍️ المفهوم والترجمة العربية:\n" + template.arabicTranslation,
                    color = TextSecondary,
                    fontSize = 11.sp,
                    lineHeight = 16.sp,
                    textAlign = TextAlign.Right,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Real Action Intent Buttons trigger
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Secondary copy all shortcut
                OutlinedButton(
                    onClick = {
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val textToCopy = "Subject: ${template.englishSubject}\n\n${template.englishMessage}"
                        val clip = ClipData.newPlainText("Full Appeal Bundle", textToCopy)
                        clipboard.setPrimaryClip(clip)
                        copied = true
                        Toast.makeText(context, "تم نسخ النص والموضوع معاً بضغطة واحدة!", Toast.LENGTH_SHORT).show()
                    },
                    border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = NeonCyan),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(imageVector = Icons.Default.ContentCopy, contentDescription = "Copy All", modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("نسخ الحزمة كاملة", fontSize = 11.sp)
                }

                // Primary trigger mail clients directly
                Button(
                    onClick = {
                        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("mailto:")
                            putExtra(Intent.EXTRA_EMAIL, arrayOf(supportEmail))
                            putExtra(Intent.EXTRA_SUBJECT, template.englishSubject)
                            putExtra(Intent.EXTRA_TEXT, template.englishMessage)
                        }
                        try {
                            context.startActivity(Intent.createChooser(emailIntent, "أرسل التظلم بالبريد..."))
                        } catch (ex: Exception) {
                            Toast.makeText(context, "لم يتم العثور على تطبيق بريد، الرجاء نسخ النص والمراسلة يدوياً.", Toast.LENGTH_LONG).show()
                        }
                    },
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan,
                        contentColor = Color(0xFF030712)
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.Send, contentDescription = "Send Intent", modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("إرسال للدعم فورا", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun PlatformProtectionTipItem(tip: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0B101E)),
        border = BorderStroke(0.5.dp, BorderColor),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = tip,
                color = TextSecondary,
                fontSize = 12.sp,
                lineHeight = 18.sp,
                textAlign = TextAlign.Right,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .background(CyberGreen, CircleShape)
            )
        }
    }
}

@Composable
fun SecurityScreen() {
    var expandedGuideId by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "🔒 درع كنعان لتأمين الحسابات",
                    color = NeonCyan,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Right
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "تعلم كيفية غلق المنافذ أمام المخترقين وصد حملات التبليغ الجماعية غير المشروعة.",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Right
                )
            }
        }

        items(PlatformDatabase.securityGuides) { guide ->
            val isExpanded = expandedGuideId == guide.id
            val accentColor = when (guide.priorityAr) {
                "CRITICAL" -> RedAlert
                "HIGH" -> AmberWarn
                else -> CyberGreen
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = CardBg),
                border = BorderStroke(1.dp, if (isExpanded) accentColor else BorderColor),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                expandedGuideId = if (isExpanded) "" else guide.id
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = "قائمة",
                            tint = TextSecondary
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(accentColor.copy(alpha = 0.1f), RoundedCornerShape(4.dp))
                                    .border(0.5.dp, accentColor.copy(alpha = 0.4f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = guide.priorityAr,
                                    color = accentColor,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = guide.titleAr,
                                color = TextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Right
                            )
                        }
                    }

                    AnimatedVisibility(
                        visible = isExpanded,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.End
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(BorderColor)
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = guide.overviewAr,
                                color = TextSecondary,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                textAlign = TextAlign.Right,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )

                            Text(
                                text = "🛠️ الخطوات التطبيقية للتحصين:",
                                color = CyberGreen,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Right,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )

                            guide.stepsAr.forEach { step ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Text(
                                        text = step,
                                        color = TextPrimary,
                                        fontSize = 12.sp,
                                        lineHeight = 18.sp,
                                        textAlign = TextAlign.Right,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "⚡",
                                        color = CyberGreen,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PrivacyScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "🛡️ مستشار الخصوصية الرقمية والسبام",
                    color = CyberGreen,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Right
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "نصائح رقمية برمجية سريعة لحماية خصوصيتك وضمان سلامة حساباتك وعدم تجميد رقم تفاعلك.",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Right
                )
            }
        }

        items(PlatformDatabase.tips) { tip ->
            Card(
                colors = CardDefaults.cardColors(containerColor = CardBg),
                border = BorderStroke(1.dp, BorderColor),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .background(CyberGreen.copy(alpha = 0.10f), RoundedCornerShape(4.dp))
                                .border(0.5.dp, CyberGreen.copy(alpha = 0.3f), RoundedCornerShape(4.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = tip.categoryAr,
                                color = CyberGreen,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = tip.titleAr,
                            color = TextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Right
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = tip.contentAr,
                        color = TextSecondary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        textAlign = TextAlign.Right
                    )
                }
            }
        }
    }
}
