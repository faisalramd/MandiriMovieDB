package com.mandiri.features

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mandiri.features.detail.ui.DetailScreen
import com.mandiri.features.detail.viewmodel.DetailViewModel
import com.mandiri.features.discovery.ui.DiscoveryScreen
import com.mandiri.features.discovery.viewmodel.DiscoveryViewModel
import com.mandiri.features.genre.ui.GenreScreen
import com.mandiri.features.genre.viewmodel.GenreViewModel
import kotlinx.serialization.Serializable

@Serializable
object Genres

@Serializable
data class Discovery(val genreId: Int)

@Serializable
data class Detail(val movieId: Int)

@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier = Modifier) {

    NavHost(
        navController = navController,
        startDestination = Genres,
        modifier = modifier
    ) {
        composable<Genres> {
            val viewModel: GenreViewModel = hiltViewModel()
            GenreScreen(
                viewModel = viewModel,
                onItemClick = {
                    navController.navigate(Discovery(genreId = it))
                }
            )
        }
        composable<Discovery> {
            val viewModel: DiscoveryViewModel = hiltViewModel()
            DiscoveryScreen(
                viewModel = viewModel,
                onItemClick = {
                    navController.navigate(Detail(movieId = it))
                }
            )
        }
        composable<Detail> {
            val viewModel: DetailViewModel = hiltViewModel()
            DetailScreen(
                viewModel = viewModel
            )
        }
    }
}
