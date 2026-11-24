package com.example.btvn_tuan2

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.tooling.preview.Preview

class Bai1Screen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Pracetice3()
                }
            }
        }
    }
}


@Composable
fun Pracetice3() {
//    ham quan ly trang thai
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }

    fun calculate(operator: String){
        val N1 = number1.toDoubleOrNull()
        val N2 = number2.toDoubleOrNull()
        if (N1 == null || N2 == null){
                resultText = "Vui lòng nhập đủ 2 số"
                return
        }

        val result = when (operator) {
            "+" -> N1 + N2
            "-" -> N1 - N2
            "*" -> N1 * N2
            "/" -> {
                if (N2 == 0.0){
                  resultText = "Không thể chia cho 0"
                    return
                }
                N1/N2
            } else -> 0.0
        }

        resultText = if (result % 1 == 0.0){
            result.toLong().toString()
        } else {
            String.format("%.2f", result)
        }

    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text (
            text = "Thực hành 03",
            fontFamily = FontFamily.Serif,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(80.dp))

//        Ô thứ nhất
        OutlinedTextField(
            value = number1,
            onValueChange = { number1 = it },
            placeholder = { Text(text = "Nhập số thứ nhất") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(16.dp))
//        các dấu
        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            CalculatorButton(
                symbol = "+",
                color = Color.Red
            )
            {
                calculate("+")
            }
            CalculatorButton(
                symbol = "-",
                color = Color.Cyan
            )
            {
                calculate("-")
            }
            CalculatorButton(
                symbol = "*",
                color = Color.Blue
            )
            {
                calculate("*")
            }
            CalculatorButton(
                symbol = "/",
                color = Color.Black
            )
            {
                calculate("/")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
//        ô thứ hai
        OutlinedTextField(
            value = number2,
            onValueChange = { number2 = it },
            placeholder = { Text (text = "Nhập số thứ hai") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer( modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text =
                    if (resultText.isEmpty())
                        "Kết quả:"
                    else
                        "Kết quả: $resultText",
                fontSize = 20.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}
@Composable
fun CalculatorButton(
    symbol: String,
    color: Color,
    onClick: () -> Unit
){
    Button (
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors( containerColor = color),
        modifier  = Modifier
            .size (width = 60.dp, height = 60.dp),
        contentPadding = PaddingValues(0.dp)
    ){
        Text (
            text = symbol,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Preview (showBackground = true, showSystemUi = true)
@Composable
fun Practice3Preview(){
    MaterialTheme {
        Pracetice3()
    }
}







