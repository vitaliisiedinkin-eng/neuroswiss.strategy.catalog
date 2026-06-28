package neuroswiss.strategy.catalog.ui.composable.screen.checkout

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import neuroswiss.strategy.catalog.data.entity.BookingEntity

@Composable
fun CheckoutDialog(
    booking: BookingEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onConfirm,
        title = { Text("Booking ${booking.bookingNumber} confirmed") },
        text = {
            Text(
                "Your session details have been saved. A consultant will wait for you in an online conference or at the office at the appointed time."
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("View Bookings")
            }
        },
    )
}
