package com.example.animations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.animations.ui.theme.AnimationsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 7a: Spremiti darkTheme kao stanje (start from isSystemInDarkTheme()) i iskoristiti ga ispod.
            // isSystemInDarkTheme() je odvojen jer je @composable pa se ne moze zvati unutar
            // lambde mutableStateOf zato je prvo spremamo u varijablu, pa je koristimo kao
            // pocetnu vrijednost stanja, a kad se stanje promijeni, compose ponovno radi
            // sve što procita, a rememberSaveable koristimo jer cuva odabir i kada se ekran rotira
            val systemDark = isSystemInDarkTheme()
            var darkTheme by rememberSaveable { mutableStateOf(systemDark) }

            AnimationsTheme(darkTheme = darkTheme) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation(
                        darkTheme = darkTheme,
                        onToggleTheme = { darkTheme = !darkTheme }
                    )
                }
            }
        }
    }
}