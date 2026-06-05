package gbcorp.c000.folioscout.pro.ui.composable.screen.checkout

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gbcorp.c000.folioscout.pro.ui.theme.*

@Composable
fun CheckoutDialog(
    orderNumber: String,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(20.dp),
        containerColor = SurfaceVariant,
        title = {
            Text(
                "Order Confirmed!",
                fontFamily = HeadingFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = OnSurface
            )
        },
        text = {
            Text(
                "Order #$orderNumber is confirmed. Your items will be ready for collection at the Folio Scout market stand within 24 hours.",
                fontFamily = BodyFamily,
                fontSize = 14.sp,
                color = Muted
            )
        },
        confirmButton = {
            FilledTonalButton(
                onClick = onDismiss,
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = Primary,
                    contentColor = OnPrimary
                ),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    "View My Orders",
                    fontFamily = BodyFamily,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close", fontFamily = BodyFamily, color = Muted)
            }
        }
    )
}
