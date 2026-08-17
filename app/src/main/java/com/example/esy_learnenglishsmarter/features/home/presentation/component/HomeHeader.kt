package com.example.esy_learnenglishsmarter.features.home.presentation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import java.util.Calendar

@Composable
fun HomeHeader(
    modifier: Modifier = Modifier,
    userName: String = "Learner",
    streakCount: Int = 1,
    xpCount: Int = 50,
    onProfileClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val backgroundColor = Color(0xFF070B14) // Deep Dark Blue-Black Background
    
    val imageResId = remember {
        val headerId = context.resources.getIdentifier("header", "drawable", context.packageName)
        if (headerId != 0) headerId else {
            val heroId = context.resources.getIdentifier("img_home_hero", "drawable", context.packageName)
            if (heroId != 0) heroId else context.resources.getIdentifier("img_steppath_hero", "drawable", context.packageName)
        }
    }

    val currentHour = remember { Calendar.getInstance().get(Calendar.HOUR_OF_DAY) }
    val greetingPrefix = remember(currentHour) {
        when (currentHour) {
            in 4..11 -> "Good Morning,"
            in 12..16 -> "Good Afternoon,"
            else -> "Good Evening,"
        }
    }

    val annotatedSubtitle = remember {
        buildAnnotatedString {
            append("Every day is a step towards ")
            withStyle(
                style = SpanStyle(
                    color = Color(0xFF3897F0),
                    fontWeight = FontWeight.Bold
                )
            ) {
                append("fluency.")
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // --- 1. HERO HEADER AREA ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp) // Increased height for a more "Premium" cinematic feel
        ) {
            // A. Background Image
            if (imageResId != 0) {
                Image(
                    painter = painterResource(id = imageResId),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.CenterEnd,
                    modifier = Modifier.fillMaxSize()
                )
            }

            // B. Horizontal Gradient (Readability for left-aligned text)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to backgroundColor.copy(alpha = 0.95f),
                            0.45f to backgroundColor.copy(alpha = 0.65f),
                            0.75f to backgroundColor.copy(alpha = 0.20f),
                            1.0f to Color.Transparent
                        )
                    )
            )

            // C. Top Edge Fade (Seamlessly merges with Top Background/Status Bar)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                backgroundColor,
                                backgroundColor.copy(alpha = 0.85f),
                                backgroundColor.copy(alpha = 0.40f),
                                Color.Transparent
                            )
                        )
                    )
            )

            // D. Bottom Edge Fade (Smoothly merges into the Screen content)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                backgroundColor.copy(alpha = 0.35f),
                                backgroundColor.copy(alpha = 0.80f),
                                backgroundColor
                            )
                        )
                    )
            )

            // E. UI Overlay Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // TOP: Branding & Quick Actions
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp), // Some padding from top
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Brand Logo/Name
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ESYText(
                            text = "ESY ",
                            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF3897F0)
                        )
                        ESYText(
                            text = "Learning",
                            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    // User Icons
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Notifications
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.08f))
                                .clickable { /* Open notifications */ },
                            contentAlignment = Alignment.Center
                        ) {
                            Box(modifier = Modifier.size(24.dp)) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = "Notifications",
                                    tint = Color.White,
                                    modifier = Modifier.fillMaxSize()
                                )
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF3897F0))
                                        .border(1.dp, backgroundColor, CircleShape)
                                        .align(Alignment.TopEnd)
                                )
                            }
                        }

                        // Profile
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1E293B))
                                .border(1.5.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                                .clickable { onProfileClick() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Profile",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                // BOTTOM: Personalized Greeting
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    ESYText(
                        text = greetingPrefix,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.75f),
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    ESYText(
                        text = "${userName.ifBlank { "Learner" }}!",
                        style = MaterialTheme.typography.displaySmall.copy(fontSize = 34.sp),
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = annotatedSubtitle,
                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, lineHeight = 18.sp),
                        color = Color.White.copy(alpha = 0.85f),
                        maxLines = 1
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // --- 2. DAY STREAK & TOTAL XP CARDS (Below 150dp header) ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HeroStatCard(
                icon = Icons.Default.Whatshot,
                iconTint = Color(0xFFFF9800),
                iconBg = Color(0xFFFF9800).copy(alpha = 0.15f),
                iconBorder = Color(0xFFFF9800).copy(alpha = 0.3f),
                value = streakCount.toString(),
                title = "Day Streak",
                subtitle = "Keep it up!",
                modifier = Modifier.weight(1f)
            )

            HeroStatCard(
                icon = Icons.Default.Star,
                iconTint = Color(0xFF10B981),
                iconBg = Color(0xFF10B981).copy(alpha = 0.15f),
                iconBorder = Color(0xFF10B981).copy(alpha = 0.3f),
                value = xpCount.toString(),
                title = "Total XP",
                subtitle = "You're doing great!",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun HeroStatCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    iconBg: Color,
    iconBorder: Color,
    value: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.08f)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF131B2E).copy(alpha = 0.88f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(iconBg)
                    .border(1.dp, iconBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                ESYText(
                    text = value,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp),
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                ESYText(
                    text = title,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.9f)
                )
                ESYText(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                    color = Color.White.copy(alpha = 0.5f)
                )
            }
        }
    }
}

