package com.fiap.inovagab.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fiap.inovagab.ui.screens.CreateIdeaScreen
import com.fiap.inovagab.ui.screens.CreateProjectScreen
import com.fiap.inovagab.ui.screens.LeaderDashboardScreen
import com.fiap.inovagab.ui.screens.LeaderHomeScreen
import com.fiap.inovagab.ui.screens.LoginScreen
import com.fiap.inovagab.ui.screens.ManagerHomeScreen
import com.fiap.inovagab.ui.screens.ManagerIdeasScreen
import com.fiap.inovagab.ui.screens.MyIdeasScreen
import com.fiap.inovagab.ui.screens.OperatorHomeScreen
import com.fiap.inovagab.ui.screens.ProjectsScreen
import com.fiap.inovagab.ui.screens.RankingScreen
import com.fiap.inovagab.ui.screens.StrategicGuidelinesScreen
import com.fiap.inovagab.viewmodel.AuthViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val currentUser by authViewModel.currentUser.collectAsState()

    fun logoutAndGoToLogin() {
        authViewModel.logout()
        navController.navigate("login") {
            popUpTo(0)
        }
    }

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    when (currentUser?.role) {
                        "OPERATOR" -> {
                            navController.navigate("operator") {
                                popUpTo("login") { inclusive = true }
                            }
                        }

                        "MANAGER" -> {
                            navController.navigate("manager") {
                                popUpTo("login") { inclusive = true }
                            }
                        }

                        "LEADER" -> {
                            navController.navigate("leader") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    }
                }
            )
        }

        composable("operator") {
            currentUser?.let { user ->
                OperatorHomeScreen(
                    user = user,
                    onCreateIdea = {
                        navController.navigate("createIdea")
                    },
                    onMyIdeas = {
                        navController.navigate("myIdeas")
                    },
                    onGuidelines = {
                        navController.navigate("operatorGuidelines")
                    },
                    onRanking = {
                        navController.navigate("ranking")
                    },
                    onLogout = {
                        logoutAndGoToLogin()
                    }
                )
            }
        }

        composable("createIdea") {
            currentUser?.let { user ->
                CreateIdeaScreen(
                    user = user,
                    onBack = {
                        navController.navigate("operator") {
                            popUpTo("operator") { inclusive = true }
                        }
                    }
                )
            }
        }

        composable("myIdeas") {
            currentUser?.let { user ->
                MyIdeasScreen(
                    user = user,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }

        composable("operatorGuidelines") {
            StrategicGuidelinesScreen(
                canManage = false,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("manager") {
            currentUser?.let { user ->
                ManagerHomeScreen(
                    user = user,
                    onEvaluateIdeas = {
                        navController.navigate("managerIdeas")
                    },
                    onCreateProject = {
                        navController.navigate("createProject")
                    },
                    onProjects = {
                        navController.navigate("projects")
                    },
                    onGuidelines = {
                        navController.navigate("managerGuidelines")
                    },
                    onRanking = {
                        navController.navigate("ranking")
                    },
                    onLogout = {
                        logoutAndGoToLogin()
                    }
                )
            }
        }

        composable("managerIdeas") {
            ManagerIdeasScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("createProject") {
            CreateProjectScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("projects") {
            ProjectsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("managerGuidelines") {
            StrategicGuidelinesScreen(
                canManage = false,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("leader") {
            currentUser?.let { user ->
                LeaderHomeScreen(
                    user = user,
                    onGuidelines = {
                        navController.navigate("leaderGuidelines")
                    },
                    onDashboard = {
                        navController.navigate("leaderDashboard")
                    },
                    onProjects = {
                        navController.navigate("leaderProjects")
                    },
                    onRanking = {
                        navController.navigate("ranking")
                    },
                    onLogout = {
                        logoutAndGoToLogin()
                    }
                )
            }
        }

        composable("leaderGuidelines") {
            StrategicGuidelinesScreen(
                canManage = true,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("leaderDashboard") {
            LeaderDashboardScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("leaderProjects") {
            ProjectsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("ranking") {
            RankingScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}