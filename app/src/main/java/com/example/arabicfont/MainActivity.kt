package com.example.arabicfont

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.arabicfont.ui.theme.ArabicFontTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.unit.dp
import com.example.arabicfont.ui.theme.AppTypography


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArabicFontTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
//                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    Scaffold { paddingValues ->
        Column(
            modifier = modifier
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()), // Added scroll for long lists
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // --- H1 / Display Large (Alexandria) ---
            Text(
                text = "H1: Modern Arabic Design\nالتصميم العربي الحديث",
                style = MaterialTheme.typography.displayLarge
            )

            // --- H2 / Headline Medium (Noto Kufi) ---
            Text(
                text = "H2: Section Header\nعنوان القسم الفرعي",
                style = MaterialTheme.typography.headlineMedium
            )

            // --- H3 / Title Large (Noto Kufi) ---
            Text(
                text = "H3: Subsection Title\nعنوان فرعي أصغر",
                style = MaterialTheme.typography.titleLarge
            )

            HorizontalDivider()

            // --- Body Large / Paragraph (Noto Kufi) ---
            Column {
                Text(
                    text = "English Paragraph:",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "This is a standard paragraph using Noto Kufi. It provides excellent readability for longer texts and UI descriptions in both English and Arabic script.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Column {
                Text(
                    text = "نص عربي (Paragraph):",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "أبجد هوز حطي كلمن سعفص قرشت ثخذ ضظغ. نص عربي متميز يستخدم في التصميم لملء الفراغات ومعاينة الخطوط. هذا النص ليس له معنى محدد، بل هو مجرد أداة لتوضيح الشكل العام للفقرات.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            // --- Label / Small (Noto Kufi) ---
            Text(
                text = "SYSTEM LABEL / 12:30 PM",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArabicFontTheme {
        Greeting()
    }
}