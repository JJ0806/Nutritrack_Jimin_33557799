package com.example.nutritrack_jimin_33557799

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.modifier.modifierLocalMapOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.NotificationCompat.Style
import com.example.nutritrack_jimin_33557799.ui.theme.Nutritrack_Jimin_33557799Theme
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.Collections.sort
import kotlin.math.exp

class LoginScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nutritrack_Jimin_33557799Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginPage(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Preview
@Composable
fun LoginPage(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize().padding(60.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
        )
    {
        androidx.compose.foundation.Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "App logo",
            modifier = Modifier.size(200.dp)
        )

        Text(text = "Welcome to NutriTrack",
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 45.sp,
                color = Color(0xFF75E973)
            ),
            lineHeight = 50.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(10.dp).fillMaxWidth())

        LoginMenu(context)

    }
}


@Composable
fun LoginMenu(context: Context) {
    val userIDs = remember { processUserID(context, "userdata.csv")}
    var expanded by remember { mutableStateOf(false) }
    var selectedUserID by remember { mutableStateOf("") }
    var userPhoneNO by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {

        Box(
            modifier = Modifier.fillMaxWidth()
            ) {
            OutlinedTextField(
                value= selectedUserID,
                onValueChange = {selectedUserID = it},
                label = { Text("Select your ID") },
                readOnly = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = true },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Dropdown",
                        modifier = Modifier.clickable { expanded = true }
                    )
                }

            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth()
            ) {
                if (userIDs.isEmpty()) {
                    DropdownMenuItem(
                        text = { Text("No users found") },
                        onClick = { expanded = false })
                } else {
                    userIDs.forEach { id ->
                        DropdownMenuItem(
                            text = { Text(id) },
                            onClick = {
                                selectedUserID = id
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(value = userPhoneNO,
            onValueChange = {userPhoneNO = it},
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            modifier = Modifier
                .size(300.dp, 80.dp)
                .padding(top = 20.dp),
            onClick = {
            if(loginValidation(context, selectedUserID, userPhoneNO)){
                context.startActivity(Intent(context,QuestionScreen::class.java))
            } else {
                errorMessage = "Please check your ID and phone number again."
            }
        }) { Text(text = "Login", fontSize = 20.sp)}

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}



fun processUserID(context: Context, fileName: String): List<String> {
    val userIDs = mutableListOf<String>()
    val assets = context.assets
    val inputStream = assets.open(fileName)
    val reader = BufferedReader(InputStreamReader(inputStream))

    reader.useLines { lines ->
        lines.drop(1).forEach { line ->
            val values = line.split(",")
            if (values.size > 1) {
                userIDs.add(values[1].trim())
            }
        }
    }
    return userIDs
}

fun loginValidation(context: Context, userID: String, phoneNO: String): Boolean{
    val assets = context.assets
    val reader = BufferedReader(InputStreamReader(assets.open("userdata.csv")))
    val isValid = true

    reader.useLines { lines ->
        lines.drop(1).forEach { line ->
            val values = line.split(",")
            if (values[0] == phoneNO && values[1] == userID) {
                return isValid
            }
        }
    }
    return !isValid
}

//11k