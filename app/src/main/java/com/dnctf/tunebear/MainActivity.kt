package com.dnctf.tunebear

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val nativeStatus = runCatching {
            System.loadLibrary("tunebear_core")
            NativeBridge.nativeCoreVersion()
        }.getOrElse { "Unavailable: ${it.javaClass.simpleName}" }

        setContent {
            MaterialTheme {
                TuneBearHome(nativeStatus)
            }
        }
    }
}

private object NativeBridge {
    external fun nativeCoreVersion(): String
}

@Composable
private fun TuneBearHome(nativeStatus: String) {
    val ink = Color(0xFF101319)
    val accent = Color(0xFFB6F36B)
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ink,
        contentColor = Color(0xFFF4F5F0)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 36.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Text("TUNEBEAR", color = accent, fontSize = 13.sp, letterSpacing = 3.sp)
            Spacer(Modifier.height(18.dp))
            Text("Your music.\nYour space.", fontSize = 42.sp, lineHeight = 47.sp)
            Spacer(Modifier.height(12.dp))
            Text(
                "A focused home for your music.",
                color = Color(0xFF9DA4AD),
                fontSize = 16.sp
            )
            Spacer(Modifier.height(44.dp))
            Surface(
                color = Color(0xFF20262E),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text("RUST NATIVE CORE", color = Color(0xFF9DA4AD), fontSize = 11.sp, letterSpacing = 2.sp)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        nativeStatus,
                        color = if (nativeStatus.startsWith("TuneBear")) accent else Color(0xFFFF9C86),
                        fontSize = 15.sp
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("PHASE 02  ·  PLAYBACK FOUNDATION", color = Color(0xFF6F7883), fontSize = 11.sp, letterSpacing = 1.5.sp)
        }
    }
}
