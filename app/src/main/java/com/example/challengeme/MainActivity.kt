package com.example.challengeme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import com.example.challengeme.data.ChallengeMeDatabase
import com.example.challengeme.data.UserEntity
import com.example.challengeme.ui.theme.ChallengeMeTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = ChallengeMeDatabase.getDatabase(applicationContext)
        val userDao = db.userDao()

        CoroutineScope(Dispatchers.IO).launch {
            val dummy = userDao.findByEmail("dummy@example.com")
            if (dummy == null) {
                userDao.insert(
                    UserEntity(
                        email = "selma@example.com",
                        password = "Password",
                        firstName = "Test",
                        lastName = "User"
                    )
                )
            }
        }

        setContent {
            ChallengeMeTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    AppNavigation(navController)
                }
            }
        }
    }

}
