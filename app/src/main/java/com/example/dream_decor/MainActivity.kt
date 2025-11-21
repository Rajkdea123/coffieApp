package com.example.dream_decor

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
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


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoffeePage(navController: NavController) {

    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val imageHeight = screenHeight * 0.5f   // responsive height

    Box(modifier = Modifier.fillMaxSize()) {


        Image(
            painter = painterResource(id = R.drawable.coffiefull),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(imageHeight),
            contentScale = ContentScale.Crop
        )


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = imageHeight),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Espresso Coffee",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.W600,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "with Chocolate",
                        color = Color.Black,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.W400
                    )

                }
                Spacer(modifier = Modifier.weight(1f))
                RatingWithStar(
                    "4.5", "2.330"
                )
            }
            Spacer(modifier = Modifier.height(22.dp))
            HorizontalDivider(
                thickness = 1.dp, color = Color(0xffEAEAEA)

            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "Description",
                fontSize = 16.sp,
                fontWeight = FontWeight.W600,
                color = Color(0xff000000)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "A cappuccino is an approximately 150 ml (5 oz) \n" + "beverage, with 25 ml of espresso coffee and\n" + " 85ml of fresh milk the fo.. Read More",
                fontSize = 14.sp,
                fontWeight = FontWeight.W300,
                color = Color(0xff000000)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                "Size", fontSize = 16.sp, fontWeight = FontWeight.W600, color = Color(0xff000000)
            )
            Spacer(modifier = Modifier.height(20.dp))
            SizeSelector()
            Spacer(modifier = Modifier.height(20.dp))
            PriceAndButton()
        }



        TopAppBar(
            title = {},
            navigationIcon = {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(
                        Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = null
                    )
                }
            },
            actions = {
                Image(
                    painterResource(R.drawable.heart),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 20.dp)
                        .size(28.dp)
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
            modifier = Modifier.statusBarsPadding()
        )
    }
}

@Composable
fun PriceAndButton() {
    Row(
        horizontalArrangement = Arrangement.Center
    ) {
        Column {
            Text(
                "Price", fontSize = 14.sp, fontWeight = FontWeight.W400, color = Color(0xff9B9B9B)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                "$4.53", fontWeight = FontWeight.W600, fontSize = 18.sp, color = Color(0xffE27D19)
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Surface(
            modifier = Modifier, shape = RoundedCornerShape(30.dp), color = Color(0xffE27D19)

        ) {
            Text(
                "Buy Now",
                fontSize = 16.sp,
                fontWeight = FontWeight.W600,
                color = Color.White,
                modifier = Modifier.padding(
                    horizontal = 64.dp, vertical = 16.dp
                )
            )
        }
    }
}


@Composable
fun SizeSelector(
    selectedSize: String = "M", onSizeSelected: (String) -> Unit = {}

) {
    val sizes = listOf("S", "M", "L")
    Row(
        horizontalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        sizes.forEach { size ->
            SizeItem(size = size, isSelected = size == selectedSize, onClick = {
                onSizeSelected(size)
            })
        }
    }
}

@Composable
fun SizeItem(
    size: String, isSelected: Boolean, onClick: () -> Unit
) {
    Surface(
        modifier = Modifier

            .clickable(
                interactionSource = remember { MutableInteractionSource() }, indication = null
            ) { onClick() }, shape = RoundedCornerShape(12.dp), border = BorderStroke(
            width = 1.dp, color = if (isSelected) Color(0xffE27D19) else Color(0xffDEDEDE)
        ), color = if (isSelected) Color(0xffFFF5EE) else Color.White
    ) {
        Text(
            text = size,
            modifier = Modifier.padding(
                horizontal = 42.dp, vertical = 10.dp
            ),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) Color(0xffE27D19) else Color(0xff2F2D2C)
        )
    }
}

@Composable
fun RatingWithStar(
    rating: String, reviewCount: String
) {
    val startId = "start"
    val annotated = buildAnnotatedString {
        appendInlineContent(startId)
        withStyle(
            SpanStyle(
                fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = Color.Black
            )
        ) {
            append(rating)
        }
        append(" ")
        append(" ")
        withStyle(
            SpanStyle(
                fontSize = 14.sp, color = Color(0xff2F2D2C)
            )
        ) {
            append("($reviewCount)")
        }
    }
    val inlineContent = mapOf(startId to InlineTextContent(
        Placeholder(
            width = 24.sp,
            height = 24.sp,
            placeholderVerticalAlign = PlaceholderVerticalAlign.Center
        )
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = "Star",
            tint = Color(0xffE27D19)
        )
    })
    Text(text = annotated, inlineContent = inlineContent)
}

