package com.compose.slidingdrawer

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex

@Composable
fun SlidingDrawerLayout(
    isDrawerOpen: Boolean,
    onDrawerToggle: () -> Unit,
    mainContent: @Composable () -> Unit
) {
    val drawerWidth = 280.dp
    val mainContentOffset by animateDpAsState(
        targetValue = if (isDrawerOpen) drawerWidth else 0.dp,
        animationSpec = tween(300),
        label = "mainContentOffset"
    )
    val mainContentScale by animateFloatAsState(
        targetValue = if (isDrawerOpen) 0.8f else 1f,
        animationSpec = tween(300),
        label = "mainContentScale"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        // bg
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFB8E6FF),
                            Color(0xFFFFB8E6)
                        )
                    )
                )
                .zIndex(1f)
        )
        
        // drawer content
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(drawerWidth)
                .zIndex(1f)
        ) {
            DrawerContentOnly()
        }

        // main content
        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset(x = mainContentOffset)
                .scale(mainContentScale)
                .zIndex(2f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(if (isDrawerOpen) 16.dp else 0.dp))
            ) {
                mainContent()
            }
            
            // overlay: for close drawer
            if (isDrawerOpen) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onDrawerToggle() }
                )
            }
        }
    }
}

@Composable
private fun DrawerContentOnly() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Spacer(modifier = Modifier.height(80.dp))
        
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.9f)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color(0xFF4CAF50))
                    )
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color(0xFFFFC107))
                    )
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color(0xFFE91E63))
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Daily Flow",
                fontSize = 24.sp,
                fontWeight = FontWeight.Light,
                color = Color(0xFF333333)
            )
        }
        
        Spacer(modifier = Modifier.weight(1f))

        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            DrawerMenuItem(
                icon = android.R.drawable.ic_menu_share,
                text = "Privacy Policy"
            )
            DrawerMenuItem(
                icon = android.R.mipmap.sym_def_app_icon,
                text = "Version",
                trailing = "V1.0.0"
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun DrawerMenuItem(
    icon: Int,
    text: String,
    trailing: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = Color(0xFF666666),
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF333333),
            modifier = Modifier.weight(1f)
        )
        trailing?.let {
            Text(
                text = it,
                fontSize = 14.sp,
                color = Color(0xFF666666)
            )
        }
    }
}