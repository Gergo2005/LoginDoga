package com.example.test.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController


@Composable
fun LoginScreen(navController: NavHostController, repo: UserRepository) {

    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var stay by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Bejelentkezés", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(20.dp))

        Text("Név:")
        BasicTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )

        Text("Jelszó:")
        BasicTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )

        Row {
            Checkbox(checked = stay, onCheckedChange = { stay = it })
            Text("Maradjak bejelentkezve")
        }

        Button(
            onClick = {
                val ok = repo.login(User(name, password), stay)
                if (ok) navController.navigate("home")

            }
        ) {
            Text("Belépés")
        }
    }
}
