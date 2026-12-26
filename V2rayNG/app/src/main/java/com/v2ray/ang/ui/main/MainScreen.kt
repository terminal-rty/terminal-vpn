package com.v2ray.ang.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.v2ray.ang.dto.entities.ProfileItem
import com.v2ray.ang.ui.compose.LocalDarkTheme
import com.v2ray.ang.ui.compose.QRCodeDialog
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

@Composable
fun MainScreen(
    mainViewModel: MainViewModel,
    onAction: (MainAction) -> Unit,
    onNavigate: (MainDestination) -> Unit,
) {
    val uiState by mainViewModel.uiState.collectAsStateWithLifecycle()
    val groups = uiState.groups
    val isLoading by mainViewModel.isLoading.collectAsStateWithLifecycle()
    val isRunning = uiState.isRunning
    val configuration = LocalConfiguration.current
    val displayText = remember(uiState.status, configuration) {
        mainViewModel.formatStatus(uiState.status)
    }
    val selectedGuid = uiState.selectedGuid
    val doubleColumnDisplay = uiState.doubleColumnDisplay
    val confirmRemove = uiState.confirmRemove
    val shareQRCodeBitmap = uiState.shareQRCodeBitmap

    val isDarkTheme = LocalDarkTheme.current
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showSearch by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var showDelAllConfirm by remember { mutableStateOf(false) }
    var showDelDuplicateConfirm by remember { mutableStateOf(false) }
    var showDelInvalidConfirm by remember { mutableStateOf(false) }
    var showRemoveConfirm by rememberSaveable(stateSaver = ServerDeleteTarget.Saver) {
        mutableStateOf<ServerDeleteTarget?>(null)
    }

    var shareTarget by remember { mutableStateOf<Triple<String, ProfileItem, Boolean>?>(null) }
    val currentOnAction by rememberUpdatedState(onAction)
    val currentConfirmRemove by rememberUpdatedState(confirmRemove)
    val dispatchAction: (MainAction) -> Unit = remember {
        { action -> currentOnAction(action) }
    }
    val removeServer: (String, String) -> Unit = remember {
        { guid, profileName ->
            if (currentConfirmRemove) {
                showRemoveConfirm = ServerDeleteTarget(guid, profileName)
            } else {
                currentOnAction(MainAction.RemoveServer(guid))
            }
        }
    }
    val selectServer: (String) -> Unit = remember {
        { guid -> currentOnAction(MainAction.SelectServer(guid)) }
    }
    val editServer: (String, ProfileItem) -> Unit = remember {
        { guid, profile -> currentOnAction(MainAction.EditServer(guid, profile)) }
    }
    val shareServer: (String, ProfileItem) -> Unit = remember {
        { guid, profile -> shareTarget = Triple(guid, profile, false) }
    }
    val moreServer: (String, ProfileItem) -> Unit = remember {
        { guid, profile -> shareTarget = Triple(guid, profile, true) }
    }
    val openSubscriptionLink: (String) -> Unit = remember {
        { url -> currentOnAction(MainAction.OpenSubscriptionLink(url)) }
    }
    val pageContentPadding = remember { PaddingValues(bottom = 80.dp) }

    val onSearchQueryChange: (String) -> Unit = remember {
        { query ->
            searchQuery = query
            currentOnAction(MainAction.Search(query))
        }
    }
    val onSearchClose: () -> Unit = remember {
        {
            searchQuery = ""
            currentOnAction(MainAction.Search(""))
            showSearch = false
        }
    }
    val onSearchToggle: (Boolean) -> Unit = remember {
        { show -> showSearch = show }
    }
    val onMenuClick: () -> Unit = remember {
        { scope.launch { drawerState.open() } }
    }
    val onMoreMenuAction: (MainMoreMenuAction) -> Unit = remember {
        { action ->
            when (action) {
                MainMoreMenuAction.RestartService -> currentOnAction(MainAction.RestartService)
                MainMoreMenuAction.DeleteAll -> showDelAllConfirm = true
                MainMoreMenuAction.DeleteDuplicate -> showDelDuplicateConfirm = true
                MainMoreMenuAction.DeleteInvalid -> showDelInvalidConfirm = true
                MainMoreMenuAction.ExportAll -> currentOnAction(MainAction.ExportAll)
                MainMoreMenuAction.LocateSelected -> currentOnAction(MainAction.LocateSelectedServer)
                MainMoreMenuAction.SortByTestResults -> currentOnAction(MainAction.SortByTestResults)
                MainMoreMenuAction.TestAll -> currentOnAction(MainAction.TestAllServers)
                MainMoreMenuAction.TestAllRealPing -> currentOnAction(MainAction.TestRealAllServers)
                MainMoreMenuAction.UpdateSubscriptions -> currentOnAction(MainAction.UpdateSubscriptions)
            }
        }
    }

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { groups.size.coerceAtLeast(1) }
    )

    val lazyListStates = remember { mutableStateMapOf<String, LazyListState>() }
    val lazyGridStates = remember { mutableStateMapOf<String, LazyGridState>() }
    val groupIds = remember(groups) { groups.map { it.id } }
    val onTabClick: (Int) -> Unit = remember(pagerState, scope) {
        { targetIndex ->
            scope.launch {
                pagerState.navigateToPageOptimized(
                    targetPage = targetIndex,
                    animateAdjacentPage = true
                )
            }
        }
    }
    val currentOnNavigate by rememberUpdatedState(onNavigate)
    val onDrawerNavigate: (MainDestination) -> Unit = remember(drawerState, scope) {
        { route ->
            scope.launch { drawerState.close() }
            currentOnNavigate(route)
        }
    }

    LaunchedEffect(groupIds) {
        val validGroupIds = groupIds.toSet()
        lazyListStates.keys.retainAll(validGroupIds)
        lazyGridStates.keys.retainAll(validGroupIds)
    }

    LaunchedEffect(groupIds, uiState.selectedGroupId) {
        if (groups.isEmpty()) return@LaunchedEffect
        val selectedIndex = groups.indexOfFirst { it.id == uiState.selectedGroupId }
            .takeIf { it >= 0 } ?: 0
        if (!pagerState.isScrollInProgress && pagerState.settledPage != selectedIndex) {
            pagerState.scrollToPage(selectedIndex)
        }
    }

    val latestGroups by rememberUpdatedState(groups)

    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.settledPage }
            .distinctUntilChanged()
            .collect { page ->
                val currentGroups = latestGroups
                if (page in currentGroups.indices) {
                    currentOnAction(MainAction.SelectGroup(currentGroups[page].id))
                }
            }
    }

    MainDialogs(
        showDelAllConfirm = showDelAllConfirm,
        onDismissDelAll = { showDelAllConfirm = false },
        onConfirmDelAll = { showDelAllConfirm = false; onAction(MainAction.RemoveAllServers) },
        showDelDuplicateConfirm = showDelDuplicateConfirm,
        onDismissDelDuplicate = { showDelDuplicateConfirm = false },
        onConfirmDelDuplicate = { showDelDuplicateConfirm = false; onAction(MainAction.RemoveDuplicateServers) },
        showDelInvalidConfirm = showDelInvalidConfirm,
        onDismissDelInvalid = { showDelInvalidConfirm = false },
        onConfirmDelInvalid = { showDelInvalidConfirm = false; onAction(MainAction.RemoveInvalidServers) },
        showRemoveConfirm = showRemoveConfirm,
        onDismissRemove = { showRemoveConfirm = null },
        onConfirmRemove = { guid -> showRemoveConfirm = null; onAction(MainAction.RemoveServer(guid)) }
    )

    if (shareTarget != null) {
        val (guid, profile, more) = shareTarget!!
        ShareMethodDialog(
            guid = guid,
            profile = profile,
            more = more,
            onDismiss = { shareTarget = null },
            onAction = dispatchAction,
            onRemove = removeServer,
        )
    }
    if (shareQRCodeBitmap != null) {
        QRCodeDialog(bitmap = shareQRCodeBitmap, onDismiss = { onAction(MainAction.DismissQRCodeDialog) })
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            MainDrawerContent(
                drawerState = drawerState,
                onNavigate = onDrawerNavigate
            )
        }
    ) {
        Scaffold(
            contentWindowInsets = ScaffoldDefaults.contentWindowInsets,
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground,
            topBar = {
                MainTopBar(
                    isLoading = isLoading,
                    showSearch = showSearch,
                    searchQuery = searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    onSearchClose = onSearchClose,
                    onSearchToggle = onSearchToggle,
                    onMenuClick = onMenuClick,
                    onAction = dispatchAction,
                    onMoreMenuAction = onMoreMenuAction
                )
            },
            bottomBar = {
                MainBottomBar(
                    displayText = displayText,
                    isRunning = isRunning,
                    isDarkTheme = isDarkTheme,
                    onAction = dispatchAction
                )
            },
            floatingActionButton = {},
        ) { innerPadding ->
            val layoutDirection = LocalLayoutDirection.current

            if (groups.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (groups.size > 1) {
                        GroupTabBar(
                            groups = groups,
                            selectedTabIndex = { pagerState.currentPage },
                            mainViewModel = mainViewModel,
                            onTabClick = onTabClick
                        )
                    }

                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                        userScrollEnabled = true,
                        beyondViewportPageCount = 1,
                        key = { page -> groups.getOrNull(page)?.id ?: "group-page-$page" }
                    ) { page ->
                        val group = groups.getOrNull(page) ?: return@HorizontalPager

                        GroupPagerPage(
                            groupId = group.id,
                            mainViewModel = mainViewModel,
                            selectedGuid = selectedGuid,
                            locateTarget = uiState.locateTarget,
                            doubleColumnDisplay = doubleColumnDisplay,
                            searchQuery = searchQuery,
                            lazyListStates = lazyListStates,
                            lazyGridStates = lazyGridStates,
                            onSelectServer = selectServer,
                            onEditServer = editServer,
                            onShareServer = shareServer,
                            onMoreServer = moreServer,
                            onRemoveServer = removeServer,
                            usageInfo = group.usageInfo,
                            groupTitle = group.remarks,
                            onOpenLink = openSubscriptionLink,
                            contentPadding = pageContentPadding
                        )
                    }
                }
            }
        }
    }
}
