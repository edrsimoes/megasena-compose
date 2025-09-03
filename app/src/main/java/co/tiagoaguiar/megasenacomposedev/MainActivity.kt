package co.tiagoaguiar.megasenacomposedev

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.OptIn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.tiagoaguiar.megasenacomposedev.ui.theme.MegaSenaTheme
import java.util.Random
import java.util.RandomAccess
import kotlin.math.log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MegaSenaTheme {
                // A surface container using the 'background' color from the theme
                MainApp()
            }
        }
    }
}

@kotlin.OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp() {
    val context = LocalContext.current
    val result = remember { mutableStateOf("Resultado APARECE aqui!")}
    val bet = remember { mutableStateOf("") }



    // remember;
    // permite lembrar o estado da invocação de recomposição anterior
    // armazena o valor caso o recompose aconteça.

    //mutableState:
    // armazena o valor e caso eu atualize (gatilho) do valor, recomponha para todos
    // os elementos que utiliza aquele dado.

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Boa Sorte!",
                modifier = Modifier.padding(20.dp),
                style = TextStyle(
                    color = Color(0xFF50C878),
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )

            )
            Column (
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                TextField(
                    // customizando o teclado, com as propriedades a baixo.
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    value = bet.value ,
                    label = {
                        Text("Digite um número entre 6 e 15")
                    },
                    onValueChange = {
                        bet.value = validadeInput(it)
                    }
                )

                Text(
                    result.value,
                    style = TextStyle(fontWeight = FontWeight.Bold
                    )
                )

                Button(onClick = {
                    val res = numberGenerator(context, bet.value.toInt())
                    result.value = res
                }) {
                    Text("Gerar Números")
                }
            }
        }
    }
}

fun validadeInput(input: String): String{
    // Remove todoo mundo que nao seja o valor da string que passei "0123456789"
    val filteredChars = input.filter{
        it in "0123456789"
    }
    return filteredChars
}

fun numberGenerator(context: Context, qtd: Int): String{
    var result = ""

    if ( qtd >= 6 && qtd <= 15){
        val numbers = mutableSetOf<Int>()

        while (true) {
            val n = Random().nextInt(60)
            numbers.add(n + 1)

            if (numbers.size == qtd) {
                break
            }
        }
        result = numbers.joinToString(" - ")
    } else {
        Toast.makeText(context, "digite um numero entre 6 e  15",
            Toast.LENGTH_LONG).show()
    }

    return result
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MegaSenaTheme {
        MainApp()
    }
}