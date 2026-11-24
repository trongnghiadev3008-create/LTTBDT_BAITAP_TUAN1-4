package com.example.btvn_tuan2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


data class Student (
    val name: String,
    val email: String?,
    val phone: String?
)

@Composable
fun Pracetice3_1 (){
    val students = listOf(
        Student ("Nguyễn Văn A",null, "0123456789" ),
        Student ("Nguyễn Thị C","nguyenc@gmail.com", "0123456789" ),
        Student ("Trần Văn B",null, "0123456789" ),
        Student ("Lê Văn D","levan@gmail.com", null ),
        Student ("Phạm Thị E",null, null ),
    )
    var missingEmailCount = 0
    for (s in students){
        if (s.email == null){
            missingEmailCount++
        }
    }
    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF243B6B))
                    .padding(
                        horizontal = 20.dp,
                        vertical = 18.dp
                    )
            )
            Text (
                text ="Danh sách sinh viên",
                fontFamily = FontFamily.Serif,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp, vertical = 24.dp)
                .verticalScroll(rememberScrollState()) //cho phép cuộn trang
        ) {
            for (student in students){
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) //đổ bóng
                ){
                    Column( modifier = Modifier.padding(16.dp)) {
                        Text (
                            text = student.name,
                            fontSize = 16.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(6.dp))
                        Row {
                            Text (text = "Email:" , fontSize = 14.sp, color = Color.DarkGray)
                            Text (
                                text = student.email ?: "Chưa cập nhật",
                                fontSize = 14.sp,
                                color = if (student.email == null) Color.Red else Color.DarkGray
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row {
                            Text (text = "Phone:" , fontSize = 14.sp, color = Color.DarkGray)
                            Text (
                                text = student.phone ?: "Chưa cập nhật",
                                fontSize = 14.sp,
                                color = if (student.phone == null) Color.Red else Color.DarkGray
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Card (
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8EEF8))
            ){
                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row {
                        Text (
                            text = "Tổng ",
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Gray
                        )
                        Text (
                            text ="${students.size} sinh viên",
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                    Row {
                        Text (
                            text = "Thiếu email: ",
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Gray
                        )
                        Text (
                            text = missingEmailCount.toString(),
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            color = Color.Red
                        )
                    }
                }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Pracetice3_1Preview() {
    Pracetice3_1()
}