package com.example.composeplayground

import android.graphics.pdf.models.ListItem
import android.media.Image
import android.os.Bundle
import android.widget.RadioGroup
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
data class Route1 (
    var text: String
)
@Serializable
data class Route2 (
    var text: String
)
@Serializable
data class Route3 (
    var text: String
)

//class Data{var text by mutableStateOf("")}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashscreen = installSplashScreen()
        var keepSplashScreen = true
        super.onCreate(savedInstanceState)
        splashscreen.setKeepOnScreenCondition { keepSplashScreen }
        lifecycleScope.launch {
            delay(5000)
            keepSplashScreen = false
        }
        setContent {
            val navCtl = rememberNavController()
            MaterialTheme(
                colorScheme = if(isSystemInDarkTheme()) darkColorScheme() else lightColorScheme(),
            ){
                NavHost(navCtl, startDestination = Route1("")){
                    composable<Route1>{
                        Screen1(navCtl, it.toRoute<Route1>())
                    }
                    composable<Route2>{
                        Screen2(navCtl, it.toRoute<Route2>())
                    }
                    composable<Route3>{
                        Screen3(navCtl, it.toRoute<Route3>())
                    }
                }
            }

        }
    }
}

@Composable
fun Screen1(controller: NavHostController, args: Route1) {
    var text by remember { mutableStateOf(args.text) }
    var selected by remember { mutableIntStateOf(0) }
    var text2 by remember { mutableStateOf("") }
    Column(
        Modifier
            .fillMaxSize()
            .background(Color.Red)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
    {
        TextField(text, {newVal -> text = newVal})
        Button(onClick = {controller.navigate(Route2(args.text))
        {
            popUpTo(Route1(text)) {
                inclusive = true
            }}
        }
        ){
            Text("przejdź do licznika")
        }
        RadioButton(selected = (selected == 1), onClick = {
            selected = 1
            text2 = "wybrano 1"
        })
        RadioButton(selected = (selected == 2), onClick = {
            selected = 2
            text2 = "wybrano 2"
        })
        RadioButton(selected = (selected == 3), onClick = {
            selected = 3
            text2 = "wybrano 3"
        })
        RadioButton(selected = (selected == 4), onClick = {
            selected = 4
            text2 = "wybrano 4"
        })
        Text(text2)
    }
}
@Composable
fun Screen2(controller: NavHostController, args: Route2) {
    var text by remember { mutableStateOf(args.text) }
    var count = remember { mutableIntStateOf(0) }
    var counterText by remember { mutableStateOf("count: ${count.intValue}") }
    Column(
        Modifier
            .fillMaxSize()
            .background(Color.Green)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
    {
        TextField(text, {newVal -> text = newVal})
        Button(onClick = {controller.navigate(Route3(text)){
            popUpTo(Route2(text)) {
                inclusive = true
            }}}
        ){
            Text("Let's go gambling!")
        }
        Text(counterText, Modifier.clickable{
            count.intValue++
            counterText = "count: ${count.intValue}"
        })
    }
}
@Composable
fun Screen3(controller: NavHostController, args: Route3) {
    var text by remember { mutableStateOf(args.text) }
    var moneta = remember { mutableStateOf(R.drawable.moneta_2_zl_okret_podwodny_orzel___2012_rok) }
    Column(
        Modifier
            .fillMaxSize()
            .background(Color.Blue)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
    {
        TextField(text, {newVal -> text = newVal})
        Button(onClick = {controller.navigate(Route1(text)){
            popUpTo(Route3(text)) {
                inclusive = true
            }}}
        ){
            Text("Przejdź do guzików")
        }
        Box(modifier = Modifier.size(100.dp)){
            Image(painter = painterResource(moneta.value), contentDescription = null, modifier = Modifier.clickable{
                moneta.value = listOf(R.drawable.moneta_2_zl_okret_podwodny_orzel___2012_rok, R.drawable.c4m9k6qqtgtyn36c6tmz4jfc9j862h76_wm).random()
            })
        }
    }
}
