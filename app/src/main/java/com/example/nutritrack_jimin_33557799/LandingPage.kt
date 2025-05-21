package com.example.nutritrack_jimin_33557799

import android.content.Context
import android.content.Intent
import android.graphics.Paint.Style
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nutritrack_jimin_33557799.ui.theme.Nutritrack_Jimin_33557799Theme


class LandingPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nutritrack_Jimin_33557799Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WelcomeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview
@Composable
fun WelcomeScreen(modifier: Modifier = Modifier){
    val context = LocalContext.current
    val pref = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
    val isLoggedIn = pref.getBoolean("isLoggedIn", false)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "NutriTrack",
                style = MaterialTheme.typography.titleLarge.copy(color = Color(0xFF75E973)),
                modifier = Modifier.padding(top = 50.dp)
                )

            Spacer(modifier = Modifier.height(1.dp))

            androidx.compose.foundation.Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "App logo",
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "This app provides general health and nutrition information for" +
                    "educational purposes only. It is not intended as medical advice," +
                    "diagnosis, or treatment. Always consult a qualified healthcare" +
                    "professional before making any changes to your diet, exercise, or" +
                    "health regimen." +
                    "Use this app at your own risk." +
                    "If you’d like to an Accredited Practicing Dietitian (APD), please " +
                    "visit the Monash Nutrition/Dietetics Clinic:" +
                    "https://www.monash.edu/medicine/scs/nutrition/clinics/nutrition",
                style = MaterialTheme.typography.bodySmall.copy(
                    textAlign = TextAlign.Center, color = Color.White
                ),
                modifier = Modifier.padding(10.dp)
                )

            Spacer(modifier = Modifier.height(50.dp))

            Button(
                modifier = Modifier.fillMaxWidth().height(60.dp),
                onClick = {
                    if (isLoggedIn) {
                        context.startActivity(Intent(context, HomeScreen::class.java))
                    } else {
                        context.startActivity(Intent(context, LoginScreen::class.java))
                    }
                }
            ) {
                Text(
                    text = "Start",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold))
            }

            Spacer(modifier = Modifier.height(60.dp))
            Text(text = "Jimin Jeon (33557799)",
                style = MaterialTheme.typography.bodySmall)
        }
    }
}



