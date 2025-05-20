package com.example.nutritrack_jimin_33557799

import android.content.Context
import android.content.Intent
import android.content.Intent.ACTION_SEND
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nutritrack_jimin_33557799.data.patient.PatientViewModel
import com.example.nutritrack_jimin_33557799.ui.theme.Nutritrack_Jimin_33557799Theme
import com.example.nutritrack_jimin_33557799.ui.theme.Typography
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import kotlin.getValue

class HomeScreen : ComponentActivity() {
    private val PatientViewModel: PatientViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nutritrack_Jimin_33557799Theme {
                val context = LocalContext.current
                val navController: NavHostController = rememberNavController()
                Scaffold(
                    bottomBar = {
                        HomeBottomAppBar(navController)
                    }
                ) { innerPadding ->
                    Column(modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                    ) {
                        MyNavHost(innerPadding, navController, PatientViewModel)
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyNavHost(innerPadding : PaddingValues, navController: NavHostController,  PatientViewModel: PatientViewModel){
    NavHost(
        navController = navController,
        startDestination = "Home"
    ){
        composable("Home") {
            HomeScreen(innerPadding, navController,  PatientViewModel)
        }

        composable("Insights") {
            InsightsScreen(innerPadding)
        }
    }
}


@Composable
fun HomeBottomAppBar(navController: NavHostController) {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf(
        "Home",
        "Insights"
    )

    NavigationBar(
        modifier = Modifier.fillMaxWidth()
    ) {
        items.forEachIndexed {index, item ->
            NavigationBarItem(
                icon = {
                    when (item) {
                        "Home" -> Icon(Icons.Filled.Home, contentDescription = "Home")
                        "Insights" -> Icon(Icons.Filled.Info, contentDescription = "Insights")
                    }
                },
                label = {Text(item)},
                selected = selectedItem == index,
                onClick = {
                    selectedItem = index
                    navController.navigate(item)
                }
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(innerPadding: PaddingValues, navController: NavHostController,  PatientViewModel: PatientViewModel) {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
    val userID = sharedPref.getInt("id", 0)
    PatientViewModel.getPatientbyID(userID)
    val user by PatientViewModel.selectedPatient.collectAsState()
    val name = user?.name
    val totalscore = if(user?.sex == "male"){
        user?.heifaTotalScoreMale
    } else {
        user?.heifaTotalScoreFemale
    }

    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Hello, $name", style = MaterialTheme.typography.bodySmall.copy(
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(top= 30.dp))

        Spacer(modifier = Modifier.height(10.dp))

        Row {
            Text("You can change your questionnaire response here:",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .size(285.dp, 50.dp)
                    .padding(top = 5.dp))
            Button(
                onClick = {
                context.startActivity(Intent(context,QuestionScreen::class.java))}
            ) {
                Icon(Icons.Filled.Edit, contentDescription = "Edit")
                Text("Edit")
            }
        }

        androidx.compose.foundation.Image(
            painter = painterResource(R.drawable.salad) , //image sourced from Canva
            contentDescription = "salad",
            modifier = Modifier
                .padding(5.dp)
                .size(300.dp)
        )

        Row{
            Text("My Score", style = Typography.bodySmall)

            Spacer(modifier = Modifier.width(20.dp))

            Box(
                modifier = Modifier.clickable { navController.navigate("Insights") }
                    .background(color = Color(0xFF0B9959))
                    .size(120.dp, 20.dp).clip(RoundedCornerShape(20.dp))
            ){
                Text("See all scores >", style = MaterialTheme.typography.bodySmall)
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text("Your Food Quality Score: $/100", style = MaterialTheme.typography.bodySmall)

        Spacer(Modifier.height(10.dp))

        Text("What is the Food Quality Score?",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 10.dp))

        Text(
            text =
            "Your Food Quality Score provides a snapshot of how well" +
                    " your eating patterns align with established food guidelines, helping " +
                    "you identify both strengths and opportunities for improvement in your diet."+
                    "This personalized measurement considers various food groups "+
                    "including vegetables, fruits, whole grains, and proteins to give "+
                    "you practical insights for making healthier food choices.",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 18.sp),
            modifier = Modifier.padding(13.dp)
        )

    }
}


@Composable
fun InsightsScreen(innerPadding: PaddingValues) {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("user_info", Context.MODE_PRIVATE)
    val userID = sharedPref.getString("ID", "")
    val scores = processScores(context, "userdata.csv", userID.toString())
    val scoreLabels = listOf(
        "Total",
        "Discretionary",
        "Vegetables",
        "Fruit",
        "Grains & Cereals",
        "Wholegrains",
        "Meat & Alternatives",
        "Dairy & Alternatives",
        "Sodium",
        "Alcohol",
        "Water",
        "Sugar",
        "Saturated Fat",
        "Unsaturated Fat"
    )

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(10.dp)) {

        Text("Insights: Food Score", style = MaterialTheme.typography.bodySmall.copy(
            fontSize = 17.sp, fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(10.dp))

        Spacer(modifier = Modifier.height(20.dp))

        for (i in 1 until  scoreLabels.size){
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(10.dp)
            ){
                Text(text = scoreLabels[i], style = MaterialTheme.typography.bodySmall.copy(
                    textAlign = TextAlign.Left
                ), modifier = Modifier.size(140.dp, 20.dp))

                if(scoreLabels[i] == "Alcohol" || scoreLabels[i] == "Water"){
                    LinearProgressIndicator(
                        progress = { scores[i].toFloat() / 5f },
                        modifier = Modifier.size(130.dp, 5.dp),
                        color = Color(0xFF0B9959),
                        strokeCap = StrokeCap.Round
                    )
                }else{
                    LinearProgressIndicator(
                        progress = { scores[i].toFloat() / 10f },
                        modifier = Modifier.size(130.dp, 5.dp),
                        color = Color(0xFF0B9959),
                        strokeCap = StrokeCap.Round
                    )
                }

                if(scoreLabels[i] == "Alcohol" || scoreLabels[i] == "Water"){
                    Text(text = "${scores[i]}/5",
                        style = MaterialTheme.typography.bodySmall.copy(
                            textAlign = TextAlign.Right),
                        modifier = Modifier.size(70.dp, 20.dp))
                }else{
                    Text(text = "${scores[i]}/10",
                        style = MaterialTheme.typography.bodySmall.copy(
                            textAlign = TextAlign.Right),
                        modifier = Modifier.size(70.dp, 20.dp))
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 50.dp)) {
            Text(text = scoreLabels[0], style = MaterialTheme.typography.bodySmall.copy(
                textAlign = TextAlign.Left
            ), modifier = Modifier.size(70.dp, 20.dp))

            LinearProgressIndicator(
                progress = { scores[0].toFloat() / 100f },
                modifier = Modifier.size(200.dp, 10.dp),
                color = Color(0xFF0B9959),
                strokeCap = StrokeCap.Round
            )

            Text(text = "${scores[0]}/100",
                style = MaterialTheme.typography.bodySmall.copy(
                    textAlign = TextAlign.Right),
                modifier = Modifier.size(80.dp, 20.dp))
        }

        Spacer(modifier = Modifier.height(30.dp))

        val shareText = buildString {
            for (i in 1 until scoreLabels.size) {
                append("${scoreLabels[i]}: ${scores[i]}\n")
            }
            append("${scoreLabels[0]}: ${scores[0]}/100\n")
        }

        Button(
            onClick = {
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.type = "text/plain"
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText)
                context.startActivity(Intent.createChooser(shareIntent, "Share scores via"))
            },
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Icon(Icons.Filled.MailOutline, contentDescription = "Share")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Share My Scores")
        }

        Button(
            onClick = {

            },
            modifier = Modifier.padding(top = 10.dp)
        ) {
            Icon(Icons.Filled.Build, contentDescription = "Upgrade")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Improve my diet")
        }
    }
}

fun getUserID(context: Context, currentUser: String): String {
    val sharedPref = context.getSharedPreferences("user_info", Context.MODE_PRIVATE)
    val userString = sharedPref.getString(currentUser, null)
    val userJson = userString?.let { JSONObject(it) }
    Log.d("HomeDebug", "currentUser: $currentUser")
    Log.d("HomeDebug", "userRawData: $userString")

    if (userJson != null) {
        return userJson.optString("ID", null.toString())
    }

    return "00"
}

fun getUserScore(context: Context, fileName: String, userID: String): String? {
    val assets = context.assets
    val inputStream = assets.open(fileName)
    val reader = BufferedReader(InputStreamReader(inputStream))

    reader.useLines { lines ->
        lines.drop(1).forEach { line ->
            val values = line.split(",")
            if (values[1] == userID){
                return if (values[2] == "Male") values[3] else values[4]
            }
        }
    }
    return null
}


fun processScores(context: Context, fileName: String, userID: String): List<String> {
    val scores = mutableListOf<String>()
    val assets = context.assets
    val inputStream = assets.open(fileName)
    val reader = BufferedReader(InputStreamReader(inputStream))
    val femaleHeifaIndexes = listOf(4, 6, 9, 20, 30, 34, 37, 41, 44, 47, 50, 54, 57, 60)
    val maleHeifaIndexes = listOf(3, 5, 8, 19, 29, 33, 36, 40, 43, 46, 49, 53, 56, 59)

    reader.useLines { lines ->
        lines.drop(1).forEach { line ->
            val values = line.split(",")
            if (values[1] == userID) {
                if(values[2] == "Female"){
                    femaleHeifaIndexes.forEach { index ->
                        scores.add(values[index])
                    }
                } else {
                    maleHeifaIndexes.forEach { index ->
                        scores.add(values[index])
                }
            }
        }
    }
    return scores
    }
}