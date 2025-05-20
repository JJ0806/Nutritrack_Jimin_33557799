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


class RegisterScreen : ComponentActivity() {
    private val PatientViewModel: PatientViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nutritrack_Jimin_33557799Theme {
                Registerpage(modifier = Modifier.fillMaxSize(), PatientViewModel)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Registerpage(modifier: Modifier = Modifier, PatientViewModel: PatientViewModel) {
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
            modifier = Modifier.size(160.dp)
        )

        Text(text = "Please register your account",
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 36.sp,
                color = Color(0xFF75E973)
            ),
            lineHeight = 50.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(10.dp).fillMaxWidth())

        RegisterMenu(context, PatientViewModel)

    }
}

@Composable
fun RegisterMenu(context:Context, PatientViewModel: PatientViewModel) {
    val registerResult by PatientViewModel.registerResult.collectAsState()
    LaunchedEffect(Unit) {
        PatientViewModel.loaduserIDs()
    }
    val userIDs by PatientViewModel.userIDs.collectAsState()
    var expanded by remember { mutableStateOf(false) }
    var selectedUserID by remember { mutableStateOf("") }
    var phoneNo by remember { mutableStateOf("") }
    val user by PatientViewModel.selectedPatient.collectAsState()
    var confirmpassword by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }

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

        OutlinedTextField(value = name,
            onValueChange = {name = it},
            label = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(value = phoneNo,
            onValueChange = {phoneNo = it},
            label = { Text("Enter your Phone number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )


        OutlinedTextField(value = password,
            onValueChange = {password = it},
            label = { Text("Enter your password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(value = confirmpassword,
            onValueChange = {confirmpassword = it},
            label = { Text("Confirm your password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            modifier = Modifier
                .size(300.dp, 80.dp)
                .padding(top = 20.dp),
            onClick = {
                context.startActivity(Intent(context, LoginScreen()::class.java))
            }) { Text(text = "Back to Login", fontSize = 20.sp)}

        Button(
            modifier = Modifier
                .size(300.dp, 80.dp)
                .padding(top = 20.dp),
            onClick = {
                if(selectedUserID.isNotBlank() && phoneNo.isNotBlank() && password.isNotBlank() && confirmpassword.isNotBlank() && name.isNotBlank()){
                    PatientViewModel.registerValidation(selectedUserID.toInt(), phoneNo, password, confirmpassword, name)
                }
                else{
                    errorMessage = "Please fill in all fields."
                }
            }) { Text(text = "Register", fontSize = 20.sp)}

        LaunchedEffect(registerResult) {
            if (registerResult==true) {
                context.startActivity(Intent(context, LoginScreen::class.java))
            }
            if (registerResult==false) {
                errorMessage = "Please check your input again."
            }
        }

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}


