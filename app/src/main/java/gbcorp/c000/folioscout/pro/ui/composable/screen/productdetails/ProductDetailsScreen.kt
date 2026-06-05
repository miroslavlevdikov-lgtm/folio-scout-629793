package gbcorp.c000.folioscout.pro.ui.composable.screen.productdetails

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Grade
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Redeem
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlinx.coroutines.delay
import gbcorp.c000.folioscout.pro.ui.state.DataUiState
import gbcorp.c000.folioscout.pro.ui.theme.*
import gbcorp.c000.folioscout.pro.ui.viewmodel.ProductDetailsViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    productId: Int,
    onNavigateBack: () -> Unit,
    viewModel: ProductDetailsViewModel = koinViewModel(),
) {
    LaunchedEffect(productId) { viewModel.observeProductDetails(productId) }
    val productState by viewModel.productDetailsState.collectAsState()

    var cartAdded by remember { mutableStateOf(false) }
    LaunchedEffect(cartAdded) {
        if (cartAdded) { delay(2000); cartAdded = false }
    }

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        when (val state = productState) {
            is DataUiState.Populated -> {
                val product = state.data
                val pagerState = rememberPagerState(pageCount = { 3 })
                val imageUrls = listOf(product.imageUrl, product.imageUrl, product.imageUrl)

                Scaffold(containerColor = Background) { paddingValues ->
                    Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
                        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                            // Image gallery
                            Box(modifier = Modifier.fillMaxWidth().height(320.dp)) {
                                HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                                    AsyncImage(
                                        model = imageUrls[page],
                                        contentDescription = product.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                // Pill indicator
                                Row(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .padding(bottom = 14.dp)
                                        .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(50))
                                        .padding(horizontal = 10.dp, vertical = 6.dp),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    repeat(3) { index ->
                                        Box(
                                            modifier = Modifier
                                                .height(6.dp)
                                                .width(if (pagerState.currentPage == index) 20.dp else 6.dp)
                                                .clip(RoundedCornerShape(50))
                                                .background(if (pagerState.currentPage == index) Color.White else Color.White.copy(alpha = 0.4f))
                                        )
                                    }
                                }
                            }

                            // Accent strip
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .background(androidx.compose.ui.graphics.Brush.horizontalGradient(listOf(Primary, Accent)))
                            )

                            Column(
                                modifier = Modifier
                                    .padding(20.dp)
                                    .padding(bottom = 80.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                // Category chip
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = ChipBackground
                                ) {
                                    Text(
                                        product.category.displayName,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                        fontFamily = BodyFamily,
                                        fontSize = 12.sp,
                                        color = ChipContent,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                Text(
                                    product.title,
                                    fontFamily = HeadingFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 26.sp,
                                    color = OnSurface
                                )

                                Text(
                                    "£${String.format("%.2f", product.price)}",
                                    fontFamily = HeadingFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 22.sp,
                                    color = Primary
                                )

                                HorizontalDivider(color = Border, thickness = 1.dp)

                                Text(
                                    product.description,
                                    fontFamily = BodyFamily,
                                    fontSize = 14.sp,
                                    color = Muted,
                                    lineHeight = 22.sp
                                )

                                HorizontalDivider(color = Border, thickness = 1.dp)

                                Text(
                                    "Why It Belongs in Your Collection",
                                    fontFamily = HeadingFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = OnSurface
                                )

                                val features = listOf(
                                    Pair(Icons.Rounded.Grade, "Exceptional materials, expert craftsmanship"),
                                    Pair(Icons.Rounded.Palette, "Designed for creative everyday use"),
                                    Pair(Icons.Rounded.Redeem, "Ready to gift, beautifully packaged"),
                                    Pair(Icons.Rounded.Eco, "Sustainably sourced and produced")
                                )
                                features.forEach { (icon, label) ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .background(PrimaryContainer, RoundedCornerShape(10.dp)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                icon,
                                                contentDescription = null,
                                                tint = Primary,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                        Text(label, fontFamily = BodyFamily, fontSize = 14.sp, color = OnSurface)
                                    }
                                }
                            }
                        }

                        // Sticky bottom bar
                        Surface(
                            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
                            color = Surface,
                            shadowElevation = 10.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "£${String.format("%.2f", product.price)}",
                                    fontFamily = HeadingFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 24.sp,
                                    color = Primary
                                )
                                FilledTonalButton(
                                    onClick = {
                                        viewModel.addProductToCart()
                                        cartAdded = true
                                    },
                                    colors = ButtonDefaults.filledTonalButtonColors(
                                        containerColor = Primary,
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(50),
                                    modifier = Modifier.height(50.dp)
                                ) {
                                    Icon(
                                        Icons.Rounded.AddShoppingCart,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        "Add to Basket",
                                        fontFamily = BodyFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        letterSpacing = 1.5.sp
                                    )
                                }
                            }
                        }

                        // Confirmation banner
                        AnimatedVisibility(
                            visible = cartAdded,
                            enter = slideInVertically(initialOffsetY = { it }, animationSpec = tween(300)),
                            exit = fadeOut(animationSpec = tween(300)),
                            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 74.dp)
                        ) {
                            Surface(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                                shape = RoundedCornerShape(16.dp),
                                color = SurfaceVariant,
                                shadowElevation = 6.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = Primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        "Item added to your basket",
                                        fontFamily = BodyFamily,
                                        fontSize = 14.sp,
                                        color = OnSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // Back button overlay
                Box(
                    modifier = Modifier
                        .padding(12.dp)
                        .size(40.dp)
                        .background(Color(0x99000000), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
            is DataUiState.Empty -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Product not found", fontFamily = BodyFamily, color = Muted)
                }
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = OnSurface)
                }
            }
            else -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Primary)
                }
            }
        }
    }
}
