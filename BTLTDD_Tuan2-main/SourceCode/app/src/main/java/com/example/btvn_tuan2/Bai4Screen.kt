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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


data class StudentGrade(
    val name: String,
    val score: Double?
)

@Composable
fun Bai3Screen() {
    val students = listOf(
        StudentGrade("Nguyễn Văn An", 9.0),
        StudentGrade("Trần Thị Bình", 7.2),
        StudentGrade("Lê Minh Chi", null),
        StudentGrade("Phạm Quốc Dũng", 4.5),
        StudentGrade("Võ Thanh Em", 5.8)
    )

    var totalScore = 0.0
    var scoredCount = 0
    var noScoreCount = 0
    var goodCount = 0
    var maxScore = 0.0

    for (s in students) {
        if (s.score != null) {
            totalScore += s.score
            scoredCount++
            if (s.score >= 8.0) {
                goodCount++
            }

            if (s.score > maxScore) {
                maxScore = s.score
            }
        } else {
            noScoreCount++
        }
    }

    val avgScore = if (scoredCount > 0) totalScore / scoredCount else 0.0

    Scaffold(

        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF243B6B))
                    .padding(vertical = 18.dp, horizontal = 20.dp)
            ) {
                Text(
                    text = "Bảng điểm lớp",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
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
                colors = CardDefaults.cardColors(containerColor = Color(0xFF243B6B)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp, horizontal = 16.dp),
                ) {
                    Text(
                        text = "Điểm trung bình lớp",
                        color = Color(0xFFC3D1E8),
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    // làm tròn 2 chữ số thập phân
                    Text(
                        text = String.format("%.2f", avgScore),
                        color = Color.White,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // 3 Cột thống kê nhỏ bên dưới: Giỏi, Chưa có điểm, Cao nhất
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Giỏi", color = Color(0xFFC3D1E8), fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("$goodCount", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Chưa có điểm", color = Color(0xFFC3D1E8), fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("$noScoreCount", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Cao nhất", color = Color(0xFFC3D1E8), fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("$maxScore", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "DANH SÁCH - 5 SINH VIÊN",
                fontSize = 12.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 4.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))


            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                for (s in students) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            //bên trái: Tên & Xếp loại
                            Column {
                                Text(
                                    text = s.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                                Spacer(modifier = Modifier.height(3.dp))

                                // Dùng lại hàm Bài 2 hoặc tính xếp loại
                                val rankText: String
                                val rankColor: Color

                                if (s.score == null) {
                                    rankText = "Chưa có điểm"
                                    rankColor = Color.Gray
                                } else {
                                    rankText = getRankName(s.score)       //hàm getRankName của Bài 2
                                    rankColor = getRankTextColor(s.score) //hàm getRankTextColor của Bài 2
                                }

                                Text(
                                    text = rankText,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = rankColor
                                )
                            }


                            Text(
                                text = if (s.score != null) "${s.score}" else "—",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (s.score != null) Color.Black else Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Bai3Preview() {
    Bai3Screen()
}