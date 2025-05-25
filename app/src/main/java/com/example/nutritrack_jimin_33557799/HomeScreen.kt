package com.example.nutritrack_jimin_33557799

import android.content.Context
import android.content.Intent
import android.os.Bundle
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
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.nutritrack_jimin_33557799.data.foodintake.FoodIntakeViewModel
import com.example.nutritrack_jimin_33557799.data.genAI.GenAIViewModel
import com.example.nutritrack_jimin_33557799.data.genAI.UiState
import com.example.nutritrack_jimin_33557799.data.network.FruitResponseModel
import com.example.nutritrack_jimin_33557799.data.patient.PatientViewModel
import com.example.nutritrack_jimin_33557799.data.repository.FruitsRepostiory
import com.example.nutritrack_jimin_33557799.ui.theme.Nutritrack_Jimin_33557799Theme
import com.example.nutritrack_jimin_33557799.ui.theme.Typography
import kotlinx.coroutines.launch
import kotlin.getValue

class HomeScreen : ComponentActivity() {
    private val patientViewModel: PatientViewModel by viewModels()
    private val foodIntakeViewModel: FoodIntakeViewModel by viewModels()
    private val genAIViewmodel: GenAIViewModel by viewModels()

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
                        MyNavHost(innerPadding, navController, patientViewModel, genAIViewmodel)
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyNavHost(
    innerPadding: PaddingValues,
    navController: NavHostController,
    patientViewModel: PatientViewModel,
    genAIViewmodel: GenAIViewModel
){
    NavHost(
        navController = navController,
        startDestination = "Home"
    ){
        composable("Home") {
            HomeScreen(innerPadding, navController,  patientViewModel)
        }

        composable("Insights") {
            InsightsScreen(innerPadding, patientViewModel)
        }

        composable("NutriCoach") {
            NutriCoach(innerPadding, patientViewModel, genAIViewmodel)
        }

        composable("Settings") {
            Settings(innerPadding, patientViewModel)
        }
    }
}


@Composable
fun HomeBottomAppBar(navController: NavHostController) {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf(
        "Home",
        "Insights",
        "NutriCoach",
        "Settings"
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
                        "NutriCoach" -> Icon(Icons.Filled.Star, contentDescription = "NutriCoach")
                        "Settings" -> Icon(Icons.Filled.Build, contentDescription = "Settings")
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


@Composable
fun HomeScreen(innerPadding: PaddingValues, navController: NavHostController,  patientViewModel: PatientViewModel) {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
    val userID = sharedPref.getInt("id", 0)
    patientViewModel.getPatientbyID(userID)
    val user by patientViewModel.selectedPatient.collectAsState()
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
                modifier = Modifier
                    .clickable { navController.navigate("Insights") }
                    .background(color = Color(0xFF0B9959))
                    .size(120.dp, 20.dp)
                    .clip(RoundedCornerShape(20.dp))
            ){
                Text("See all scores >", style = MaterialTheme.typography.bodySmall)
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text("Your Food Quality Score: $totalscore/100", style = MaterialTheme.typography.bodySmall)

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
fun InsightsScreen(innerPadding: PaddingValues, patientViewModel: PatientViewModel) {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
    val userID = sharedPref.getInt("id", 0)
    patientViewModel.getPatientbyID(userID)
    val user by patientViewModel.selectedPatient.collectAsState()
    val sex = user?.sex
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
        "Unsaturated Fat"
    )
    patientViewModel.getScores(userID, sex.toString())
    val scores by patientViewModel.allScores.collectAsState()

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
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ){
                Text(text = scoreLabels[i], style = MaterialTheme.typography.bodySmall.copy(
                    textAlign = TextAlign.Left
                ), modifier = Modifier.size(140.dp, 20.dp))

                if(scoreLabels[i] == "Alcohol" || scoreLabels[i] == "Water"){
                    LinearProgressIndicator(
                        progress = { scores?.getOrNull(i)?.toFloat()?.div(5f) ?: 0f },
                        modifier = Modifier.size(130.dp, 5.dp),
                        color = Color(0xFF0B9959),
                        strokeCap = StrokeCap.Round
                    )
                }else{
                    LinearProgressIndicator(
                        progress = { scores?.getOrNull(i)?.toFloat()?.div(10f) ?: 0f },
                        modifier = Modifier.size(130.dp, 5.dp),
                        color = Color(0xFF0B9959),
                        strokeCap = StrokeCap.Round
                    )
                }

                if(scoreLabels[i] == "Alcohol" || scoreLabels[i] == "Water"){
                    Text(text = "${scores?.get(i)}/5",
                        style = MaterialTheme.typography.bodySmall.copy(
                            textAlign = TextAlign.Right),
                        modifier = Modifier.size(70.dp, 20.dp))
                }else{
                    Text(text = "${scores?.get(i)}/10",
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
                progress = { scores?.getOrNull(0)?.toFloat()?.div(100f) ?: 0f },
                modifier = Modifier.size(200.dp, 10.dp),
                color = Color(0xFF0B9959),
                strokeCap = StrokeCap.Round
            )

            Text(text = "${scores?.get(0)}/100",
                style = MaterialTheme.typography.bodySmall.copy(
                    textAlign = TextAlign.Right),
                modifier = Modifier.size(80.dp, 20.dp))
        }

        Spacer(modifier = Modifier.height(30.dp))

        val shareText = buildString {
            for (i in 1 until scoreLabels.size) {
                append("${scoreLabels[i]}: ${scores?.get(i)}\n")
            }
            append("${scoreLabels[0]}: ${scores?.get(0)}/100\n")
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
            Icon(Icons.Filled.Star, contentDescription = "Upgrade")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Improve my diet")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutriCoach(innerPadding: PaddingValues, patientViewModel: PatientViewModel, genAIViewModel: GenAIViewModel){
    val repository = FruitsRepostiory()
    var fruit by remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()
    var errorMessage by remember { mutableStateOf("") }
    var fruitInfo by remember { mutableStateOf<FruitResponseModel?>(null) }
    val userId = LocalContext.current.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE).getInt("id", 0)
    patientViewModel.getPatientbyID(userId)
    val user by patientViewModel.selectedPatient.collectAsState()
    var fruitScore =
        if(user?.sex == "Male"){
            user?.fruitHEIFAscoreMale
        }else{
            user?.fruitHEIFAscoreFemale
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) { if(fruitScore?.toInt() == 10) {
                Text(text = "Your fruit score is perfect! Keep up the great job.",
                    style = MaterialTheme.typography.bodySmall.copy(Color.White))

                AsyncImage(
                    model = "https://picsum.photos/seed/{seed}/1200/600",
                    contentDescription = "Random Image",
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxSize()
                )
            }else{
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    TextField(
                        value = fruit,
                        onValueChange = { fruit = it },
                        label = { Text("Enter fruit name") },
                        modifier = Modifier.padding(16.dp)
                    )

                    Button(
                        onClick = {
                            if(fruit.isNotEmpty()){
                                errorMessage = ""
                                coroutineScope.launch {
                                    val fetchedFruitInfo = repository.getFruit(fruit)
                                    if (fetchedFruitInfo != null) {
                                        fruitInfo = fetchedFruitInfo
                                    } else {
                                        errorMessage = "Fruit not found or network error"
                                    }
                                }
                            }
                            else{
                                errorMessage = "Please enter the name of the fruit"
                            }
                        },
                        modifier = Modifier
                            .padding(3.dp)
                            .size(200.dp, 30.dp)
                    ) {
                        Text("search",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 13.sp
                            ) )
                    }
                }

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

                fruitInfo?.nutritions?.let { nutrition ->
                    NutritionItem("Calories", nutrition.calories)
                    NutritionItem("Carbohydrates", nutrition.carbohydrates)
                    NutritionItem("Protein", nutrition.protein)
                    NutritionItem("Fat", nutrition.fat)
                    NutritionItem("Sugar", nutrition.sugar)
            }
        }
            Spacer(Modifier.height(15.dp))

            GenAITip(genAIViewModel)
    }
}

@Composable
fun Settings(innerPadding: PaddingValues, patientViewModel: PatientViewModel){
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
    val userID = sharedPref.getInt("id", 0)
    patientViewModel.getPatientbyID(userID)
    val user by patientViewModel.selectedPatient.collectAsState()
    val name = user?.name
    val phoneNo = user?.phoneNo

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(10.dp)
    ){
        Text(text = "Account",
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 20.sp,
                color = Color(0xFF75E973)
            ),
            textAlign = TextAlign.Left,
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth())

