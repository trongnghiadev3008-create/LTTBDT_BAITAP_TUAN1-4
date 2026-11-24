package com.example.uicomponents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController
import coil.compose.AsyncImage

// ---------- Màu & route ----------
private val Blue = Color(0xFF2196F3)
private val ItemBg = Color(0xFFBBDEFB)

object Routes {
    const val WELCOME = "welcome"
    const val LIST = "list"
    const val TEXT = "text"
    const val IMAGE = "image"
    const val TEXTFIELD = "textfield"
    const val PASSWORD = "password"
    const val COLUMN = "column"
    const val ROW = "row"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { AppNav() } }
    }
}

// ---------- Navigation ----------
@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) { WelcomeScreen { nav.navigate(Routes.LIST) } }
        composable(Routes.LIST) { ComponentsListScreen(nav) }
        composable(Routes.TEXT) { DetailScaffold("Text Detail", nav) { TextDetail() } }
        composable(Routes.IMAGE) { DetailScaffold("Images", nav) { ImageDetail() } }
        composable(Routes.TEXTFIELD) { DetailScaffold("TextField", nav) { TextFieldDetail() } }
        composable(Routes.PASSWORD) { DetailScaffold("PasswordField", nav) { PasswordDetail() } }
        composable(Routes.COLUMN) { DetailScaffold("Column Layout", nav) { ColumnDetail() } }
        composable(Routes.ROW) { DetailScaffold("Row Layout", nav) { RowDetail() } }
    }
}

// ---------- Màn 1: Welcome ----------
@Composable
fun WelcomeScreen(onReady: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        // Thêm logo Jetpack Compose vào res/drawable với tên jetpack_compose.png
        Image(
            painter = painterResource(R.drawable.jetpack_compose),
            contentDescription = null,
            modifier = Modifier.size(150.dp)
        )
        Spacer(Modifier.height(24.dp))
        Text("Jetpack Compose", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(Modifier.height(8.dp))
        Text(
            "Jetpack Compose is a modern UI toolkit for building native Android " +
                "applications using a declarative programming approach.",
            fontSize = 12.sp,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.weight(1f))
        Button(
            onClick = onReady,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) { Text("I'm ready") }
    }
}

// ---------- Màn 2: Danh sách ----------
@Composable
fun ComponentsListScreen(nav: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            "UI Components List", color = Blue, fontSize = 20.sp,
            fontWeight = FontWeight.Medium, modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))

        SectionTitle("Display")
        ComponentItem("Text", "Displays text") { nav.navigate(Routes.TEXT) }
        ComponentItem("Image", "Displays an image") { nav.navigate(Routes.IMAGE) }

        SectionTitle("Input")
        ComponentItem("TextField", "Input field for text") { nav.navigate(Routes.TEXTFIELD) }
        ComponentItem("PasswordField", "Input field for passwords") { nav.navigate(Routes.PASSWORD) }

        SectionTitle("Layout")
        ComponentItem("Column", "Arranges elements vertically") { nav.navigate(Routes.COLUMN) }
        ComponentItem("Row", "Arranges elements horizontally") { nav.navigate(Routes.ROW) }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(title, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 12.dp, bottom = 6.dp))
}

@Composable
fun ComponentItem(title: String, desc: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(ItemBg)
            .clickable { onClick() }
            .padding(12.dp)
    ) {
        Text(title, fontWeight = FontWeight.SemiBold)
        Text(desc, fontSize = 14.sp)
    }
}

// ---------- Khung chung cho màn chi tiết ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScaffold(title: String, nav: NavController, content: @Composable () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title, color = Blue) },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Blue)
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize().padding(16.dp)) { content() }
    }
}

// ---------- Text Detail ----------
@Composable
fun TextDetail() {
    val styled = buildAnnotatedString {
        append("The ")
        withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough, fontWeight = FontWeight.Medium)) {
            append("quick ")
        }
        withStyle(SpanStyle(color = Color(0xFFCC7A00), fontSize = 36.sp)) { append("Brown\n") }
        append("fox ")
        withStyle(SpanStyle(letterSpacing = 6.sp)) { append("jumps ") }
        withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)) { append("over\n") }
        withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append("the ") }
        withStyle(SpanStyle(fontFamily = FontFamily.Cursive, fontStyle = FontStyle.Italic)) { append("lazy ") }
        append("dog.")
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(styled, fontSize = 30.sp, lineHeight = 48.sp)
    }
}

// ---------- Image Detail ----------
@Composable
fun ImageDetail() {
    val url = "https://giaothongvantaitphcm.edu.vn/wp-content/uploads/2025/01/Logo-GTVT.png"
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Ảnh từ URL (cần coil + quyền INTERNET)
        AsyncImage(
            model = url,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(180.dp),
            contentScale = ContentScale.Fit
        )
        Text(
            url, fontSize = 11.sp, textDecoration = TextDecoration.Underline,
            textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 8.dp)
        )
        Spacer(Modifier.height(16.dp))
        // Ảnh trong app: bỏ file vào res/drawable với tên uth_campus.jpg
        Image(
            painter = painterResource(R.drawable.uth_campus),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(180.dp),
            contentScale = ContentScale.Crop
        )
        Text("In app", fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
    }
}

// ---------- TextField Detail ----------
@Composable
fun TextFieldDetail() {
    var text by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            placeholder = { Text("Thông tin nhập") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        // Tự động cập nhật theo nội dung TextField
        Text(
            text = if (text.isEmpty()) "Tự động cập nhật dữ liệu theo textfield" else text,
            color = Color.Red, fontSize = 12.sp
        )
    }
}

// ---------- PasswordField Detail ----------
@Composable
fun PasswordDetail() {
    var pass by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            placeholder = { Text("Mật khẩu") },
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// ---------- Column Detail ----------
@Composable
fun ColumnDetail() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        repeat(4) { i ->
            Box(
                Modifier.fillMaxWidth().height(60.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (i % 2 == 0) Color(0xFF90CAF9) else Color(0xFF448AFF))
            )
        }
    }
}

// ---------- Row Detail ----------
@Composable
fun RowDetail() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(4) {
            Row(
                modifier = Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFF2F2F2))
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(Color(0xFF90CAF9), Color(0xFF448AFF), Color(0xFF90CAF9)).forEach { c ->
                    Box(
                        Modifier.weight(1f).height(48.dp)
                            .clip(RoundedCornerShape(8.dp)).background(c)
                    )
                }
            }
        }
    }
}
