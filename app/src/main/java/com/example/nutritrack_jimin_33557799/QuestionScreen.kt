package com.example.nutritrack_jimin_33557799

import android.annotation.SuppressLint
import android.app.TimePickerDialog
import android.content.Context
import android.os.Bundle
import android.widget.TimePicker
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nutritrack_jimin_33557799.ui.theme.Nutritrack_Jimin_33557799Theme
import com.example.nutritrack_jimin_33557799.ui.theme.Title
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment
import java.sql.Array
import java.sql.Time
import java.util.Calendar

class QuestionScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nutritrack_Jimin_33557799Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding->
                    QuestionScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@SuppressLint("CommitPrefEdits")
@Preview
@Composable
fun QuestionScreen(modifier: Modifier = Modifier) {
    val mContext = LocalContext.current
    var isChecked by remember { mutableStateOf(false) }
    val mTime = remember { mutableStateOf("") }
    val TimeList = remember { mutableListOf<String>() }
    var mTimePickerDialog = timePicker(mTime)
    val sharedPref = mContext.getSharedPreferences("user_info", Context.MODE_PRIVATE).edit()


    Column(
        modifier = Modifier.fillMaxWidth().padding(30.dp),
        verticalArrangement = Arrangement.Center
    ) {

        DietCategories()

        Spacer(modifier = Modifier.height(15.dp))

        PersonaDescription()

        Text("Timings", style = MaterialTheme.typography.bodySmall.copy(
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold))

        Spacer(modifier = Modifier.height(10.dp))

        Column(modifier = Modifier.fillMaxSize()) {
            Text("What time do you normally eat your biggest meal?",
                style = MaterialTheme.typography.bodySmall)

            Button(
                onClick = { mTimePickerDialog.show() },
            ){
                Text("Pick the time")
            }
            if (mTime.value.isNotEmpty()){
                TimeList[0] = mTime.value
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text("What time do you go to sleep?",
                style = MaterialTheme.typography.bodySmall)

            Button(
                onClick = { mTimePickerDialog.show() },
            ){
                Text("Pick the time")
            }
            if (mTime.value.isNotEmpty()){
                TimeList[1] = mTime.value
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text("What time do you wake up in the morning?",
                style = MaterialTheme.typography.bodySmall)

            Button(
                onClick = { mTimePickerDialog.show() },
            ){
                Text("Pick the time")
            }
            if (mTime.value.isNotEmpty()){
                TimeList[2] = mTime.value
            }
        }
        Button(onClick = {
            val sharedPref =
                mContext.getSharedPreferences("user_info", Context.MODE_PRIVATE).edit()

            sharedPref.putString("mealtime", TimeList[0])
            sharedPref.putString("sleeptime", TimeList[1])
            sharedPref.putString("waketime", TimeList[2])



        }) { Text("Save") }
    }
}

@Preview
@Composable
fun DietCategories() {
    val foodCategories = listOf(
        "Vegetables", "Fruits", "Seafood", "Fish", "Grains", "Nuts/Seeds",
        "Red Meat", "Poultry", "Eggs"
    )

    val checkIndex = remember { mutableStateMapOf<String, Boolean>() }

    LaunchedEffect(Unit) {
        foodCategories.forEach { category ->
            checkIndex.putIfAbsent(category, false)
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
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
    }

@Preview
@Composable
fun PersonaDescription(){
    var isChecked by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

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

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(onClick = { showDialog = true }) {
            Text(text = "Health devotee")
        }
        if (showDialog) {
            AlertDialog(
                onDismissRequest = {showDialog = false},
                {
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = "Health Devotee",
                            style = MaterialTheme.typography.titleLarge,
                            lineHeight = 50.sp)

                        androidx.compose.foundation.Image(
                            painter = painterResource(id = R.drawable.persona_1),
                            contentDescription = "persona 1",
                            modifier = Modifier.size(200.dp)
                        )

                        Spacer(modifier = Modifier.height(15.dp))

                        Text("I’m passionate about healthy eating & health plays a big part in my life. " +
                                "I use social media to follow active lifestyle personalities or get new recipes/exercise ideas. " +
                                "I may even buy superfoods or follow a particular type of diet. " +
                                "I like to think I am super healthy.",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 15.sp))

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(onClick = {showDialog = false}) {
                            Text("Dismiss")
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun timePicker(mTime: MutableState<String>): TimePickerDialog{
    val mContext = LocalContext.current
    val mCalendar = Calendar.getInstance()

    val mHour = mCalendar.get(Calendar.HOUR_OF_DAY)
    val mMinute = mCalendar.get(Calendar.MINUTE)

    mCalendar.time = mCalendar.time

    return TimePickerDialog(
        mContext,
        {_, mHour: Int, mMinute : Int ->
            mTime.value = "$mHour:$mMinute"
        }, mHour, mMinute, false
    )
}