package com.example.calculatorapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculatorapp.ui.theme.CalculatorAppTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    Calculator(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

@Composable
fun Calculator(modifier: Modifier){

    var firstValue by remember { mutableStateOf("") }
    var secondValue by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    fun evaluate(): String {
        val a = firstValue.toInt()
        val b = secondValue.toInt()
       return try{
            when (operator) {
                "+" -> return (a + b).toString()
                "-" -> return (a - b).toString()
                "*"-> return (a * b).toString()
                "/" -> if (b != 0) (a / b).toString() else "Err"
                else -> ""
            }
        } catch (e: Exception){
            "Err"
        }
    }


    val buttons = listOf(
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", "=", "+" , "C"
    )


    Column (modifier= Modifier.fillMaxSize(), Arrangement.Center,
        Alignment.CenterHorizontally
    ){

        Box(

        ){
            Text(
                text = if (result.isEmpty()) "$firstValue $operator $secondValue" else "$firstValue $operator $secondValue = $result",
                fontSize = 36.sp
            )
        }
        LazyVerticalGrid(columns = GridCells.Fixed(4), Modifier.padding(8.dp), contentPadding = PaddingValues(8.dp)) {
            items(
                buttons.size
            ){
                index ->  val symbol =   buttons[index]
                Button(onClick = {

                    when (symbol) {
                        in "0123456789" -> {
                            if (operator.isEmpty()) {
                                firstValue += symbol
                            } else {
                                secondValue += symbol
                            }
                        }
                        in listOf("+", "-", "*", "/") -> {
                            if (firstValue.isNotEmpty() && secondValue.isEmpty()) {
                                operator = symbol
                            }
                        }
                        "=" -> {
                            if (firstValue.isNotEmpty() && operator.isNotEmpty() && secondValue.isNotEmpty()) {
                                result = evaluate()
                            }
                        }
                        "C" -> {
                            firstValue = ""
                            secondValue = ""
                            operator = ""
                            result = ""
                        }
                    }
                },
                    modifier = Modifier
                        .padding(8.dp)
                        .aspectRatio(1f)) {
                    Text(text = symbol, fontSize = 24.sp)
                }
            }
    }

    }
}
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    CalculatorAppTheme {
//        Greeting("Android")
//    }
//}