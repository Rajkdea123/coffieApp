package com.example.dream_decor
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.dream_decor.ui.theme.Dream_decorTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Dream_decorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    AppNavigation()

                }
            }
        }
    }
}
@Composable
fun SplashScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFF1E1E1E))
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg), contentDescription = "splash",
            modifier = Modifier
                .height(500.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.FillBounds
        )
        Text(
            text = "Time for a coffee break....",
            modifier = Modifier
                .padding(top = 18.5.dp)
                .fillMaxWidth(),
            fontSize = 24.sp,
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Your daily dose of fresh brew delivered to\n" +
                    "your doorstep. Start your coffee journey now!",
            modifier = Modifier
                .padding(top = 20.dp)
                .fillMaxWidth(),
            fontSize = 17.sp,
            color = Color.White,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Box(
            modifier = Modifier
                .padding(top = 80.dp)
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .background(color = Color(0xffE27D19), RoundedCornerShape(20.dp))
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) {
                 navController.navigate("home")
                },

            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Get Started",
                modifier = Modifier.padding(vertical = 14.dp),
                fontSize = 16.sp,
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
        }

    }
}

@Composable
fun HomePageUi(){
    Column() {
       CustomTopBar()
        Box (
            modifier = Modifier.padding(horizontal = 20.dp).offset(y=-36.dp)
        ){
            SearchBox()
        }
        HorizontalBox()
        Spacer(modifier = Modifier.height(20.dp))
        Homegrid()
    }

}

@Composable
fun SearchBox(){
    Card(
        modifier = Modifier
            .fillMaxWidth(),
//            .border(
//                width = 1.5.dp,
//                shape = RoundedCornerShape(16.dp),
//                color = Color.Gray
//            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(contentColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation =  1.5.dp)

    ){
        Row (
            modifier = Modifier.padding(start = 16.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(
                Icons.Filled.Search,
                modifier = Modifier.size(24.dp),
                contentDescription = "search Icon",
                tint = Color(0xff000000)
            )
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .background(
                        color = Color(0xffC67C4E),
                        RoundedCornerShape(12.dp)
                    )
            ){
                Icon(
                  Icons.Filled.Menu, contentDescription = "menu",
                    modifier = Modifier.padding(16.dp),
                )
            }
        }

    }
}
@Composable
fun HorizontalBox() {
    val item = listOf(
        "Cappucino",
        "Machiato",
        "latte",
        "Americano",
        "Espresso"
    )
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState(0)).padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item.forEachIndexed(){ index,data->
            SliderItem(index==0,data)
        }
    }

}

@Composable
fun SliderItem(isSelected: Boolean,text: String){
    Box(
        modifier = Modifier
            .height(40.dp)
            .background(
                color = if (isSelected) Color(0xffC67C4E) else Color.White,
                shape = RoundedCornerShape(30)
            )
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier,
            fontSize = 14.sp,
            color = if(isSelected)  Color.White else  Color(0xff2F4B4E),
            fontWeight = FontWeight.SemiBold,

            )
    }
}

@Composable
fun CustomTopBar() {
    val gradient = Brush.verticalGradient(
        listOf(
            Color(0xFF131313),
            Color(0xE0313131)

        )
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(161.dp)
            .background(brush = gradient),
        contentAlignment = Alignment.Center
    ) {

        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Column {
                Text(
                    text = "Location",
                    modifier = Modifier,

                    fontSize = 12.sp,
                    color = Color(0xffB7B7B7),
                    fontWeight = FontWeight.Normal,
                )
                Row {
                    Text(
                        text = "West, Balurghat",
                        modifier = Modifier
                            .padding(top = 4.dp),
                        fontSize = 14.sp,
                        color = Color(0xffDDDDDD),
                        fontWeight = FontWeight.Normal,
                    )
                    Icon(
                        Icons.Filled.KeyboardArrowDown, contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(start = 10.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = painterResource(id = R.drawable.person), contentDescription = null,
                modifier = Modifier.size(44.dp)
            )

        }

    }
}
@Preview
@Composable
fun Homegrid(
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(20) {
            HomePage()
        }
    }

}

@Composable
fun HomePage() {

    Column(
        modifier = Modifier
            .width(149.dp)
            .height(239.dp)

    ) {
        Box(
            modifier = Modifier
                .padding(6.dp)
                .size(height = 128.dp, width = 142.dp)
                .clip(
                    RoundedCornerShape(20.dp)
                )

        ) {
            Image(
                painter = painterResource(R.drawable.bg), contentDescription = "coffie",
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.FillBounds

            )
        }
        Text(
            text = "Cappucino",
            modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxWidth(),
            fontSize = 17.sp,
            color = Color.White,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center
        )
        Text(
            text = "with Chocolate",
            modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxWidth(),
            fontSize = 12.sp,
            color = Color(0xff9B9B9B),
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center
        )


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                "\$ 4.53",
                modifier = Modifier,
                fontSize = 18.sp,
                color = Color(0xffffffff),
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .padding(end = 2.dp)
                    .size(32.dp)
                    .background(color = Color(0xffC67C4E), RoundedCornerShape(10))


            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    tint = Color.White

                )
            }
        }
    }

}
@Composable
fun  AppNavigation(){
    val navController= rememberNavController()
    NavHost(
        navController= navController,
        startDestination = "splash"

    ){
        composable("splash") {
            SplashScreen(navController)
        }
        composable("home"){
            HomePageUi()
        }
    }
}


