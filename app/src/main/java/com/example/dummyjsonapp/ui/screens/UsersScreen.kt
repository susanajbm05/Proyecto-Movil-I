
package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.dummyjsonapp.data.remote.ApiClient
import com.example.dummyjsonapp.data.remote.UpdateUserRequest
import com.example.dummyjsonapp.data.remote.User
import com.example.dummyjsonapp.ui.theme.CardBorder
import com.example.dummyjsonapp.ui.theme.CreamBackground
import com.example.dummyjsonapp.ui.theme.GoldAccent
import kotlinx.coroutines.launch

@Composable
fun UsersScreen(
    userId: Int?,
    onBack: () -> Unit = {},
    onLogout: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledIconButton(
                onClick = onBack,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = CreamBackground
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Volver"
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Mi cuenta",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.primary
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Perfil de usuario",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Consulta y administra tu información personal",
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .width(44.dp)
                        .height(3.dp)
                        .background(GoldAccent, RoundedCornerShape(50.dp))
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (userId == null || userId <= 0) {
            Text(
                text = "Inicia sesión para consultar tu perfil.",
                color = MaterialTheme.colorScheme.onBackground
            )
        } else {
            RemoteData(
                key = userId,
                load = { ApiClient.users.getUser(userId) }
            ) { user ->
                UserProfile(
                    user = user,
                    onSave = { request ->
                        ApiClient.users.updateUser(user.id, request)
                    },
                    onLogout = onLogout
                )
            }
        }
    }
}

@Composable
private fun UserProfile(
    user: User,
    onSave: suspend (UpdateUserRequest) -> Unit,
    onLogout: () -> Unit
) {
    var firstName by remember(user.id) { mutableStateOf(user.firstName) }
    var lastName by remember(user.id) { mutableStateOf(user.lastName) }
    var email by remember(user.id) { mutableStateOf(user.email) }
    var phone by remember(user.id) { mutableStateOf(user.phone) }
    var age by remember(user.id) { mutableStateOf(user.age.toString()) }
    var gender by remember(user.id) { mutableStateOf(user.gender) }

    var editing by remember { mutableStateOf(false) }
    var saving by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    val scope = rememberCoroutineScope()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, CardBorder)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = user.image,
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(105.dp)
                    .clip(CircleShape)
                    .border(3.dp, GoldAccent, CircleShape),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "$firstName $lastName",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "@${user.username}",
                color = GoldAccent,
                fontWeight = FontWeight.SemiBold
            )

            HorizontalDivider(color = CardBorder)

            Text(
                text = "Información personal",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            ProfileField(
                label = "Nombre",
                value = firstName,
                enabled = editing,
                onValueChange = { firstName = it }
            )

            ProfileField(
                label = "Apellido",
                value = lastName,
                enabled = editing,
                onValueChange = { lastName = it }
            )

            ProfileField(
                label = "Correo electrónico",
                value = email,
                enabled = editing,
                keyboardType = KeyboardType.Email,
                onValueChange = { email = it }
            )

            ProfileField(
                label = "Teléfono",
                value = phone,
                enabled = editing,
                keyboardType = KeyboardType.Phone,
                onValueChange = { phone = it }
            )

            ProfileField(
                label = "Edad",
                value = age,
                enabled = editing,
                keyboardType = KeyboardType.Number,
                onValueChange = { age = it }
            )

            ProfileField(
                label = "Género",
                value = gender,
                enabled = editing,
                onValueChange = { gender = it }
            )

            message?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
            }

            if (!editing) {
                Button(
                    onClick = {
                        editing = true
                        message = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Editar perfil")
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            firstName = user.firstName
                            lastName = user.lastName
                            email = user.email
                            phone = user.phone
                            age = user.age.toString()
                            gender = user.gender
                            editing = false
                            message = null
                        },
                        modifier = Modifier.weight(1f),
                        enabled = !saving
                    ) {
                        Text("Cancelar")
                    }

                    Button(
                        onClick = {
                            val parsedAge = age.toIntOrNull()

                            if (
                                firstName.isBlank() ||
                                lastName.isBlank() ||
                                email.isBlank() ||
                                parsedAge == null ||
                                parsedAge <= 0
                            ) {
                                message = "Revisa los datos ingresados."
                            } else {
                                scope.launch {
                                    saving = true

                                    try {
                                        onSave(
                                            UpdateUserRequest(
                                                firstName = firstName.trim(),
                                                lastName = lastName.trim(),
                                                email = email.trim(),
                                                phone = phone.trim(),
                                                age = parsedAge,
                                                gender = gender.trim()
                                            )
                                        )

                                        editing = false
                                        message = "¡Perfil actualizado!"
                                    } catch (e: Exception) {
                                        message = "No se pudieron guardar los cambios."
                                    } finally {
                                        saving = false
                                    }
                                }
                            }
                        },
                        modifier = Modifier.weight(1f),
                        enabled = !saving,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(if (saving) "Guardando..." else "Guardar")
                    }
                }
            }
        }
    }
    Spacer(modifier = Modifier.height(18.dp))

    OutlinedButton(
        onClick = onLogout,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = MaterialTheme.colorScheme.error
        ),
        border = BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.error
        )
    ) {
        Text("Cerrar sesión")
    }
}

@Composable
private fun ProfileField(
    label: String,
    value: String,
    enabled: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        enabled = enabled,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        shape = RoundedCornerShape(14.dp)
    )
}

