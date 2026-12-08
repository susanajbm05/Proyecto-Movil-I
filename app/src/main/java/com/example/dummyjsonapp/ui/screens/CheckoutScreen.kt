package com.example.dummyjsonapp.ui.screens

import android.util.Patterns
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.ui.theme.CreamBackground

private val VinoPedido = Color(0xFF641A32)
private val RosaPedido = Color(0xFFF5E1E6)
private val BordePedido = Color(0xFFE8CDD5)

private enum class Pago(val titulo: String) {
    Tarjeta("Tarjeta"),
    ContraEntrega("Contra entrega")
}

@Composable
fun CheckoutScreen(
    customerName: String,
    items: List<CartItemUi>,
    onBack: () -> Unit,
    onConfirm: () -> Unit
) {
    var nombre by remember(customerName) { mutableStateOf(customerName) }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var ciudad by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var referencia by remember { mutableStateOf("") }

    var pago by remember { mutableStateOf<Pago?>(null) }
    var titular by remember { mutableStateOf("") }
    var numero by remember { mutableStateOf("") }
    var vencimiento by remember { mutableStateOf("") }
    var codigo by remember { mutableStateOf("") }

    var error by remember { mutableStateOf<String?>(null) }

    val subtotal = items.sumOf { it.price * it.quantity }
    val envio = if (items.isEmpty() || subtotal >= 40.0) 0.0 else 4.50
    val total = subtotal + envio

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBackground)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Volver al carrito")
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = VinoPedido,
            contentColor = Color.White
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Completa tu pedido",
                    fontFamily = FontFamily.Serif,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text("Agrega tus datos de entrega y elige cómo quieres pagar.")
            }
        }

        SeccionPedido("Datos de entrega") {
            CampoPedido("Nombre completo", nombre, { nombre = it })
            CampoPedido("Correo electrónico", correo, { correo = it }, KeyboardType.Email)
            CampoPedido("Teléfono", telefono, { telefono = it }, KeyboardType.Phone)
            CampoPedido("Ciudad o municipio", ciudad, { ciudad = it })
            CampoPedido("Dirección de entrega", direccion, { direccion = it })
            CampoPedido("Referencia de entrega (opcional)", referencia, { referencia = it })
        }

        SeccionPedido("Método de pago") {
            Column(
                modifier = Modifier.selectableGroup(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Pago.entries.forEach { opcion ->
                    val seleccionada = pago == opcion

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = if (seleccionada) RosaPedido else Color.White,
                        border = BorderStroke(
                            1.dp,
                            if (seleccionada) VinoPedido else BordePedido
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = seleccionada,
                                    role = Role.RadioButton,
                                    onClick = {
                                        pago = opcion
                                        error = null

                                        if (opcion == Pago.ContraEntrega) {
                                            titular = ""
                                            numero = ""
                                            vencimiento = ""
                                            codigo = ""
                                        }
                                    }
                                )
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = seleccionada, onClick = null)
                            Text(opcion.titulo, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }

            if (pago == Pago.Tarjeta) {
                CampoPedido("Nombre del titular", titular, { titular = it })
                CampoPedido(
                    "Número de tarjeta",
                    numero.chunked(4).joinToString(" "),
                    { numero = it.filter(Char::isDigit).take(16) },
                    KeyboardType.Number
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    val fechaVisible = if (vencimiento.length > 2) {
                        vencimiento.take(2) + "/" + vencimiento.drop(2)
                    } else {
                        vencimiento
                    }

                    CampoPedido(
                        "Vence (MM/AA)",
                        fechaVisible,
                        { vencimiento = it.filter(Char::isDigit).take(4) },
                        KeyboardType.Number,
                        modifier = Modifier.weight(1f)
                    )

                    CampoPedido(
                        "CVV",
                        codigo,
                        { codigo = it.filter(Char::isDigit).take(3) },
                        KeyboardType.NumberPassword,
                        ocultar = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                Text(
                    "Usa datos ficticios. Esta compra se simula en la app.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        SeccionPedido("Resumen del pedido") {
            items.forEach { item ->
                Text("${item.quantity} × ${item.name}")
            }

            HorizontalDivider(color = BordePedido)
            Text("Subtotal: " + dinero(subtotal))
            Text(if (envio == 0.0) "Envío gratis" else "Envío: " + dinero(envio))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Total", style = MaterialTheme.typography.titleLarge)
                Text(
                    dinero(total),
                    color = VinoPedido,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }

        error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = {
                val mes = vencimiento.take(2).toIntOrNull()

                error = when {
                    nombre.isBlank() -> "Escribe el nombre de quien recibirá el pedido."
                    correo.isBlank() -> "Ingresa tu correo electrónico."
                    !Patterns.EMAIL_ADDRESS.matcher(correo.trim()).matches() ->
                        "Escribe un correo válido."
                    telefono.count(Char::isDigit) !in 8..15 ->
                        "Escribe un teléfono de 8 a 15 dígitos."
                    ciudad.isBlank() || direccion.isBlank() ->
                        "Completa la ciudad y la dirección de entrega."
                    pago == null -> "Selecciona un método de pago."
                    pago == Pago.Tarjeta && titular.isBlank() ->
                        "Escribe el nombre del titular."
                    pago == Pago.Tarjeta && numero != "4242424242424242" ->
                        "Para la demostración, usa 4242 4242 4242 4242."
                    pago == Pago.Tarjeta &&
                            (vencimiento.length != 4 || mes == null || mes !in 1..12) ->
                        "Escribe el vencimiento con el formato MM/AA."
                    pago == Pago.Tarjeta && codigo.length != 3 ->
                        "Escribe un código de seguridad de 3 dígitos."
                    else -> null
                }

                if (error == null && items.isNotEmpty()) {
                    titular = ""
                    numero = ""
                    vencimiento = ""
                    codigo = ""
                    onConfirm()
                }
            },
            enabled = items.isNotEmpty(),
            modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = VinoPedido)
        ) {
            Text("Confirmar pedido")
        }
    }
}

@Composable
private fun SeccionPedido(
    titulo: String,
    contenido: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        contentColor = Color(0xFF34272B),
        border = BorderStroke(1.dp, BordePedido)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                titulo,
                color = VinoPedido,
                fontFamily = FontFamily.Serif,
                style = MaterialTheme.typography.titleLarge
            )
            contenido()
        }
    }
}

