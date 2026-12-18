package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewmodel.initializer
import com.example.data.model.ThemeMode
import com.example.data.remote.configureAppCheck
import com.example.ui.navigation.NihongoAppScaffold
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.signOutUser
import com.example.ui.theme.NihongoMasterTheme
import com.example.ui.viewmodel.DataState
import com.example.ui.viewmodel.NihongoViewModel
import com.example.util.JapaneseTtsHelper
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent before any UI or Firebase operations
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        setContent {
            val context = LocalContext.current
            val scope = rememberCoroutineScope()
            val tts = remember { JapaneseTtsHelper(context) }
            val credentialManager = remember { CredentialManager.create(context) }

            DisposableEffect(Unit) {
                onDispose { tts.shutdown() }
            }

            var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
            DisposableEffect(Unit) {
                val listener = FirebaseAuth.AuthStateListener { auth ->
                    currentUser = auth.currentUser
                }
                Firebase.auth.addAuthStateListener(listener)
                onDispose { Firebase.auth.removeAuthStateListener(listener) }
            }

            val user = currentUser
            if (user == null) {
                NihongoMasterTheme {
                    AuthScreen(onAuthSuccess = { currentUser = Firebase.auth.currentUser })
                }
            } else {
                val uid = user.uid
                val userName = user.displayName ?: user.email?.substringBefore("@") ?: "Learner"
                key(uid) {
                    val vm: NihongoViewModel = viewModel(
                        key = uid,
                        factory = viewModelFactory {
                            initializer {
                                NihongoViewModel(
                                    context = context.applicationContext,
                                    displayName = userName
                                )
                            }
                        }
                    )
                    val profileState by vm.profileState.collectAsStateWithLifecycle()
                    val themeMode = ThemeMode.fromRaw((profileState as? DataState.Success)?.data?.darkThemeMode)
                    val useDark = when (themeMode) {
                        ThemeMode.LIGHT -> false
                        ThemeMode.DARK -> true
                        ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    }
                    NihongoMasterTheme(darkTheme = useDark) {
                        NihongoAppScaffold(
                            viewModel = vm,
                            onSpeak = { text, slow -> tts.speak(text, slow) },
                            onStopAudio = { tts.stop() },
                            onSignOut = {
                                tts.stop()
                                signOutUser(credentialManager, scope) {
                                    currentUser = null
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
