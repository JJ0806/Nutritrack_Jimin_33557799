package com.example.nutritrack_jimin_33557799

import android.annotation.SuppressLint
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nutritrack_jimin_33557799.data.foodintake.FoodIntakeViewModel
import com.example.nutritrack_jimin_33557799.data.patient.PatientViewModel
import com.example.nutritrack_jimin_33557799.ui.theme.Nutritrack_Jimin_33557799Theme
import org.json.JSONObject
import java.util.Calendar
import kotlin.getValue

class QuestionScreen : ComponentActivity() {
    private val FoodIntakeViewModel: FoodIntakeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nutritrack_Jimin_33557799Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding->
                    QuestionScreen(modifier = Modifier.padding(innerPadding), FoodIntakeViewModel)
                }
            }
        }
    }
}


@Composable
fun QuestionScreen(modifier: Modifier = Modifier, FoodIntakeViewModel: FoodIntakeViewModel) {
    val mContext = LocalContext.current
    var selectedPersona by remember { mutableStateOf("") }
    val mealTime = remember { mutableStateOf("") }
    val sleepTime = remember { mutableStateOf("") }
    val wakeTime = remember { mutableStateOf("") }
    val timeList = remember {  mutableStateListOf("", "", "") }
    var chosenCategories: SnapshotStateMap<String, Boolean>
    var errorMessage by remember { mutableStateOf("") }
    val personaNames = listOf(
        "Health Devotee", "Mindful Eater", "Wellness Striver", "Balance Seeker",
        "Health Procrastinator", "Food Carefree"
    )
    val personaDescriptions = listOf(
        "I’m passionate about healthy eating & health plays a big part in my life. " +
                "I use social media to follow active lifestyle personalities or " +
                "get new recipes/exercise ideas. I may even buy superfoods or " +
                "follow a particular type of diet. I like to think I am super healthy.",
        "I’m health-conscious and being healthy and eating healthy is important to me. " +
                "Although health means different things to different people, " +
                "I make conscious lifestyle decisions about eating based on " +
                "what I believe healthy means. " +
                "I look for new recipes and healthy eating information on social media.",
        "I aspire to be healthy (but struggle sometimes). Healthy eating is hard work! " +
                "I’ve tried to improve my diet, but always find things that make it difficult to stick with the changes. " +
                "Sometimes I notice recipe ideas or healthy eating hacks, " +
                "and if it seems easy enough, I’ll give it a go.",
        "I try and live a balanced lifestyle, and I think that all foods are okay in moderation. " +
                "I shouldn’t have to feel guilty about eating a piece of cake now and again. " +
                "I get all sorts of inspiration from social media like finding out about " +
                "new restaurants, fun recipes and sometimes healthy eating tips.",
        "I’m contemplating healthy eating but it’s not a priority for me right now. " +
                "I know the basics about what it means to be healthy, but it doesn’t seem " +
                "relevant to me right now. I have taken a few steps to be healthier but I am not motivated to " +
                "make it a high priority because I have too many other things going on in my life.",
        "I’m not bothered about healthy eating. I don’t really see the point " +
                "and I don’t think about it. " +
                "I don’t really notice healthy eating tips or recipes and I don’t care what I eat.")
    val userID =  mContext.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE).getInt("id", 0)

    Column(
        modifier = Modifier.fillMaxWidth().padding(15.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(50.dp))

        chosenCategories = dietCategories()

        Spacer(modifier = Modifier.height(15.dp))

        PersonaDescription(personaNames, personaDescriptions)

        Spacer(modifier = Modifier.height(20.dp))

        selectedPersona = personaDropDown(personaNames)

        Spacer(modifier = Modifier.height(20.dp))

        Text("Timings", style = MaterialTheme.typography.bodySmall.copy(
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold))

        Spacer(modifier = Modifier.height(10.dp))

        Column(
            modifier = Modifier.fillMaxSize()) {
            Text("What time do you normally eat your biggest meal?",
                style = MaterialTheme.typography.bodySmall)

            TimePicker(mealTime)
            if (mealTime.value.isNotEmpty()){
                timeList[0] = mealTime.value
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text("What time do you go to sleep?",
                style = MaterialTheme.typography.bodySmall)

            TimePicker(sleepTime)
            if (sleepTime.value.isNotEmpty()){
                timeList[1] = sleepTime.value
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text("What time do you wake up in the morning?",
                style = MaterialTheme.typography.bodySmall)

            TimePicker(wakeTime)
            if (wakeTime.value.isNotEmpty()){
                timeList[2] = wakeTime.value
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                Button(
                    modifier = Modifier,
                    onClick = {
                        if (selectedPersona.isNotEmpty() && timeList.isNotEmpty() && chosenCategories.isNotEmpty()){
                            FoodIntakeViewModel.updateFoodIntakebyID(userID, chosenCategories)
                            FoodIntakeViewModel.updateTimes(userID, timeList)
                            FoodIntakeViewModel.updatePersona(userID, selectedPersona)
                            mContext.startActivity(Intent(mContext,HomeScreen::class.java))
                    }
                        else{
                            errorMessage = "Please fill in all the fields."
                        }
                    }
                ) {
                    Text("Save")
                }
            }
        }
    }
}


@Composable
fun dietCategories(): SnapshotStateMap<String, Boolean> {
    val foodCategories = listOf(
        "Vegetables", "Fruits", "Seafood", "Fish", "Grains", "Nuts/Seeds",
        "Red Meat", "Poultry", "Eggs"
    )
    val checkIndex = remember { mutableStateMapOf<String, Boolean>() }

    LaunchedEffect(Unit) {
        foodCategories.forEach { category ->
            checkIndex[category] = false
        }
    }

    Column() {
        Text(
            text = "Tick all the categories you can eat",
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        for (i in 0 until 3) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            )
            {
                for (j in 0 until 3) {
                    val index = i * 3 + j
                    val element = foodCategories[index]
                    Checkbox(
                        checked = checkIndex[element] ?: false,
                        onCheckedChange = { isChecked ->
                            checkIndex[element] = isChecked
                        }
                    )
                    Text(
                        text = element, modifier = Modifier.padding( end = 4.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }

    return checkIndex
}


@Composable
fun PersonaDescription(personaNames: List<String>, personaDescriptions: List<String>){
    data class PersonaImage(val imageID: Int)
    val showDialogMap = remember { mutableStateMapOf<String, Boolean>() }

    LaunchedEffect(Unit) {
        personaNames.forEach { names ->
            showDialogMap[names] = false
        }
    }

    Text(
        text = "Choose your Persona",
        style = MaterialTheme.typography.bodySmall.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
        modifier = Modifier.padding(vertical = 10.dp)
    )

    Text(text = "People can be broadly classified into 6 different types based on their eating preferences." +
            " Click on each button below to find out the different types, and select the type that best fits you!",
        style = MaterialTheme.typography.bodySmall.copy(fontSize = 15.sp)
    )

    Spacer(modifier = Modifier.height(10.dp))

    for (i in 0 until 2) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        )
        {
            for (j in 0 until 3) {
                val index = i * 3 + j
                val persona = personaNames[index]
                val personaDesc = personaDescriptions[index]
                Button(onClick = { showDialogMap[persona] = true },
                    modifier = Modifier
                        .wrapContentWidth()
                        .height(40.dp)
                        .padding(3.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp))
                    {
                    Text(text = persona, style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.5.sp))
                }
                val personaImages = listOf(
                    PersonaImage(R.drawable.persona_1),
                    PersonaImage(R.drawable.persona_2),
                    PersonaImage(R.drawable.persona_3),
                    PersonaImage(R.drawable.persona_4),
                    PersonaImage(R.drawable.persona_5),
                    PersonaImage(R.drawable.persona_6)
                )

                if (showDialogMap[persona] == true) {
                    AlertDialog(
                        onDismissRequest = {showDialogMap[persona] = false},
                        {
                            Column (
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = persona,
                                    style = MaterialTheme.typography.titleLarge,
                                    lineHeight = 50.sp)

                                androidx.compose.foundation.Image(
                                    painter = painterResource(id = personaImages[index].imageID),
                                    contentDescription = "persona $index",
                                    modifier = Modifier.size(200.dp)
                                )

                                Spacer(modifier = Modifier.height(15.dp))

                                Text(text = personaDesc,
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 15.sp, color = Color.Black))

                                Spacer(modifier = Modifier.height(10.dp))

                                Button(onClick = {showDialogMap[persona] = false}) {
                                    Text("Dismiss")
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun personaDropDown(personas : List<String>) : String {
    var expanded by remember { mutableStateOf(false) }
    var selectedPersona by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxWidth()
            .clickable { expanded = true }
            .border(1.dp, Color.Gray, shape = RoundedCornerShape(5.dp))
            .padding(16.dp)
    ) {
        Text(
            text = if (selectedPersona.isEmpty()) "Select Persona" else selectedPersona,
            style = MaterialTheme.typography.bodySmall
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            personas.forEach { persona ->
                DropdownMenuItem(
                    text = { Text(persona) },
                    onClick = {
                        selectedPersona = persona
                        expanded = false
                    }
                )
            }
        }
    }
    return selectedPersona
}

@Composable
fun TimePicker(mTime: MutableState<String>) {
    val mContext = LocalContext.current
    val mCalendar = Calendar.getInstance()
    val mHour = mCalendar.get(Calendar.HOUR_OF_DAY)
    val mMinute = mCalendar.get(Calendar.MINUTE)
    var showDialog by remember { mutableStateOf(false) }

    mCalendar.time = mCalendar.time

    Button(onClick = { showDialog = true }) {
        Text("Pick the time")
    }

    if (showDialog) {
        TimePickerDialog(
            mContext,
            { _, mHour: Int, mMinute: Int ->
                mTime.value = "$mHour:$mMinute"
                showDialog = false
            },
            mHour,
            mMinute,
            false
        ).show()
    }
}



