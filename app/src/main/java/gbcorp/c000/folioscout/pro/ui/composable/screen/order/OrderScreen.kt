package gbcorp.c000.folioscout.pro.ui.composable.screen.order

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gbcorp.c000.folioscout.pro.data.entity.OrderEntity
import gbcorp.c000.folioscout.pro.ui.state.DataUiState
import gbcorp.c000.folioscout.pro.ui.theme.*
import gbcorp.c000.folioscout.pro.ui.viewmodel.OrderViewModel
import org.koin.androidx.compose.koinViewModel
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(
    modifier: Modifier = Modifier,
    viewModel: OrderViewModel = koinViewModel(),
) {
    val ordersState by viewModel.ordersState.collectAsState()

    Column(modifier = modifier.fillMaxSize().background(Background)) {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    "Order History",
                    fontFamily = HeadingFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White
                )
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Primary)
        )
        when (val state = ordersState) {
            is DataUiState.Empty -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .background(PrimaryContainer, RoundedCornerShape(20.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.Inventory2,
                                contentDescription = null,
                                tint = Primary,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                        Text(
                            "No orders yet",
                            fontFamily = HeadingFamily,
                            fontSize = 24.sp,
                            color = OnSurface
                        )
                        Text(
                            "Your order history will appear here",
                            fontFamily = BodyFamily,
                            fontSize = 14.sp,
                            color = Muted
                        )
                    }
                }
            }
            is DataUiState.Populated -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.data) { order -> OrderCard(order) }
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
private fun OrderCard(order: OrderEntity) {
    val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")
    val formattedDate = try { order.timestamp.format(formatter) } catch (e: Exception) { "" }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
    ) {
        Column {
            // Accent header strip
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(androidx.compose.ui.graphics.Brush.horizontalGradient(listOf(Primary, Accent)))
            )
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Order #${order.orderNumber}",
                        fontFamily = HeadingFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = OnSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = Success.copy(alpha = 0.12f)
                    ) {
                        Text(
                            "Ready to Collect",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                            fontFamily = BodyFamily,
                            fontSize = 12.sp,
                            color = Success,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                HorizontalDivider(color = Border, thickness = 1.dp)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text("Placed by", fontFamily = BodyFamily, fontSize = 12.sp, color = Muted)
                        Text(
                            "${order.customerFirstName} ${order.customerLastName}",
                            fontFamily = BodyFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp,
                            color = OnSurface
                        )
                    }
                    Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text("Amount", fontFamily = BodyFamily, fontSize = 12.sp, color = Muted)
                        Text(
                            "£${String.format("%.2f", order.price)}",
                            fontFamily = HeadingFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp,
                            color = Primary
                        )
                    }
                }
                Text(formattedDate, fontFamily = BodyFamily, fontSize = 12.sp, color = Muted)
            }
        }
    }
}
