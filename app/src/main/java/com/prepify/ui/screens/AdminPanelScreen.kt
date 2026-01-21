package com.prepify.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.prepify.model.UserRole
import com.prepify.viewmodel.AdminPanelViewModel

@Composable
fun AdminPanelScreen(
    navController: NavController,
    viewModel: AdminPanelViewModel = hiltViewModel()
) {
    val allUsers by viewModel.allUsers.collectAsState()
    val activeUsers by viewModel.activeUsers.collectAsState()
    val selectedUserData by viewModel.selectedUserData.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    var selectedTab by remember { mutableStateOf(0) }
    var selectedUser by remember { mutableStateOf<String?>(null) }

    val tabs = listOf("All Users", "Active Users", "User Data")

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Security,
                        contentDescription = "Admin",
                        tint = Color.White,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        "Master Admin Panel",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    "Full Control Dashboard",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.8f),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            // Tabs
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            // Content
            when (selectedTab) {
                0 -> UserListContent(allUsers, viewModel, { selectedUser = it })
                1 -> UserListContent(activeUsers, viewModel, { selectedUser = it })
                2 -> UserDataContent(selectedUser, selectedUserData)
            }
        }
    }
}

@Composable
fun UserListContent(
    users: List<com.prepify.model.User>,
    viewModel: AdminPanelViewModel,
    onUserSelected: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        items(users) { user ->
            UserCard(
                user = user,
                onBan = { viewModel.banUser(user.userId) },
                onUnban = { viewModel.unbanUser(user.userId) },
                onPromote = { viewModel.promoteToAdmin(user.userId) },
                onDemote = { viewModel.demoteAdmin(user.userId) },
                onViewData = { onUserSelected(user.userId); viewModel.viewUserStudyData(user.userId) }
            )
        }
    }
}

@Composable
fun UserCard(
    user: com.prepify.model.User,
    onBan: () -> Unit,
    onUnban: () -> Unit,
    onPromote: () -> Unit,
    onDemote: () -> Unit,
    onViewData: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onViewData() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        user.username,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        user.email,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                    Row(modifier = Modifier.padding(top = 8.dp)) {
                        // Role Badge
                        Box(
                            modifier = Modifier
                                .background(
                                    when (user.role) {
                                        UserRole.MASTER_ADMIN -> Color(0xFFD32F2F)
                                        UserRole.ADMIN -> Color(0xFF1976D2)
                                        else -> Color(0xFF388E3C)
                                    },
                                    shape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp)
                                )
                                .padding(4.dp)
                        ) {
                            Text(
                                user.role.name,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                        
                        // Status
                        Text(
                            if (user.isActive) "🟢 Active" else "🔴 Offline",
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(start = 12.dp)
                        )

                        // Ban Status
                        if (user.isBanned) {
                            Text(
                                "🚫 Banned",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Red,
                                modifier = Modifier.padding(start = 12.dp)
                            )
                        }
                    }
                }

                IconButton(onClick = onBan, enabled = !user.isBanned) {
                    Icon(Icons.Default.Delete, "Ban")
                }
            }

            // Action Buttons
            if (user.isBanned) {
                Button(
                    onClick = onUnban,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                ) {
                    Text("Unban User")
                }
            }

            if (user.role != UserRole.ADMIN && user.role != UserRole.MASTER_ADMIN) {
                Button(
                    onClick = onPromote,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text("Make Admin")
                }
            }

            if (user.role == UserRole.ADMIN) {
                Button(
                    onClick = onDemote,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text("Remove Admin")
                }
            }

            Button(
                onClick = onViewData,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text("View Study Data")
            }
        }
    }
}

@Composable
fun UserDataContent(selectedUserId: String?, userData: Map<String, Any?>) {
    if (selectedUserId == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Select a user to view data")
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                "Study Statistics",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        items(userData.entries.toList()) { (key, value) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        key.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        "$value",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun PaddingValues(horizontal: androidx.compose.ui.unit.Dp, vertical: androidx.compose.ui.unit.Dp) =
    androidx.compose.foundation.layout.PaddingValues(horizontal = horizontal, vertical = vertical)
