package com.example.contact

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.contact.beautifull.AddEditContactScreen
import com.example.contact.beautifull.ContactListScreen
import com.example.contact.data.ContactDatabase
import com.example.contact.data.ContactRepository
import com.example.contact.ui.theme.ContactTheme
import com.example.contact.viewmodel.rememberContactViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = ContactDatabase.getDatabase(this)
        val repository = ContactRepository(database.contactDao())
        setContent {
            ContactTheme {
                ContactApp(repository)

            }
        }
    }
}

@Composable
fun ContactApp(repository: ContactRepository){
    val navController = rememberNavController()
    val viewModel = rememberContactViewModel(repository)

    NavHost(
        navController = navController,
        startDestination = "contactList"
    ){
        composable("contactList"){
            ContactListScreen(
                viewModel = viewModel,
                onContactClick = { contact ->
                    navController.navigate("editContact/${contact.id}")
                                 },
                onAddContact = {
                    navController.navigate("addContact")
                }
            )
        }
        composable("addContact"){
            AddEditContactScreen(
                viewModel= viewModel,
                onBack = {navController.popBackStack()}
            )
        }
        composable ("editContact/{contactId}"){ backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId")?.toLongOrNull()
            AddEditContactScreen(
                contactId = contactId,
                viewModel = viewModel,
                onBack = {navController.popBackStack()}
            )
        }
    }
}
@Composable
fun ContactAppTheme(content: @Composable () -> Unit){
    androidx.compose.material3.MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFFCC7E0A),
            onPrimary = Color.White,
            primaryContainer = Color(0xFF0946AF),
            onPrimaryContainer = Color(0xFF33EA09),
            secondary = Color(0xFF03DAC6),
            onSecondary = Color.Black,
            background = Color(0xFFF2F2F2),
            onBackground = Color.Black,
            surface = Color.White,
            onSurface = Color.Black,
            error = Color(0xFFB00020),
            onError = Color.White
        ),
        content = content // এখানে ঠিকভাবে lambda দিতে হবে
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ContactTheme {

    }
}