package com.example.furnitureworkshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.furnitureworkshop.data.AppDatabase
import com.example.furnitureworkshop.model.*
import com.example.furnitureworkshop.ui.screens.*
import com.example.furnitureworkshop.ui.theme.FurnitureWorkshopAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(applicationContext)
        val projectDao = database.projectDao()
        val materialDao = database.materialDao()
        val taskDao = database.taskDao()
        val toolDao = database.toolDao()
        val clientDao = database.clientDao()

        setContent {
            FurnitureWorkshopAppTheme {
                MainApp(
                    projectDao = projectDao,
                    materialDao = materialDao,
                    taskDao = taskDao,
                    toolDao = toolDao,
                    clientDao = clientDao
                )
            }
        }
    }
}

@Composable
fun MainApp(
    projectDao: ProjectDao,
    materialDao: MaterialDao,
    taskDao: TaskDao,
    toolDao: ToolDao,
    clientDao: ClientDao
) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Projects) }
    
    var projects by remember { mutableStateOf<List<Project>>(emptyList()) }
    var materials by remember { mutableStateOf<List<Material>>(emptyList()) }
    var tasks by remember { mutableStateOf<List<Task>>(emptyList()) }
    var tools by remember { mutableStateOf<List<Tool>>(emptyList()) }
    var clients by remember { mutableStateOf<List<Client>>(emptyList()) }

    val scope = rememberCoroutineScope()

    // Collect data from database
    LaunchedEffect(Unit) {
        launch {
            projectDao.getAllProjects().collect { projects = it }
        }
        launch {
            materialDao.getAllMaterials().collect { materials = it }
        }
        launch {
            taskDao.getAllTasks().collect { tasks = it }
        }
        launch {
            toolDao.getAllTools().collect { tools = it }
        }
        launch {
            clientDao.getAllClients().collect { clients = it }
        }
    }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentScreen = currentScreen,
                onNavigateToScreen = { currentScreen = it }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (currentScreen) {
                Screen.Projects -> ProjectsScreen(
                    projects = projects,
                    onProjectClick = { /* TODO: Navigate to project details */ },
                    onAddProject = { /* TODO: Show add project dialog */ }
                )
                Screen.Materials -> MaterialsScreen(
                    materials = materials,
                    onBackClick = { currentScreen = Screen.Projects },
                    onAddMaterial = { /* TODO: Show add material dialog */ }
                )
                Screen.Tasks -> TasksScreen(
                    tasks = tasks,
                    onBackClick = { currentScreen = Screen.Projects },
                    onAddTask = { /* TODO: Show add task dialog */ }
                )
                Screen.Tools -> ToolsScreen(
                    tools = tools,
                    onBackClick = { currentScreen = Screen.Projects },
                    onAddTool = { /* TODO: Show add tool dialog */ }
                )
                Screen.Clients -> ClientsScreen(
                    clients = clients,
                    onBackClick = { currentScreen = Screen.Projects },
                    onAddClient = { /* TODO: Show add client dialog */ }
                )
            }
        }
    }
}
