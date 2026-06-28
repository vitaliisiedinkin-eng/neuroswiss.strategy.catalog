package neuroswiss.strategy.catalog.ui.composable.screen.bookings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import neuroswiss.strategy.catalog.R
import neuroswiss.strategy.catalog.ui.composable.shared.SVQEFContentWrapper
import neuroswiss.strategy.catalog.ui.composable.shared.SVQEFEmptyView
import neuroswiss.strategy.catalog.ui.state.BookingUiState
import neuroswiss.strategy.catalog.ui.state.DataUiState
import neuroswiss.strategy.catalog.ui.theme.SVQEFMuted
import neuroswiss.strategy.catalog.ui.theme.SVQEFSuccess
import neuroswiss.strategy.catalog.ui.viewmodel.BookingViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun BookingsScreen(
    modifier: Modifier = Modifier,
    viewModel: BookingViewModel = koinViewModel(),
    onBrowseServices: () -> Unit,
) {
    val bookingsState by viewModel.bookingsState.collectAsState()

    var canceledBookingNumber by remember { mutableStateOf("") }
    var shouldShowDialog by remember { mutableStateOf(false) }

    BookingsContent(
        bookingsState = bookingsState,
        modifier = modifier,
        onBrowseServices = onBrowseServices,
        onCancelBookingButtonClick = { bookingNumber ->
            canceledBookingNumber = bookingNumber
            shouldShowDialog = true
        }
    )

    if (shouldShowDialog) {
        AlertDialog(
            onDismissRequest = { shouldShowDialog = false },
            title = { Text(stringResource(R.string.svqef_cancel_booking_dialog_title)) },
            text = { Text(stringResource(R.string.svqef_clear_card_dialog_text)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.cancelBooking(canceledBookingNumber)
                        shouldShowDialog = false
                    }
                ) {
                    Text("Confirm", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { shouldShowDialog = false }) {
                    Text("Dismiss")
                }
            },
        )
    }
}

@Composable
private fun BookingsContent(
    bookingsState: DataUiState<List<BookingUiState>>,
    modifier: Modifier = Modifier,
    onBrowseServices: () -> Unit,
    onCancelBookingButtonClick: (bookingNumber: String) -> Unit,
) {
    Column(modifier = modifier) {
        SVQEFContentWrapper(
            dataState = bookingsState,
            dataPopulated = {
                BookingsPopulated(
                    bookings = (bookingsState as DataUiState.Populated).data,
                    onCancelBookingButtonClick = onCancelBookingButtonClick,
                )
            },
            dataEmpty = {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    SVQEFEmptyView(
                        primaryText = stringResource(R.string.svqef_bookings_state_empty_primary_text),
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedButton(onClick = onBrowseServices) {
                        Text("Browse Services")
                    }
                }
            },
        )
    }
}

@Composable
private fun BookingsPopulated(
    bookings: List<BookingUiState>,
    modifier: Modifier = Modifier,
    onCancelBookingButtonClick: (bookingNumber: String) -> Unit,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(bookings, key = { it.bookingNumber }) { booking ->
            BookingCard(
                booking = booking,
                onCancelBookingButtonClick = onCancelBookingButtonClick,
            )
        }
    }
}

@Composable
private fun BookingCard(
    booking: BookingUiState,
    onCancelBookingButtonClick: (bookingNumber: String) -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(booking.serviceName, style = MaterialTheme.typography.titleMedium)
                    Text(
                        stringResource(R.string.svqef_booking_number, booking.bookingNumber),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SVQEFMuted,
                    )
                }
                StatusChip("Confirmed", SVQEFSuccess)
            }
            Text(
                stringResource(
                    R.string.svqef_booking_customer,
                    booking.customerFirstName,
                    booking.customerLastName,
                ),
                style = MaterialTheme.typography.bodyMedium,
            )
            Text("Scheduled: ${booking.timestamp}", style = MaterialTheme.typography.bodyMedium, color = SVQEFMuted)
            TextButton(onClick = { onCancelBookingButtonClick(booking.bookingNumber) }) {
                Text("Cancel", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Composable
private fun StatusChip(text: String, color: Color) {
    Text(
        text = text,
        color = color,
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier
            .padding(start = 8.dp)
            .padding(horizontal = 10.dp, vertical = 6.dp),
    )
}