@Composable
fun SplashScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFF1E1E1E))
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg),
            contentDescription = "splash",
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
            text = "Your daily dose of fresh brew delivered to\n" + "your doorstep. Start your coffee journey now!",
            modifier = Modifier
                .padding(top = 20.dp)
                .fillMaxWidth(),
            fontSize = 17.sp,
            color = Color.White,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Box(modifier = Modifier
            .padding(top = 80.dp)
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .background(color = Color(0xffE27D19), RoundedCornerShape(20.dp))
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }) {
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
fun HomePageUi(navController: NavController) {
    Column {
        CustomTopBar()
        Box(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .offset(y = -36.dp)
        ) {
            SearchBox()
        }
        HorizontalBox()
        Spacer(modifier = Modifier.height(20.dp))
        Homegrid(
            onItemClick = {
                navController.navigate("coffiePage")
            }
        )
    }

}

@Composable
fun SearchBox() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(contentColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)

    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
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
                        color = Color(0xffC67C4E), RoundedCornerShape(12.dp)
                    )
            ) {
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
        "Cappucino", "Machiato", "latte", "Americano", "Espresso"
    )
    Row(
        modifier = Modifier
            .horizontalScroll(rememberScrollState(0))
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item.forEachIndexed { index, data ->
            SliderItem(index == 0, data)
        }
    }

}

@Composable
fun SliderItem(isSelected: Boolean, text: String) {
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
            color = if (isSelected) Color.White else Color(0xff2F4B4E),
            fontWeight = FontWeight.SemiBold,

            )
    }
}

@Composable
fun CustomTopBar() {
    val gradient = Brush.verticalGradient(
        listOf(
            Color(0xFF131313), Color(0xE0313131)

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
                        modifier = Modifier.padding(top = 4.dp),
                        fontSize = 14.sp,
                        color = Color(0xffDDDDDD),
                        fontWeight = FontWeight.Normal,
                    )
                    Icon(
                        Icons.Filled.KeyboardArrowDown,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(start = 10.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = painterResource(id = R.drawable.person),
                contentDescription = null,
                modifier = Modifier.size(44.dp)
            )

        }

    }
}

@Composable
fun Homegrid(
    onItemClick: () -> Unit,


) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.padding(horizontal = 20.dp)

    ) {
        items(20) {
            HomePage(onItemClick)
        }
    }

}

@Preview(showBackground = true)
@Composable
fun HomePagePreview() {
    Homegrid(
        onItemClick = {}   // empty lambda for preview
    )
}

@Composable
fun HomePage(
    onItemClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .width(149.dp)
            .height(239.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() }, indication = null
            ) {
                onItemClick()
            },
        horizontalAlignment = Alignment.Start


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
                painter = painterResource(R.drawable.bg),
                contentDescription = "coffie",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds

            )
        }
        Text(
            text = "Cappucino",
            modifier = Modifier
                .padding(top = 4.dp, start = 20.dp)
                .fillMaxWidth(),
            fontSize = 17.sp,
            color = Color(0xff2F2D2C),
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Start
        )
        Text(
            text = "with Chocolate",
            modifier = Modifier
                .padding(top = 2.dp, start = 20.dp)
                .fillMaxWidth(),
            fontSize = 12.sp,
            color = Color(0xff9B9B9B),
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Start
        )


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp)
        ) {
            Text(
                "\$ 4.53",
                modifier = Modifier,
                fontSize = 18.sp,
                color = Color(0xff2F4B4E),
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(modifier = Modifier.width(60.dp))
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
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = "splash"

    ) {
        composable("splash") {
            SplashScreen(navController)
        }
        composable("home") {
            HomePageUi(navController)
        }
        composable("coffiePage") {
            CoffeePage(navController)
        }

    }
}