        Box( modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .background(Color.White, RectangleShape)
            .size(150.dp)
        ){
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ){
                Row(
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(10.dp)
                ) {
                    Icon(Icons.Filled.AccountCircle, contentDescription = "name")
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "$name",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 20.sp,
                            color = Color.Black,
                            textAlign = TextAlign.Center
                        )
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(10.dp)
                ) {
                    Icon(Icons.Filled.Phone, contentDescription = "phoneno")
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "$phoneNo",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 20.sp,
                            color = Color.Black
                        )
                    )
                }


                Row(
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(10.dp)
                ){
                    Icon(Icons.Filled.CheckCircle, contentDescription = "ID")
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(text = "$userID",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 20.sp,
                            color = Color.Black
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier
                .size(180.dp, 80.dp),
            onClick = {
                with(sharedPref.edit()) {
                    clear()
                    apply()
                }
                context.startActivity(Intent(context, LoginScreen::class.java))
            }) { Text(text = "Log out", fontSize = 20.sp)}
    }
}


@Composable
fun NutritionItem(label: String, value: Any?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .height(30.dp)
            .background(Color.White, shape = RoundedCornerShape(5.dp))
            .border(1.dp, Color.Gray, shape = RoundedCornerShape(5.dp))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier.padding(horizontal = 10.dp)
        ) {
            Text("$label: ", textAlign = TextAlign.Left, style = MaterialTheme.typography.bodySmall
                .copy(color = Color.Black), modifier = Modifier.padding(5.dp))
            Spacer(modifier = Modifier.width(20.dp))
            Text(value?.toString() ?: "-", style = MaterialTheme.typography.bodySmall
                .copy(color = Color.Black))
        }
    }
}

