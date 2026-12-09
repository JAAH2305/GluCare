package com.glucare.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.glucare.ui.screens.*
import com.glucare.data.HealthViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.unit.dp

object AppRoutes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val PROFILE = "profile"
    const val DIABETES = "diabetes"
    const val MEDICATIONS = "medications"
    const val MED_ADD = "medications/add"
    const val MED_DETAILS = "medications/details"
    const val MED_SCHEDULE = "medications/schedule"
    const val MED_REMINDER = "medications/reminder"
    const val MEALS = "meals"
    const val MEAL_FORM = "meals/form?mealId={mealId}"
    const val MEAL_DETAILS = "meals/details/{mealId}"
    const val MEAL_HISTORY = "meals/history"
    const val ACTIVITY = "activity"
    const val ACTIVITY_HISTORY = "activity/history"
    const val ACTIVITY_ADD = "activity/add"
    const val ACTIVITY_DETAILS = "activity/details/{activityId}"
    const val ACTIVITY_EDIT = "activity/edit/{activityId}"
    const val REMINDERS = "reminders"
    const val SETTINGS = "settings"
    const val CHARTS = "reports/charts"
    const val TRENDS = "reports/trends"
}

@Composable
fun AppNavigation() {
    val nav = rememberNavController()
    val context = androidx.compose.ui.platform.LocalContext.current
    val store = remember(context) { GluCareDataStore(context) }
    val scope = rememberCoroutineScope()
    val permission = androidx.activity.compose.rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContracts.RequestPermission()) { }
    LaunchedEffect(Unit) { com.glucare.ReminderAlarm.channel(context); if(android.os.Build.VERSION.SDK_INT >= 33 && context.checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) != android.content.pm.PackageManager.PERMISSION_GRANTED) permission.launch(android.Manifest.permission.POST_NOTIFICATIONS) }
    val vm: HealthViewModel = viewModel()
    val reduceMotion by store.reduceMotion.collectAsState(initial = false)
    val readings by vm.readings.collectAsState()
    val activities by vm.activities.collectAsState()
    val meals by vm.meals.collectAsState()
    val meds by vm.meds.collectAsState()
    val doses by vm.doses.collectAsState()
    val userName by store.userName.collectAsState(initial = "")
    val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
    val greeting = when (hour) { in 5..11 -> "Good morning"; in 12..16 -> "Good afternoon"; else -> "Good evening" } + if (userName.isBlank()) "!" else ", ${userName.substringBefore(' ')}!"
    val error by vm.error.collectAsState()
    if (error != null) AlertDialog(onDismissRequest = vm::clearError, text = { com.glucare.AccessibleText(error.orEmpty()) }, confirmButton = { com.glucare.AccessibleTextButton(onClick = vm::clearError) { com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_190)) } })
    val open: (String) -> Unit = { nav.navigate(it) { launchSingleTop = true } }
    val home: () -> Unit = { nav.navigate(GlucoseRoutes.HOME) { popUpTo(nav.graph.id) { inclusive = false }; launchSingleTop = true } }
    val back: () -> Unit = { if (!nav.popBackStack()) home() }
    val tabs: (Int) -> Unit = { index ->
        when(index) {
            0 -> home()
            1 -> open(GlucoseRoutes.HISTORY)
            2 -> open(AppRoutes.MEDICATIONS)
            3 -> open(AppRoutes.MEALS)
            else -> open(AppRoutes.SETTINGS)
        }
    }
    val currentRoute = nav.currentBackStackEntryAsState().value?.destination?.route
    val voiceEnabled = com.glucare.LocalVoice.current
    val speak = com.glucare.LocalSpeech.current
    val screenTitle = com.glucare.tr(when(currentRoute) {
        AppRoutes.LOGIN -> "Log In"
        AppRoutes.SIGNUP -> "Sign Up"
        AppRoutes.SETTINGS -> "Settings"
        GlucoseRoutes.HOME -> "Home"
        GlucoseRoutes.HISTORY -> "Glucose History"
        AppRoutes.MEDICATIONS -> "My Medications"
        AppRoutes.MEALS -> "Meals"
        AppRoutes.CHARTS -> "Health Charts"
        AppRoutes.TRENDS -> "Glucose Trends"
        else -> "GluCare"
    })
    LaunchedEffect(currentRoute, voiceEnabled) { if (voiceEnabled) speak(screenTitle) }
    val authRoutes = setOf(AppRoutes.SPLASH, AppRoutes.LOGIN, AppRoutes.SIGNUP, AppRoutes.PROFILE, AppRoutes.DIABETES)
    Scaffold(topBar = {
        if (currentRoute in setOf(AppRoutes.ACTIVITY, AppRoutes.REMINDERS, AppRoutes.SETTINGS, AppRoutes.CHARTS, AppRoutes.TRENDS)) {
            com.glucare.AccessibleTextButton(onClick = back) { com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_265)) }
        }
    }, bottomBar = {
        if (currentRoute !in authRoutes) {
            NavigationBar {
                listOf("Home", "Glucose", "Meds", "Meals", "More").forEachIndexed { index, label ->
                    NavigationBarItem(selected = when(index) {
                        0 -> currentRoute == GlucoseRoutes.HOME
                        1 -> currentRoute?.startsWith("glucare/glucose") == true
                        2 -> currentRoute?.startsWith("medications") == true
                        3 -> currentRoute?.startsWith("meals") == true
                        else -> currentRoute == "more" || currentRoute == AppRoutes.SETTINGS
                    }, onClick = { if (index == 4) open("more") else tabs(index) },
                    icon = { com.glucare.AccessibleText(listOf("⌂", "💧", "💊", "🍴", "•••")[index]) },
                    label = { com.glucare.AccessibleText(com.glucare.tr(label)) })
                }
            }
        }
    }) { padding ->
    NavHost(navController = nav, startDestination = AppRoutes.SPLASH, modifier = Modifier.padding(padding), enterTransition = { if (reduceMotion) androidx.compose.animation.EnterTransition.None else androidx.compose.animation.fadeIn() }, exitTransition = { if (reduceMotion) androidx.compose.animation.ExitTransition.None else androidx.compose.animation.fadeOut() }) {
        composable(AppRoutes.SPLASH) { SplashScreen(onNavigateNext = { open(AppRoutes.LOGIN) }) }
        composable(AppRoutes.LOGIN) { LoginScreen(onNavigateToSignUp = { open(AppRoutes.SIGNUP) }, onLoginSuccess = { email, password -> vm.login(email,password) { name,key -> scope.launch { store.activateProfile(name,key); home() } } }, onForgotPasswordClick = { }) }
        composable(AppRoutes.SIGNUP) { SignUpScreen(onNavigateToLogin = back, onSignUpSuccess = { name, email, password -> vm.signup(name,email,password) { scope.launch { store.saveProfile(name,email.trim().lowercase(java.util.Locale.ROOT)); open(AppRoutes.PROFILE) } } }) }
        composable(AppRoutes.PROFILE) { CreateProfileScreen(onBackClick = back, onNextClick = { open(AppRoutes.DIABETES) }) }
        composable(AppRoutes.DIABETES) { SelectDiabetesTypeScreen(onBackClick = back, onGetStartedClick = home) }
        glucoseDestinations(navController = nav, readings = { readings },
            onAdd = vm::add, onUpdate = vm::update, onDelete = vm::delete,
            onMedication = { open(AppRoutes.MEDICATIONS) }, onMeals = { open(AppRoutes.MEALS) },
            onActivity = { open(AppRoutes.ACTIVITY) }, onReminders = { open(AppRoutes.REMINDERS) })
        composable(AppRoutes.MEDICATIONS) { LiveMeds(meds,back,{ open("medications/add?medId=-1") },{ open("medications/details/$it") },{ open(AppRoutes.MED_SCHEDULE) }) }
        composable("medications/add?medId={medId}", arguments=listOf(navArgument("medId") { type=NavType.LongType; defaultValue=-1L })) { entry ->
            val id=entry.arguments?.getLong("medId") ?: -1L
            AddMedicationScreen(onBack=back,existing=meds.find { it.medicationId==id },onSave={ item -> vm.saveMed(item) { open(AppRoutes.MEDICATIONS) } })
        }
        composable("medications/details/{medId}",arguments=listOf(navArgument("medId") { type=NavType.LongType })) { entry ->
            val id=entry.arguments?.getLong("medId") ?: -1L
            LiveMedDetails(meds.find { it.medicationId==id },back,{ open("medications/add?medId=$id") },{ vm.deleteMed(id) { open(AppRoutes.MEDICATIONS) } })
        }
        composable(AppRoutes.MED_SCHEDULE) { LiveSchedule(meds,doses,back,vm::toggleDose) }
        composable(AppRoutes.MED_REMINDER) { LiveMedicationReminder(meds,store,back) }
        composable(AppRoutes.MEALS) { LiveMeals(meals,false,back,{ open("meals/form?mealId=-1") },{ open("meals/details/$it") },{ open(AppRoutes.MEAL_HISTORY) }) }
        composable(AppRoutes.MEAL_FORM, arguments = listOf(navArgument("mealId") { type = NavType.LongType; defaultValue = -1L })) { entry ->
            val id = entry.arguments?.getLong("mealId")?.takeIf { it >= 0 }
            AddMealScreen(mealId=id,existing=meals.find { it.mealId==id },onBackClick=back,onSaveMealSuccess={ item -> vm.saveMeal(item) { open("meals/details/$it") } })
        }
        composable(AppRoutes.MEAL_DETAILS, arguments = listOf(navArgument("mealId") { type = NavType.LongType })) { entry ->
            val id=entry.arguments?.getLong("mealId") ?: -1L
            LiveMealDetails(meals.find { it.mealId==id },back,{ open("meals/form?mealId=$id") },{ vm.deleteMeal(id) { open(AppRoutes.MEALS) } },{ open(AppRoutes.MEALS) })
        }
        composable(AppRoutes.MEAL_HISTORY) { LiveMeals(meals,true,back,{ open("meals/form?mealId=-1") },{ open("meals/details/$it") },{}) }
        composable(AppRoutes.ACTIVITY) {
            ActivityHomeScreen(activities = activities, greeting = greeting, totalSteps = activities.sumOf { it.steps },
                totalDurationMin = activities.sumOf { it.durationMinutes }, totalCalories = activities.sumOf { it.calories },
                onSelectBottomTab = tabs, onViewHistoryClick = { open(AppRoutes.ACTIVITY_HISTORY) },
                onActivityClick = { open("activity/details/${it.id}") }, onAddActivityClick = { open(AppRoutes.ACTIVITY_ADD) })
        }
        composable(AppRoutes.ACTIVITY_HISTORY) {
            ActivityHistoryScreen(activities = activities, onSelectBottomTab = tabs, onBackClick = back,
                onActivityClick = { open("activity/details/${it.id}") })
        }
        composable(AppRoutes.ACTIVITY_ADD) {
            AddActivityScreen(onBackClick = back, onSaveActivity = { item ->
                vm.saveActivity(item, false) { open(AppRoutes.ACTIVITY) }
            })
        }
        composable(AppRoutes.ACTIVITY_DETAILS, arguments = listOf(navArgument("activityId") { type = NavType.LongType })) { entry ->
            val item = activities.firstOrNull { it.id == entry.arguments?.getLong("activityId") }
            if (item != null) ActivityDetailsScreen(activity = item, onBackClick = back,
                onEditClick = { open("activity/edit/${it.id}") },
                onDeleteClick = { vm.deleteActivity(it.id) { open(AppRoutes.ACTIVITY) } })
            else com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_321))
        }
        composable(AppRoutes.ACTIVITY_EDIT, arguments = listOf(navArgument("activityId") { type = NavType.LongType })) { entry ->
            val item = activities.firstOrNull { it.id == entry.arguments?.getLong("activityId") }
            AddActivityScreen(initialActivity = item, onBackClick = back, onSaveActivity = { updated ->
                vm.saveActivity(updated, true) { open(AppRoutes.ACTIVITY) }
            })
        }
        composable("more") {
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                com.glucare.AccessibleText(com.glucare.tr(androidx.compose.ui.res.stringResource(com.glucare.R.string.ui_label_23)), style = MaterialTheme.typography.headlineMedium)
                listOf("Activity Tracking" to AppRoutes.ACTIVITY,
                    "Reminders" to AppRoutes.REMINDERS,
                    "Medication Schedule" to AppRoutes.MED_SCHEDULE,
                    "Medication Reminder" to AppRoutes.MED_REMINDER,
                    "Health Charts" to AppRoutes.CHARTS,
                    "Glucose Trends" to AppRoutes.TRENDS,
                    "Settings" to AppRoutes.SETTINGS).forEach { (label, route) ->
                    Card(onClick = { open(route) }, modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) { Row(Modifier.padding(20.dp), horizontalArrangement = Arrangement.SpaceBetween) { com.glucare.AccessibleText(com.glucare.tr(label), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f)); com.glucare.AccessibleText(androidx.compose.ui.res.stringResource(com.glucare.R.string.screen_text_218)) } }
                }
            }
        }
        composable(AppRoutes.REMINDERS) { Reminders(store) }
        composable(AppRoutes.SETTINGS) { Settings(store, onLogout = { vm.logout(); scope.launch { store.reminders.first().forEach { com.glucare.ReminderAlarm.cancel(context,it.id) } }; nav.navigate(AppRoutes.LOGIN) { popUpTo(nav.graph.id) { inclusive = true }; launchSingleTop = true } }) }
        composable(AppRoutes.CHARTS) { HealthCharts(readings) }
        composable(AppRoutes.TRENDS) { GlucoseTrends(readings) }
    }
    }
}
