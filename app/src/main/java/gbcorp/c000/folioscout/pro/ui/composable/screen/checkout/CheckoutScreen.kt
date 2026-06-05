package gbcorp.c000.folioscout.pro.ui.composable.screen.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AssignmentTurnedIn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gbcorp.c000.folioscout.pro.data.entity.OrderEntity
import gbcorp.c000.folioscout.pro.ui.state.DataUiState
import gbcorp.c000.folioscout.pro.ui.theme.*
import gbcorp.c000.folioscout.pro.ui.viewmodel.CheckoutViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    onNavigateBack: () -> Unit,
    onNavigateToOrders: () -> Unit,
    viewModel: CheckoutViewModel = koinViewModel(),
) {
    val orderState by viewModel.orderState.collectAsState()
    val emailInvalid by viewModel.emailInvalidState.collectAsState()

    val isFormValid = viewModel.customerFirstName.isNotBlank()
        && viewModel.customerLastName.isNotBlank()
        && viewModel.customerEmail.isNotBlank()

    if (orderState is DataUiState.Populated) {
        val order = (orderState as DataUiState.Populated<OrderEntity>).data
        CheckoutDialog(orderNumber = order.orderNumber, onDismiss = onNavigateToOrders)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Complete Your Order",
                        fontFamily = HeadingFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Primary)
            )
        },
        containerColor = Background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ElevatedCard(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Surface),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        "Contact Details",
                        fontFamily = HeadingFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = OnSurface
                    )
                    HorizontalDivider(color = Border, thickness = 1.dp)

                    OutlinedTextField(
                        value = viewModel.customerFirstName,
                        onValueChange = viewModel::updateCustomerFirstName,
                        label = { Text("First Name", fontFamily = BodyFamily) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Primary,
                            focusedLabelColor = Primary
                        )
                    )
                    OutlinedTextField(
                        value = viewModel.customerLastName,
                        onValueChange = viewModel::updateCustomerLastName,
                        label = { Text("Last Name", fontFamily = BodyFamily) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Primary,
                            focusedLabelColor = Primary
                        )
                    )
                    OutlinedTextField(
                        value = viewModel.customerEmail,
                        onValueChange = viewModel::updateCustomerEmail,
                        label = { Text("Email Address", fontFamily = BodyFamily) },
                        modifier = Modifier.fillMaxWidth(),
                        isError = emailInvalid,
                        supportingText = if (emailInvalid) {
                            { Text("Please enter a valid email address", fontFamily = BodyFamily, color = MaterialTheme.colorScheme.error) }
                        } else null,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Primary,
                            focusedLabelColor = Primary
                        )
                    )
                }
            }

            FilledTonalButton(
                onClick = viewModel::placeOrder,
                enabled = isFormValid,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = Primary,
                    contentColor = Color.White,
                    disabledContainerColor = Muted.copy(alpha = 0.35f)
                ),
                shape = RoundedCornerShape(50)
            ) {
                Icon(
                    Icons.Rounded.AssignmentTurnedIn,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    "CONFIRM ORDER",
                    fontFamily = BodyFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    letterSpacing = 1.5.sp
                )
            }
        }
    }
}
