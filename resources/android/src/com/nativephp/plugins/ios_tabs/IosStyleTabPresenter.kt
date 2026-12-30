package com.nativephp.plugins.ios_tabs

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nativephp.mobile.ui.MaterialIcon
import com.nativephp.mobile.ui.nativerender.NativeTabPresentationContext
import com.nativephp.mobile.ui.nativerender.NativeTabPresentationRegistry

/**
 * iOS-style floating translucent tab bar for Android.
 *
 * Mirrors the system `TabView` chrome on iOS: a rounded, softly elevated
 * capsule with a tinted pill behind the selected tab and muted inactive
 * labels, instead of Material 3's full-width opaque NavigationBar.
 */
fun registerIosStyleTabPresenter(context: Context) {
    NativeTabPresentationRegistry.register("nsa:ios-tabs") { presentation ->
        IosStyleTabBar(presentation)
    }
}

@Composable
private fun IosStyleTabBar(presentation: NativeTabPresentationContext) {
    val dark = isSystemInDarkTheme()
    val config = presentation.configuration
    val active = cssColor(
        config.string(if (dark) "darkActiveColor" else "activeColor"),
        if (dark) "#66C083" else "#0F8A1F",
    )
    val inactive = cssColor(
        config.string(if (dark) "darkInactiveColor" else "inactiveColor"),
        if (dark) "#BCC8BE" else "#7A8280",
    )
    val barBackground = cssColor(null, if (dark) "#1D211EEB" else "#F7F8F8EB")
    val pillBackground = cssColor(null, if (dark) "#2B4031" else "#DDF2E0")
    val border = cssColor(null, if (dark) "#38413A" else "#E3E6E6")

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 10.dp, vertical = 8.dp),
        contentAlignment = Alignment.BottomCenter,
    ) {
        Surface(
            shape = RoundedCornerShape(26.dp),
            color = barBackground,
            shadowElevation = 10.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp)
                .clip(RoundedCornerShape(26.dp))
                .border(0.5.dp, border, RoundedCornerShape(26.dp)),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                presentation.tabs.forEach { tab ->
                    val selected = tab.id == presentation.selectedTabIdentifier
                    val tint = if (selected) active else inactive
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (selected) pillBackground else Color.Transparent)
                            .clickable { presentation.activate(tab.id) }
                            .padding(horizontal = 4.dp),
                    ) {
                        if (tab.badge != null || tab.showsNews) {
                            BadgedBox(
                                badge = {
                                    if (!tab.badge.isNullOrEmpty()) {
                                        Badge { Text(tab.badge, fontSize = 9.sp) }
                                    }
                                },
                            ) {
                                MaterialIcon(
                                    name = tab.icon,
                                    contentDescription = tab.accessibilityLabel,
                                    tint = tint,
                                )
                            }
                        } else {
                            MaterialIcon(
                                name = tab.icon,
                                contentDescription = tab.accessibilityLabel,
                                tint = tint,
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = tab.label,
                            color = tint,
                            fontSize = 10.sp,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

/** Parses CSS `#RRGGBB` / `#RRGGBBAA` hex into a Compose color. */
private fun cssColor(value: String?, fallback: String): Color {
    val cleaned = (value ?: fallback).removePrefix("#")
    val argb = if (cleaned.length == 8) {
        cleaned.substring(6, 8) + cleaned.substring(0, 6)
    } else {
        "FF$cleaned"
    }
    return try {
        Color(argb.toLong(16).toInt())
    } catch (_: NumberFormatException) {
        Color(android.graphics.Color.parseColor(fallback))
    }
}