@Composable
private fun CampoPedido(
    etiqueta: String,
    valor: String,
    alCambiar: (String) -> Unit,
    tipo: KeyboardType = KeyboardType.Text,
    ocultar: Boolean = false,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        label = { Text(etiqueta) },
        keyboardOptions = KeyboardOptions(
            keyboardType = tipo,
            hintLocales = if (tipo == KeyboardType.Text) LocaleList("es-HN,es") else null
        ),
        visualTransformation = if (ocultar) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.fillMaxWidth()
    )
}

private fun dinero(valor: Double): String = "$" +
        String.format("%.2f", valor)

@Composable
fun PedidoConfirmadoScreen(onVolverAlCatalogo: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(VinoPedido)
            .safeDrawingPadding()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 460.dp)
                .fillMaxWidth()
        ) {
            val alturaDisponible = maxHeight

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .heightIn(min = alturaDisponible)
                    .padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(
                    16.dp,
                    Alignment.CenterVertically
                )
            ) {
                Surface(
                    modifier = Modifier.size(96.dp),
                    shape = RoundedCornerShape(30.dp),
                    color = RosaPedido
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = VinoPedido,
                            modifier = Modifier.size(46.dp)
                        )
                    }
                }

                Text(
                    text = "Pedido confirmado",
                    color = CreamBackground,
                    fontFamily = FontFamily.Serif,
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "¡Gracias por tu pedido!",
                    color = RosaPedido,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }

        Button(
            onClick = onVolverAlCatalogo,
            modifier = Modifier
                .widthIn(max = 460.dp)
                .fillMaxWidth()
                .heightIn(min = 54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = CreamBackground,
                contentColor = VinoPedido
            )
        ) {
            Text("Volver al catálogo")
        }
    }
}