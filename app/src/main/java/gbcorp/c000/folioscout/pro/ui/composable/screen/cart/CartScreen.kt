package gbcorp.c000.folioscout.pro.ui.composable.screen.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.ShoppingBag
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
import gbcorp.c000.folioscout.pro.ui.state.CartItemUiState
import gbcorp.c000.folioscout.pro.ui.state.DataUiState
import gbcorp.c000.folioscout.pro.ui.theme.*
import gbcorp.c000.folioscout.pro.ui.viewmodel.CartViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    viewModel: CartViewModel = koinViewModel(),
    onNavigateToCheckout: () -> Unit,
) {
    val cartState by viewModel.cartItemsState.collectAsState()
    val totalPrice by viewModel.totalPrice.collectAsState()

    Column(modifier = Modifier.fillMaxSize().background(Background)) {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    "Your Basket",
                    fontFamily = HeadingFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White
                )
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Primary)
        )

        when (val state = cartState) {
            is DataUiState.Empty -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .background(PrimaryContainer, RoundedCornerShape(20.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.ShoppingBag,
                                contentDescription = null,
                                tint = Primary,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                        Text(
                            "Your basket is empty",
                            fontFamily = HeadingFamily,
                            fontSize = 24.sp,
                            color = OnSurface
                        )
                        Text(
                            "Add items from the shop to get started",
                            fontFamily = BodyFamily,
                            fontSize = 14.sp,
                            color = Muted
                        )
                    }
                }
            }
            is DataUiState.Populated -> {
                Column(modifier = Modifier.fillMaxSize()) {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.data) { item ->
                            CartItemCard(
                                item = item,
                                onIncrement = { viewModel.incrementProductInCart(item.productId) },
                                onDecrement = {
                                    if (item.quantity == 1) viewModel.deleteFromCart(item.productId)
                                    else viewModel.decrementItemInCart(item.productId)
                                },
                                onRemove = { viewModel.deleteFromCart(item.productId) }
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Surface,
                        shadowElevation = 10.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Order Total",
                                    fontFamily = HeadingFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = OnSurface
                                )
                                Text(
                                    "£${String.format("%.2f", totalPrice)}",
                                    fontFamily = HeadingFamily,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 22.sp,
                                    color = Primary
                                )
                            }
                            OutlinedButton(
                                onClick = onNavigateToCheckout,
                                modifier = Modifier.fillMaxWidth().height(54.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Primary),
                                border = androidx.compose.foundation.BorderStroke(2.dp, Primary),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    "PROCEED TO CHECKOUT",
                                    fontFamily = BodyFamily,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 15.sp,
                                    letterSpacing = 1.5.sp
                                )
                            }
                        }
                    }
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

@Composable
private fun CartItemCard(
    item: CartItemUiState,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit,
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Colored left accent border
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(70.dp)
                    .background(Primary, RoundedCornerShape(2.dp))
            )
            if (!item.productImageUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = item.productImageUrl,
                    contentDescription = item.productTitle,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(68.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    item.productTitle,
                    fontFamily = HeadingFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = OnSurface,
                    maxLines = 2
                )
                Text(
                    "£${String.format("%.2f", item.productPrice)}",
                    fontFamily = BodyFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = Primary
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IconButton(
                        onClick = onDecrement,
                        modifier = Modifier
                            .size(30.dp)
                            .background(SurfaceVariant, RoundedCornerShape(8.dp))
                    ) {
                        Icon(
                            Icons.Rounded.Remove,
                            contentDescription = "Decrease",
                            tint = Primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        "${item.quantity}",
                        fontFamily = BodyFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = OnSurface
                    )
                    IconButton(
                        onClick = onIncrement,
                        modifier = Modifier
                            .size(30.dp)
                            .background(Primary, RoundedCornerShape(8.dp))
                    ) {
                        Icon(
                            Icons.Rounded.Add,
                            contentDescription = "Increase",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        Icons.Rounded.DeleteOutline,
                        contentDescription = "Remove",
                        tint = Muted,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