@Composable
fun GenAITip(genAIViewModel: GenAIViewModel = viewModel(), patientViewModel: PatientViewModel = viewModel() ){
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
    val userID = sharedPref.getInt("id", 0)

    LaunchedEffect(userID) {
        patientViewModel.getPatientbyID(userID)
    }

    val patient by patientViewModel.selectedPatient.collectAsState()

    val placeholderResult = "result"

    var result by rememberSaveable { mutableStateOf(placeholderResult) }

    val uiState by genAIViewModel.uiState.collectAsState()

    Row(
        modifier = Modifier.padding(10.dp),
    ){
        Button(

            onClick = {
                genAIViewModel.sendPrompt(patient)
            },
        ) {
            Text("AI generated tips for me")
        }
    }

    Row(
        modifier = Modifier.padding(10.dp)
    ) {
        if(uiState is UiState.Loading){
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterVertically))
        } else {
            var textColor = MaterialTheme.colorScheme.onSurface

            if (uiState is UiState.Error){
                textColor = MaterialTheme.colorScheme.error
                result = (uiState as UiState.Error).errorMessage
            }
            else if(uiState is UiState.Success){
                textColor = MaterialTheme.colorScheme.onSurface
                result = (uiState as UiState.Success).outputText
            }

            Text(
                text = result,
                textAlign = TextAlign.Start,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .padding(10.dp)
                    .weight(1f),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }

    Spacer(modifier = Modifier.height(15.dp))


    showAllTips(genAIViewModel)
}

@Composable
fun showAllTips(genAIViewModel: GenAIViewModel= viewModel()){
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("loginUserInfo", Context.MODE_PRIVATE)
    val userID = sharedPref.getInt("id", 0)

    val tips by genAIViewModel.userTips.collectAsState()

    var showDialog by remember { mutableStateOf(false) }

    LaunchedEffect(userID) {
        genAIViewModel.loadTipsForUser(userID)
    }

    Button(onClick = {showDialog = true}) {
        Text("All tips", style = MaterialTheme.typography.bodySmall.copy(color = Color.Black))
    }

    if(showDialog == true){
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Your Tips") },
            text = {
                if (tips.isNotEmpty()) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        tips.forEach {
                            Text("• ${tips}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(bottom = 8.dp))
                        }
                    }
                } else {
                    Text("No tips available. Generate one!")
                }
            },
            confirmButton = {
                Button(onClick = { showDialog = false }) {
                    Text("Close")
                }
            }
        )
    }

}