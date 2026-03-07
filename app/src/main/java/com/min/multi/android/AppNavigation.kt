package com.min.multi.android

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.min.multi.android.presentation.post.PostDetailScreen
import com.min.multi.android.presentation.post.PostScreen
import kotlinx.serialization.Serializable

@Serializable
data object PostList : NavKey

@Serializable
data object PostDetail : NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(PostList)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { route ->
            when (route) {
                is PostList -> NavEntry(route) {
                    PostScreen(
                        onNavigateToDetail = {
                            backStack.add(PostDetail)
                        }
                    )
                }
                is PostDetail -> NavEntry(route) {
                    PostDetailScreen(
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
                else -> NavEntry(route) {}
            }
        }
    )
}
