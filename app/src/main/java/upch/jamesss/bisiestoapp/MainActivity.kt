package upch.jamesss.bisiestoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VerificadorBisiesto()
        }
    }
}

@Composable
fun VerificadorBisiesto() {

    var resultado by remember { mutableStateOf("Presiona el botón") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = {

            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)

            val fechaActual = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

            val esBisiesto = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)

            resultado = if (esBisiesto) {
                "El año $year es bisiesto\nFecha: $fechaActual"
            } else {
                "El año $year NO es bisiesto\nFecha: $fechaActual"
            }

        }) {
            Text("Verificador Bisiesto")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = resultado)
    }
}