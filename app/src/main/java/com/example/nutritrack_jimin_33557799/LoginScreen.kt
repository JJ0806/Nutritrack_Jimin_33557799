package com.example.nutritrack_jimin_33557799

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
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
import com.example.nutritrack_jimin_33557799.data.patient.Patient
import com.example.nutritrack_jimin_33557799.data.patient.PatientViewModel
import com.example.nutritrack_jimin_33557799.ui.theme.Nutritrack_Jimin_33557799Theme
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.Collections.sort
import kotlin.math.exp
import kotlin.math.log
import kotlin.getValue
import androidx.core.content.edit


class LoginScreen : ComponentActivity() {
    private val PatientViewModel: PatientViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nutritrack_Jimin_33557799Theme{
                Scaffold(modifier = Modifier.fillMaxSize()){innerPadding->
                    LoginPage(modifier = Modifier.padding(innerPadding), PatientViewModel)
                }
            }
        }
    }
}


@Composable
fun LoginPage(modifier: Modifier = Modifier, PatientViewModel: PatientViewModel) {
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

        LoginMenu(context, PatientViewModel)

    }
}

@Composable
fun LoginMenu(context:Context, PatientViewModel: PatientViewModel) {
    val loginresult by PatientViewModel.loginResult.collectAsState()

    LaunchedEffect(Unit) {
        PatientViewModel.loadPatientsFromCSV(context)
        PatientViewModel.loaduserIDs()
    }
    val userIDs by PatientViewModel.userIDs.collectAsState()
    var expanded by remember { mutableStateOf(false) }
    var selectedUserID by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val user by PatientViewModel.selectedPatient.collectAsState()
    var errorMessage by remember { mutableStateOf("") }

    LaunchedEffect(loginresult) {
        if (loginresult == true) {
            PatientViewModel.getPatientbyID(selectedUserID.toInt())
            val prefs = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
            with(prefs.edit()) {
                putInt("id", selectedUserID.toInt())
                putBoolean("isLoggedIn", true)
                apply()
            }
            context.startActivity(Intent(context, QuestionScreen()::class.java))
        }
        if (loginresult == false) {
            errorMessage = "Please check your ID and password again."
        }
    }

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
                if (userIDs?.isEmpty() == true) {
                    DropdownMenuItem(
                        text = { Text("No users found") },
                        onClick = { expanded = false })
                } else {
                    userIDs?.forEach { id ->
                        DropdownMenuItem(
                            text = { Text(id.toString()) },
                            onClick = {
                                selectedUserID = id.toString()
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(value = password,
            onValueChange = {password = it},
            label = { Text("Enter your password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            modifier = Modifier
                .size(300.dp, 80.dp)
                .padding(top = 20.dp),
            onClick = {
                if (selectedUserID.isNotBlank() && password.isNotBlank()) {
                    PatientViewModel.loginValidation(selectedUserID.toInt(), password)
                } else {
                    errorMessage = "Please fill in both fields."
                }
        }) { Text(text = "Login", fontSize = 20.sp)}



        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Button(
            modifier = Modifier
                .size(300.dp, 80.dp)
                .padding(top = 20.dp),
            onClick = {
                context.startActivity(Intent(context, RegisterScreen()::class.java))
            }) { Text(text = "Register", fontSize = 20.sp)}
    }
}


