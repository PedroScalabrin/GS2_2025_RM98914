package br.com.fiap.pedroscalabrin.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IMCScreen(onVoltar: () -> Unit) {
    var altura by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<Double?>(null) }
    var classificacao by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calculadora de IMC") },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Índice de Massa Corporal",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            OutlinedTextField(
                value = altura,
                onValueChange = { 
                    altura = it.replace(",", ".")
                    resultado = null
                    errorMessage = ""
                },
                label = { Text("Altura (em metros)") },
                placeholder = { Text("Ex: 1.75") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true
            )

            OutlinedTextField(
                value = peso,
                onValueChange = { 
                    peso = it.replace(",", ".")
                    resultado = null
                    errorMessage = ""
                },
                label = { Text("Peso (em kg)") },
                placeholder = { Text("Ex: 70") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true
            )

            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            Button(
                onClick = {
                    try {
                        val alturaVal = altura.toDoubleOrNull()
                        val pesoVal = peso.toDoubleOrNull()

                        when {
                            alturaVal == null || alturaVal <= 0 -> errorMessage = "Digite uma altura válida"
                            pesoVal == null || pesoVal <= 0 -> errorMessage = "Digite um peso válido"
                            else -> {
                                val imc = pesoVal / (alturaVal.pow(2))
                                resultado = imc
                                classificacao = when {
                                    imc < 18.5 -> "Abaixo do peso"
                                    imc < 25 -> "Peso normal"
                                    imc < 30 -> "Sobrepeso"
                                    imc < 35 -> "Obesidade Grau I"
                                    imc < 40 -> "Obesidade Grau II"
                                    else -> "Obesidade Grau III"
                                }
                            }
                        }
                    } catch (e: Exception) {
                        errorMessage = "Erro ao calcular. Verifique os valores digitados."
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(bottom = 24.dp)
            ) {
                Text("Calcular", fontSize = 18.sp)
            }

            resultado?.let { imc ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Seu IMC é:",
                            fontSize = 18.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "%.2f".format(imc),
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = classificacao,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Tabela de Classificação do IMC:",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text("• Abaixo de 18,5: Abaixo do peso")
                        Text("• 18,5 - 24,9: Peso normal")
                        Text("• 25,0 - 29,9: Sobrepeso")
                        Text("• 30,0 - 34,9: Obesidade Grau I")
                        Text("• 35,0 - 39,9: Obesidade Grau II")
                        Text("• Acima de 40,0: Obesidade Grau III")
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(
                onClick = onVoltar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Voltar ao Menu", fontSize = 18.sp)
            }
        }
    }
}
