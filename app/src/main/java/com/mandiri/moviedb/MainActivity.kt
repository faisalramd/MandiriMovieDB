package com.mandiri.moviedb

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.mandiri.core.MovieModel
import com.mandiri.core.genre.domain.usecase.GetGenresUseCase
import com.mandiri.moviedb.ui.theme.MandiriMovieDBTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var dummy: MovieModel

    @Inject
    lateinit var getGenres: GetGenresUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {
            getGenres()
                .onSuccess { genres ->
                    genres.forEach {
                        Log.d("Dummy call success", "${it.id} - ${it.name}")
                    }
                }
                .onFailure { e ->
                    Log.e("Dummy call error", e.toString())
                }
        }

        enableEdgeToEdge()
        setContent {
            MandiriMovieDBTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = dummy.title,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MandiriMovieDBTheme {
        Greeting("Android")
    }
}