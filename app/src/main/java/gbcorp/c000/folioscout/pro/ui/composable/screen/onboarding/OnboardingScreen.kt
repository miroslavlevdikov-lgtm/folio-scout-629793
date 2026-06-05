package gbcorp.c000.folioscout.pro.ui.composable.screen.onboarding

import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import gbcorp.c000.folioscout.pro.ui.theme.*
import gbcorp.c000.folioscout.pro.ui.viewmodel.FLSCTOnboardingVM
import org.koin.androidx.compose.koinViewModel

private data class OnboardingPage(
    val title: String,
    val description: String,
    val imageUrl: String,
    val accentColor: Color,
)

private val pages = listOf(
    OnboardingPage(
        title = "Handpicked Journals & Notebooks",
        description = "Every journal in our collection is chosen for its paper quality, binding craft, and tactile joy. Discover new favourites curated by makers who write every day.",
        imageUrl = "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=800",
        accentColor = Color(0xFFC62D65)
    ),
    OnboardingPage(
        title = "Craft Kits for Creative Minds",
        description = "From brush lettering to wax sealing — our kits include everything for a satisfying creative session. No hunting for supplies, just open the box and begin.",
        imageUrl = "https://images.unsplash.com/photo-1519640993-27cdd1116e7e?w=800",
        accentColor = Color(0xFF8B1A3D)
    ),
    OnboardingPage(
        title = "Artisan Gifts Worth Giving",
        description = "Thoughtfully made paper goods, inks, and keepsakes that turn any occasion into a memory. Each piece is packaged with care and ready to give.",
        imageUrl = "https://images.unsplash.com/photo-1513475382585-d06e58bcb0e0?w=800",
        accentColor = Color(0xFFD15582)
    ),
    OnboardingPage(
        title = "Order Today, Collect Tomorrow",
        description = "Browse the full scout selection, add pieces to your basket, and place your order in minutes. We'll have everything ready for collection at our next market.",
        imageUrl = "https://images.unsplash.com/photo-1512558237286-aad0f76a9b95?w=800",
        accentColor = Color(0xFFC62D65)
    ),
)

@Composable
fun OnboardingScreen(
    viewModel: FLSCTOnboardingVM = koinViewModel(),
    onNavigateToHome: () -> Unit,
) {
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            OnboardingPageContent(page = pages[page])
        }

        if (pagerState.currentPage < pages.size - 1) {
            TextButton(
                onClick = {
                    viewModel.setOnboarded()
                    onNavigateToHome()
                },
                modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
            ) {
                Text(
                    "Skip",
                    fontFamily = BodyFamily,
                    fontSize = 14.sp,
                    color = Primary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 32.dp, vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Page indicator — pill style
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                repeat(pages.size) { index ->
                    val isActive = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .height(6.dp)
                            .width(if (isActive) 28.dp else 6.dp)
                            .clip(RoundedCornerShape(50))
                            .background(if (isActive) Primary else Border)
                    )
                }
            }

            if (pagerState.currentPage == pages.size - 1) {
                FilledTonalButton(
                    onClick = {
                        viewModel.setOnboarded()
                        onNavigateToHome()
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = Primary, contentColor = Color.White),
                    shape = RoundedCornerShape(50)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Start Exploring",
                        fontFamily = HeadingFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        letterSpacing = 1.5.sp
                    )
                }
            } else {
                Button(
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1, animationSpec = tween(400))
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        "Continue",
                        fontFamily = HeadingFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
private fun OnboardingPageContent(page: OnboardingPage) {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.52f)
        ) {
            AsyncImage(
                model = page.imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, page.accentColor.copy(alpha = 0.35f))
                        )
                    )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(4.dp, 32.dp)
                    .background(page.accentColor, RoundedCornerShape(2.dp))
            )
            Text(
                text = page.title,
                fontFamily = HeadingFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                color = OnSurface,
                textAlign = TextAlign.Start
            )
            Text(
                text = page.description,
                fontFamily = BodyFamily,
                fontSize = 14.sp,
                color = Muted,
                textAlign = TextAlign.Start,
                lineHeight = 22.sp
            )
        }
    }
}
