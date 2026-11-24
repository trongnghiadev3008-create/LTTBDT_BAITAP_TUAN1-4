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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


fun getRankName(score: Double): String {
    return if (score < 0.0 || score > 10.0) {
        "Không hợp lệ"
    } else if (score >= 8.0) {
        "Giỏi"
    } else if (score >= 6.5) {
        "Khá"
    } else if (score >= 5.0) {
        "Trung bình"
    } else {
        "Yếu"
    }
}


fun getRankTextColor(score: Double): Color {
    return if (score < 0.0 || score > 10.0) {
        Color(0xFF757575)
    } else if (score >= 8.0) {
        Color(0xFF2E7D32)
    } else if (score >= 6.5) {
        Color(0xFF1565C0)
    } else if (score >= 5.0) {
        Color(0xFFE65100)
    } else {
        Color(0xFFC62828)
    }
}


fun getRankBgColor(score: Double): Color {
    return if (score < 0.0 || score > 10.0) {
        Color(0xFFEEEEEE)
    } else if (score >= 8.0) {
        Color(0xFFE8F5E9)
    } else if (score >= 6.5) {
        Color(0xFFE3F2FD)
    } else if (score >= 5.0) {
        Color(0xFFFFF3E0)
    } else {
        Color(0xFFFFEBEE)
    }
}

@Composable
fun Pratice3_2() {

    val mainScore = 8.5
    val mainRankName = getRankName(mainScore)
    val mainRankTextColor = getRankTextColor(mainScore)
    val mainRankBgColor = getRankBgColor(mainScore)

    val testScores = listOf(9.0, 7.0, 5.5, 3.0, 11.0)

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF243B6B))
                    .padding(vertical = 18.dp, horizontal = 20.dp)
            ) {
                Text(
                    text = "Xếp loại học lực",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF5F6F8))
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Điểm trung bình",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "$mainScore",
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    // khung nhãn xếp loại bo tròn to
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .background(mainRankBgColor, RoundedCornerShape(10.dp))
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = mainRankName,
                            color = mainRankTextColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "KIỂM TRA THÊM",
                fontSize = 12.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))


            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                for (score in testScores) {
                    val rankName = getRankName(score)
                    val textColor = getRankTextColor(score)
                    val bgColor = getRankBgColor(score)

                    val displayText = if (score % 1.0 == 0.0) {
                        "Điểm ${score.toInt()}"
                    } else {
                        "Điểm $score"
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = displayText,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.Black
                            )

                            // nhãn xếp loại nhỏ bên phải
                            Box(
                                modifier = Modifier
                                    .background(bgColor, RoundedCornerShape(6.dp))
                                    .padding(horizontal = 14.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = rankName,
                                    color = textColor,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Pracetice3_2Preview() {
    Pratice3_2()
}