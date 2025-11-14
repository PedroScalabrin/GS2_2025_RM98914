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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RMCScreen(onVoltar: () -> Unit) {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var idade by remember { mutableStateOf("") }
    var sexoSelecionado by remember { mutableStateOf("Masculino") }
    var resultado by remember { mutableStateOf<Double?>(null) }
    var errorMessage by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calculadora de RMC/TMB") },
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
                text = "Taxa Metabólica Basal (RMC)",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Fórmula de Harris-Benedict",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 24.dp)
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

            OutlinedTextField(
                value = altura,
                onValueChange = { 
                    altura = it.replace(",", ".")
                    resultado = null
                    errorMessage = ""
                },
                label = { Text("Altura (em cm)") },
                placeholder = { Text("Ex: 175") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true
            )

            OutlinedTextField(
                value = idade,
                onValueChange = { 
                    idade = it
                    resultado = null
                    errorMessage = ""
                },
                label = { Text("Idade (em anos)") },
                placeholder = { Text("Ex: 25") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true
            )

            Text(
                text = "Sexo:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FilterChip(
                    selected = sexoSelecionado == "Masculino",
                    onClick = { 
                        sexoSelecionado = "Masculino"
                        resultado = null
                    },
                    label = { Text("Masculino") },
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = sexoSelecionado == "Feminino",
                    onClick = { 
                        sexoSelecionado = "Feminino"
                        resultado = null
                    },
                    label = { Text("Feminino") },
                    modifier = Modifier.weight(1f)
                )
            }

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
                        val pesoVal = peso.toDoubleOrNull()
                        val alturaVal = altura.toDoubleOrNull()
                        val idadeVal = idade.toIntOrNull()

                        when {
                            pesoVal == null || pesoVal <= 0 -> errorMessage = "Digite um peso válido"
                            alturaVal == null || alturaVal <= 0 -> errorMessage = "Digite uma altura válida"
                            idadeVal == null || idadeVal <= 0 -> errorMessage = "Digite uma idade válida"
                            else -> {
                                // Fórmula de Harris-Benedict
                                val tmb = if (sexoSelecionado == "Masculino") {
                                    88.362 + (13.397 * pesoVal) + (4.799 * alturaVal) - (5.677 * idadeVal)
                                } else {
                                    447.593 + (9.247 * pesoVal) + (3.098 * alturaVal) - (4.330 * idadeVal)
                                }
                                resultado = tmb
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

            resultado?.let { tmb ->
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
                            text = "Sua Taxa Metabólica Basal:",
                            fontSize = 18.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "%.0f kcal/dia".format(tmb),
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        Text(
                            text = "Esta é a quantidade de calorias que seu corpo queima em repouso.",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Gasto Calórico por Nível de Atividade:",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text("• Sedentário: %.0f kcal/dia".format(tmb * 1.2))
                        Text("• Levemente ativo: %.0f kcal/dia".format(tmb * 1.375))
                        Text("• Moderadamente ativo: %.0f kcal/dia".format(tmb * 1.55))
                        Text("• Muito ativo: %.0f kcal/dia".format(tmb * 1.725))
                        Text("• Extremamente ativo: %.0f kcal/dia".format(tmb * 1.9))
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
