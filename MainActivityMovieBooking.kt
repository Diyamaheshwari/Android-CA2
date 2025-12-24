package MovieBooking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import MovieBooking.ui.theme.BYOD2Theme

class MainActivityMovieBooking : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BYOD2Theme {
                Ticket()
            }
        }
    }
}

@Composable
fun Ticket() {
    var name by remember { mutableStateOf("") }
    var seat by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Tare Zameen Par", fontSize = 20.sp)
        Text("Price: 500", fontSize = 15.sp)
        TextField(value=name,onValueChange={name=it},label={Text("Name")})
        TextField(value=seat,onValueChange={seat=it},label={Text("Number of Seats")})
        TextField(value=amount,onValueChange={amount=it},label={Text("Total Amount")})
        Button(onClick = {
            val seatInt = seat.toIntOrNull()
            val amountInt = amount.toIntOrNull()
            if (name.isNotEmpty() && seatInt != null && seatInt > 0 && amountInt == 500 * seatInt) {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(
                        Intent.EXTRA_TEXT,
                        "Movie: Tare Zameen Par\nName: $name\nSeats: $seatInt\nAmount: $amountInt"
                    )
                }
                context.startActivity(Intent.createChooser(intent, "Share via"))
            } else {
                Toast.makeText(context, "Invalid seat count or amount", Toast.LENGTH_SHORT).show()
            }

        }) {
            Text("Book Ticket")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BYOD2Theme {
    }
}