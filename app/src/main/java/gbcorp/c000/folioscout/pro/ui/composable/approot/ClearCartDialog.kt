package gbcorp.c000.folioscout.pro.ui.composable.approot

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gbcorp.c000.folioscout.pro.R
import gbcorp.c000.folioscout.pro.ui.theme.*

@Composable
fun ClearCartDialog(
    modifier: Modifier = Modifier,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(20.dp),
        containerColor = SurfaceVariant,
        title = {
            Text(
                stringResource(R.string.hjvll_clear_cart_dialog_title),
                fontFamily = HeadingFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = OnSurface
            )
        },
        text = {
            Text(
                stringResource(R.string.hjvll_clear_card_dialog_text),
                fontFamily = BodyFamily,
                fontSize = 14.sp,
                color = Muted
            )
        },
        confirmButton = {
            FilledTonalButton(
                onClick = onConfirm,
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = Primary,
                    contentColor = OnPrimary
                ),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text(
                    stringResource(R.string.hjvll_button_confirm_clear_cart_title),
                    fontFamily = BodyFamily,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    stringResource(R.string.hjvll_button_cancel_clear_cart_title),
                    fontFamily = BodyFamily,
                    color = Muted
                )
            }
        }
    )
}
