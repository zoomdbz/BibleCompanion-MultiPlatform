package com.dividesbyzer0.biblecompanion

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.nestedscroll.nestedScroll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.withContext
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.automirrored.filled.EventNote
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FormatColorFill
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SelectAll
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.DragHandle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.BookmarkBorder
import sh.calvin.reorderable.ReorderableItem
import sh.calvin.reorderable.rememberReorderableLazyListState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TimeInput
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.material3.FilledTonalButton
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.readString
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.openFilePicker
import io.github.vinceglb.filekit.dialogs.deprecated.openFileSaver
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Typography
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.toMutableStateList
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.foundation.selection.toggleable
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.savedstate.SavedState
import androidx.savedstate.read
import com.dividesbyzer0.biblecompanion.platform.LocalPlatformContext
import com.dividesbyzer0.biblecompanion.platform.readAssetText
import com.dividesbyzer0.biblecompanion.platform.platformAppBuild
import com.dividesbyzer0.biblecompanion.platform.platformAppVersion
import com.dividesbyzer0.biblecompanion.platform.platformOpenUrl
import com.dividesbyzer0.biblecompanion.platform.platformCopyToClipboard
import com.dividesbyzer0.biblecompanion.platform.platformShareText
import com.dividesbyzer0.biblecompanion.platform.isApplePlatform
import com.dividesbyzer0.biblecompanion.platform.platformOnnxInit
import com.dividesbyzer0.biblecompanion.platform.platformOnnxIsReady
import com.dividesbyzer0.biblecompanion.platform.currentTimeMillis
import com.dividesbyzer0.biblecompanion.platform.platformCurrentDate
import com.dividesbyzer0.biblecompanion.platform.platformTtsInit
import com.dividesbyzer0.biblecompanion.platform.platformSetAppLocale
import com.dividesbyzer0.biblecompanion.platform.platformDynamicColorScheme
import com.dividesbyzer0.biblecompanion.platform.platformSupportsDynamicColor
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.foundation.Image
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

// --------------- App Root ----------------

/**
 * Navigation 2.9 exposes route arguments through SavedState. The nullable
 * reader preserves the old Bundle.getString behavior for
 * absent, explicit-null, and wrong-type values.
 */
internal fun SavedState?.stringArgument(key: String): String? =
  this?.read { getStringOrNull(key) }

@Composable
fun AppRoot(
  shortcutAction: String? = null,
  deepLinkRoute: String? = null,
  shortcutEventId: Long = 0L,
  deepLinkEventId: Long = 0L
) {
  val ctx = LocalPlatformContext.current
  val repo = remember { PrefsRepo(ctx) }
  val initialPrefs = remember { repo.initialSnapshot() }
  val prefs by repo.flow.collectAsState(initialPrefs)

  LaunchedEffect(prefs.appLanguage, prefs.readerMode) {
    if (LocaleUtils.effectiveAssetTag(prefs.appLanguage) == "sw" &&
      prefs.readerMode == "biblegateway") {
      repo.setReaderMode("internal")
    }
  }

  val notificationRefresh by DailyVerseNotificationBridge.refresh.collectAsState()
  LaunchedEffect(notificationRefresh, prefs.dailyVerseNotifications,
    prefs.dailyVerseNotificationMinuteOfDay, prefs.appLanguage,
    prefs.internalBibleVersion, prefs.divineName) {
    DailyVerseNotificationBridge.synchronize(prefs)
  }

  LaunchedEffect(prefs.appLanguage) {
    // Sync platform locale on every change so iOS (no-op MainActivity hook)
    // and Android both pick up the user's saved language without depending on
    // the language-picker code path. Both platforms guard against redundant
    // sets, so calling here on launch is safe.
    runCatching { platformSetAppLocale(prefs.appLanguage) }
    withContext(Dispatchers.Default) {
      runCatching { ScriptureRefs.primeBooks(ctx, prefs.appLanguage) }
    }
  }

  val dark = when (prefs.theme.lowercase()) {
    "dark" -> true
    "light" -> false
    else -> isSystemInDarkTheme()
  }

  val scale = prefs.textSizeScale
  val preset = ThemePreset.fromKey(prefs.themePreset)
  val dynamicScheme = if (preset == ThemePreset.Dynamic) platformDynamicColorScheme(dark) else null
  val resolvedScheme = dynamicScheme ?: colorSchemeFor(
    preset,
    dark,
    prefs.customThemeHue,
    prefs.customThemeSaturation,
    prefs.customThemeLightness,
    prefs.customThemeSecondary,
    prefs.customThemeTertiary
  )

  MaterialTheme(
    colorScheme = resolvedScheme,
    typography = if (prefs.fontMode == "serif")
      buildSerifTypography(prefs.appLanguage, scale)
    else if (scale != 1.0f)
      buildScaledTypography(scale)
    else
      Typography()
  ) {
    val nav = rememberNavController()
    val scope = rememberCoroutineScope()
    val currentEntry by nav.currentBackStackEntryAsState()
    val tabRoutes = listOf(Dest.Home.route, "tab_read", "tab_study", "tab_calendar")
    val currentTab = currentEntry?.destination?.hierarchy
      ?.firstOrNull { it.route in tabRoutes }?.route
    var savedReadingNowIdentity by rememberSaveable { mutableStateOf<String?>(null) }
    var savedReadingNowRestoreRoute by rememberSaveable { mutableStateOf<String?>(null) }
    val currentReadingNowIdentity = readingNowRestoreIdentity(
      collection = prefs.lastReadCollection,
      bookId = prefs.lastReadBookId,
      storyId = prefs.lastReadStoryId,
      sourceLanguage = prefs.lastReadSourceLanguage,
      sourceEdition = prefs.lastReadSourceEdition,
      currentLanguage = LocaleUtils.effectiveAssetTag(prefs.appLanguage),
      currentEdition = BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion)
    )
    fun expireSavedReadingNowState() {
      savedReadingNowIdentity = null
      savedReadingNowRestoreRoute = null
      // Clear saved Read graph state before changing the reading identity so
      // an older reader cannot block a newer snapshot.
      // A reader popped to Home is also indexed by its parent Read graph, while
      // Study and Calendar states use their own graph IDs and remain untouched.
      nav.clearBackStack("tab_read")
    }
    val selectTab: (String) -> Unit = select@{ route ->
      val rootRoute = mainTabRootRoute(route) ?: return@select
      fun liveEntry(): MainTabStackEntry? = nav.currentBackStackEntry?.let { entry ->
        MainTabStackEntry(
          entry.id,
          entry.destination.hierarchy.firstOrNull { it.route in tabRoutes }?.route,
          entry.destination.route
        )
      }
      if (liveEntry()?.destinationRoute == rootRoute) return@select

      // Scripture links can leave Calendar/Study below a reader so Back still
      // returns to the origin. A tab click saves those graphs independently:
      // popping everything above Home would save the reader AS Calendar/Study.
      val savedTabs = mutableSetOf<String>()
      fun saveForeignStacks() {
        saveForeignMainTabStacks(route, ::liveEntry, { entry, saveState ->
          val graphRoute = entry.tabRoute ?: return@saveForeignMainTabStacks
          if (saveState) {
            // Navigation keeps the first snapshot for an ID. Replace it before
            // saving this graph; never clear an alias after saving fresh state.
            nav.clearBackStack(graphRoute)
            if (graphRoute == "tab_read") {
              val leavingReader = entry.destinationRoute?.startsWith("book/") == true
              savedReadingNowIdentity = currentReadingNowIdentity.takeIf { leavingReader }
              savedReadingNowRestoreRoute = "tab_read".takeIf { leavingReader }
            }
          }
          nav.popBackStack(graphRoute, inclusive = true, saveState = saveState)
        }, savedTabs)
      }
      saveForeignStacks()

      if (route == "tab_read") {
        // Read explicitly opens the library; Reading Now resumes a passage.
        expireSavedReadingNowState()
      }
      if (route == Dest.Home.route) {
        if (nav.currentDestination?.route != Dest.Home.route) {
          nav.navigate(Dest.Home.route) {
            popUpTo(Dest.Home.route) { inclusive = false }
            launchSingleTop = true
          }
        }
      } else {
        if (liveEntry()?.tabRoute != route) {
          nav.navigate(route) {
            launchSingleTop = true
            restoreState = route != "tab_read"
          }
          // Repair a mixed snapshot saved by an older build. Peeling its foreign
          // graphs preserves the reader viewport instead of discarding it.
          saveForeignStacks()
          if (liveEntry()?.tabRoute != route) {
            nav.navigate(route) { launchSingleTop = true }
          }
        }
        // Each main button leads to its hub, including Study entered from a
        // Scripture link. Reuse a live hub to retain its list/calendar state.
        if (nav.currentDestination?.route != rootRoute) {
          if (!nav.popBackStack(rootRoute, inclusive = false, saveState = false)) {
            nav.navigate(rootRoute) {
              popUpTo(route) { inclusive = false }
              launchSingleTop = true
            }
          }
        }
      }
    }
    val continueReading: () -> Unit = {
      val col = prefs.lastReadCollection
      val bookId = prefs.lastReadBookId
      if (col != null && bookId != null) {
        val expectedIdentity = readingNowRestoreIdentity(
          collection = col,
          bookId = bookId,
          storyId = prefs.lastReadStoryId,
          sourceLanguage = prefs.lastReadSourceLanguage,
          sourceEdition = prefs.lastReadSourceEdition,
          currentLanguage = LocaleUtils.effectiveAssetTag(prefs.appLanguage),
          currentEdition = BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion)
        )
        var restoredReader = false
        val restoreRoute = savedReadingNowRestoreRoute
        if (
          savedReadingNowIdentity != null &&
          savedReadingNowIdentity == expectedIdentity &&
          readingResumeCanRestoreSavedEdition(prefs) &&
          restoreRoute != null
        ) {
          // Home saves the Read graph. Restoring it retains BookScreen's
          // saveable LazyList and semantic viewport anchor for this session.
          // Consume our marker before navigating; a later Home visit records
          // a fresh snapshot. If Navigation cannot restore the saved graph,
          // the destination check below takes the durable chapter fallback.
          savedReadingNowIdentity = null
          savedReadingNowRestoreRoute = null
          nav.navigate(restoreRoute) {
            launchSingleTop = true
            restoreState = true
          }
          val restored = nav.currentBackStackEntry
          restoredReader = restoredReadingNowReaderMatches(
            destinationRoute = restored?.destination?.route,
            restoredCollection = restored?.arguments.stringArgument("col"),
            restoredBookId = restored?.arguments.stringArgument("bookId"),
            expectedCollection = col,
            expectedBookId = bookId
          ) && BibleEditions.forNavigation(
            prefs.appLanguage, prefs.internalBibleVersion,
            restored?.arguments.stringArgument("sourceLang"),
            restored?.arguments.stringArgument("sourceEdition")
          ) == BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion)
        }
        if (!restoredReader) {
          // A failed restore can leave a saved Read alias behind. Expire it
          // before creating the durable chapter-level fallback reader.
          expireSavedReadingNowState()
          // Cold start, changed language/edition, or an unrelated saved Read
          // destination: retain the established chapter-level resume route.
          val resume = loadReadingResume(ctx, prefs)
          nav.navigate(Dest.BookView.route(col, bookId, resume?.storyId,
            verse = resume?.verse,
            verseEnd = resume?.verseEnd,
            sourceLang = LocaleUtils.effectiveAssetTag(prefs.appLanguage),
            sourceEdition = BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion))) {
            launchSingleTop = true
          }
        }
      }
    }
    // Request-id stream is defined before navBack so a trail pop can mint a
    // fresh event id. Explicit passage targets must remain events even when
    // launchSingleTop reuses a reader entry holding the same route and saveable
    // state. Negative ids keep this stream disjoint from platform-supplied
    // external event ids.
    var nextInternalReaderRequestId by rememberSaveable { mutableStateOf(-1L) }
    val freshInternalReaderRequestId: () -> Long = {
      val requestId = nextInternalReaderRequestId
      nextInternalReaderRequestId = followingInternalReaderRequestId(requestId)
      requestId
    }
    // Reader passage trail: a cross-reference hop pushes the departing passage
    // so the top-left back arrow walks back through them instead of leaving the
    // reader. Bounded to 50; cleared whenever we land on a non-reader screen.
    val readerTrail = remember { mutableStateListOf<ReaderTrailEntry>() }
    // The reader reports its current scroll (item index, pixel offset) here so a
    // trail push records where you were; a back pop restores it via the request
    // id it mints (matched in the book composable, applied in the reader).
    val readerScroll = remember { mutableStateOf(0 to 0) }
    var pendingReaderScrollRestore by remember { mutableStateOf<Triple<Long, Int, Int>?>(null) }
    fun currentReaderPassage(): ReaderTrailEntry? {
      val entry = nav.currentBackStackEntry ?: return null
      if (entry.destination.route?.startsWith("book/") != true) return null
      val a = entry.arguments
      val c = a.stringArgument("col") ?: return null
      val b = a.stringArgument("bookId") ?: return null
      return ReaderTrailEntry(
        col = c, bookId = b,
        storyId = a.stringArgument("storyId"),
        verse = a.stringArgument("verse")?.toIntOrNull()?.takeIf { it > 0 },
        verseEnd = a.stringArgument("verseEnd")?.toIntOrNull(),
        sourceLang = a.stringArgument("sourceLang"),
        sourceEdition = a.stringArgument("sourceEdition"),
        scrollIndex = readerScroll.value.first,
        scrollOffset = readerScroll.value.second
      )
    }
    val pushReaderTrail: () -> Unit = {
      // A new forward navigation; any pending back-restore target is now stale.
      pendingReaderScrollRestore = null
      currentReaderPassage()?.let { entry ->
        readerTrail.add(entry)
        while (readerTrail.size > 50) readerTrail.removeAt(0)
      }
    }
    val navBack: () -> Unit = {
      val prev = readerTrail.removeLastOrNull()
      if (prev != null && nav.currentBackStackEntry?.destination?.route?.startsWith("book/") == true) {
        val rid = freshInternalReaderRequestId()
        pendingReaderScrollRestore = Triple(rid, prev.scrollIndex, prev.scrollOffset)
        nav.navigate(Dest.BookView.route(
          prev.col, prev.bookId, prev.storyId, prev.verse, prev.verseEnd,
          sourceLang = prev.sourceLang, sourceEdition = prev.sourceEdition,
          requestId = rid
        )) { launchSingleTop = true }
      } else if (!nav.popBackStack()) {
        nav.navigate(Dest.Home.route) {
          popUpTo(Dest.Home.route) { inclusive = true }
        }
      }
    }
    LaunchedEffect(Unit) {
      nav.currentBackStackEntryFlow.collect { entry ->
        if (entry.destination.route?.startsWith("book/") != true) readerTrail.clear()
      }
    }

    var pendingSearchFocus by remember { mutableStateOf(false) }
    val focusHomeSearch: () -> Unit = {
      if (nav.currentDestination?.route != Dest.Home.route) {
        nav.navigate(Dest.Home.route) {
          popUpTo(Dest.Home.route) { inclusive = true }
          launchSingleTop = true
        }
      }
      pendingSearchFocus = true
    }
    // Android re-delivers its launch intent after rotation, while iOS keeps
    // shortcuts and deep links in independent event streams. Consume each
    // stream once so rotation cannot replay it and a later event cannot replay
    // the stale value from the other stream.
    var shortcutNavConsumed by rememberSaveable(shortcutAction, shortcutEventId) {
      mutableStateOf(false)
    }
    LaunchedEffect(shortcutAction, shortcutEventId) {
      if (shortcutAction == null || shortcutNavConsumed) return@LaunchedEffect
      shortcutNavConsumed = true
      when (shortcutAction) {
        "search" -> focusHomeSearch()
        "bookmarks" -> nav.navigate(Dest.SavedItems.route) { launchSingleTop = true }
        "feast_calendar" -> nav.navigate(Dest.FeastCalendar.route) { launchSingleTop = true }
        "continue" -> continueReading()
      }
    }

    var deepLinkNavConsumed by rememberSaveable(deepLinkRoute, deepLinkEventId) {
      mutableStateOf(false)
    }
    LaunchedEffect(deepLinkRoute, deepLinkEventId) {
      if (deepLinkRoute == null || deepLinkNavConsumed) return@LaunchedEffect
      deepLinkNavConsumed = true
      when (val target = externalNavigationTarget(deepLinkRoute)) {
        ExternalNavigationTarget.FocusSearch -> focusHomeSearch()
        is ExternalNavigationTarget.Navigate -> {
          if (invalidatesSavedReadingNowState(target.route)) expireSavedReadingNowState()
          nav.navigate(withExternalReaderRequestId(target.route, deepLinkEventId)) {
            launchSingleTop = true
          }
        }
        null -> Unit
      }
    }

    val internalNavigate: (String, String, String?, Int?, Int?) -> Unit = { col, bookId, storyId, verse, verseEnd ->
      expireSavedReadingNowState()
      nav.navigate(Dest.BookView.route(col, bookId, storyId, verse, verseEnd,
        sourceLang = LocaleUtils.effectiveAssetTag(prefs.appLanguage),
        requestId = freshInternalReaderRequestId())) { launchSingleTop = true }
    }

    val editionNavigate: (EditionDestination) -> Unit = { target ->
      // Inline cross-reference taps come through here. Record the passage we
      // are leaving (no-op unless we are currently in the reader) so the back
      // arrow can return to it.
      pushReaderTrail()
      expireSavedReadingNowState()
      nav.navigate(Dest.BookView.route(
        target.collection, target.bookId, target.storyId, target.verse, target.verseEnd,
        sourceLang = target.language, sourceEdition = target.editionId,
        requestId = freshInternalReaderRequestId()
      )) { launchSingleTop = true }
    }
    CompositionLocalProvider(
      LocalInternalNavigate provides internalNavigate,
      LocalEditionNavigate provides editionNavigate
    ) {
    TtsStartWatchdog()
    val systemBarBackground: Modifier = if (isApplePlatform) Modifier
      else Modifier.background(MaterialTheme.colorScheme.background)
    BoxWithConstraints(
      Modifier
        .fillMaxSize()
        .then(systemBarBackground)
        .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
      val useNavigationRail = maxWidth >= 840.dp
      Row(Modifier.fillMaxSize()) {
      if (useNavigationRail && currentTab != null) {
        AppMainNavigation(selectedRoute = currentTab, onSelect = selectTab, rail = true)
      }
      Scaffold(
        modifier = Modifier.weight(1f),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
          if (!useNavigationRail && currentTab != null) {
            AppMainNavigation(selectedRoute = currentTab, onSelect = selectTab, rail = false)
          }
        }
      ) { rootPadding ->
      NavHost(navController = nav, startDestination = Dest.Home.route,
        modifier = Modifier.padding(rootPadding)) {
        composable(Dest.Home.route) {
          HomeScreen(
            prefs = prefs,
            repo = repo,
            onOpen = { col -> nav.navigate(Dest.Books.route(col)) { launchSingleTop = true } },
            onOpenBook = { col, bookId, storyId, verse, verseEnd ->
              expireSavedReadingNowState()
              nav.navigate(Dest.BookView.route(col, bookId, storyId, verse, verseEnd,
                sourceLang = LocaleUtils.effectiveAssetTag(prefs.appLanguage),
                requestId = if (storyId != null || verse != null) freshInternalReaderRequestId() else null
              )) { launchSingleTop = true }
            },
            onNavigateRoute = { route ->
              if (invalidatesSavedReadingNowState(route)) expireSavedReadingNowState()
              nav.navigate(route) { launchSingleTop = true }
            },
            onContinueReading = continueReading,
            onSettings = { nav.navigate(Dest.Settings.route) { launchSingleTop = true } },
            onBibleChronology = { nav.navigate(Dest.BibleChronology.route) { launchSingleTop = true } },
            onGenealogy = { nav.navigate(Dest.Genealogy.route) { launchSingleTop = true } },
            onJesusDivinity = { nav.navigate(Dest.JesusDivinity.route) { launchSingleTop = true } },
            onJesusIdentity = { nav.navigate(Dest.JesusIdentity.route) { launchSingleTop = true } },
            onGospel = { nav.navigate(Dest.Gospel.route) { launchSingleTop = true } },
            onGrace = { nav.navigate(Dest.Grace.route) { launchSingleTop = true } },
            onChristianSymbolism = { nav.navigate(Dest.ChristianSymbolism.route) { launchSingleTop = true } },
            onUnseenWar = { nav.navigate(Dest.UnseenWar.route) { launchSingleTop = true } },
            onFalseDoctrine = { nav.navigate(Dest.FalseDoctrine.route) { launchSingleTop = true } },
            onCommonDistortions = { nav.navigate(Dest.CommonDistortions.route) { launchSingleTop = true } },
            onChristophanies = { nav.navigate(Dest.Christophanies.route) { launchSingleTop = true } },
            onTranslationNotes = { nav.navigate(Dest.TranslationNotes.route) { launchSingleTop = true } },
            onHistoricalAwareness = { nav.navigate(Dest.HistoricalAwareness.route) { launchSingleTop = true } },
            onBibleCanon = { nav.navigate(Dest.BibleCanon.route) { launchSingleTop = true } },
            onFaqs = { nav.navigate(Dest.FAQs.route) { launchSingleTop = true } },
            onBibliography = { nav.navigate(Dest.Bibliography.route) { launchSingleTop = true } },
            onFeastCalendar = { nav.navigate(Dest.FeastCalendar.route) { launchSingleTop = true } },
            onTorahFeastsAndGentiles = { nav.navigate(Dest.TorahFeastsAndGentiles.route) { launchSingleTop = true } },
            onProphecy = { nav.navigate(Dest.Prophecy.route) { launchSingleTop = true } },
            onAbout = { nav.navigate(Dest.About.route) { launchSingleTop = true } },
            onSavedItems = { nav.navigate(Dest.SavedItems.route) { launchSingleTop = true } },
            requestSearchFocus = pendingSearchFocus
          )
          LaunchedEffect(pendingSearchFocus) {
            if (pendingSearchFocus) {
              delay(500.milliseconds)
              pendingSearchFocus = false
            }
          }
        }
        composable(Dest.Settings.route) {
          SettingsScreen(prefs = prefs, repo = repo) { navBack() }
        }
        composable(Dest.About.route) {
          AboutScreen(prefs.appLanguage) { navBack() }
        }
        composable(Dest.SavedItems.route) {
          SavedItemsScreen(
            prefs = prefs,
            repo = repo,
            onBack = { navBack() },
            onOpenBook = { col, bookId, storyId ->
              expireSavedReadingNowState()
              nav.navigate(Dest.BookView.route(
                col, bookId, storyId, requestId = freshInternalReaderRequestId()
              )) { launchSingleTop = true }
            },
            onOpenSavedVerse = { saved ->
              expireSavedReadingNowState()
              val sameLanguage = saved.scriptureLanguage() == LocaleUtils.effectiveAssetTag(prefs.appLanguage)
              val anchor = saved.stableAnchor().takeIf { sameLanguage }
              nav.navigate(Dest.BookView.route(
                saved.collection, saved.bookId, saved.storyId,
                verse = anchor?.verseStart, verseEnd = anchor?.verseEnd,
                sourceLang = saved.scriptureLanguage(), sourceEdition = saved.scriptureEdition(),
                requestId = freshInternalReaderRequestId()
              )) { launchSingleTop = true }
            }
          )
        }
        navigation(startDestination = Dest.Study.route, route = "tab_study") {
        composable(Dest.Study.route) {
          StudyScreen(prefs = prefs, onNavigate = { destination ->
            nav.navigate(destination.route) { launchSingleTop = true }
          })
        }
        composable(Dest.AboutCalendars.route) {
          StudyCalendarDetailScreen(StudyCalendarDetail.ABOUT, prefs, onBack = navBack)
        }
        composable(Dest.OrdainedFeasts.route) {
          StudyCalendarDetailScreen(StudyCalendarDetail.APPOINTED, prefs, onBack = navBack)
        }
        composable(Dest.TranslationNotes.route) {
          GenericNotesScreen(Res.string.translation_notes, "translation_notes.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.HistoricalAwareness.route) {
          GenericNotesScreen(Res.string.historical_awareness, "historical_awareness.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.BibleCanon.route) {
          GenericNotesScreen(Res.string.bible_canon, "bible_canon.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.JesusDivinity.route) {
          GenericNotesScreen(Res.string.jesus_divinity, "jesus_divinity.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.JesusIdentity.route) {
          GenericNotesScreen(Res.string.jesus_identity, "jesus_identity.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.Gospel.route) {
          GenericNotesScreen(Res.string.gospel, "gospel.md", prefs, repo) { navBack() }
        }
        composable(Dest.Grace.route) {
          GenericNotesScreen(Res.string.grace, "grace.md", prefs, repo) { navBack() }
        }
        composable(Dest.ChristianSymbolism.route) {
          GenericNotesScreen(Res.string.christian_symbolism, "christian_symbolism.md", prefs, repo) { navBack() }
        }
        composable(Dest.UnseenWar.route) {
          GenericNotesScreen(Res.string.unseen_war, "unseen_war.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.FalseDoctrine.route) {
          GenericNotesScreen(Res.string.false_doctrine, "false_doctrine.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.CommonDistortions.route) {
          GenericNotesScreen(Res.string.common_distortions, "common_distortions.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.Christophanies.route) {
          GenericNotesScreen(Res.string.christophanies, "christophanies.md", prefs, repo) { navBack() }
        }
        composable(Dest.FAQs.route) {
          GenericNotesScreen(
            Res.string.faqs, "faqs.md", prefs, repo,
            collapsible = true, headingPrefix = "### "
          ) { navBack() }
        }
        composable(Dest.Bibliography.route) {
          GenericNotesScreen(Res.string.bibliography, "bibliography.md", prefs, repo, collapsible = true) { navBack() }
        }
        composable(Dest.Genealogy.route) {
          GenealogyScreen(prefs = prefs, onBack = { navBack() })
        }
        composable(Dest.BibleChronology.route) {
          BibleChronologyScreen(
            appLanguage = prefs.appLanguage,
            includeDeuterocanon = prefs.chronologyIncludeDeutero,
            expandedEpochs = prefs.chronologyExpandedEpochs,
            onIncludeDeuterocanonChange = { show ->
              scope.launch { repo.setChronologyIncludeDeutero(show) }
            },
            onExpandedEpochsChange = { value ->
              scope.launch { repo.setChronologyExpandedEpochs(value) }
            },
            onBack = { navBack() },
            onOpenChapterRange = { collection, bookId, openingChapter ->
              val selectedBook = ContentRepo.loadBookOrNull(
                context = ctx,
                collection = collection,
                bookId = bookId,
                appLang = prefs.appLanguage,
                internalBibleVersion = prefs.internalBibleVersion
              )
              val storyId = selectedBook?.let { chronologyOpeningStoryId(it, openingChapter) }
              expireSavedReadingNowState()
              nav.navigate(Dest.BookView.route(
                collection, bookId, storyId, requestId = freshInternalReaderRequestId()
              )) {
                launchSingleTop = true
              }
            }
          )
        }
        composable(Dest.TorahFeastsAndGentiles.route) {
          GenericNotesScreen(
            Res.string.torah_feasts_and_gentiles,
            "torah_feasts_and_gentiles.md",
            prefs,
            repo,
            collapsible = true
          ) { navBack() }
        }
        composable(Dest.Prophecy.route) {
          ProphecyMenuScreen(
            onBack = { navBack() },
            onMessianic = { nav.navigate(Dest.MessianicProphecy.route) { launchSingleTop = true } },
            onDaniel = { nav.navigate(Dest.DanielsTimeline.route) { launchSingleTop = true } },
            onAstronomical = { nav.navigate(Dest.AstronomicalSigns.route) { launchSingleTop = true } },
            onRevelation = { nav.navigate(Dest.RevelationOverview.route) { launchSingleTop = true } },
            onRevelationTimeline = { nav.navigate(Dest.RevelationTimeline.route) { launchSingleTop = true } },
            onSecondComingRapture = { nav.navigate(Dest.SecondComingRapture.route) { launchSingleTop = true } }
          )
        }
        composable(Dest.MessianicProphecy.route) {
          GenericNotesScreen(
            Res.string.prophecy_messianic,
            "messianic_prophecy.md",
            prefs,
            repo,
            collapsible = true
          ) { navBack() }
        }
        composable(Dest.DanielsTimeline.route) {
          GenericNotesScreen(
            Res.string.prophecy_daniel,
            "daniels_timeline.md",
            prefs,
            repo,
            collapsible = true
          ) { navBack() }
        }
        composable(Dest.AstronomicalSigns.route) {
          GenericNotesScreen(Res.string.prophecy_astronomical, "astronomical_signs.md", prefs, repo) { navBack() }
        }
        composable(Dest.RevelationOverview.route) {
          GenericNotesScreen(Res.string.prophecy_revelation, "revelation_overview.md", prefs, repo) { navBack() }
        }
        composable(Dest.RevelationTimeline.route) {
          GenericNotesScreen(
            Res.string.prophecy_revelation_timeline,
            "revelation_timeline.md",
            prefs,
            repo,
            collapsible = true
          ) { navBack() }
        }
        composable(Dest.SecondComingRapture.route) {
          GenericNotesScreen(
            Res.string.prophecy_second_coming_rapture,
            "second_coming_rapture.md",
            prefs,
            repo,
            collapsible = true
          ) { navBack() }
        }
        }
        navigation(startDestination = Dest.FeastCalendar.route, route = "tab_calendar") {
          composable(Dest.FeastCalendar.route) {
            FeastCalendarScreen(prefs = prefs, repo = repo, onBack = { navBack() })
          }
        }
        navigation(startDestination = Dest.Read.route, route = "tab_read") {
        composable(Dest.Read.route) {
          ReadLibraryScreen(prefs = prefs, repo = repo,
            onOpenCollection = { col -> nav.navigate(Dest.Books.route(col)) { launchSingleTop = true } },
            onSavedItems = { nav.navigate(Dest.SavedItems.route) { launchSingleTop = true } },
            onContinue = continueReading)
        }
        composable("books/{col}") { back ->
          val col = back.arguments.stringArgument("col") ?: "old_testament"
          BooksScreen(
            col = col,
            appLanguage = prefs.appLanguage,
            currentBookId = prefs.lastReadBookId.takeIf { prefs.lastReadCollection == col },
            internalBibleVersion = prefs.internalBibleVersion,
            onBack = { navBack() },
            onOpenBook = { bookId ->
              expireSavedReadingNowState()
              nav.navigate(Dest.BookView.route(col, bookId)) { launchSingleTop = true }
            }
          )
        }
        composable(
          route = "book/{col}/{bookId}?storyId={storyId}&verse={verse}&verseEnd={verseEnd}&autoStartTts={autoStartTts}&sourceLang={sourceLang}&sourceEdition={sourceEdition}&requestId={requestId}",
          arguments = listOf(
            navArgument("storyId") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("verse") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("verseEnd") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("autoStartTts") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("sourceLang") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("sourceEdition") { type = NavType.StringType; nullable = true; defaultValue = null },
            navArgument("requestId") { type = NavType.StringType; nullable = true; defaultValue = null }
          )
        ) { back ->
          val col = back.arguments.stringArgument("col") ?: return@composable
          val bookId = back.arguments.stringArgument("bookId") ?: return@composable
          val storyIdArg = back.arguments.stringArgument("storyId")
          val verseArg = back.arguments.stringArgument("verse")?.toIntOrNull()?.takeIf { it > 0 }
          val verseEndArg = back.arguments.stringArgument("verseEnd")?.toIntOrNull()
            ?.takeIf { verseArg != null && it >= verseArg }
          val autoStartTtsArg = back.arguments.stringArgument("autoStartTts") == "true"
          val sourceLangArg = back.arguments.stringArgument("sourceLang")
          val sourceEditionArg = back.arguments.stringArgument("sourceEdition")
          val requestIdArg = back.arguments.stringArgument("requestId")?.toLongOrNull()
          // Scroll position to restore on a back-pop: only when the minted
          // request id matches this navigation.
          val scrollRestore = pendingReaderScrollRestore
            ?.takeIf { it.first == requestIdArg }?.let { it.second to it.third }
          val readerPrefs = prefs.copy(internalBibleVersion = BibleEditions.forNavigation(
            prefs.appLanguage, prefs.internalBibleVersion, sourceLangArg, sourceEditionArg
          ))
          val linkedEditionUnavailable = sourceEditionArg != null &&
            sourceLangArg?.let(LocaleUtils::effectiveAssetTag) == LocaleUtils.effectiveAssetTag(prefs.appLanguage) &&
            BibleEditions.canonicalId(prefs.appLanguage, sourceEditionArg) == null
          val keepLinkedVerse = BibleEditions.canKeepLinkedVerse(
            prefs.appLanguage, sourceLangArg, linkedEditionUnavailable
          )
          val readerNavigate: (String, String, String?, Int?, Int?) -> Unit = { nextCol, nextBook, nextStory, nextVerse, nextEnd ->
            // Record the passage we are leaving so the back arrow can return to it.
            pushReaderTrail()
            nav.navigate(Dest.BookView.route(
              nextCol, nextBook, nextStory, nextVerse, nextEnd,
              sourceLang = LocaleUtils.effectiveAssetTag(readerPrefs.appLanguage),
              sourceEdition = readerPrefs.internalBibleVersion,
              requestId = freshInternalReaderRequestId()
            )) { launchSingleTop = true }
          }
          // launchSingleTop can replace a book's route arguments in the same
          // entry. Keep scroll, sheet and animation state scoped to that book.
          key(col, bookId) {
          CompositionLocalProvider(LocalInternalNavigate provides readerNavigate) {
          BookScreen(
            col = col,
            bookId = bookId,
            prefs = readerPrefs,
            repo = repo,
            initialStoryId = storyIdArg,
            initialSourceLanguage = sourceLangArg,
            initialSourceEdition = sourceEditionArg,
            initialVerse = verseArg.takeIf { keepLinkedVerse },
            initialVerseEnd = verseEndArg.takeIf { keepLinkedVerse },
            initialRequestId = requestIdArg,
            linkedEditionUnavailable = linkedEditionUnavailable,
            autoStartTts = autoStartTtsArg,
            onReaderScroll = { i, o -> readerScroll.value = i to o },
            initialScrollRestore = scrollRestore,
            onChangeBibleVersion = { editionId, targetStoryId, targetVerse, targetEnd ->
              scope.launch {
                repo.setInternalBibleVersion(editionId)
                expireSavedReadingNowState()
                nav.navigate(Dest.BookView.route(
                  col, bookId, targetStoryId, targetVerse, targetEnd,
                  sourceLang = LocaleUtils.effectiveAssetTag(readerPrefs.appLanguage),
                  sourceEdition = editionId,
                  requestId = freshInternalReaderRequestId()
                )) { launchSingleTop = true }
              }
            },
            onChooseBook = { nav.navigate(Dest.Books.route(col)) { launchSingleTop = true } },
            onNavigateToBook = { nextCol, nextBookId, startTts, openLastChapter ->
              val nextLoadedBook = ContentRepo.loadBookWithEdition(
                context = ctx,
                collection = nextCol,
                bookId = nextBookId,
                appLang = readerPrefs.appLanguage,
                internalBibleVersion = readerPrefs.internalBibleVersion
              )
              val targetStoryId = nextLoadedBook?.book?.let {
                if (openLastChapter) lastReaderChapterId(it) else firstReaderChapterId(it)
              }
              // Skipping back past a book's first verse reads on from the
              // previous book's last verse, so name that verse in the route.
              val lastVerse = if (startTts && openLastChapter) {
                nextLoadedBook?.book?.stories?.firstOrNull { it.id == targetStoryId }?.let { story ->
                  story.summaryBullets.asReversed().firstNotNullOfOrNull { bullet ->
                    parseTrailingVerseAnchor(bullet, story.id, nextBookId)?.anchor?.verseStart
                  }
                }
              } else null
              nav.navigate(Dest.BookView.route(
                nextCol, nextBookId,
                storyId = targetStoryId,
                verse = lastVerse,
                autoStartTts = startTts,
                sourceLang = LocaleUtils.effectiveAssetTag(readerPrefs.appLanguage),
                sourceEdition = nextLoadedBook?.effectiveEdition ?: readerPrefs.internalBibleVersion,
                requestId = freshInternalReaderRequestId()
              )) {
                launchSingleTop = true
              }
            }
          ) { navBack() }
          }
          }
        }
        }
      }
      }
    }
    }
    }
  }
}

// --------------- Onboarding ----------------

@Composable
private fun OnboardingOverlay(onComplete: () -> Unit) {
  val scope = rememberCoroutineScope()
  val pagerState = rememberPagerState(pageCount = { 3 })

  val titles = listOf(
    stringResource(Res.string.onboarding_1_title),
    stringResource(Res.string.onboarding_2_title),
    stringResource(Res.string.onboarding_3_title)
  )
  val bodies = listOf(
    stringResource(Res.string.onboarding_1_text),
    stringResource(Res.string.onboarding_2_text),
    stringResource(Res.string.onboarding_3_text)
  )
  val icons = listOf(
    Icons.Filled.Search,
    Icons.AutoMirrored.Filled.MenuBook,
    Icons.Filled.Settings
  )

  Surface(
    Modifier.fillMaxSize(),
    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f)
  ) {
    Column(
      Modifier.fillMaxSize().padding(32.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center
    ) {
      HorizontalPager(
        state = pagerState,
        modifier = Modifier.weight(1f)
      ) { page ->
        Column(
          Modifier.fillMaxSize(),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center
        ) {
          Icon(
            imageVector = icons[page],
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = MaterialTheme.colorScheme.primary
          )
          Spacer(Modifier.height(24.dp))
          Text(
            titles[page],
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
          )
          Spacer(Modifier.height(12.dp))
          Text(
            bodies[page],
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      // Page indicators
      Row(
        Modifier.padding(bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        repeat(3) { idx ->
          Box(
            Modifier
              .size(if (pagerState.currentPage == idx) 10.dp else 8.dp)
              .clip(CircleShape)
              .background(
                if (pagerState.currentPage == idx) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outlineVariant
              )
          )
        }
      }

      Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        TextButton(onClick = onComplete) {
          Text(stringResource(Res.string.skip))
        }
        if (pagerState.currentPage < 2) {
          Button(onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } }) {
            Text(stringResource(Res.string.next_button))
          }
        } else {
          Button(onClick = onComplete) {
            Text(stringResource(Res.string.get_started))
          }
        }
      }
    }
  }
}

// --------------- Screens ----------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  prefs: PrefsState,
  repo: PrefsRepo,
  onOpen: (String) -> Unit,
  onOpenBook: (String, String, String?, Int?, Int?) -> Unit,
  onNavigateRoute: (String) -> Unit,
  onContinueReading: () -> Unit,
  onSettings: () -> Unit,
  onBibleChronology: () -> Unit,
  onGenealogy: () -> Unit,
  onJesusDivinity: () -> Unit,
  onJesusIdentity: () -> Unit,
  onGospel: () -> Unit,
  onGrace: () -> Unit,
  onChristianSymbolism: () -> Unit,
  onUnseenWar: () -> Unit,
  onFalseDoctrine: () -> Unit,
  onCommonDistortions: () -> Unit,
  onChristophanies: () -> Unit,
  onTranslationNotes: () -> Unit,
  onHistoricalAwareness: () -> Unit,
  onBibleCanon: () -> Unit,
  onFaqs: () -> Unit,
  onBibliography: () -> Unit,
  onFeastCalendar: () -> Unit,
  onTorahFeastsAndGentiles: () -> Unit,
  onProphecy: () -> Unit,
  onAbout: () -> Unit,
  onSavedItems: () -> Unit = {},
  requestSearchFocus: Boolean = false
) {
  val ctx = LocalPlatformContext.current
  val scope = rememberCoroutineScope()
  val searchFocusRequester = remember { FocusRequester() }

  // Onboarding
  var showOnboarding by remember { mutableStateOf(!prefs.onboardingComplete) }

  var navBusy by remember { mutableStateOf(false) }
  var studyExpanded by rememberSaveable(prefs.studyPinned) { mutableStateOf(prefs.studyPinned) }
  fun safeNav(action: () -> Unit) {
    if (navBusy) return
    navBusy = true
    action()
    scope.launch { delay(350.milliseconds); navBusy = false }
  }

  var query by remember { mutableStateOf("") }
  var results by remember(prefs.appLanguage, prefs.internalBibleVersion) {
    mutableStateOf<List<SearchHit>>(emptyList())
  }
  var showSheet by remember { mutableStateOf(false) }
  var searchJob by remember { mutableStateOf<Job?>(null) }
  var searchInFlight by remember { mutableStateOf(false) }
  var searchGen by remember { mutableStateOf(0) }
  var indexReady by remember { mutableStateOf(true) }
  val embLang = LocaleUtils.effectiveAssetTag(prefs.appLanguage)

  LaunchedEffect(requestSearchFocus) {
    if (requestSearchFocus) {
      delay(120.milliseconds)
      runCatching { searchFocusRequester.requestFocus() }
    }
  }

  // Prewarm search indexes/ONNX in the background when the user signals intent
  // to search (focuses the field). This trades a tiny extra preload for hiding
  // the 2-3 second freeze observed when the ONNX session initializes mid-typing.
  // If the user never focuses search, we never load.
  var searchPrewarmed by remember { mutableStateOf(false) }
  var prewarmJob by remember { mutableStateOf<Job?>(null) }
  fun prewarmSearch() {
    if (searchPrewarmed) return
    searchPrewarmed = true
    prewarmJob = scope.launch(Dispatchers.Default) {
      runCatching { StorySearch.ensureBuilt(ctx, prefs.appLanguage, prefs.internalBibleVersion) }
      if (prefs.aiSearch) {
        runCatching { platformOnnxInit(ctx) }
        runCatching { EmbeddingSearch.ensureBuilt(ctx, embLang) }
      }
    }
  }

  fun launchSearch(q: String) {
    searchJob?.cancel()
    if (q.length >= 2) {
      searchInFlight = true
      val gen = ++searchGen
      searchJob = scope.launch {
        // Per-query timing breakdown for logcat makes slow stages visible.
        val tStart = currentTimeMillis()
        var kwMs = 0L
        var onnxMs = 0L
        var encodeMs = 0L
        var mergeMs = 0L
        var cacheHit = false
        var hadSemantic = false
        var isRefFlag = false
        try {
          // Show keyword results quickly after a short debounce, then
          // hold longer before doing the expensive semantic encode.
          // ONNX firing mid-typing caused blocking-GC stalls;
          // running semantic search idle-only
          // keeps the keyword path snappy and the semantic merge
          // only kicks in when the user pauses.
          delay(220.milliseconds)
          if (!StorySearch.isReady(prefs.appLanguage, prefs.internalBibleVersion)) {
            indexReady = false
            withContext(Dispatchers.Default) {
              runCatching {
                StorySearch.ensureBuilt(ctx, prefs.appLanguage, prefs.internalBibleVersion)
              }
            }
            indexReady = StorySearch.isReady(prefs.appLanguage, prefs.internalBibleVersion)
          }
          val tKw0 = currentTimeMillis()
          val kwHits = withContext(Dispatchers.Default) {
            StorySearch.search(q)
          }
          kwMs = currentTimeMillis() - tKw0
          if (gen == searchGen) results = kwHits

          // Gate semantic search: requires AI enabled, idle pause,
          // and a substantive query. Skip when:
          //   - query is < 3 chars (too few semantic signals)
          //   - query parses as an explicit Bible reference (e.g.,
          //     "John 3:16", "1 Cor 13") — the keyword path already
          //     produces the canonical hit; semantic adds no signal.
          // Strong keyword hits without an explicit reference still
          // get the semantic merge so related-passage discovery works.
          val tooShort = q.trim().length < 3
          isRefFlag = runCatching { StorySearch.isExplicitReference(q) }.getOrDefault(false)
          // Packaged semantic indexes were built for each language's
          // default corpus. Alternate editions use their freshly rebuilt
          // lexical index; merging default-edition vectors would return
          // mismatched snippets and rankings.
          val alternateEditionSelected = BibleEditions.isAlternate(
            prefs.appLanguage, prefs.internalBibleVersion
          )
          val skipSemantic = !prefs.aiSearch || tooShort || isRefFlag || alternateEditionSelected
          if (!skipSemantic) {
            hadSemantic = true
            // Idle gate: wait additional time after keyword shows.
            // If user types again, gen advances and we exit early.
            delay(450.milliseconds)
            if (gen != searchGen) return@launch
            if (!platformOnnxIsReady()) {
              val tOnnx0 = currentTimeMillis()
              withContext(Dispatchers.Default) { runCatching { platformOnnxInit(ctx) } }
              onnxMs = currentTimeMillis() - tOnnx0
            }
            if (gen != searchGen) return@launch
            if (!EmbeddingSearch.isReady(embLang)) {
              withContext(Dispatchers.Default) { runCatching { EmbeddingSearch.ensureBuilt(ctx, embLang) } }
            }
            if (gen == searchGen && EmbeddingSearch.isReady(embLang)) {
              val semQuery = if (embLang == "en") StorySearch.correctQuery(q) else q
              val cached = SemanticCache.get(embLang, semQuery)
              val semHits = if (cached != null) {
                cacheHit = true
                cached
              } else {
                val tEnc0 = currentTimeMillis()
                val r = withContext(Dispatchers.Default) {
                  runCatching { EmbeddingSearch.encodeAndSearch(semQuery, embLang) }.getOrNull()
                }
                encodeMs = currentTimeMillis() - tEnc0
                if (r != null) SemanticCache.put(embLang, semQuery, r)
                r
              }
              if (gen == searchGen) {
                val tMerge0 = currentTimeMillis()
                results = EmbeddingSearch.merge(kwHits, semHits)
                mergeMs = currentTimeMillis() - tMerge0
              }
            }
          }
        } finally {
          if (gen == searchGen) {
            searchInFlight = false
            val totalMs = currentTimeMillis() - tStart
            val qSafe = q.take(60).replace('"', '\'')
            println(
              "SEARCH q=\"$qSafe\" lang=$embLang ai=${prefs.aiSearch} " +
              "ref=$isRefFlag sem=$hadSemantic kw_ms=$kwMs " +
              "onnx_ms=$onnxMs enc_ms=$encodeMs merge_ms=$mergeMs " +
              "total_ms=$totalMs cache=${if (cacheHit) "hit" else "miss"} " +
              "results=${results.size}"
            )
          }
        }
      }
    } else {
      searchInFlight = false
      searchGen++
      results = emptyList()
    }
  }

  // A saved language or edition change can leave HomeScreen alive on iOS.
  // Invalidate the old request and rebuild the current query in the new scope.
  LaunchedEffect(prefs.appLanguage, prefs.internalBibleVersion) {
    prewarmJob?.cancel()
    prewarmJob = null
    searchPrewarmed = false
    results = emptyList()
    showSheet = query.length >= 2
    launchSearch(query)
  }

  Box(Modifier.fillMaxSize()) {
    Scaffold(
      topBar = {
        CenterAlignedTopAppBar(
          title = { Text(stringResource(Res.string.app_name)) },
          actions = {
            IconButton(onClick = { safeNav { onSettings() } }, enabled = !navBusy) {
              Icon(Icons.Filled.Settings, contentDescription = stringResource(Res.string.settings))
            }
          }
        )
      }
    ) { pad ->
      // State hoisted above LazyColumn so it isn't recreated when items
      // scroll in/out of viewport. Identical lifetime to the previous
      // Column-wrapped declarations.
      val votd = remember(prefs.appLanguage, prefs.internalBibleVersion) {
        VerseOfTheDay.todayVerse(ctx, prefs.appLanguage, prefs.internalBibleVersion)
      }
      val votdLocalRef = remember(votd.ref) { ScriptureRefs.localizeRef(votd.ref) }
      val votdCollection = ScriptureRefs.collectionOf(ScriptureRefs.canonBookOfRef(votd.ref))
        ?: "old_testament"
      // One fixed owner: playback started here keeps its controls when the
      // reader returns to a recomposed Home screen.
      val votdTtsOwner = TtsOwner("home", TtsUnit.Votd)
      val votdPlayback = AppTts.playback?.takeIf { it.owner == votdTtsOwner }
      LaunchedEffect(Unit) { platformTtsInit(ctx) }
      // VOTD dismissal is persisted per local calendar day. We compare the
      // saved YYYY-MM-DD to today's local date; at midnight the card reappears
      // naturally without any special scheduling. Matches YouVersion/M3 banner
      // convention (see project research notes).
      val todayDate = remember(prefs.appLanguage) {
        val (y, m, d) = platformCurrentDate()
        val mm = m.toString().padStart(2, '0')
        val dd = d.toString().padStart(2, '0')
        "$y-$mm-$dd"
      }
      val votdDismissed = prefs.votdDismissedDate == todayDate
      val lastCol = prefs.lastReadCollection
      val lastBook = prefs.lastReadBookId
      val readingResume = rememberReadingResume(prefs)
      val bookmarks by repo.bookmarksFlow.collectAsState(initial = emptyList())
      val savedVerses by repo.savedVersesFlow.collectAsState(initial = emptyList())

      // LazyColumn defers off-screen item composition. The Study & Reference
      // section retains its existing expand/collapse + pin behavior — only
      // the outer scroll container changes.
      LazyColumn(
        Modifier
          .padding(pad)
          .fillMaxSize()
          .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        item("search") {
        // Search
        OutlinedTextField(
          value = query,
          onValueChange = { q ->
            query = q
            showSheet = q.length >= 2
            launchSearch(q)
          },
          modifier = Modifier
            .fillMaxWidth()
            .focusRequester(searchFocusRequester)
            .onFocusChanged { if (it.isFocused) prewarmSearch() },
          placeholder = { Text(stringResource(Res.string.search_placeholder)) },
          singleLine = true,
          shape = RoundedCornerShape(28.dp),
          colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            focusedIndicatorColor = MaterialTheme.colorScheme.primary,
            unfocusedIndicatorColor = Color.Transparent
          ),
          leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant) },
          trailingIcon = {
            if (query.isNotEmpty()) {
              IconButton(onClick = {
                query = ""
                showSheet = false
                launchSearch("")
              }) {
                Icon(Icons.Filled.Close, contentDescription = stringResource(Res.string.cd_clear_search), tint = MaterialTheme.colorScheme.onSurfaceVariant)
              }
            }
          }
        )
        }

        // Search results with highlighted keywords
        if (showSheet && results.isEmpty()) {
          item("search-empty") {
          Surface(tonalElevation = 3.dp, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
            if (searchInFlight || !indexReady) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(16.dp)
              ) {
                CircularProgressIndicator(
                  modifier = Modifier.size(18.dp),
                  strokeWidth = 2.dp,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.width(12.dp))
                Text(
                  stringResource(Res.string.search_searching),
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            } else {
              Text(
                stringResource(Res.string.search_no_results).replace("%1\$s", query),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(16.dp)
              )
            }
          }
          }
        }
        if (showSheet && results.isNotEmpty()) {
          item("search-results") {
          Surface(tonalElevation = 3.dp, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(8.dp)) {
              results.forEach { hit ->
                ListItem(
                  headlineContent = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                      Text(hit.title, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f, fill = false))
                      if (hit.semantic) {
                        Spacer(Modifier.width(4.dp))
                        Icon(
                          Icons.Filled.AutoAwesome,
                          contentDescription = null,
                          modifier = Modifier.size(14.dp),
                          tint = MaterialTheme.colorScheme.tertiary
                        )
                      }
                    }
                  },
                  supportingContent = {
                    when (hit.type) {
                      SearchHitType.BOOK -> Text(hit.snippet, maxLines = 2, overflow = TextOverflow.Ellipsis)
                      else -> Text(
                        highlightSearchSnippet(hit.snippet, query, prefs, hit.collection),
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis
                      )
                    }
                  },
                  modifier = Modifier.clickable(enabled = !navBusy) {
                    safeNav {
                      when (hit.type) {
                        SearchHitType.BOOK -> onOpenBook(hit.collection, hit.bookId, null, null, null)
                        SearchHitType.NOTE -> onNavigateRoute(hit.bookId)
                        SearchHitType.STORY -> onOpenBook(hit.collection, hit.bookId, hit.storyId, hit.verse, hit.verseEnd)
                      }
                    }
                    showSheet = false
                  }
                )
                HorizontalDivider()
              }
            }
          }
          }
        }

        // Verse of the Day — state hoisted above LazyColumn (see top of body)
        if (!votdDismissed) {
          item("votd") {
        // Dynamic (Material You) dark palettes give tertiaryContainer a vivid
        // accent that makes the persistent VOTD card strain the eye. Under the
        // Dynamic preset, back it with the calmer secondaryContainer so it sits
        // in the same family as the other home cards. Hand-tuned presets keep
        // their intended tertiary accent.
        val votdDynamic = ThemePreset.fromKey(prefs.themePreset) == ThemePreset.Dynamic
        val votdContainer = if (votdDynamic) MaterialTheme.colorScheme.secondaryContainer
                            else MaterialTheme.colorScheme.tertiaryContainer
        val votdOnContainer = if (votdDynamic) MaterialTheme.colorScheme.onSecondaryContainer
                              else MaterialTheme.colorScheme.onTertiaryContainer
        Card(
          modifier = Modifier.fillMaxWidth(),
          colors = CardDefaults.cardColors(
            containerColor = votdContainer
          )
        ) {
          Column(Modifier.padding(16.dp)) {
            Row(
              Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                if (votd.isFeastOverride) stringResource(Res.string.feast_verse_label)
                else stringResource(Res.string.verse_of_the_day),
                style = MaterialTheme.typography.labelMedium,
                color = votdOnContainer.copy(alpha = 0.7f)
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                  onClick = {
                    scope.launch {
                      val shareText = withContext(Dispatchers.Default) {
                        buildVotdShareText(ctx, votd, prefs)
                      }
                      platformShareText(ctx, votdLocalRef, shareText)
                    }
                  }
                ) {
                  Icon(
                    Icons.Filled.Share,
                    contentDescription = stringResource(Res.string.share),
                    tint = votdOnContainer,
                    modifier = Modifier.size(18.dp)
                  )
                }
                TtsControls(
                  playing = votdPlayback?.status == TtsStatus.Playing,
                  paused = votdPlayback?.status == TtsStatus.Paused,
                  onPlayPause = {
                    when (AppTts.playback?.takeIf { it.owner == votdTtsOwner }?.status) {
                      TtsStatus.Playing -> AppTts.pause(ctx)
                      TtsStatus.Paused -> AppTts.resume(ctx)
                      null -> {
                        val lang = LocaleUtils.effectiveAssetTag(prefs.appLanguage)
                        val spokenVerse = applyDivineName(
                          votd.text, prefs.divineName, lang, colorActive = false, collection = votdCollection
                        )
                        AppTts.play(
                          ctx,
                          votdTtsOwner,
                          listOf(TtsSegment(0, "${stripScriptureInlineTags(spokenVerse)} $votdLocalRef")),
                          lang
                        )
                      }
                    }
                  },
                  onStop = { AppTts.stopIfOwnedBy(ctx, votdTtsOwner.scope) },
                  idleTint = votdOnContainer,
                  activeTint = votdOnContainer,
                  iconModifier = Modifier.size(18.dp)
                )
                IconButton(
                  onClick = {
                    AppTts.stopIfOwnedBy(ctx, votdTtsOwner.scope)
                    scope.launch { repo.setVotdDismissedDate(todayDate) }
                  },
                ) {
                  Icon(
                    Icons.Filled.Close,
                    contentDescription = stringResource(Res.string.votd_dismiss_today),
                    tint = votdOnContainer.copy(alpha = 0.6f),
                    modifier = Modifier.size(18.dp)
                  )
                }
              }
            }
            Spacer(Modifier.height(4.dp))
            Text(
              highlightSearchSnippet(wrapVotdQuotes(votd.text, prefs.appLanguage), "", prefs, votdCollection),
              style = MaterialTheme.typography.bodyMedium,
              fontStyle = FontStyle.Italic,
              color = votdOnContainer
            )
            ScriptureRefs.ClickableRefsTextSmart(
              text = "\u2014 $votdLocalRef",
              prefs = prefs.copy(internalBibleVersion = votd.editionId ?: BibleEditions.defaultForLanguage(prefs.appLanguage)),
              referenceEditionId = votd.editionId,
              modifier = Modifier.padding(top = 4.dp),
              textStyle = MaterialTheme.typography.labelSmall.copy(
                color = votdOnContainer.copy(alpha = 0.7f)
              ),
              linkColor = votdOnContainer
            )
            if (votd.editionId != null &&
              votd.editionId != BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion)) {
              Text(
                text = bibleEditionLabel(prefs.appLanguage, votd.editionId),
                style = MaterialTheme.typography.labelSmall,
                color = votdOnContainer.copy(alpha = 0.7f)
              )
            }
          }
        }
          }
        }

        // Continue Reading card (lastCol/lastBook hoisted above LazyColumn)
        if (lastBook != null && lastCol != null) {
          item("continue") {
          ReadingNowCard(lastBook = lastBook, resume = readingResume) {
            if (!navBusy) safeNav {
              onContinueReading()
            }
          }
          }
        }

        // Bookmarks & Saved Verses (bookmarks/savedVerses hoisted above LazyColumn)
        item("saved") {
          SavedItemsCard(bookmarkCount = bookmarks.size, savedVerseCount = savedVerses.size) {
            if (!navBusy) safeNav { onSavedItems() }
          }
        }

        item("collections") {
          CollectionButtons(prefs = prefs, enabled = !navBusy, onOpenCollection = { collection ->
            safeNav { onOpen(collection) }
          })
        }

        item("divider") { HorizontalDivider(Modifier.padding(vertical = 4.dp)) }

        // Study & Reference uses the same horizontal destination cards as Study.
        item("study") {
        Surface(
          shape = RoundedCornerShape(16.dp),
          tonalElevation = 1.dp,
          modifier = Modifier.fillMaxWidth()
        ) {
          Column {
            Row(
              Modifier
                .fillMaxWidth()
                .clickable { studyExpanded = !studyExpanded }
                .padding(start = 16.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                stringResource(Res.string.study_reference),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
              )
              IconButton(onClick = {
                val next = !prefs.studyPinned
                if (next) studyExpanded = true
                scope.launch { repo.setStudyPinned(next) }
              }) {
                Icon(
                  Icons.Filled.PushPin,
                  contentDescription = stringResource(if (prefs.studyPinned) Res.string.study_unpin else Res.string.study_pin),
                  tint = if (prefs.studyPinned) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                )
              }
              Icon(
                if (studyExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(end = 12.dp)
              )
            }
            AnimatedVisibility(visible = studyExpanded) {
              Column(Modifier.padding(horizontal = 12.dp).padding(bottom = 12.dp)) {
                HomeStudyGroup(
                  title = stringResource(Res.string.ui_foundations),
                  enabled = !navBusy,
                  entries = listOf(
                    HomeStudyTile(stringResource(Res.string.gospel), Icons.Filled.AutoAwesome, StudyIconTone.Primary) { safeNav { onGospel() } },
                    HomeStudyTile(stringResource(Res.string.grace), Icons.Filled.Bookmark, StudyIconTone.Secondary) { safeNav { onGrace() } },
                    HomeStudyTile(stringResource(Res.string.jesus_divinity), Icons.Filled.Lightbulb, StudyIconTone.Tertiary) { safeNav { onJesusDivinity() } },
                    HomeStudyTile(stringResource(Res.string.jesus_identity), Icons.Filled.Person, StudyIconTone.Primary) { safeNav { onJesusIdentity() } },
                    HomeStudyTile(stringResource(Res.string.christophanies), Icons.Filled.AutoAwesome, StudyIconTone.Tertiary) { safeNav { onChristophanies() } },
                    HomeStudyTile(stringResource(Res.string.genealogy), Icons.Filled.FamilyRestroom, StudyIconTone.Secondary) { safeNav { onGenealogy() } }
                  )
                )
                HomeStudyGroup(
                  title = stringResource(Res.string.ui_torah_feasts),
                  enabled = !navBusy,
                  entries = listOf(
                    HomeStudyTile(stringResource(Res.string.feast_calendar), Icons.Filled.CalendarMonth, StudyIconTone.Tertiary) { safeNav { onFeastCalendar() } },
                    HomeStudyTile(stringResource(Res.string.feast_about_heading), Icons.Filled.Info, StudyIconTone.Secondary) { safeNav { onNavigateRoute(Dest.AboutCalendars.route) } },
                    HomeStudyTile(stringResource(Res.string.ordained_feasts_heading), Icons.AutoMirrored.Filled.EventNote, StudyIconTone.Primary) { safeNav { onNavigateRoute(Dest.OrdainedFeasts.route) } },
                    HomeStudyTile(stringResource(Res.string.torah_feasts_and_gentiles), Icons.AutoMirrored.Filled.MenuBook, StudyIconTone.Primary) { safeNav { onTorahFeastsAndGentiles() } }
                  )
                )
                HomeStudyGroup(
                  title = stringResource(Res.string.prophecy),
                  enabled = !navBusy,
                  entries = listOf(
                    HomeStudyTile(stringResource(Res.string.prophecy), Icons.Filled.Timeline, StudyIconTone.Secondary) { safeNav { onProphecy() } }
                  )
                )
                HomeStudyGroup(
                  title = stringResource(Res.string.ui_discernment),
                  enabled = !navBusy,
                  entries = listOf(
                    HomeStudyTile(stringResource(Res.string.false_doctrine), Icons.Filled.Warning, StudyIconTone.Primary) { safeNav { onFalseDoctrine() } },
                    HomeStudyTile(stringResource(Res.string.common_distortions), Icons.Filled.Gavel, StudyIconTone.Tertiary) { safeNav { onCommonDistortions() } },
                    HomeStudyTile(stringResource(Res.string.unseen_war), Icons.Filled.Shield, StudyIconTone.Secondary) { safeNav { onUnseenWar() } },
                    HomeStudyTile(stringResource(Res.string.historical_awareness), Icons.Filled.HistoryEdu, StudyIconTone.Primary) { safeNav { onHistoricalAwareness() } },
                    HomeStudyTile(stringResource(Res.string.christian_symbolism), Icons.Filled.AutoAwesome, StudyIconTone.Tertiary) { safeNav { onChristianSymbolism() } }
                  )
                )
                HomeStudyGroup(
                  title = stringResource(Res.string.ui_reference),
                  enabled = !navBusy,
                  entries = listOf(
                    HomeStudyTile(stringResource(Res.string.bible_chronology), Icons.Filled.Timeline, StudyIconTone.Primary) { safeNav { onBibleChronology() } },
                    HomeStudyTile(stringResource(Res.string.translation_notes), Icons.Filled.Translate, StudyIconTone.Secondary) { safeNav { onTranslationNotes() } },
                    HomeStudyTile(stringResource(Res.string.bible_canon), Icons.AutoMirrored.Filled.MenuBook, StudyIconTone.Tertiary) { safeNav { onBibleCanon() } },
                    HomeStudyTile(stringResource(Res.string.bibliography), Icons.Filled.Bookmark, StudyIconTone.Primary) { safeNav { onBibliography() } },
                    HomeStudyTile(stringResource(Res.string.faqs), Icons.Filled.QuestionAnswer, StudyIconTone.Secondary) { safeNav { onFaqs() } }
                  )
                )
              }
            }
          }
        }
        }

        item("about") {
          StudyItem(
            text = stringResource(Res.string.about_title),
            icon = Icons.Filled.Info,
            tone = StudyIconTone.Tertiary,
            enabled = !navBusy,
            modifier = Modifier.fillMaxWidth(),
            onClick = { safeNav { onAbout() } }
          )
        }
      }
    }

    // Onboarding overlay
    if (showOnboarding) {
      OnboardingOverlay(
        onComplete = {
          showOnboarding = false
          scope.launch { repo.setOnboardingComplete(true) }
        }
      )
    }
  }
}

private data class HomeStudyTile(
  val text: String,
  val icon: androidx.compose.ui.graphics.vector.ImageVector,
  val tone: StudyIconTone,
  val onClick: () -> Unit
)

@Composable
private fun HomeStudyGroup(
  title: String,
  enabled: Boolean,
  entries: List<HomeStudyTile>
) {
  Text(
    text = title,
    style = MaterialTheme.typography.labelSmall,
    color = MaterialTheme.colorScheme.tertiary,
    modifier = Modifier.padding(start = 4.dp, top = 12.dp, bottom = 6.dp)
  )
  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
    entries.forEach { entry ->
      StudyItem(
        text = entry.text,
        icon = entry.icon,
        tone = entry.tone,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
        onClick = entry.onClick
      )
    }
  }
}

@Composable
private fun StudyItem(
  text: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  tone: StudyIconTone,
  enabled: Boolean,
  modifier: Modifier = Modifier,
  onClick: () -> Unit
) {
  Surface(
    modifier = modifier
      .heightIn(min = 64.dp)
      .clickable(enabled = enabled, onClick = onClick),
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLow
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      val (containerColor, contentColor) = studyIconColors(tone)
      Box(
        Modifier
          .size(36.dp)
          .clip(CircleShape)
          .background(containerColor),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          icon,
          contentDescription = null,
          modifier = Modifier.size(20.dp),
          tint = contentColor
        )
      }
      Spacer(Modifier.width(12.dp))
      Text(text, style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
      Icon(
        Icons.AutoMirrored.Filled.ArrowForward,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
  }
}

/** Annotated string that bolds query matches and preserves Jesus/divine-name colors in search snippets. */
@Composable
private fun highlightSearchSnippet(
  snippet: String,
  query: String,
  prefs: PrefsState? = null,
  collection: String = "old_testament"
): AnnotatedString {
  val jesusColor = prefs?.let { ScriptureRefs.jesusColor(it) }
  val dnColor = prefs?.let { ScriptureRefs.divineNameColor(it) }
  val prepared = prefs?.let {
    applyDivineName(
      snippet,
      it.divineName,
      LocaleUtils.effectiveAssetTag(it.appLanguage),
      it.divineNameColor != "default",
      collection
    )
  } ?: snippet

  return buildAnnotatedString {
    // Strip semantic color markers while recording spans in cleaned-text coordinates.
    val jRanges = mutableListOf<IntRange>()
    val dnRanges = mutableListOf<IntRange>()
    val addRanges = mutableListOf<IntRange>()
    val step1 = prepared.replace("[[", "").replace("]]", "")
    val buf = StringBuilder(step1.length)
    var si = 0
    var jStart = -1
    var dnStart = -1
    var addStart = -1

    fun markerAt(marker: String): Boolean =
      step1.regionMatches(si, marker, 0, marker.length, ignoreCase = true)

    fun closeRange(start: Int, ranges: MutableList<IntRange>): Int {
      if (start >= 0 && buf.length > start) ranges += start until buf.length
      return -1
    }

    while (si < step1.length) {
      when {
        markerAt("[J]") -> { if (jStart < 0) jStart = buf.length; si += 3 }
        markerAt("[/J]") -> { jStart = closeRange(jStart, jRanges); si += 4 }
        markerAt("[DN]") -> { if (dnStart < 0) dnStart = buf.length; si += 4 }
        markerAt("[/DN]") -> { dnStart = closeRange(dnStart, dnRanges); si += 5 }
        markerAt("[ADD]") -> { if (addStart < 0) addStart = buf.length; si += 5 }
        markerAt("[/ADD]") -> { addStart = closeRange(addStart, addRanges); si += 6 }
        else -> { buf.append(step1[si]); si++ }
      }
    }
    closeRange(jStart, jRanges)
    closeRange(dnStart, dnRanges)
    closeRange(addStart, addRanges)
    val cleaned = buf.toString()

    append(cleaned)

    // Layer 1: translator-supplied words. Layer 2: Jesus words. Layer 3:
    // divine names, which must win if semantic spans overlap.
    for (r in addRanges) {
      addStyle(
        SpanStyle(fontStyle = FontStyle.Italic),
        r.first,
        r.last + 1
      )
    }
    if (jesusColor != null) {
      for (r in jRanges) addStyle(SpanStyle(color = jesusColor), r.first, r.last + 1)
    }
    if (dnColor != null) {
      for (r in dnRanges) addStyle(SpanStyle(color = dnColor), r.first, r.last + 1)
    }

    // Final layer: keyword highlights preserve semantic color while adding weight.
    val lcCleaned = cleaned.lowercase()
    val lcQuery = query.lowercase().trim()
    if (lcQuery.length >= 2) {
      val tokens = lcQuery.split(Regex("\\s+")).filter { it.length >= 2 }
      val raw = mutableListOf<IntRange>()
      for (tok in tokens) {
        var idx = lcCleaned.indexOf(tok)
        while (idx >= 0) { raw += idx until (idx + tok.length); idx = lcCleaned.indexOf(tok, idx + 1) }
      }
      raw.sortBy { it.first }
      val merged = mutableListOf<IntRange>()
      for (r in raw) {
        if (merged.isEmpty() || r.first > merged.last().last + 1) merged += r
        else merged[merged.lastIndex] = merged.last().first..maxOf(merged.last().last, r.last)
      }
      for (r in merged) {
        val inJ = jesusColor != null && jRanges.any { it.first <= r.first && r.last <= it.last }
        val inDn = dnColor != null && dnRanges.any { it.first <= r.first && r.last <= it.last }
        val color = when {
          inDn -> dnColor
          inJ -> jesusColor
          else -> MaterialTheme.colorScheme.primary
        }
        addStyle(SpanStyle(fontWeight = FontWeight.Bold, color = color), r.first, r.last + 1)
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun BooksScreen(
  col: String,
  appLanguage: String,
  currentBookId: String? = null,
  internalBibleVersion: String = BibleEditions.BSB,
  onBack: () -> Unit,
  onOpenBook: (String) -> Unit
) {
  val ctx = LocalPlatformContext.current

  val (regularList, gnosticList) = if (col == "apocrypha") {
    remember(col, appLanguage) { ContentRepo.listApocryphaSectionsLocalized(ctx, appLanguage) }
  } else {
    remember(col, appLanguage) { ContentRepo.listBooksLocalized(ctx, col, appLanguage) } to emptyList()
  }
  val sections = remember(col, regularList) { buildLibrarySections(col, regularList) }

  Scaffold(
    topBar = {
      CenterAlignedTopAppBar(
        title = {
          Text(
            when (col) {
              "old_testament" -> stringResource(Res.string.old_testament)
              "new_testament" -> stringResource(Res.string.new_testament)
              "deuterocanonical" -> stringResource(Res.string.deuterocanonical)
              "apocrypha" -> stringResource(Res.string.apocrypha)
              "pseudepigrapha" -> stringResource(Res.string.pseudepigrapha)
              else -> stringResource(Res.string.books_heading_generic)
            }
          )
        },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(Res.string.back))
          }
        }
      )
    }
  ) { pad ->
    if (regularList.isEmpty() && gnosticList.isEmpty()) {
      // Friendly empty state
      Column(
        Modifier.padding(pad).fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        Icon(
          Icons.AutoMirrored.Filled.MenuBook,
          contentDescription = null,
          modifier = Modifier.size(48.dp),
          tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        )
        Spacer(Modifier.height(16.dp))
        Text(
          stringResource(Res.string.no_books_found),
          style = MaterialTheme.typography.bodyMedium,
          textAlign = TextAlign.Center,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    } else {
      BoxWithConstraints(Modifier.padding(pad).fillMaxSize()) {
        val columns = if (maxWidth >= 720.dp) 2 else 1
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          contentPadding = PaddingValues(bottom = 24.dp)
        ) {
          sections.forEachIndexed { sectionIndex, section ->
            section.suppliedHeading?.takeIf { it.isNotBlank() }?.let { heading ->
              item("supplied-$sectionIndex") {
                Text(
                  heading,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp)
                )
              }
            }
            section.section?.let { sectionType ->
              stickyHeader("section-${sectionType.name}") {
                Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
                  Text(
                    librarySectionTitle(sectionType),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)
                  )
                }
              }
            }
            items(
              items = section.books.chunked(columns),
              key = { row -> row.joinToString("|") { it.id } }
            ) { rowBooks ->
              Row(Modifier.fillMaxWidth()) {
                rowBooks.forEach { book ->
                  LibraryBookRow(
                    collection = col,
                    book = book,
                    appLanguage = appLanguage,
                    internalBibleVersion = internalBibleVersion,
                    isCurrent = book.id == currentBookId,
                    onOpenBook = onOpenBook,
                    modifier = Modifier.weight(1f)
                  )
                }
                repeat(columns - rowBooks.size) { Spacer(Modifier.weight(1f)) }
              }
              HorizontalDivider()
            }
          }

          if (gnosticList.isNotEmpty()) {
            stickyHeader("gnostic") {
              Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
                Text(
                  stringResource(Res.string.gnostic_heading),
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.tertiary,
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)
                )
              }
            }
            items(
              items = gnosticList.filter { it.first.isNotBlank() }.chunked(columns),
              key = { row -> row.joinToString("|") { it.first } }
            ) { rowBooks ->
              Row(Modifier.fillMaxWidth()) {
                rowBooks.forEach { (id, title) ->
                  LibraryBookRow(
                    collection = col,
                    book = LibraryBookEntry(id, title),
                    appLanguage = appLanguage,
                    internalBibleVersion = internalBibleVersion,
                    isCurrent = id == currentBookId,
                    onOpenBook = onOpenBook,
                    modifier = Modifier.weight(1f)
                  )
                }
                repeat(columns - rowBooks.size) { Spacer(Modifier.weight(1f)) }
              }
              HorizontalDivider()
            }
          }
        }
      }
    }
  }
}

@Composable
private fun librarySectionTitle(section: LibrarySection): String = when (section) {
  LibrarySection.TORAH -> stringResource(Res.string.ui_library_torah)
  LibrarySection.HISTORICAL_BOOKS -> stringResource(Res.string.ui_library_historical_books)
  LibrarySection.WISDOM_AND_POETRY -> stringResource(Res.string.ui_library_wisdom_poetry)
  LibrarySection.PROPHETS -> stringResource(Res.string.ui_library_prophets)
  LibrarySection.GOSPELS -> stringResource(Res.string.ui_library_gospels)
  LibrarySection.CHURCH_HISTORY -> stringResource(Res.string.ui_library_church_history)
  LibrarySection.LETTERS -> stringResource(Res.string.ui_library_letters)
  LibrarySection.PAULINE_EPISTLES -> stringResource(Res.string.ui_library_pauline_epistles)
  LibrarySection.GENERAL_EPISTLES -> stringResource(Res.string.ui_library_general_epistles)
  LibrarySection.REVELATION -> stringResource(Res.string.ui_library_revelation)
}

@Composable
private fun LibraryBookRow(
  collection: String,
  book: LibraryBookEntry,
  appLanguage: String,
  internalBibleVersion: String,
  isCurrent: Boolean,
  onOpenBook: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  val ctx = LocalPlatformContext.current
  val chapterCount = remember(collection, book.id, appLanguage, internalBibleVersion) {
    ContentRepo.loadBookOrNull(
      context = ctx,
      collection = collection,
      bookId = book.id,
      appLang = appLanguage,
      internalBibleVersion = internalBibleVersion
    )?.let(ChapterLocator::build)?.byChapter?.size
  }
  ListItem(
    headlineContent = { Text(book.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
    supportingContent = {
      if (chapterCount != null) {
        Text(
          stringResource(Res.string.chronology_chapters, chapterCount.toString()),
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    },
    trailingContent = if (isCurrent) {
      {
        Text(
          stringResource(Res.string.ui_reading_now),
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.tertiary
        )
      }
    } else null,
    modifier = modifier.clickable { onOpenBook(book.id) }
  )
}

private data class ReaderViewportLayoutSnapshot(
  val epoch: Int,
  val measurements: Map<String, ReaderViewportMeasurement>,
  val firstVisibleItemIndex: Int,
  val firstVisibleItemScrollOffset: Int,
  val scrolling: Boolean,
  val restoringRequestId: Int?,
  val restorePending: Boolean,
  val viewportTopY: Float,
  val viewportHeightPx: Int
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookScreen(
  col: String,
  bookId: String,
  prefs: PrefsState,
  repo: PrefsRepo,
  initialStoryId: String?,
  initialSourceLanguage: String? = null,
  initialSourceEdition: String? = null,
  initialVerse: Int? = null,
  initialVerseEnd: Int? = null,
  initialRequestId: Long? = null,
  linkedEditionUnavailable: Boolean = false,
  autoStartTts: Boolean = false,
  onChooseBook: () -> Unit = {},
  onChangeBibleVersion: (String, String?, Int?, Int?) -> Unit,
  onNavigateToBook: ((col: String, bookId: String, autoStartTts: Boolean, openLastChapter: Boolean) -> Unit)? = null,
  onReaderScroll: (Int, Int) -> Unit = { _, _ -> },
  initialScrollRestore: Pair<Int, Int>? = null,
  onBack: () -> Unit
) {
  val ctx = LocalPlatformContext.current
  val scope = rememberCoroutineScope()
  val haptic = LocalHapticFeedback.current
  val doHaptic = { if (prefs.hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.LongPress) }

  val loadedBook = remember(col, bookId, prefs.appLanguage, prefs.internalBibleVersion) {
    ContentRepo.loadBookWithEdition(
      context = ctx,
      collection = col,
      bookId = bookId,
      appLang = prefs.appLanguage,
      internalBibleVersion = prefs.internalBibleVersion
    )
  }
  val book = loadedBook?.book
  val effectiveLanguage = LocaleUtils.effectiveAssetTag(prefs.appLanguage)
  val swahiliDcStudyTranslation = col == "deuterocanonical" && effectiveLanguage == "sw"
  val loadedEditionId = loadedBook?.effectiveEdition
  val activeEditionId = loadedEditionId
    ?: BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion)
  // Keep the last edition that actually loaded while a replacement is pending.
  // A transient null must not move saveable anchor state into the default
  // edition's scope and strand the position restored after recreation.
  var readerAnchorEditionId by rememberSaveable(col, bookId) {
    mutableStateOf(loadedEditionId)
  }
  LaunchedEffect(loadedEditionId) {
    if (loadedEditionId != null) readerAnchorEditionId = loadedEditionId
  }
  // A bullet index is presentation-local. Do not carry it between editions or
  // localized assets, where one edition can split or combine source verses.
  val readerAnchorEditionScope = loadedEditionId ?: readerAnchorEditionId ?: "pending"
  val readerAnchorScope = "$effectiveLanguage/$readerAnchorEditionScope"
  val keepLoadedLinkedVerse = BibleEditions.canKeepLinkedVerse(
    prefs.appLanguage, initialSourceLanguage, linkedEditionUnavailable
  ) && BibleEditions.linkedEditionMatchesLoaded(
    prefs.appLanguage, initialSourceEdition, activeEditionId
  )

  val index = remember(book) { book?.let { ChapterLocator.build(it) } }
  val storyIndex = remember(book) {
    val introOffset = if (book?.intro?.isNotBlank() == true) 1 else 0
    book?.stories?.mapIndexed { i, s -> s.id to (i + introOffset) }?.toMap().orEmpty()
  }

  // A tapped cross-reference names the asset id, but story ids are numbered from
  // the book's OWN id field, and the two are not always the same string:
  // bel_and_the_dragon.json declares id "bel" and numbers its story "bel-1",
  // 1_samuel.json declares "1-samuel", gospel_thomas.json declares
  // "gospel_of_thomas". Seventeen books differ that way, which cost 935 links.
  //
  // "<book.id>-<chapter>" reproduces every story id in all 99 books with no
  // exceptions, so rebuild from the book that actually loaded and keep
  // ChapterLocator as a backstop. The ids themselves stay put: bookmarks and
  // highlighted verses resolve by stored story id, and renaming them would
  // strand every one already on a reader's device.
  val resolvedStoryId = remember(initialStoryId, initialSourceLanguage, effectiveLanguage, storyIndex, book, index) {
    val want = resolveStoryIdAcrossLanguages(
      initialStoryId, initialSourceLanguage ?: effectiveLanguage, effectiveLanguage
    )
    if (want.isNullOrBlank() || want in storyIndex) {
      want
    } else {
      val chapter = want.substringAfterLast('-')
      book?.id?.let { "$it-$chapter" }?.takeIf { it in storyIndex }
        ?: chapter.toIntOrNull()?.let { index?.byChapter?.get(it) }
    }
  }

  // Keep the reader's item index and scroll offset across Activity recreation
  // while still resetting when launchSingleTop reuses this screen for another book.
  val listState = rememberSaveable(
    col,
    bookId,
    saver = LazyListState.Saver
  ) { LazyListState() }

  // Report scroll position up so the cross-reference back trail can record and
  // later restore where the reader was.
  LaunchedEffect(listState) {
    snapshotFlow { listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset }
      .collect { onReaderScroll(it.first, it.second) }
  }

  // Route targets are navigation events, not standing scroll commands. Store
  // the identity that was handled instead of a Boolean: a reused navigation
  // entry can restore an old saveable value before changed inputs invalidate it.
  val initialTargetIdentity = readerRequestIdentity(
    initialRequestId,
    col,
    bookId,
    initialStoryId,
    initialSourceLanguage,
    effectiveLanguage,
    initialSourceEdition,
    activeEditionId,
    initialVerse,
    initialVerseEnd
  )
  var consumedInitialTargetIdentity by rememberSaveable(col, bookId) {
    mutableStateOf<String?>(null)
  }
  val autoStartTtsIdentity = readerRequestIdentity(
    initialRequestId,
    col,
    bookId,
    autoStartTts
  )
  var consumedAutoStartTtsIdentity by rememberSaveable(col, bookId) {
    mutableStateOf<String?>(null)
  }
  // Kept before the progress observer so restoration cannot write a transient
  // chapter while a reflow is moving the semantic anchor back into place. This
  // is an in-flight coroutine marker, not durable reader state; restoring it
  // after process death could suppress anchor capture forever.
  var viewportRestoringRequestId by remember(col, bookId, readerAnchorScope) {
    mutableStateOf<Int?>(null)
  }
  // Semantic reader position survives only inside the same localized edition.
  var viewportAnchorStoryId by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf<String?>(null) }
  var viewportAnchorBullet by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf(-1) }
  var viewportAnchorOffset by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf(0f) }
  var viewportHasVisibleVerse by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf(false) }
  var viewportRestorePending by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf(false) }
  var viewportRestoreRequestId by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf(0) }
  var lastReaderWidth by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf(0) }
  var lastReaderLayoutKey by rememberSaveable(col, bookId, readerAnchorScope) { mutableStateOf("") }
  val positionedVerseRoots = remember(readerAnchorScope) { mutableStateMapOf<String, ReaderViewportMeasurement>() }
  var viewportMeasurementEpoch by remember { mutableStateOf(0) }
  var viewportTopY by remember { mutableFloatStateOf(0f) }
  var viewportHeightPx by remember { mutableStateOf(0) }
  val readerLayoutKey = "${prefs.fontMode}/${prefs.textSizeScale}/${prefs.readingLineSpacing}/${prefs.versePerLine}"
  val layoutKeyChanged = lastReaderLayoutKey.isNotEmpty() && lastReaderLayoutKey != readerLayoutKey
  val readerVisibleItemIndex by remember(listState) {
    derivedStateOf {
      val layoutInfo = listState.layoutInfo
      firstReaderVisibleItemIndex(
        items = layoutInfo.visibleItemsInfo.map { item ->
          ReaderVisibleItemMeasurement(item.index, item.offset, item.size)
        },
        // LazyList can retain a preceding item solely inside negative content
        // padding. It is not the chapter occupying the reading viewport.
        viewportStartOffset = maxOf(0, layoutInfo.viewportStartOffset)
      ) ?: listState.firstVisibleItemIndex
    }
  }

  fun requestViewportRestore() {
    if (viewportHasVisibleVerse && viewportAnchorStoryId != null) {
      viewportRestoreRequestId += 1
      viewportRestorePending = true
    }
  }

  fun cancelViewportRestoreForNavigation() {
    viewportRestoreRequestId += 1
    viewportRestorePending = false
    viewportRestoringRequestId = null
    viewportHasVisibleVerse = false
    viewportAnchorStoryId = null
    viewportAnchorBullet = -1
    viewportAnchorOffset = 0f
    viewportMeasurementEpoch += 1
    positionedVerseRoots.clear()
  }

  fun refreshViewportAnchorFromMeasurements(epoch: Int) {
    val layoutInfo = listState.layoutInfo
    val visibleItems = layoutInfo.visibleItemsInfo.map { item ->
      ReaderVisibleItemMeasurement(item.index, item.offset, item.size)
    }
    val visibleStoryIds = storyIndex.entries.mapNotNull { (storyId, itemIndex) ->
      storyId.takeIf {
        isReaderItemVisible(
          itemIndex = itemIndex,
          items = visibleItems,
          viewportStartOffset = maxOf(0, layoutInfo.viewportStartOffset),
          viewportEndOffset = layoutInfo.viewportEndOffset
        )
      }
    }.toSet()
    val candidate = selectReaderViewportAnchor(
      measurements = positionedVerseRoots,
      generation = epoch,
      viewportTopY = viewportTopY,
      viewportBottomY = viewportTopY + viewportHeightPx,
      visibleStoryIds = visibleStoryIds
    )
    if (candidate == null) {
      viewportHasVisibleVerse = false
      viewportAnchorStoryId = null
      viewportAnchorBullet = -1
      viewportAnchorOffset = 0f
      return
    }
    val (key, measurement) = candidate
    val separator = key.lastIndexOf('/')
    val bullet = key.substring(separator + 1).toIntOrNull()
    if (separator <= 0 || bullet == null) return
    viewportHasVisibleVerse = true
    viewportAnchorStoryId = key.substring(0, separator)
    viewportAnchorBullet = bullet
    viewportAnchorOffset = measurement.rootY - viewportTopY
  }

  // Tab switching and rotation retain the reader's open study sections.
  val sectionOverrides = rememberSaveable(col, bookId,
    saver = androidx.compose.runtime.saveable.mapSaver(
      save = { state: androidx.compose.runtime.snapshots.SnapshotStateMap<String, Boolean> -> state.toMap() },
      restore = { saved -> mutableStateMapOf<String, Boolean>().apply {
        saved.forEach { (key, value) -> this[key] = value as Boolean }
      } }
    )
  ) { mutableStateMapOf<String, Boolean>() }

  val (previousBook, nextBook) = remember(col, bookId, prefs.appLanguage) {
    val books = ContentRepo.listBooksLocalized(ctx, col, prefs.appLanguage)
    val otherTestament = when (col) {
      "old_testament" -> ContentRepo.listBooksLocalized(ctx, "new_testament", prefs.appLanguage)
      "new_testament" -> ContentRepo.listBooksLocalized(ctx, "old_testament", prefs.appLanguage)
      else -> emptyList()
    }
    readerBookNeighbor(col, bookId, books, otherTestament, forward = false) to
      readerBookNeighbor(col, bookId, books, otherTestament, forward = true)
  }

  // Verse selection state: Set of (storyId, bulletIndex)
  var selectedBullets by remember(col, bookId, activeEditionId) {
    mutableStateOf(setOf<Pair<String, Int>>())
  }

  val bookKey = "$effectiveLanguage/$col/$bookId"
  val legacyBookKey = "$col/$bookId"
  var expandedStoryIds by remember(book, prefs.collapsedStoriesJson, effectiveLanguage) {
    val allIds = book?.stories?.map { it.id }?.toSet() ?: emptySet()
    val collapsed = runCatching {
      val root = Json.parseToJsonElement(prefs.collapsedStoriesJson).jsonObject
      val legacySafe = !(bookId == "psalms" && effectiveLanguage == "ru") &&
        !(bookId == "malachi" && effectiveLanguage in setOf("de", "fr"))
      (root[bookKey] ?: if (legacySafe) root[legacyBookKey] else null)
        ?.jsonArray?.map { it.jsonPrimitive.content }?.toSet() ?: emptySet()
    }.getOrDefault(emptySet())
    mutableStateOf(allIds - collapsed)
  }

  // Gold fade: highlight the bullets covering the target verse range after navigating from a scripture ref
  var goldFadeStoryId by remember { mutableStateOf<String?>(null) }
  var goldFadeBulletIdxs by remember { mutableStateOf<Set<Int>>(emptySet()) }

  // Text-to-speech. AppTts owns playback above every screen; this reader reads
  // it back. ttsScope names this reader instance, so teardown, Back, and edition
  // changes stop only playback this reader started.
  val ttsScope = remember { newTtsScope("reader") }
  val ownedTts = AppTts.playback?.takeIf { it.owner.scope == ttsScope }
  val chapterTtsStoryId = (ownedTts?.owner?.unit as? TtsUnit.Chapter)?.storyId
  val sectionTtsUnit = ownedTts?.owner?.unit as? TtsUnit.Section
  val introTtsStatus = ownedTts?.takeIf { it.owner.unit == TtsUnit.Intro }?.status
  // Chapter playback started earlier reads current settings when it advances.
  val latestTtsPrefs by rememberUpdatedState(prefs)
  // Follow-along hold after a drag, and player-bar taps asking to jump back to
  // the verse being read (honored even while paused or held).
  var ttsFollowHoldUntil by remember { mutableStateOf(0L) }
  var ttsJumpRequests by remember { mutableStateOf(0) }
  // Room the floating player bar takes from the bottom of the reading viewport.
  val ttsBarReservePx = with(LocalDensity.current) {
    (TTS_BAR_HEIGHT + TTS_BAR_SCREEN_OFFSET * 2).toPx()
  }
  // Root-space top and bottom of each intro paragraph, by paragraph index, for
  // following the intro while it is read. Read only by the follow loop.
  val introParagraphRoots = remember(book) { mutableMapOf<Int, Pair<Float, Float>>() }

  val snackbarHostState = remember { SnackbarHostState() }
  val undoActionLabel = stringResource(Res.string.snack_undo)
  val highlightClearedMsg = stringResource(Res.string.snack_highlight_cleared)
  val verseRemovedMsg = stringResource(Res.string.snack_verse_removed)
  val bookmarkRemovedMsg = stringResource(Res.string.snack_bookmark_removed)

  suspend fun showUndo(message: String, actionLabel: String, onUndo: suspend () -> Unit) {
    val result = snackbarHostState.showSnackbar(
      message = message,
      actionLabel = actionLabel,
      duration = SnackbarDuration.Short
    )
    if (result == SnackbarResult.ActionPerformed) onUndo()
  }

  DisposableEffect(col, bookId) {
    platformTtsInit(ctx)
    // Leaving the reader, or launchSingleTop reusing it for another book.
    onDispose { AppTts.stopIfOwnedBy(ctx, ttsScope) }
  }

  fun liveTts(unit: TtsUnit): TtsPlayback? =
    AppTts.playback?.takeIf { it.owner.scope == ttsScope && it.owner.unit == unit }

  // Play/Pause continues where it left off; only Stop (or another unit's Play)
  // sends the next Play back to the top.
  fun toggleTts(unit: TtsUnit, start: () -> Unit) {
    when (liveTts(unit)?.status) {
      TtsStatus.Playing -> AppTts.pause(ctx)
      TtsStatus.Paused -> AppTts.resume(ctx)
      null -> start()
    }
  }

  fun stopTts(unit: TtsUnit) {
    if (liveTts(unit) != null) AppTts.stop(ctx)
  }

  // Reads a chapter: from the title by default, or from [fromBullet] when a
  // skip lands mid-chapter. One segment per verse so the gold highlight can
  // follow. A natural finish advances per the auto-continue settings; a
  // failure or Stop never does.
  fun startChapterTts(storyId: String, fromBullet: Int? = null) {
    val currentBook = book ?: return
    val storyIdx = currentBook.stories.indexOfFirst { it.id == storyId }
    if (storyIdx < 0) return
    val story = currentBook.stories[storyIdx]
    val settings = latestTtsPrefs
    val all = ttsChapterSegments(
      story, settings.appLanguage, settings.divineName, settings.divineNameColor != "default", col
    )
    val segments = if (fromBullet != null && fromBullet >= 0) all.filter { it.id >= fromBullet } else all

    // Expand the story if collapsed so the reader can follow along.
    if (story.id !in expandedStoryIds) {
      expandedStoryIds = expandedStoryIds + story.id
    }
    cancelViewportRestoreForNavigation()
    if (fromBullet == null || fromBullet < 0) {
      // Scroll to the chapter being read. Add intro offset so LazyColumn index matches.
      val introOffset = if (currentBook.intro.isNotBlank()) 1 else 0
      scope.launch { listState.animateScrollToItem(storyIdx + introOffset) }
    } else {
      // Mid-chapter start: the follow loop places that verse, hold or not.
      ttsJumpRequests += 1
    }

    AppTts.play(
      ctx,
      TtsOwner(ttsScope, TtsUnit.Chapter(story.id)),
      segments,
      LocaleUtils.effectiveAssetTag(settings.appLanguage),
      onComplete = {
        val current = latestTtsPrefs
        val next = currentBook.stories.getOrNull(storyIdx + 1)
        when {
          !current.autoContinueTts -> Unit
          next != null -> startChapterTts(next.id)
          current.crossBookTts && nextBook != null && onNavigateToBook != null ->
            onNavigateToBook(nextBook.collection, nextBook.bookId, true, false)
        }
      }
    )
  }

  // Reads the book intro, paragraph by paragraph, from [fromParagraph]. With
  // auto-continue on, chapter one follows. Used by the intro card, by skipping,
  // and by reading into a new book while "read intros" is on.
  fun startIntroTts(fromParagraph: Int = 0) {
    val currentBook = book ?: return
    val settings = latestTtsPrefs
    val lang = LocaleUtils.effectiveAssetTag(settings.appLanguage)
    val segments = ttsIntroSegments(
      currentBook.intro, settings.divineName, lang, settings.divineNameColor != "default", col
    ).filter { it.id >= fromParagraph }
    if (segments.isEmpty()) return
    cancelViewportRestoreForNavigation()
    if (fromParagraph <= 0) scope.launch { listState.animateScrollToItem(0) }
    else ttsJumpRequests += 1
    AppTts.play(
      ctx,
      TtsOwner(ttsScope, TtsUnit.Intro),
      segments,
      lang,
      onComplete = {
        if (latestTtsPrefs.autoContinueTts) {
          firstReaderChapterId(currentBook)?.let { startChapterTts(it) }
        }
      }
    )
  }

  // One-shot playback of a key takeaway / cross refs / manuscript variants /
  // translation notes block. Never auto-continues.
  fun startSectionTts(story: Story, kind: String) {
    val text = when (kind) {
      "key_takeaway" -> ttsBuildKeyTakeawayText(story, prefs.appLanguage)
      "cross_refs" -> ttsBuildCrossRefsText(story)
      "manuscript_variants" -> ttsBuildManuscriptVariantsText(story)
      "translation_notes" -> ttsBuildTranslationNotesText(story)
      else -> ""
    }
    if (text.isBlank()) return
    val lang = LocaleUtils.effectiveAssetTag(prefs.appLanguage)
    val spokenSection = stripScriptureInlineTags(applyDivineName(
      text, prefs.divineName, lang, colorActive = false, collection = col
    ))
    sectionOverrides["${story.id}:$kind"] = true
    AppTts.play(
      ctx,
      TtsOwner(ttsScope, TtsUnit.Section(story.id, kind)),
      listOf(TtsSegment(0, spokenSection)),
      lang
    )
  }

  // Spoken segment ids per chapter, for skip targets. Cached per book and per
  // text setting; built only for the chapters a skip actually looks at.
  val ttsChapterIdCache = remember(book, prefs.appLanguage, prefs.divineName, prefs.divineNameColor) {
    mutableMapOf<Int, List<Int>>()
  }
  fun ttsChapterIds(storyIndex: Int): List<Int> {
    val currentBook = book ?: return emptyList()
    val story = currentBook.stories.getOrNull(storyIndex) ?: return emptyList()
    return ttsChapterIdCache.getOrPut(storyIndex) {
      ttsChapterSegments(
        story, prefs.appLanguage, prefs.divineName, prefs.divineNameColor != "default", col
      ).map { it.id }
    }
  }
  val ttsIntroIds = remember(book, prefs.ttsReadIntros, prefs.appLanguage, prefs.divineName) {
    val currentBook = book
    if (currentBook == null || !prefs.ttsReadIntros || currentBook.intro.isBlank()) emptyList()
    else ttsIntroSegments(
      currentBook.intro, prefs.divineName, LocaleUtils.effectiveAssetTag(prefs.appLanguage),
      prefs.divineNameColor != "default", col
    ).map { it.id }
  }

  // Where reading is now, for the player bar's skip buttons. Sections and
  // Verse of the Day have no verses to step through.
  fun ttsSpotOf(playback: TtsPlayback): TtsSpot? {
    val currentBook = book ?: return null
    return when (val unit = playback.owner.unit) {
      is TtsUnit.Chapter -> {
        val storyIndex = currentBook.stories.indexOfFirst { it.id == unit.storyId }
        if (storyIndex < 0) null
        else TtsSpot.Chapter(storyIndex, playback.activeSegmentId ?: playback.segmentIds.firstOrNull() ?: -1)
      }
      TtsUnit.Intro -> TtsSpot.Intro(playback.activeSegmentId ?: playback.segmentIds.firstOrNull() ?: 0)
      else -> null
    }
  }

  fun ttsSkipFrom(playback: TtsPlayback, forward: Boolean): TtsSkip {
    val spot = ttsSpotOf(playback) ?: return TtsSkip.None
    return ttsSkipTarget(
      from = spot,
      forward = forward,
      storyCount = book?.stories?.size ?: 0,
      chapterIds = ::ttsChapterIds,
      introIds = ttsIntroIds,
      hasPreviousBook = previousBook != null && onNavigateToBook != null,
      hasNextBook = nextBook != null && onNavigateToBook != null
    )
  }

  // One verse back or forward; always plays from there.
  fun skipTts(forward: Boolean) {
    val playback = AppTts.playback?.takeIf { it.owner.scope == ttsScope } ?: return
    val currentBook = book ?: return
    when (val skip = ttsSkipFrom(playback, forward)) {
      is TtsSkip.To -> when (val spot = skip.spot) {
        is TtsSpot.Chapter -> currentBook.stories.getOrNull(spot.storyIndex)?.let {
          startChapterTts(it.id, fromBullet = spot.segment)
        }
        is TtsSpot.Intro -> startIntroTts(fromParagraph = spot.paragraph)
      }
      TtsSkip.PreviousBookEnd -> previousBook?.let {
        AppTts.stop(ctx)
        onNavigateToBook?.invoke(it.collection, it.bookId, true, true)
      }
      TtsSkip.NextBookStart -> nextBook?.let {
        AppTts.stop(ctx)
        onNavigateToBook?.invoke(it.collection, it.bookId, true, false)
      }
      TtsSkip.None -> Unit
    }
  }

  // Reading carried into this book: the previous book's last verse when
  // stepping back (the route names that verse), otherwise the intro when
  // intros are read, otherwise chapter one from its title.
  LaunchedEffect(autoStartTtsIdentity, book?.id) {
    if (
      autoStartTts &&
      consumedAutoStartTtsIdentity != autoStartTtsIdentity &&
      book != null &&
      book.stories.isNotEmpty()
    ) {
      consumedAutoStartTtsIdentity = autoStartTtsIdentity
      delay(400.milliseconds)
      val target = resolvedStoryId?.takeIf { target -> book.stories.any { it.id == target } }
        ?: firstReaderChapterId(book)
        ?: return@LaunchedEffect
      val targetStory = book.stories.first { it.id == target }
      val verseBullet = initialVerse?.let { verse ->
        findBulletsForVerseRange(
          targetStory.summaryBullets, verse, initialVerseEnd ?: verse, targetStory.id, bookId
        ).minOrNull()
      }
      when {
        verseBullet != null -> startChapterTts(target, fromBullet = verseBullet)
        latestTtsPrefs.ttsReadIntros && book.intro.isNotBlank() && target == firstReaderChapterId(book) ->
          startIntroTts()
        else -> startChapterTts(target)
      }
    }
  }

  // Follow-along: keep the verse (or intro paragraph) being read on screen.
  // Holds off while the reader drags, for a few seconds after, while paused,
  // and while a viewport restore settles. It polls, so a verse not measured yet
  // or a hold that just expired is retried without another trigger. A chapter
  // (and the intro) is one lazy item, so an off-screen item is brought back
  // first, then the verse is placed using its measured position inside it.
  val ttsFollowActive = chapterTtsStoryId != null || introTtsStatus != null
  LaunchedEffect(ttsFollowActive, listState) {
    if (!ttsFollowActive) return@LaunchedEffect
    var dragging = false
    // Start unhandled: a skip or carried-over start that bumped the request
    // just before this loop launched still gets its verse placed once.
    var handledJumps = -1
    launch {
      listState.interactionSource.interactions.collect { interaction ->
        when (interaction) {
          is DragInteraction.Start -> dragging = true
          is DragInteraction.Stop, is DragInteraction.Cancel -> {
            dragging = false
            ttsFollowHoldUntil = currentTimeMillis() + TTS_FOLLOW_HOLD_MS
          }
        }
      }
    }
    while (true) {
      delay(250.milliseconds)
      val playing = AppTts.playback?.takeIf { it.owner.scope == ttsScope } ?: break
      val unit = playing.owner.unit
      if (unit !is TtsUnit.Chapter && unit != TtsUnit.Intro) break
      val jumpRequested = ttsJumpRequests != handledJumps
      if (!jumpRequested) {
        if (playing.status != TtsStatus.Playing) continue
        if (dragging || currentTimeMillis() < ttsFollowHoldUntil) continue
      }
      if (viewportRestorePending || listState.isScrollInProgress || viewportHeightPx <= 0) continue
      // The intro, when present, is lazy item 0.
      val itemIndex = if (unit is TtsUnit.Chapter) storyIndex[unit.storyId] ?: continue else 0
      val layoutInfo = listState.layoutInfo
      val chapterVisible = isReaderItemVisible(
        itemIndex = itemIndex,
        items = layoutInfo.visibleItemsInfo.map { item ->
          ReaderVisibleItemMeasurement(item.index, item.offset, item.size)
        },
        viewportStartOffset = maxOf(0, layoutInfo.viewportStartOffset),
        viewportEndOffset = layoutInfo.viewportEndOffset
      )
      if (!chapterVisible) {
        runCatching { listState.animateScrollToItem(itemIndex) }
        continue
      }
      // Still on the chapter title: the chapter in view is as close as it gets.
      val segment = playing.activeSegmentId
      if (segment == null || (unit is TtsUnit.Chapter && segment < 0)) {
        handledJumps = ttsJumpRequests
        continue
      }
      val (segmentTop, segmentBottom) = if (unit is TtsUnit.Chapter) {
        positionedVerseRoots["${unit.storyId}/$segment"]
          ?.takeIf { it.generation == viewportMeasurementEpoch }
          ?.let { it.rootY to it.rootBottomY }
      } else {
        introParagraphRoots[segment]
      } ?: continue
      val height = viewportHeightPx.toFloat()
      val inView = segmentTop - viewportTopY
      // Keep the verse above the floating player bar, even on a short
      // landscape viewport where 70% of the height reaches under it.
      val barTop = height - ttsBarReservePx
      val lowestTop = minOf(height * 0.70f, barTop)
      // A long verse can start in view and end under the bar. Bring it up when
      // it fits between the 22% mark and the bar; a taller one would re-trigger.
      val verseHeight = segmentBottom - segmentTop
      val endsUnderBar = verseHeight <= barTop - height * 0.22f &&
        segmentBottom - viewportTopY > barTop
      if (inView < height * 0.12f || inView > lowestTop || endsUnderBar) {
        runCatching { listState.animateScrollBy(inView - height * 0.22f) }
      }
      handledJumps = ttsJumpRequests
    }
  }

  LaunchedEffect(
    initialTargetIdentity,
    keepLoadedLinkedVerse,
    storyIndex,
    book
  ) {
    if (
      consumedInitialTargetIdentity != initialTargetIdentity &&
      !resolvedStoryId.isNullOrBlank() &&
      book != null
    ) {
      consumedInitialTargetIdentity = initialTargetIdentity
      cancelViewportRestoreForNavigation()
      if (resolvedStoryId !in expandedStoryIds) {
        expandedStoryIds = expandedStoryIds + resolvedStoryId
      }
      val storyIdx = storyIndex[resolvedStoryId]
      val restore = initialScrollRestore
      if (restore != null) {
        // Back-pop: land where the reader was, not at chapter top.
        listState.scrollToItem(restore.first, restore.second)
      } else if (initialVerse != null && keepLoadedLinkedVerse) {
        val story = book.stories.find { it.id == resolvedStoryId }
        if (story != null) {
          val end = initialVerseEnd?.coerceAtLeast(initialVerse) ?: initialVerse
          val bullets = findBulletsForVerseRange(story.summaryBullets, initialVerse, end, story.id, bookId)
          if (bullets.isNotEmpty()) {
            goldFadeStoryId = resolvedStoryId
            goldFadeBulletIdxs = bullets
            val firstBullet = bullets.min()
            val approxOffset = firstBullet * 200 + 150
            if (storyIdx != null) listState.scrollToItem(storyIdx, approxOffset)
          } else if (storyIdx != null) {
            listState.scrollToItem(storyIdx)
          }
        } else if (storyIdx != null) {
          listState.scrollToItem(storyIdx)
        }
      } else if (storyIdx != null) {
        val story = book.stories.find { it.id == resolvedStoryId }
        if (keepLoadedLinkedVerse && story != null && story.summaryBullets.isNotEmpty()) {
          goldFadeStoryId = resolvedStoryId
          goldFadeBulletIdxs = setOf(0)
        }
        listState.scrollToItem(storyIdx)
      }
    }
  }

  // Auto-clear gold fade state slightly after the fade animation completes so
  // the bullet isn't "stuck" as a highlight target and can be re-triggered later.
  LaunchedEffect(goldFadeStoryId, goldFadeBulletIdxs) {
    if (goldFadeStoryId != null && goldFadeBulletIdxs.isNotEmpty()) {
      delay(8000.milliseconds)
      goldFadeStoryId = null
      goldFadeBulletIdxs = emptySet()
    }
  }

  // The restored list position is the authority for reading progress. Keeping
  // this in one writer avoids clearing lastReadStoryId during rotation before
  // the list observer has emitted its restored chapter.
  LaunchedEffect(book, listState, effectiveLanguage, activeEditionId) {
    if (book == null) return@LaunchedEffect
    val titlesMap = ContentRepo.listBooksLocalized(ctx, col, prefs.appLanguage).toMap()
    val title = titlesMap[bookId] ?: book.title
    val introOffset = if (book.intro.isNotBlank()) 1 else 0
    snapshotFlow { readerVisibleItemIndex }
      .distinctUntilChanged()
      .collectLatest { idx ->
        if (viewportRestoringRequestId != null) return@collectLatest
        delay(500.milliseconds)
        if (viewportRestoringRequestId != null) return@collectLatest
        val storyId = book.stories.getOrNull(idx - introOffset)?.id
        repo.setLastRead(col, bookId, title, storyId, effectiveLanguage, activeEditionId)
      }
  }

  // Bookmarks & saved verses
  val bookmarks by repo.bookmarksFlow.collectAsState(initial = emptyList())
  val savedVerses by repo.savedVersesFlow.collectAsState(initial = emptyList())
  val labels by repo.labelsFlow.collectAsState(initial = emptyList())
  val bookmarkedStoryIds = remember(bookmarks, col, bookId, effectiveLanguage) {
    bookmarks
      .filter { it.collection == col && it.bookId == bookId }
      .flatMap { bookmark ->
        val sourceLanguage = bookmark.sourceLanguage?.let(LocaleUtils::effectiveAssetTag)
        when (sourceLanguage) {
          null -> canonicalStoryIdsToNative(bookmark.storyId, effectiveLanguage)
          effectiveLanguage -> listOf(bookmark.storyId)
          else -> emptyList()
        }
      }
      .toSet()
  }
  // Saved verses use chapter/verse anchors when available. Two editions can
  // assign different bullet indexes when one includes a verse that the other
  // places in a footnote, so bulletIndex alone is not a stable identity.
  val savedVerseRecords = remember(savedVerses, col, bookId, book, effectiveLanguage, activeEditionId) {
    if (book == null) emptyMap()
    else mapSavedVersesToCurrentBook(book, savedVerses, col, bookId, effectiveLanguage, activeEditionId)
  }
  val savedVerseMap = remember(savedVerseRecords) {
    savedVerseRecords.mapValues { (_, byIndex) ->
      byIndex.mapValues { (_, saved) -> saved.highlightColor }
    }
  }

  var showChapters by rememberSaveable { mutableStateOf(false) }
  var showAppearance by rememberSaveable { mutableStateOf(false) }
  val visibleStoryIndex by remember(book, listState) {
    derivedStateOf {
      (readerVisibleItemIndex - if (book?.intro?.isNotBlank() == true) 1 else 0)
        .coerceAtMost(book?.stories?.lastIndex ?: -1)
    }
  }
  val currentStory = book?.stories?.getOrNull(visibleStoryIndex)
  val currentChapter = index?.byChapter?.entries?.firstOrNull { it.value == currentStory?.id }?.key
  val readerBarScroll = TopAppBarDefaults.enterAlwaysScrollBehavior()
  LaunchedEffect(readerLayoutKey) {
    if (layoutKeyChanged) requestViewportRestore()
    lastReaderLayoutKey = readerLayoutKey
  }
  LaunchedEffect(readerAnchorScope) {
    // A new localized edition owns a new callback collection even when its
    // visible text happens to match the prior edition byte-for-byte.
    viewportMeasurementEpoch += 1
    positionedVerseRoots.clear()
  }
  var hasObservedReaderPosition by remember(readerAnchorScope) { mutableStateOf(false) }
  LaunchedEffect(listState, readerAnchorScope) {
    snapshotFlow { listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset }
      .collect {
        // Preserve the saved semantic anchor through the first restored-state
        // emission. Later position changes begin a fresh viewport measurement.
        if (hasObservedReaderPosition && viewportRestoringRequestId == null) {
          viewportMeasurementEpoch += 1
          positionedVerseRoots.clear()
        }
        hasObservedReaderPosition = true
      }
  }
  LaunchedEffect(listState, readerAnchorScope) {
    snapshotFlow {
      ReaderViewportLayoutSnapshot(
        epoch = viewportMeasurementEpoch,
        measurements = positionedVerseRoots.toMap(),
        firstVisibleItemIndex = listState.firstVisibleItemIndex,
        firstVisibleItemScrollOffset = listState.firstVisibleItemScrollOffset,
        scrolling = listState.isScrollInProgress,
        restoringRequestId = viewportRestoringRequestId,
        restorePending = viewportRestorePending,
        viewportTopY = viewportTopY,
        viewportHeightPx = viewportHeightPx
      )
    }.collectLatest { observed ->
      if (
        observed.scrolling ||
        observed.restoringRequestId != null ||
        observed.restorePending ||
        observed.viewportHeightPx <= 0 ||
        observed.measurements.values.none { it.generation == observed.epoch }
      ) {
        return@collectLatest
      }

      // Position callbacks from each scripture block can land in adjacent
      // frames. collectLatest restarts this gate for every callback, so only a
      // settled current-generation collection may replace or clear the anchor.
      withFrameNanos { }
      withFrameNanos { }
      if (
        viewportMeasurementEpoch != observed.epoch ||
        listState.isScrollInProgress ||
        viewportRestoringRequestId != null ||
        viewportRestorePending ||
        listState.firstVisibleItemIndex != observed.firstVisibleItemIndex ||
        listState.firstVisibleItemScrollOffset != observed.firstVisibleItemScrollOffset ||
        viewportTopY != observed.viewportTopY ||
        viewportHeightPx != observed.viewportHeightPx ||
        positionedVerseRoots.toMap() != observed.measurements
      ) {
        return@collectLatest
      }
      refreshViewportAnchorFromMeasurements(observed.epoch)
    }
  }
  LaunchedEffect(
    viewportRestoreRequestId,
    viewportRestorePending,
    viewportAnchorStoryId,
    viewportAnchorBullet,
    lastReaderWidth,
    viewportTopY,
    viewportHeightPx,
    book
  ) {
    val storyId = viewportAnchorStoryId ?: return@LaunchedEffect
    if (!viewportRestorePending || viewportHeightPx <= 0 || book == null) return@LaunchedEffect
    val item = storyIndex[storyId] ?: run { viewportRestorePending = false; return@LaunchedEffect }
    val requestId = viewportRestoreRequestId
    val key = "$storyId/$viewportAnchorBullet"
    viewportRestoringRequestId = requestId
    var restored = false
    var completed = false
    try {
      // Establish a deterministic item origin before accepting coordinates for
      // this transaction. If the generation advances first, a callback can
      // publish the pre-rotation position under the new generation while
      // scrollToItem is still moving the chapter.
      listState.scrollToItem(item)
      positionedVerseRoots.clear()
      val measurementEpoch = viewportMeasurementEpoch + 1
      viewportMeasurementEpoch = measurementEpoch
      val measurement = withTimeoutOrNull(2_000.milliseconds) {
        snapshotFlow { positionedVerseRoots[key] }
          .first { it?.generation == measurementEpoch }
      }
      if (measurement != null && viewportRestoreRequestId == requestId && viewportRestorePending) {
        val requestedDelta = readerViewportScrollDelta(
          measurementRootY = measurement.rootY,
          viewportTopY = viewportTopY,
          savedViewportOffset = viewportAnchorOffset
        )
        listState.scrollBy(requestedDelta)
        restored = true
      }
      // On timeout, remain at the semantic chapter start. A raw item offset
      // saved at another width is not a valid fallback: applying it after
      // reflow can place the pixels in the next chapter while LazyList still
      // reports the prior item as first visible.
      completed = true
    } finally {
      // A LaunchedEffect key change cancels the old transaction. Keep the
      // request pending in that case so the replacement effect can finish it.
      if (completed && viewportRestoreRequestId == requestId) {
        viewportRestorePending = false
        if (restored) viewportHasVisibleVerse = true
      }
      if (viewportRestoringRequestId == requestId) {
        viewportRestoringRequestId = null
      }
    }
  }
  fun openReaderStory(sid: String, verse: Int? = null) {
    val story = book?.stories?.firstOrNull { it.id == sid } ?: return
    cancelViewportRestoreForNavigation()
    expandedStoryIds = expandedStoryIds + sid
    val targets = verse?.let { findBulletsForVerseRange(story.summaryBullets, it, it, story.id, bookId) }.orEmpty()
    goldFadeStoryId = sid.takeIf { targets.isNotEmpty() }
    goldFadeBulletIdxs = targets
    showChapters = false
    storyIndex[sid]?.let { item ->
      scope.launch { listState.scrollToItem(item, (targets.minOrNull()?.times(200)?.plus(150)) ?: 0) }
    }
  }
  if (showAppearance) {
    ReaderAppearanceSheet(prefs = prefs, repo = repo, onDismiss = { showAppearance = false })
  }
  if (showChapters && book != null) {
    ReaderChapterSheet(book = book, appLanguage = effectiveLanguage,
      selectedEdition = prefs.internalBibleVersion, currentStoryId = currentStory?.id,
      onDismiss = { showChapters = false },
      onChooseBook = { showChapters = false; onChooseBook() },
      onChooseEdition = choose@{ editionId ->
        if (editionId == BibleEditions.effective(effectiveLanguage, prefs.internalBibleVersion)) return@choose
        val targetBook = ContentRepo.loadBookWithEdition(ctx, col, bookId, effectiveLanguage, editionId)
          ?: return@choose
        val sourceStoryId = viewportAnchorStoryId.takeIf { viewportHasVisibleVerse } ?: currentStory?.id
        val sourceStory = book.stories.firstOrNull { it.id == sourceStoryId }
        val sourceAnchor = sourceStory?.let { story ->
          story.summaryBullets.getOrNull(viewportAnchorBullet)
            ?.takeIf { viewportHasVisibleVerse }
            ?.let { parseTrailingVerseAnchor(it, story.id, bookId)?.anchor }
        }
        val position = readerPositionForEdition(
          book = targetBook.book,
          storedStoryId = sourceStoryId,
          sourceLanguage = effectiveLanguage,
          targetLanguage = effectiveLanguage,
          sourceEdition = activeEditionId,
          targetEdition = targetBook.effectiveEdition,
          sourceAnchor = sourceAnchor,
          resolveAnchor = { anchor ->
            EditionReferenceMaps.resolve(ctx, effectiveLanguage, bookId, activeEditionId,
              targetBook.effectiveEdition, anchor)
          }
        )
        // A reused reader entry must not keep speaking or selecting the old text.
        AppTts.stopIfOwnedBy(ctx, ttsScope)
        selectedBullets = emptySet()
        showChapters = false
        cancelViewportRestoreForNavigation()
        onChangeBibleVersion(editionId, position.storyId, position.verse, position.verseEnd)
      },
      onIntro = {
        showChapters = false
        cancelViewportRestoreForNavigation()
        scope.launch { listState.scrollToItem(0) }
      },
      onOpenStory = { sid, verse -> openReaderStory(sid, verse) })
  }

  // Player bar: shown while this reader owns playback, hidden while verses are
  // selected (the selection action bar owns the bottom then).
  val ktBarLabel = stringResource(Res.string.key_takeaway)
  val crBarLabel = stringResource(Res.string.cross_references)
  val mvBarLabel = stringResource(Res.string.manuscript_variants_header)
  val tnBarLabel = stringResource(Res.string.translation_notes)
  val introBarLabel = stringResource(Res.string.intro_section_header)
  val ttsBarNow: TtsBarState? = ownedTts?.let { playback ->
    val playing = playback.status == TtsStatus.Playing
    val canPrevious = ttsSkipFrom(playback, forward = false) != TtsSkip.None
    val canNext = ttsSkipFrom(playback, forward = true) != TtsSkip.None
    when (val unit = playback.owner.unit) {
      is TtsUnit.Chapter -> book?.stories?.firstOrNull { it.id == unit.storyId }?.let { story ->
        // "1:3" style tail of the verse being read; numerals read the same in
        // every supported language, so no new string is needed.
        val verseTail = playback.activeSegmentId?.takeIf { it >= 0 }
          ?.let { story.summaryBullets.getOrNull(it) }
          ?.let { parseTrailingVerseAnchor(it, story.id, bookId)?.anchor }
          ?.let(::readerNativeReferenceTail)
        TtsBarState(story.title, verseTail, playing, canPrevious, canNext)
      }
      is TtsUnit.Section -> book?.stories?.firstOrNull { it.id == unit.storyId }?.let { story ->
        val label = when (unit.kind) {
          "key_takeaway" -> ktBarLabel
          "cross_refs" -> crBarLabel
          "manuscript_variants" -> mvBarLabel
          "translation_notes" -> tnBarLabel
          else -> null
        }
        if (label != null) TtsBarState(label, story.title, playing, canPrevious, canNext)
        else TtsBarState(story.title, null, playing, canPrevious, canNext)
      }
      TtsUnit.Intro -> book?.let { TtsBarState(it.title, introBarLabel, playing, canPrevious, canNext) }
      TtsUnit.Votd -> null
    }
  }
  val ttsBarVisible = ttsBarNow != null && selectedBullets.isEmpty()
  // The last content shown, so the bar keeps its text while it slides away.
  var ttsBarShown by remember { mutableStateOf<TtsBarState?>(null) }
  SideEffect { if (ttsBarNow != null) ttsBarShown = ttsBarNow }

  Scaffold(
    modifier = Modifier.nestedScroll(readerBarScroll.nestedScrollConnection),
    // Snackbars rise above the floating player bar instead of covering it.
    snackbarHost = {
      SnackbarHost(
        snackbarHostState,
        Modifier.padding(bottom = if (ttsBarVisible) TTS_BAR_HEIGHT + TTS_BAR_SCREEN_OFFSET else 0.dp)
      )
    },
    bottomBar = {
      if (book != null && selectedBullets.isEmpty()) {
        Surface(color = MaterialTheme.colorScheme.surfaceContainer, tonalElevation = 2.dp) {
          Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(enabled = visibleStoryIndex > 0 || (previousBook != null && onNavigateToBook != null), onClick = {
              if (visibleStoryIndex > 0) {
                book.stories.getOrNull(visibleStoryIndex - 1)?.let { openReaderStory(it.id) }
              } else {
                previousBook?.let { onNavigateToBook?.invoke(it.collection, it.bookId, false, true) }
              }
            }) {
              Icon(Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(
                  if (visibleStoryIndex > 0) Res.string.ui_previous_chapter
                  else Res.string.ui_previous_book
                ))
            }
            TextButton(onClick = { showChapters = true }, modifier = Modifier.weight(1f)) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(currentStory?.title ?: stringResource(Res.string.intro_section_header),
                  maxLines = 2, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                if (currentChapter != null) Text(
                  stringResource(Res.string.ui_chapter_position, currentChapter, index.byChapter.size),
                  style = MaterialTheme.typography.labelSmall)
              }
            }
            IconButton(enabled = visibleStoryIndex < book.stories.lastIndex || (nextBook != null && onNavigateToBook != null), onClick = {
              if (visibleStoryIndex < book.stories.lastIndex) {
                book.stories.getOrNull((visibleStoryIndex + 1).coerceAtLeast(0))?.let { openReaderStory(it.id) }
              } else {
                nextBook?.let { onNavigateToBook?.invoke(it.collection, it.bookId, false, false) }
              }
            }) {
              Icon(Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = stringResource(
                  if (visibleStoryIndex < book.stories.lastIndex) Res.string.ui_next_chapter
                  else Res.string.ui_next_book
                ))
            }
          }
        }
      }
    },
    topBar = {
      CenterAlignedTopAppBar(
        scrollBehavior = readerBarScroll,
        title = {
          val titlesMap = remember(col, prefs.appLanguage) {
            ContentRepo.listBooksLocalized(ctx, col, prefs.appLanguage).toMap()
          }
          val titleText = titlesMap[bookId] ?: book?.title
            ?: stringResource(Res.string.books_heading_generic)

          val canToggle = book != null && index != null
          val pickerLabel = stringResource(Res.string.ui_chapters)

          val pulse = remember { Animatable(1f) }
          var didPulse by remember { mutableStateOf(false) }

          LaunchedEffect(canToggle) {
            if (!canToggle) return@LaunchedEffect
            repeat(2) {
              pulse.animateTo(0.6f, animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing))
              pulse.animateTo(1f,  animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing))
            }
            didPulse = true
          }

          val caretRotation = if (showChapters) 180f else 0f

          Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
          ) {
            Row(
              Modifier
                .clip(RoundedCornerShape(16.dp))
                .clickable(enabled = canToggle, role = Role.Button, onClickLabel = pickerLabel) {
                  showChapters = !showChapters
                }
                .padding(horizontal = 12.dp, vertical = 6.dp)
                .alpha(if (didPulse) 1f else pulse.value),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column(Modifier.weight(1f, fill = false)) {
                Text(
                  titleText,
                  style = MaterialTheme.typography.titleMedium,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                if (loadedBook != null && col in setOf("old_testament", "new_testament", "deuterocanonical")) {
                  // A source-reference link can deliberately open a different
                  // edition from the saved preference. Identify the actual text.
                  val editionLabel = if (swahiliDcStudyTranslation)
                    stringResource(Res.string.swahili_dc_study_translation)
                  else bibleEditionLabel(effectiveLanguage, activeEditionId)
                  Text(
                    editionLabel,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
              }
              Icon(
                imageVector = Icons.Filled.ExpandMore,
                contentDescription = null,
                modifier = Modifier
                  .padding(start = 4.dp)
                  .rotate(caretRotation)
              )
            }
          }
        },
        actions = {
          val appearanceLabel = stringResource(Res.string.ui_reading_appearance)
          TextButton(onClick = { showAppearance = true },
            modifier = Modifier.semantics { contentDescription = appearanceLabel }) {
            Text("Aa", style = MaterialTheme.typography.titleMedium)
          }
        },
        navigationIcon = {
          IconButton(onClick = {
            if (selectedBullets.isNotEmpty()) {
              selectedBullets = emptySet()
            } else {
              AppTts.stopIfOwnedBy(ctx, ttsScope)
              onBack()
            }
          }) {
            Icon(
              if (selectedBullets.isNotEmpty()) Icons.Filled.Close
              else Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = stringResource(Res.string.back)
            )
          }
        }
      )
    }
  ) { pad ->
    when {
      book == null -> {
        // Friendly empty state
        Column(
          Modifier.padding(pad).fillMaxSize().padding(24.dp),
          verticalArrangement = Arrangement.Center,
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Icon(
            Icons.AutoMirrored.Filled.MenuBook,
            contentDescription = null,
            modifier = Modifier.size(48.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
          )
          Spacer(Modifier.height(16.dp))
          Text(
            stringResource(Res.string.no_books_found),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
      else -> {
        val effLang = LocaleUtils.effectiveAssetTag(prefs.appLanguage)
        // Only matters when a tap leaves the app for bible.com or BibleGateway,
        // where the selected translation may not carry the deuterocanon. The
        // internal reader serves the bundled text, so there is nothing to swap.
        val dcReference = remember(bookId) { Linker.referenceForDeuterocanonBook(bookId) }
        val needsDcWarning = col == "deuterocanonical" &&
                prefs.readerMode != "internal" &&
                dcReference != null &&
                !Linker.supportsDc(
                  prefs.readerMode,
                  prefs.translation,
                  effLang,
                  dcReference
                )
        val dcCandidates = remember(prefs.readerMode, effLang, dcReference) {
          dcReference?.let { Linker.dcCandidates(prefs.readerMode, effLang, it) }.orEmpty()
        }
        var dcBannerDismissed by remember(col, bookId) { mutableStateOf(false) }

        Box(Modifier.padding(pad)) {
          Column(Modifier.fillMaxSize()) {
            if (needsDcWarning && !dcBannerDismissed && dcCandidates.isNotEmpty()) {
              DcBookBanner(
                current = prefs.translation,
                candidates = dcCandidates,
                onPick = { v ->
                  dcBannerDismissed = true
                  scope.launch { repo.setVersion(v) }
                },
                onDismiss = { dcBannerDismissed = true }
              )
            }

            if (loadedBook.coverage == EditionCoverage.FALLBACK || linkedEditionUnavailable) {
              Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
              ) {
                Text(
                  text = stringResource(
                    if (swahiliDcStudyTranslation && loadedBook.coverage == EditionCoverage.FALLBACK)
                      Res.string.swahili_dc_edition_fallback else Res.string.edition_fallback
                  ),
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                )
              }
            }

            LazyColumn(
              state = listState,
              contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 16.dp,
                bottom = when {
                  selectedBullets.isNotEmpty() -> 80.dp
                  // The last verse can scroll clear of the floating player bar.
                  ttsBarVisible -> TTS_BAR_HEIGHT + TTS_BAR_SCREEN_OFFSET * 2
                  else -> 16.dp
                }
              ),
              verticalArrangement = Arrangement.spacedBy(24.dp),
              modifier = Modifier
                .weight(1f)
                .widthIn(max = 880.dp)
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally)
                // Parent size dispatches before child placement. Freeze anchor
                // capture here so reflowed verse callbacks cannot replace the
                // semantic position saved under the previous width.
                .onSizeChanged { size ->
                  val width = size.width
                  if (lastReaderWidth != 0 && lastReaderWidth != width) {
                    requestViewportRestore()
                  }
                  lastReaderWidth = width
                }
                .onGloballyPositioned { coords ->
                  viewportTopY = coords.positionInRoot().y
                  viewportHeightPx = coords.size.height
                }
            ) {
              if (book.intro.isNotBlank()) {
                item("intro") {
                  IntroCard(
                    bookTitle = book.title,
                    intro = book.intro,
                    collection = col,
                    prefs = prefs,
                    ttsStatus = introTtsStatus,
                    ttsActiveParagraph = ownedTts
                      ?.takeIf { it.owner.unit == TtsUnit.Intro }?.activeSegmentId,
                    onParagraphPositioned = { index, top, bottom ->
                      introParagraphRoots[index] = top to bottom
                    },
                    onPlayPauseTts = {
                      toggleTts(TtsUnit.Intro) { startIntroTts() }
                    },
                    onStopTts = { stopTts(TtsUnit.Intro) }
                  )
                }
              }
              items(items = book.stories, key = { it.id }) { story ->
                val storySelected = remember(selectedBullets, story.id) {
                  selectedBullets.filter { it.first == story.id }.map { it.second }.toSet()
                }
                val chapterUnit = TtsUnit.Chapter(story.id)
                val storyTts = ownedTts?.takeIf { it.owner.unit == chapterUnit }
                val verseLbl = stringResource(Res.string.verse_label)
                StoryCard(
                  col = col,
                  bookId = bookId,
                  listState = listState,
                  viewportTopY = viewportTopY,
                  viewportHeightPx = viewportHeightPx,
                  measurementEpoch = viewportMeasurementEpoch,
                  onVersePositioned = { storyId, bulletIndex, _, rootY, rootBottomY, epoch ->
                    val layoutInfo = listState.layoutInfo
                    val visibleItems = layoutInfo.visibleItemsInfo.map { item ->
                      ReaderVisibleItemMeasurement(item.index, item.offset, item.size)
                    }
                    val storyItemIndex = storyIndex[storyId]
                    if (
                      storyItemIndex != null &&
                      isReaderItemVisible(
                        itemIndex = storyItemIndex,
                        items = visibleItems,
                        viewportStartOffset = maxOf(0, layoutInfo.viewportStartOffset),
                        viewportEndOffset = layoutInfo.viewportEndOffset
                      )
                    ) {
                      positionedVerseRoots["$storyId/$bulletIndex"] = ReaderViewportMeasurement(
                        rootY = rootY,
                        rootBottomY = rootBottomY,
                        generation = epoch
                      )
                    }
                  },
                  story = story,
                  prefs = prefs.copy(internalBibleVersion = activeEditionId),
                  isTtsPlaying = storyTts?.status == TtsStatus.Playing,
                  isTtsPaused = storyTts?.status == TtsStatus.Paused,
                  ttsActiveBulletIdx = storyTts?.activeSegmentId?.takeIf { it >= 0 },
                  onPlayTts = { toggleTts(chapterUnit) { startChapterTts(story.id) } },
                  onStopTts = { stopTts(chapterUnit) },
                  selectedBullets = storySelected,
                  onToggleBullet = { idx ->
                    doHaptic()
                    val key = story.id to idx
                    selectedBullets = if (key in selectedBullets) selectedBullets - key
                    else selectedBullets + key
                  },
                  isBookmarked = story.id in bookmarkedStoryIds,
                  isExpanded = story.id in expandedStoryIds,
                  onToggleExpand = {
                    val newExpanded = if (story.id in expandedStoryIds)
                      expandedStoryIds - story.id else expandedStoryIds + story.id
                    expandedStoryIds = newExpanded
                    scope.launch {
                      val allIds = book.stories.map { it.id }.toSet()
                      val collapsed = allIds - newExpanded
                      val root = runCatching {
                        Json.parseToJsonElement(prefs.collapsedStoriesJson).jsonObject.toMutableMap()
                      }.getOrDefault(mutableMapOf())
                      // Keep an explicit empty array so an old unscoped value
                      // cannot reappear when every chapter is expanded.
                      root[bookKey] = JsonArray(collapsed.map { JsonPrimitive(it) })
                      repo.setCollapsedStories(JsonObject(root).toString())
                    }
                  },
                  onToggleBookmark = {
                    doHaptic()
                    scope.launch {
                      if (story.id in bookmarkedStoryIds) {
                        val prior = bookmarks.filter {
                          if (it.collection != col || it.bookId != bookId) return@filter false
                          val sourceLanguage = it.sourceLanguage?.let(LocaleUtils::effectiveAssetTag)
                          when (sourceLanguage) {
                            null ->
                              story.id in canonicalStoryIdsToNative(it.storyId, effectiveLanguage)
                            effectiveLanguage -> it.storyId == story.id
                            else -> false
                          }
                        }
                        prior.forEach {
                          repo.removeBookmark(it.collection, it.bookId, it.storyId, it.sourceLanguage)
                        }
                        if (prior.isNotEmpty()) {
                          scope.launch {
                            showUndo(bookmarkRemovedMsg, undoActionLabel) {
                              prior.forEach { repo.addBookmark(it) }
                            }
                          }
                        }
                      } else {
                        repo.addBookmark(Bookmark(
                          collection = col,
                          bookId = bookId,
                          bookTitle = book.title,
                          storyId = story.id,
                          storyTitle = story.title,
                          snippet = story.summaryBullets.firstOrNull()
                            ?.let(::stripScriptureInlineTags)
                            ?.take(80) ?: "",
                          timestamp = currentTimeMillis(),
                          sourceLanguage = effectiveLanguage
                        ))
                      }
                    }
                  },
                  savedVerseColors = savedVerseMap[story.id] ?: emptyMap(),
                  goldFadeBulletIdxs = if (goldFadeStoryId == story.id) goldFadeBulletIdxs else emptySet(),
                  showKeyTakeaway = sectionOverrides["${story.id}:key_takeaway"] ?: prefs.expandNotesDefault,
                  showCrossRefs = sectionOverrides["${story.id}:cross_refs"] ?: prefs.expandNotesDefault,
                  showManuscriptVariants = sectionOverrides["${story.id}:manuscript_variants"] ?: prefs.expandNotesDefault,
                  showTranslationNotes = sectionOverrides["${story.id}:translation_notes"] ?: prefs.expandNotesDefault,
                  onToggleKeyTakeaway = {
                    val k = "${story.id}:key_takeaway"
                    sectionOverrides[k] = !(sectionOverrides[k] ?: prefs.expandNotesDefault)
                  },
                  onToggleCrossRefs = {
                    val k = "${story.id}:cross_refs"
                    sectionOverrides[k] = !(sectionOverrides[k] ?: prefs.expandNotesDefault)
                  },
                  onToggleManuscriptVariants = {
                    val k = "${story.id}:manuscript_variants"
                    sectionOverrides[k] = !(sectionOverrides[k] ?: prefs.expandNotesDefault)
                  },
                  onToggleTranslationNotes = {
                    val k = "${story.id}:translation_notes"
                    sectionOverrides[k] = !(sectionOverrides[k] ?: prefs.expandNotesDefault)
                  },
                  onCopyBullet = { idx ->
                    doHaptic()
                    scope.launch {
                      val content = withContext(Dispatchers.Default) {
                        buildReaderShareText(
                          ctx, col, book, setOf(story.id to idx), prefs, activeEditionId,
                          bookId = bookId
                        )
                      }
                      platformCopyToClipboard(ctx, content.primaryRef?.let { ScriptureRefs.localizeRef(it) } ?: verseLbl, content.text)
                    }
                  },
                  activeSectionTts = sectionTtsUnit?.takeIf { it.storyId == story.id }?.kind,
                  sectionTtsPaused = ownedTts?.status == TtsStatus.Paused,
                  onPlaySectionTts = { kind ->
                    toggleTts(TtsUnit.Section(story.id, kind)) { startSectionTts(story, kind) }
                  },
                  onStopSectionTts = { kind -> stopTts(TtsUnit.Section(story.id, kind)) }
                )
              }

              if (nextBook != null && onNavigateToBook != null) {
                item(key = "next_book") {
                  FilledTonalButton(
                    onClick = { onNavigateToBook(nextBook.collection, nextBook.bookId, false, false) },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                  ) {
                    Text(stringResource(Res.string.continue_to_book, nextBook.title))
                  }
                }
              }
            }
          }

          // Floating player bar: bottom center, 16dp above the chapter bar and
          // from each side, like Material 3's floating toolbar.
          AnimatedVisibility(
            visible = ttsBarVisible,
            modifier = Modifier
              .align(Alignment.BottomCenter)
              .padding(
                start = TTS_BAR_SCREEN_OFFSET,
                end = TTS_BAR_SCREEN_OFFSET,
                bottom = TTS_BAR_SCREEN_OFFSET
              ),
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut()
          ) {
            val barState = ttsBarNow ?: ttsBarShown
            if (barState != null) {
              TtsPlayerBar(
                state = barState,
                onPlayPause = {
                  when (AppTts.playback?.takeIf { it.owner.scope == ttsScope }?.status) {
                    TtsStatus.Playing -> AppTts.pause(ctx)
                    TtsStatus.Paused -> AppTts.resume(ctx)
                    null -> Unit
                  }
                },
                onStop = { AppTts.stopIfOwnedBy(ctx, ttsScope) },
                onPrevious = { skipTts(forward = false) },
                onNext = { skipTts(forward = true) },
                onOpen = {
                  val unit = AppTts.playback?.takeIf { it.owner.scope == ttsScope }?.owner?.unit
                  cancelViewportRestoreForNavigation()
                  when (unit) {
                    // The follow loop scrolls to the verse, even while paused.
                    is TtsUnit.Chapter -> ttsJumpRequests += 1
                    is TtsUnit.Section -> storyIndex[unit.storyId]?.let { item ->
                      scope.launch { listState.animateScrollToItem(item) }
                    }
                    TtsUnit.Intro -> ttsJumpRequests += 1
                    else -> Unit
                  }
                }
              )
            }
          }

          // Bottom action bar for selected verses
          AnimatedVisibility(
            visible = selectedBullets.isNotEmpty(),
            modifier = Modifier.align(Alignment.BottomCenter)
          ) {
            val versesLbl = stringResource(Res.string.verses_label)
            var showColors by remember { mutableStateOf(false) }
            var showLabelPicker by remember { mutableStateOf(false) }
            Surface(
              tonalElevation = 8.dp,
              shadowElevation = 8.dp,
              shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
            ) {
              Column(Modifier.fillMaxWidth().padding(8.dp)) {
                Row(
                  Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceEvenly,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  // Copy
                  IconButton(onClick = {
                    doHaptic()
                    val selection = selectedBullets
                    scope.launch {
                      val content = withContext(Dispatchers.Default) {
                        buildReaderShareText(
                          ctx, col, book, selection, prefs, activeEditionId, bookId = bookId
                        )
                      }
                      platformCopyToClipboard(ctx, content.primaryRef?.let { ScriptureRefs.localizeRef(it) } ?: versesLbl, content.text)
                      selectedBullets = selectedBullets - selection
                    }
                  }) {
                    Icon(Icons.Filled.ContentCopy, contentDescription = stringResource(Res.string.cd_copy))
                  }
                  // Share
                  IconButton(onClick = {
                    doHaptic()
                    val selection = selectedBullets
                    scope.launch {
                      val content = withContext(Dispatchers.Default) {
                        buildReaderShareText(
                          ctx, col, book, selection, prefs, activeEditionId, bookId = bookId
                        )
                      }
                      platformShareText(ctx, content.primaryRef?.let { ScriptureRefs.localizeRef(it) } ?: versesLbl, content.text)
                      selectedBullets = selectedBullets - selection
                    }
                  }) {
                    Icon(Icons.Filled.Share, contentDescription = stringResource(Res.string.share))
                  }
                  // Save: toggles saved state. If all selected verses are already saved,
                  // unsave them all. Otherwise save any that aren't saved (no color change).
                  val allSelectedSaved = selectedBullets.all { (sid, idx) ->
                    savedVerseMap[sid]?.containsKey(idx) == true
                  }
                  IconButton(onClick = {
                    doHaptic()
                    scope.launch {
                      if (allSelectedSaved) {
                        val prior = selectedBullets.mapNotNull { (sid, idx) ->
                          savedVerseRecords[sid]?.get(idx)
                        }
                        for (saved in prior) {
                          repo.removeSavedVerse(saved)
                        }
                        if (prior.isNotEmpty()) {
                          scope.launch {
                            showUndo(verseRemovedMsg, undoActionLabel) {
                              for (sv in prior) repo.addSavedVerse(sv)
                            }
                          }
                        }
                      } else {
                        val groupIds = computeSaveGroupIds(selectedBullets)
                        for ((sid, idx) in selectedBullets) {
                          if (savedVerseMap[sid]?.containsKey(idx) == true) continue
                          val story = book.stories.find { it.id == sid } ?: continue
                          val bulletText = story.summaryBullets.getOrNull(idx) ?: continue
                          repo.addSavedVerse(
                            makeSavedVerse(
                              collection = col,
                              bookId = bookId,
                              story = story,
                              bulletIndex = idx,
                              bulletText = bulletText,
                              editionId = activeEditionId,
                              sourceLanguage = effectiveLanguage,
                              groupId = groupIds[sid to idx]
                            )
                          )
                        }
                      }
                      selectedBullets = emptySet()
                    }
                  }) {
                    Icon(
                      if (allSelectedSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                      contentDescription = stringResource(Res.string.cd_bookmark),
                      tint = if (allSelectedSaved) MaterialTheme.colorScheme.primary
                             else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                  }
                  // Highlight
                  IconButton(onClick = { showColors = !showColors; showLabelPicker = false }) {
                    Icon(Icons.Filled.FormatColorFill, contentDescription = stringResource(Res.string.cd_highlight))
                  }
                  // Label
                  IconButton(onClick = { showLabelPicker = !showLabelPicker; showColors = false }) {
                    Icon(Icons.Filled.Star, contentDescription = stringResource(Res.string.cd_label))
                  }
                  // Deselect
                  TextButton(onClick = { selectedBullets = emptySet() }) {
                    Text("${selectedBullets.size} \u2715")
                  }
                }
                // Color picker row
                AnimatedVisibility(visible = showColors) {
                  Row(
                    Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                  ) {
                    val highlightOptions = listOf("yellow", "green", "blue", "pink")
                    for (hlKey in highlightOptions) {
                      val color = labelColor(hlKey)
                      Surface(
                        onClick = {
                          doHaptic()
                          scope.launch {
                            val groupIds = computeSaveGroupIds(selectedBullets)
                            for ((sid, idx) in selectedBullets) {
                              val existing = savedVerseRecords[sid]?.get(idx)
                              if (existing != null) {
                                repo.updateVerseHighlight(existing, hlKey)
                              } else {
                                val story = book.stories.find { it.id == sid } ?: continue
                                val bulletText = story.summaryBullets.getOrNull(idx) ?: continue
                                repo.addSavedVerse(
                                  makeSavedVerse(
                                    collection = col,
                                    bookId = bookId,
                                    story = story,
                                    bulletIndex = idx,
                                    bulletText = bulletText,
                                    editionId = activeEditionId,
                                    sourceLanguage = effectiveLanguage,
                                    highlightColor = hlKey,
                                    groupId = groupIds[sid to idx]
                                  )
                                )
                              }
                            }
                            selectedBullets = emptySet()
                            showColors = false
                          }
                        },
                        shape = CircleShape,
                        color = color,
                        modifier = Modifier.size(48.dp)
                      ) {}
                    }
                    // Clear highlight (keeps verse saved; only clears the color)
                    Surface(
                      onClick = {
                        scope.launch {
                          val prior = selectedBullets.mapNotNull { (sid, idx) ->
                            val saved = savedVerseRecords[sid]?.get(idx)
                            val color = saved?.highlightColor
                            if (saved != null && color != null) saved to color else null
                          }
                          for ((sid, idx) in selectedBullets) {
                            val saved = savedVerseRecords[sid]?.get(idx) ?: continue
                            repo.updateVerseHighlight(saved, null)
                          }
                          selectedBullets = emptySet()
                          showColors = false
                          if (prior.isNotEmpty()) {
                            scope.launch {
                              showUndo(highlightClearedMsg, undoActionLabel) {
                                for ((saved, color) in prior) {
                                  repo.updateVerseHighlight(saved, color)
                                }
                              }
                            }
                          }
                        }
                      },
                      shape = CircleShape,
                      color = MaterialTheme.colorScheme.surfaceVariant,
                      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                      modifier = Modifier.size(48.dp)
                    ) {}
                  }
                }
                // Label picker row
                AnimatedVisibility(visible = showLabelPicker) {
                  var newLabelName by remember { mutableStateOf("") }
                  Column(Modifier.fillMaxWidth().padding(top = 4.dp)) {
                    FlowRow(
                      modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                      horizontalArrangement = Arrangement.spacedBy(6.dp),
                      verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                      for (lbl in labels) {
                        val lblColor = labelColor(lbl.color)
                        FilterChip(
                          selected = false,
                          onClick = {
                            doHaptic()
                            scope.launch {
                              val groupIds = computeSaveGroupIds(selectedBullets)
                              for ((sid, idx) in selectedBullets) {
                                val story = book.stories.find { it.id == sid } ?: continue
                                val bulletText = story.summaryBullets.getOrNull(idx) ?: continue
                                val existing = savedVerseRecords[sid]?.get(idx)
                                val saved = existing ?: makeSavedVerse(
                                  collection = col,
                                  bookId = bookId,
                                  story = story,
                                  bulletIndex = idx,
                                  bulletText = bulletText,
                                  editionId = activeEditionId,
                                  sourceLanguage = effectiveLanguage,
                                  groupId = groupIds[sid to idx]
                                ).also { repo.addSavedVerse(it) }
                                repo.addLabelToVerse(saved, lbl.id)
                              }
                              selectedBullets = emptySet()
                              showLabelPicker = false
                            }
                          },
                          label = {
                            Text(lbl.name, style = MaterialTheme.typography.labelSmall)
                          },
                          leadingIcon = {
                            Box(Modifier.size(8.dp).background(lblColor, CircleShape))
                          }
                        )
                      }
                    }
                    Row(
                      Modifier.fillMaxWidth().padding(top = 4.dp, start = 8.dp, end = 8.dp),
                      verticalAlignment = Alignment.CenterVertically
                    ) {
                      OutlinedTextField(
                        value = newLabelName,
                        onValueChange = { newLabelName = it },
                        modifier = Modifier.weight(1f).height(48.dp),
                        placeholder = { Text(stringResource(Res.string.new_label), style = MaterialTheme.typography.labelSmall) },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.labelSmall
                      )
                      Spacer(Modifier.width(8.dp))
                      FilledTonalButton(
                        onClick = {
                          if (newLabelName.isNotBlank()) {
                            scope.launch {
                              val id = newLabelName.lowercase().replace(Regex("[^a-z0-9]"), "_") + "_" + currentTimeMillis()
                              repo.addLabel(Label(id = id, name = newLabelName.trim(), timestamp = currentTimeMillis()))
                              newLabelName = ""
                            }
                          }
                        },
                        enabled = newLabelName.isNotBlank()
                      ) { Text("+") }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun DcBookBanner(
  current: String,
  candidates: List<String>,
  onPick: (String) -> Unit,
  onDismiss: () -> Unit
) {
  var expanded by remember { mutableStateOf(false) }
  Card(
    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.tertiaryContainer,
      contentColor = MaterialTheme.colorScheme.onTertiaryContainer
    )
  ) {
    Column(Modifier.padding(16.dp)) {
      Text(
        stringResource(Res.string.dc_book_banner_title).replace("%1\$s", current),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold
      )
      Spacer(Modifier.height(4.dp))
      Text(
        stringResource(Res.string.dc_book_banner_body),
        style = MaterialTheme.typography.bodyMedium
      )
      Spacer(Modifier.height(12.dp))
      Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(modifier = Modifier.weight(1f)) {
          OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              stringResource(Res.string.dc_banner_pick),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
          DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
          ) {
            candidates.forEach { v ->
              DropdownMenuItem(
                text = { Text(v) },
                onClick = {
                  expanded = false
                  onPick(v)
                }
              )
            }
          }
        }
        TextButton(onClick = onDismiss) {
          Text(stringResource(Res.string.dc_banner_dismiss), maxLines = 1)
        }
      }
    }
  }
}

// -------------------------------------- Book intro -------------------------------------
@Composable
private fun IntroCard(
  bookTitle: String,
  intro: String,
  collection: String,
  prefs: PrefsState,
  ttsStatus: TtsStatus?,
  onPlayPauseTts: () -> Unit,
  onStopTts: () -> Unit,
  // Paragraph index being read aloud; steady gold while set (also when paused).
  ttsActiveParagraph: Int? = null,
  onParagraphPositioned: ((index: Int, rootTop: Float, rootBottom: Float) -> Unit)? = null
) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.surfaceVariant
    )
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          bookTitle,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onSurface,
          modifier = Modifier.weight(1f)
        )
        // Keep controls for an intro already playing if the setting turns off.
        if (prefs.ttsReadIntros || ttsStatus != null) {
          TtsControls(
            playing = ttsStatus == TtsStatus.Playing,
            paused = ttsStatus == TtsStatus.Paused,
            onPlayPause = onPlayPauseTts,
            onStop = onStopTts,
            idleTint = MaterialTheme.colorScheme.onSurfaceVariant,
            activeTint = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
      Text(
        stringResource(Res.string.intro_section_header),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      SelectionContainer {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          // Same split and indices as ttsIntroSegments, so the paragraph being
          // read matches the gold one.
          intro.split("\n\n").forEachIndexed { index, paragraph ->
            if (paragraph.isNotBlank()) {
              val reading = index == ttsActiveParagraph
              ScriptureRefs.ClickableRefsText(
                text = paragraph.trim(),
                collection = collection,
                prefs = prefs,
                textStyle = MaterialTheme.typography.bodyLarge,
                selectionCompatible = true,
                modifier = Modifier
                  .onGloballyPositioned { coords ->
                    val top = coords.positionInRoot().y
                    onParagraphPositioned?.invoke(index, top, top + coords.size.height)
                  }
                  // Drawn just outside the text so the gold never shifts layout.
                  .drawBehind {
                    if (reading) {
                      val padX = 6.dp.toPx()
                      val padY = 3.dp.toPx()
                      drawRoundRect(
                        color = TtsReadingGold.copy(alpha = 0.38f),
                        topLeft = Offset(-padX, -padY),
                        size = Size(size.width + padX * 2, size.height + padY * 2),
                        cornerRadius = CornerRadius(8.dp.toPx())
                      )
                    }
                  }
              )
            }
          }
        }
      }
    }
  }
}

// -------------------------------------- Story cards ------------------------------------
@Composable
internal fun StoryCard(
  col: String,
  bookId: String,
  story: Story,
  prefs: PrefsState,
  modifier: Modifier = Modifier,
  listState: LazyListState? = null,
  viewportTopY: Float = 0f,
  viewportHeightPx: Int = 0,
  isTtsPlaying: Boolean = false,
  isTtsPaused: Boolean = false,
  onPlayTts: (() -> Unit)? = null,
  onStopTts: (() -> Unit)? = null,
  // Bullet index of the verse being read aloud; steady gold while set.
  ttsActiveBulletIdx: Int? = null,
  selectedBullets: Set<Int> = emptySet(),
  onToggleBullet: ((Int) -> Unit)? = null,
  isBookmarked: Boolean = false,
  isExpanded: Boolean = false,
  onToggleExpand: (() -> Unit)? = null,
  onToggleBookmark: (() -> Unit)? = null,
  savedVerseColors: Map<Int, String?> = emptyMap(),
  goldFadeBulletIdxs: Set<Int> = emptySet(),
  showKeyTakeaway: Boolean = false,
  showCrossRefs: Boolean = false,
  showManuscriptVariants: Boolean = false,
  showTranslationNotes: Boolean = false,
  onToggleKeyTakeaway: (() -> Unit)? = null,
  onToggleCrossRefs: (() -> Unit)? = null,
  onToggleManuscriptVariants: (() -> Unit)? = null,
  onToggleTranslationNotes: (() -> Unit)? = null,
  activeSectionTts: String? = null,
  sectionTtsPaused: Boolean = false,
  onPlaySectionTts: ((kind: String) -> Unit)? = null,
  onStopSectionTts: ((kind: String) -> Unit)? = null,
  onCopyBullet: ((Int) -> Unit)? = null,
  measurementEpoch: Int = 0,
  onVersePositioned: ((storyId: String, bulletIndex: Int, anchor: VerseAnchor?, rootY: Float, rootBottomY: Float, epoch: Int) -> Unit)? = null
) {
  val ctx = LocalPlatformContext.current

  val defaultBook: String? = remember(story.refs) {
    story.refs.firstOrNull()?.let { ScriptureRefs.canonBookOfRef(it) }
  }

  val ktLabel = stringResource(Res.string.key_takeaway)
  val crLabel = stringResource(Res.string.cross_references)
  val canonicalShareRef = story.refs.firstOrNull()?.let { ScriptureRefs.canonicalizeRef(it) }
  val shareScope = rememberCoroutineScope()

  val hasCollapsibleContent = story.summaryBullets.isNotEmpty() ||
      story.keyTakeaway.isNotBlank() ||
      story.crossRefs.isNotEmpty() ||
      story.manuscriptVariants.isNotEmpty() ||
      story.translationNotes.isNotEmpty()

  Card(
    modifier = modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    shape = RoundedCornerShape(20.dp),
    border = if (isTtsPlaying || isTtsPaused) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
  ) {
    Column(Modifier.animateContentSize()) {
      // Header: title + bookmark + share
      Row(
        Modifier.padding(start = 16.dp, end = 4.dp, top = 12.dp, bottom = 4.dp),
        verticalAlignment = Alignment.Top
      ) {
        SelectionContainer(Modifier.weight(1f)) {
          Text(
            story.title,
            style = displayTitleTextStyle(prefs, MaterialTheme.typography.headlineSmall)
          )
        }
        if (onToggleBookmark != null) {
          val bmTint = if (isBookmarked) {
            if (col == "old_testament" || col == "pseudepigrapha") MaterialTheme.colorScheme.onSurfaceVariant
            else MaterialTheme.colorScheme.error
          } else MaterialTheme.colorScheme.onSurfaceVariant
          IconButton(onClick = onToggleBookmark) {
            Icon(
              if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
              contentDescription = stringResource(Res.string.cd_toggle_bookmark),
              modifier = Modifier.size(20.dp),
              tint = bmTint
            )
          }
        }
        if (onPlayTts != null) {
          TtsControls(
            playing = isTtsPlaying,
            paused = isTtsPaused,
            onPlayPause = onPlayTts,
            onStop = { onStopTts?.invoke() },
            idleTint = MaterialTheme.colorScheme.onSurfaceVariant,
            activeTint = MaterialTheme.colorScheme.primary,
            iconModifier = Modifier.size(20.dp)
          )
        }
        IconButton(onClick = {
          shareScope.launch {
            val sharePlain = withContext(Dispatchers.Default) {
              val md = buildStoryMarkdown(story, ktLabel, crLabel, prefs, col)
              val plain = markdownToPlainText(md)
              val sourceEdition = BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion)
              val links = canonicalShareRef?.let { ref ->
                readerShareLinks(ctx, ref, bookId, prefs, sourceEdition)
              }.orEmpty()
              if (links.isEmpty()) plain else "$plain\n\n${links.joinToString("\n")}"
            }
            platformShareText(ctx, story.title, sharePlain)
          }
        }) {
          Icon(
            Icons.Filled.Share,
            contentDescription = stringResource(Res.string.share),
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      Column(
        Modifier.padding(horizontal = 16.dp).padding(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        // References - always visible
        if (story.refs.isNotEmpty()) {
          val refsJoined = remember(story.refs) { story.refs.joinToString("\n") }
          SelectionContainer {
            ScriptureRefs.ClickableRefsText(
              text = refsJoined,
              collection = col,
              prefs = prefs,
              referenceEditionId = BibleEditions.effective(prefs.appLanguage, prefs.internalBibleVersion),
              selectionCompatible = true
            )
          }
        }

        // Collapsible content
        if (hasCollapsibleContent) {
          AnimatedVisibility(visible = isExpanded) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              ReaderScripture(
                story = story,
                col = col,
                prefs = prefs,
                defaultBook = defaultBook,
                selectedBullets = selectedBullets,
                savedVerseColors = savedVerseColors,
                goldFadeBulletIdxs = goldFadeBulletIdxs,
                ttsActiveBulletIdx = ttsActiveBulletIdx,
                onToggleBullet = onToggleBullet,
                onCopyBullet = onCopyBullet,
                listState = listState,
                viewportTopY = viewportTopY,
                viewportHeightPx = viewportHeightPx,
                measurementEpoch = measurementEpoch,
                onVersePositioned = { bulletIndex, anchor, rootY, rootBottomY, epoch ->
                  onVersePositioned?.invoke(story.id, bulletIndex, anchor, rootY, rootBottomY, epoch)
                }
              )
              if (story.keyTakeaway.isNotBlank() || story.crossRefs.isNotEmpty() ||
                story.manuscriptVariants.isNotEmpty() || story.translationNotes.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Text(
                  stringResource(Res.string.ui_nav_study),
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }

              // Key takeaway (collapsible + TTS)
              if (story.keyTakeaway.isNotBlank()) {
                HorizontalDivider()
                val ktPlaying = activeSectionTts == "key_takeaway" && !sectionTtsPaused
                val ktPaused = activeSectionTts == "key_takeaway" && sectionTtsPaused
                Row(
                  Modifier.fillMaxWidth().clickable { onToggleKeyTakeaway?.invoke() },
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    stringResource(Res.string.key_takeaway),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                  )
                  if (onPlaySectionTts != null) {
                    TtsControls(
                      playing = ktPlaying,
                      paused = ktPaused,
                      onPlayPause = { onPlaySectionTts("key_takeaway") },
                      onStop = { onStopSectionTts?.invoke("key_takeaway") },
                      idleTint = MaterialTheme.colorScheme.onSurfaceVariant,
                      activeTint = MaterialTheme.colorScheme.primary,
                      iconModifier = Modifier.size(18.dp)
                    )
                  }
                  Icon(
                    if (showKeyTakeaway) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.primary
                  )
                }
                AnimatedVisibility(visible = showKeyTakeaway) {
                  SelectionContainer {
                    ScriptureRefs.ClickableRefsText(
                      text = story.keyTakeaway,
                      collection = col,
                      prefs = prefs,
                      defaultBook = defaultBook,
                      allowRelativeInParensOnly = true,
                      selectionCompatible = true
                    )
                  }
                }
              }

              // Cross references (collapsible + TTS)
              if (story.crossRefs.isNotEmpty()) {
                HorizontalDivider()
                val crPlaying = activeSectionTts == "cross_refs" && !sectionTtsPaused
                val crPaused = activeSectionTts == "cross_refs" && sectionTtsPaused
                Row(
                  Modifier.fillMaxWidth().clickable { onToggleCrossRefs?.invoke() },
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    stringResource(Res.string.cross_references),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                  )
                  if (onPlaySectionTts != null) {
                    TtsControls(
                      playing = crPlaying,
                      paused = crPaused,
                      onPlayPause = { onPlaySectionTts("cross_refs") },
                      onStop = { onStopSectionTts?.invoke("cross_refs") },
                      idleTint = MaterialTheme.colorScheme.onSurfaceVariant,
                      activeTint = MaterialTheme.colorScheme.primary,
                      iconModifier = Modifier.size(18.dp)
                    )
                  }
                  Icon(
                    if (showCrossRefs) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.primary
                  )
                }
                AnimatedVisibility(visible = showCrossRefs) {
                  Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    story.crossRefs.forEach { x ->
                      SelectionContainer {
                        ScriptureRefs.ClickableRefsText(
                          text = x,
                          collection = col,
                          prefs = prefs,
                          defaultBook = defaultBook,
                          allowRelativeInParensOnly = true,
                          selectionCompatible = true
                        )
                      }
                    }
                  }
                }
              }

              // Manuscript variants (collapsible + TTS). Shown above translation
              // notes so readers see textual-variant footnotes before nuance notes.
              if (story.manuscriptVariants.isNotEmpty()) {
                HorizontalDivider()
                val mvPlaying = activeSectionTts == "manuscript_variants" && !sectionTtsPaused
                val mvPaused = activeSectionTts == "manuscript_variants" && sectionTtsPaused
                Row(
                  Modifier.fillMaxWidth().clickable { onToggleManuscriptVariants?.invoke() },
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    stringResource(Res.string.manuscript_variants_header),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                  )
                  if (onPlaySectionTts != null) {
                    TtsControls(
                      playing = mvPlaying,
                      paused = mvPaused,
                      onPlayPause = { onPlaySectionTts("manuscript_variants") },
                      onStop = { onStopSectionTts?.invoke("manuscript_variants") },
                      idleTint = MaterialTheme.colorScheme.onSurfaceVariant,
                      activeTint = MaterialTheme.colorScheme.primary,
                      iconModifier = Modifier.size(18.dp)
                    )
                  }
                  Icon(
                    if (showManuscriptVariants) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.primary
                  )
                }
                AnimatedVisibility(visible = showManuscriptVariants) {
                  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    story.manuscriptVariants.forEach { mv ->
                      SelectionContainer {
                        ScriptureRefs.ClickableRefsText(
                          text = "(${mv.ref})",
                          collection = col,
                          prefs = prefs,
                          defaultBook = defaultBook,
                          allowRelativeInParensOnly = true,
                          textStyle = MaterialTheme.typography.titleSmall,
                          selectionCompatible = true
                        )
                      }
                      SelectionContainer {
                        ScriptureRefs.ClickableRefsText(
                          text = mv.text,
                          collection = col,
                          prefs = prefs,
                          defaultBook = defaultBook,
                          allowRelativeInParensOnly = true,
                          textStyle = MaterialTheme.typography.bodyMedium,
                          selectionCompatible = true
                        )
                      }
                    }
                  }
                }
              }

              // Translation notes (collapsible + TTS)
              if (story.translationNotes.isNotEmpty()) {
                HorizontalDivider()
                val tnPlaying = activeSectionTts == "translation_notes" && !sectionTtsPaused
                val tnPaused = activeSectionTts == "translation_notes" && sectionTtsPaused
                Row(
                  Modifier.fillMaxWidth().clickable { onToggleTranslationNotes?.invoke() },
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    stringResource(Res.string.translation_notes_header),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                  )
                  if (onPlaySectionTts != null) {
                    TtsControls(
                      playing = tnPlaying,
                      paused = tnPaused,
                      onPlayPause = { onPlaySectionTts("translation_notes") },
                      onStop = { onStopSectionTts?.invoke("translation_notes") },
                      idleTint = MaterialTheme.colorScheme.onSurfaceVariant,
                      activeTint = MaterialTheme.colorScheme.primary,
                      iconModifier = Modifier.size(18.dp)
                    )
                  }
                  Icon(
                    if (showTranslationNotes) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.primary
                  )
                }
                AnimatedVisibility(visible = showTranslationNotes) {
                  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    story.translationNotes.forEach { tn ->
                      SelectionContainer {
                        ScriptureRefs.ClickableRefsText(
                          text = tn.term,
                          collection = col,
                          prefs = prefs,
                          allowRelativeInParensOnly = true,
                          textStyle = MaterialTheme.typography.titleSmall,
                          selectionCompatible = true
                        )
                      }
                      tn.original?.takeIf { it.isNotBlank() }?.let { orig ->
                        SelectionContainer {
                          Text(
                            orig,
                            style = MaterialTheme.typography.bodySmall.copy(
                              fontStyle = FontStyle.Italic
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                          )
                        }
                      }
                      SelectionContainer {
                        ScriptureRefs.ClickableRefsText(
                          text = tn.note,
                          collection = col,
                          prefs = prefs,
                          defaultBook = defaultBook,
                          allowRelativeInParensOnly = true,
                          selectionCompatible = true
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // Show More / Show Less toggle
          TextButton(
            onClick = { onToggleExpand?.invoke() },
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(0.dp)
          ) {
            Icon(
              if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
              contentDescription = null,
              modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
              if (isExpanded) stringResource(Res.string.show_less) else stringResource(Res.string.show_more),
              style = MaterialTheme.typography.labelMedium
            )
          }
        }
      }
    }
  }
}


// One hop in the reader's cross-reference back trail: enough to rebuild the
// passage route (a fresh request id is minted on return).
private data class ReaderTrailEntry(
  val col: String,
  val bookId: String,
  val storyId: String?,
  val verse: Int?,
  val verseEnd: Int?,
  val sourceLang: String?,
  val sourceEdition: String?,
  // Reading scroll position (LazyColumn item index + pixel offset) at the time
  // this passage was left, so a back pop lands where you were, not chapter top.
  val scrollIndex: Int = 0,
  val scrollOffset: Int = 0
)

private fun mapSavedVersesToCurrentBook(
  book: Book,
  savedVerses: List<SavedVerse>,
  collection: String,
  bookId: String,
  currentLanguage: String,
  currentEdition: String
): Map<String, Map<Int, SavedVerse>> {
  val stories = book.stories.associateBy { it.id }
  return savedVerses
    .filter {
      if (it.collection != collection || it.bookId != bookId) return@filter false
      it.belongsToEdition(currentLanguage, currentEdition)
    }
    .groupBy { it.storyId }
    .mapValues { (storyId, savedForStory) ->
      val story = stories[storyId]
      val currentAnchors = story?.summaryBullets.orEmpty().mapIndexedNotNull { index, bullet ->
        parseTrailingVerseAnchor(bullet, storyId, bookId)?.anchor?.let { index to it }
      }
      buildMap {
        for (saved in savedForStory) {
          val anchor = saved.stableAnchor()
          val currentIndex = if (anchor != null) {
            currentAnchors.firstOrNull { (_, current) ->
              current.chapter == anchor.chapter &&
                current.verseStart <= anchor.verseStart &&
                current.verseEnd >= anchor.verseEnd
            }?.first
          } else {
            saved.bulletIndex.takeIf { it in story?.summaryBullets.orEmpty().indices }
          }
          if (currentIndex != null) put(currentIndex, saved)
        }
      }
    }
}

// The one reference shown on a grouped saved card: the head verse, extended to
// the group's last verse (e.g. "Romans 6:1-2").
private fun groupReference(group: List<SavedVerse>): String {
  val head = group.first()
  if (group.size == 1) return head.displayReference()
  val startV = head.verseStart
  val endV = group.last().let { it.verseEnd ?: it.verseStart }
  val base = head.displayReference()
  return if (startV != null && endV != null && endV > startV) "$base-$endV" else base
}

// Contiguous runs of 2+ selected bullets in one story share a groupId so they
// save and display as a single grouped card; singletons get null (ungrouped).
private fun computeSaveGroupIds(selection: Set<Pair<String, Int>>): Map<Pair<String, Int>, String?> {
  val out = HashMap<Pair<String, Int>, String?>()
  val base = currentTimeMillis()
  var run = 0
  for ((sid, pairs) in selection.groupBy { it.first }) {
    val idxs = pairs.map { it.second }.sorted()
    var i = 0
    while (i < idxs.size) {
      var j = i
      while (j + 1 < idxs.size && idxs[j + 1] == idxs[j] + 1) j++
      if (j > i) {
        val gid = "grp-$base-${run++}"
        for (k in i..j) out[sid to idxs[k]] = gid
      } else {
        out[sid to idxs[i]] = null
      }
      i = j + 1
    }
  }
  return out
}

private fun makeSavedVerse(
  collection: String,
  bookId: String,
  story: Story,
  bulletIndex: Int,
  bulletText: String,
  editionId: String,
  sourceLanguage: String,
  highlightColor: String? = null,
  groupId: String? = null
): SavedVerse {
  val anchor = parseTrailingVerseAnchor(bulletText, story.id, bookId)?.anchor
  return SavedVerse(
    collection = collection,
    bookId = bookId,
    storyId = story.id,
    bulletIndex = bulletIndex,
    chapter = anchor?.chapter,
    verseStart = anchor?.verseStart,
    verseEnd = anchor?.verseEnd,
    editionId = editionId,
    sourceLanguage = sourceLanguage,
    text = bulletText,
    ref = savedVerseReference(story.refs.firstOrNull().orEmpty(), anchor),
    highlightColor = highlightColor,
    timestamp = currentTimeMillis(),
    groupId = groupId
  )
}

private fun savedVerseUiKey(saved: SavedVerse): String = buildString {
  append(saved.collection).append('/')
  append(saved.bookId).append('/')
  append(saved.sourceLanguage ?: "en").append('/')
  append(saved.storyId).append('/')
  append(saved.chapter ?: "legacy").append('/')
  append(saved.verseStart ?: saved.bulletIndex).append('/')
  append(saved.verseEnd ?: saved.verseStart ?: saved.bulletIndex).append('/')
  append(saved.editionId)
}

internal fun findBulletsForVerseRange(
  bullets: List<String>, startVerse: Int, endVerse: Int,
  storyId: String? = null, bookId: String? = null
): Set<Int> {
  val out = linkedSetOf<Int>()
  for ((idx, bullet) in bullets.withIndex()) {
    // Inline cross-references are not the identity of this verse.
    val anchor = parseTrailingVerseAnchor(bullet, storyId, bookId)?.anchor ?: continue
    if (anchor.verseStart <= endVerse && anchor.verseEnd >= startVerse) {
      out += idx
    }
  }
  return out
}

internal data class SelectedContent(val text: String, val primaryRef: String?)

// Build the text + ref that represent ONLY the selected bullets.
//  - The header on each story's block is the exact selected verse reference
//    (e.g. "John 3:16,18"), not an enclosing span that adds unselected verses.
//  - primaryRef is the first story's exact reference; providers that cannot
//    encode verse lists fall back to a chapter URL.
//  - Falls back to the chapter reference / story title if the selected
//    bullets contain no parseable verse numbers.
internal fun buildSelectedContent(book: Book, selected: Set<Pair<String, Int>>): SelectedContent {
  val grouped = selected.groupBy({ it.first }, { it.second }).mapValues { it.value.sorted() }
  val sb = StringBuilder()
  var primaryRef: String? = null
  val chapterRefTail = Regex("\\s+\\d+(?::.*)?$")

  for ((storyId, indices) in grouped) {
    val story = book.stories.find { it.id == storyId } ?: continue

    val anchors = indices.mapNotNull { idx ->
      story.summaryBullets.getOrNull(idx)?.let { parseTrailingVerseAnchor(it, story.id, book.id)?.anchor }
    }
    val chapterRef = story.refs.firstOrNull()
    val bookName = chapterRef?.replace(chapterRefTail, "")
    val exactTail = if (anchors.size == indices.size) compactSelectedVerseTail(anchors) else null
    val specificRef = if (!bookName.isNullOrBlank() && bookName != chapterRef && exactTail != null) {
      "$bookName $exactTail"
    } else chapterRef

    if (primaryRef == null) primaryRef = specificRef

    if (sb.isNotEmpty()) sb.appendLine()
    when {
      specificRef != null -> sb.appendLine(ScriptureRefs.localizeRef(specificRef))
      else -> sb.appendLine(story.title)
    }
    for (idx in indices) {
      story.summaryBullets.getOrNull(idx)?.let {
        sb.appendLine(stripScriptureInlineTags(it))
      }
    }
  }

  return SelectedContent(sb.toString().trimEnd(), primaryRef)
}

@Composable
private fun labelColor(key: String): Color {
  val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.25f
  return when (key) {
    "red" -> if (isDark) Color(0xFFEF5350) else Color(0xFFE53935)
    "orange" -> if (isDark) Color(0xFFFFB74D) else Color(0xFFFB8C00)
    "yellow" -> if (isDark) Color(0xFFFFD54F) else Color(0xFFFFB300)
    "green" -> if (isDark) Color(0xFF81C784) else Color(0xFF43A047)
    "blue" -> if (isDark) Color(0xFF64B5F6) else Color(0xFF1E88E5)
    "indigo" -> if (isDark) Color(0xFF7986CB) else Color(0xFF3949AB)
    "purple" -> if (isDark) Color(0xFFBA68C8) else Color(0xFF8E24AA)
    "pink" -> if (isDark) Color(0xFFF06292) else Color(0xFFD81B60)
    else -> if (isDark) Color(0xFF64B5F6) else Color(0xFF1E88E5)
  }
}

@Composable
private fun ColorDot(colorKey: String) {
  val dot = if (colorKey.lowercase() == "default") MaterialTheme.colorScheme.onSurface
            else labelColor(colorKey.lowercase())
  Box(
    Modifier
      .size(14.dp)
      .clip(CircleShape)
      .background(dot)
      .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
  )
}

@Composable
private fun highlightBgColor(colorKey: String?): Color {
  val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.25f
  val alpha = if (isDark) 0.30f else 0.18f
  return when (colorKey) {
    "yellow" -> (if (isDark) Color(0xFFFFD54F) else Color(0xFFFFEB3B)).copy(alpha = alpha)
    "green" -> (if (isDark) Color(0xFF81C784) else Color(0xFF66BB6A)).copy(alpha = alpha)
    "blue" -> (if (isDark) Color(0xFF64B5F6) else Color(0xFF42A5F5)).copy(alpha = alpha)
    "pink" -> (if (isDark) Color(0xFFF06292) else Color(0xFFEC407A)).copy(alpha = alpha)
    else -> Color.Transparent
  }
}

// -------------------------------------- Saved Items Screen ------------------------------------
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SavedItemsScreen(
  prefs: PrefsState,
  repo: PrefsRepo,
  onBack: () -> Unit,
  onOpenBook: (col: String, bookId: String, storyId: String?) -> Unit,
  onOpenSavedVerse: (SavedVerse) -> Unit
) {
  val scope = rememberCoroutineScope()
  val bookmarks by repo.bookmarksFlow.collectAsState(initial = emptyList())
  val savedVerses by repo.savedVersesFlow.collectAsState(initial = emptyList())
  val labels by repo.labelsFlow.collectAsState(initial = emptyList())
  var selectedTab by remember { mutableStateOf(0) }
  var confirmDeleteLabel by remember { mutableStateOf<Label?>(null) }
  var skipDeleteConfirm by remember { mutableStateOf(false) }
  var labelEditorKey by remember { mutableStateOf<String?>(null) }

  Scaffold(
    topBar = {
      CenterAlignedTopAppBar(
        title = { Text(stringResource(Res.string.saved_items)) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(Res.string.back))
          }
        }
      )
    }
  ) { pad ->
    Column(Modifier.padding(pad)) {
      SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth().height(IntrinsicSize.Max).padding(horizontal = 16.dp)) {
        SegmentedButton(
          modifier = Modifier.fillMaxHeight(),
          selected = selectedTab == 0,
          onClick = { selectedTab = 0 },
          shape = SegmentedButtonDefaults.itemShape(index = 0, count = 3)
        ) { Text(stringResource(Res.string.bookmarks_tab), maxLines = 2, style = MaterialTheme.typography.labelSmall) }
        SegmentedButton(
          modifier = Modifier.fillMaxHeight(),
          selected = selectedTab == 1,
          onClick = { selectedTab = 1 },
          shape = SegmentedButtonDefaults.itemShape(index = 1, count = 3)
        ) { Text(stringResource(Res.string.saved_verses_tab), maxLines = 2, style = MaterialTheme.typography.labelSmall) }
        SegmentedButton(
          modifier = Modifier.fillMaxHeight(),
          selected = selectedTab == 2,
          onClick = { selectedTab = 2 },
          shape = SegmentedButtonDefaults.itemShape(index = 2, count = 3)
        ) { Text(stringResource(Res.string.labels_tab), maxLines = 2, style = MaterialTheme.typography.labelSmall) }
      }

      when (selectedTab) {
        0 -> {
          if (bookmarks.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                  Icons.Outlined.BookmarkBorder,
                  contentDescription = null,
                  modifier = Modifier.size(48.dp),
                  tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                  stringResource(Res.string.bookmarks_tab),
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          } else {
            val ctx = LocalPlatformContext.current
            val sortMode = prefs.bookmarkSort
            val isCustom = sortMode != "auto"
            // Auto sorts by Bible order (collection, book, then chapter from the
            // story id tail "<book>-<chapter>"); Custom keeps the user's manual
            // drag order (sortOrder). Same SnapshotStateList-inside-remember
            // pattern as saved verses; see that comment for why.
            val displayBookmarks = remember(bookmarks, sortMode) {
              val sorted = if (sortMode == "auto") {
                val collOrder = listOf("old_testament", "new_testament", "deuterocanonical", "apocrypha", "pseudepigrapha")
                val bookIndexByColl = HashMap<String, Map<String, Int>>()
                fun bookIndex(coll: String, id: String): Int =
                  bookIndexByColl.getOrPut(coll) {
                    ContentRepo.listBooksLocalized(ctx, coll, prefs.appLanguage)
                      .mapIndexed { i, pair -> pair.first to i }.toMap()
                  }[id] ?: Int.MAX_VALUE
                bookmarks.sortedWith(
                  compareBy<Bookmark>(
                    { collOrder.indexOf(it.collection).let { x -> if (x < 0) Int.MAX_VALUE else x } },
                    { bookIndex(it.collection, it.bookId) },
                    { it.storyId.substringAfterLast('-').toIntOrNull() ?: Int.MAX_VALUE }
                  )
                )
              } else {
                bookmarks.sortedWith(compareBy<Bookmark> { it.sortOrder }.thenByDescending { it.timestamp })
              }
              sorted.toMutableStateList()
            }
            val displayBookmarksRef = rememberUpdatedState(displayBookmarks)
            var needsPersist by remember { mutableStateOf(false) }
            val lazyListState = rememberLazyListState()
            val reorderState = rememberReorderableLazyListState(lazyListState) { from, to ->
              val list = displayBookmarksRef.value
              val moved = list.removeAt(from.index)
              list.add(to.index, moved)
              needsPersist = true
            }
            LaunchedEffect(reorderState.isAnyItemDragging) {
              if (!reorderState.isAnyItemDragging && needsPersist) {
                needsPersist = false
                val reordered = displayBookmarks.mapIndexed { idx, bm -> bm.copy(sortOrder = idx + 1) }
                repo.reorderBookmarks(reordered)
              }
            }
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth().height(IntrinsicSize.Max).padding(horizontal = 16.dp, vertical = 8.dp)) {
              SegmentedButton(
                modifier = Modifier.fillMaxHeight(),
                selected = sortMode == "auto",
                onClick = { scope.launch { repo.setBookmarkSort("auto") } },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
              ) { Text(stringResource(Res.string.saved_sort_auto), maxLines = 2, style = MaterialTheme.typography.labelSmall) }
              SegmentedButton(
                modifier = Modifier.fillMaxHeight(),
                selected = isCustom,
                onClick = { scope.launch { repo.setBookmarkSort("custom") } },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
              ) { Text(stringResource(Res.string.saved_sort_custom), maxLines = 2, style = MaterialTheme.typography.labelSmall) }
            }
            LazyColumn(
              state = lazyListState,
              modifier = Modifier.weight(1f),
              contentPadding = PaddingValues(16.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              items(
                items = displayBookmarks,
                key = { "${it.collection}/${it.bookId}/${it.sourceLanguage ?: "en"}/${it.storyId}" }
              ) { bm ->
                ReorderableItem(reorderState, key = "${bm.collection}/${bm.bookId}/${bm.sourceLanguage ?: "en"}/${bm.storyId}") { isDragging ->
                  val bmColor = if (bm.collection == "old_testament" || bm.collection == "pseudepigrapha")
                    MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.error
                  val elevation = if (isDragging) 8.dp else 0.dp
                  Card(
                    modifier = Modifier.fillMaxWidth().clickable {
                      onOpenBook(bm.collection, bm.bookId,
                        resolveStoryIdAcrossLanguages(bm.storyId, bm.sourceLanguage, prefs.appLanguage))
                    },
                    elevation = CardDefaults.cardElevation(defaultElevation = elevation)
                  ) {
                    Row(
                      Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp),
                      verticalAlignment = Alignment.Top
                    ) {
                      Icon(
                        Icons.Filled.Bookmark,
                        contentDescription = null,
                        tint = bmColor,
                        modifier = Modifier.size(24.dp).padding(top = 2.dp)
                      )
                      Spacer(Modifier.width(12.dp))
                      Column(Modifier.weight(1f)) {
                        Text(bm.storyTitle, style = MaterialTheme.typography.titleSmall)
                        Text(
                          bm.bookTitle,
                          style = MaterialTheme.typography.bodySmall,
                          color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (bm.snippet.isNotBlank()) {
                          Text(
                            bm.snippet,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 4.dp)
                          )
                        }
                      }
                      // Drag handle on trailing edge (Custom order only); long-press or touch to drag
                      if (isCustom) {
                        IconButton(
                          modifier = Modifier.draggableHandle(),
                          onClick = {}
                        ) {
                          Icon(
                            Icons.Filled.DragHandle,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                          )
                        }
                      }
                      IconButton(onClick = {
                        scope.launch { repo.removeBookmark(bm.collection, bm.bookId, bm.storyId, bm.sourceLanguage) }
                      }) {
                        Icon(
                          Icons.Filled.Close,
                          contentDescription = stringResource(Res.string.cd_remove_bookmark),
                          modifier = Modifier.size(16.dp),
                          tint = MaterialTheme.colorScheme.error
                        )
                      }
                    }
                  }
                }
              }
            }
          }
        }
        1 -> {
          if (savedVerses.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                  Icons.Filled.Star,
                  contentDescription = null,
                  modifier = Modifier.size(48.dp),
                  tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                  stringResource(Res.string.saved_verses_tab),
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          } else {
            val ctx = LocalPlatformContext.current
            val sortMode = prefs.savedVerseSort
            val isCustom = sortMode != "auto"

            // Verses saved together (same non-null groupId) render as one card,
            // members in verse order. Auto sorts cards by Bible order; Custom
            // keeps the user's manual drag order (sortOrder).
            val groups: List<List<SavedVerse>> = remember(savedVerses, sortMode) {
              val byGroup = LinkedHashMap<String, MutableList<SavedVerse>>()
              val items = ArrayList<List<SavedVerse>>()
              for (sv in savedVerses) {
                val gid = sv.groupId
                if (gid == null) items.add(listOf(sv))
                else byGroup.getOrPut(gid) { ArrayList() }.add(sv)
              }
              val verseKey = compareBy<SavedVerse>({ it.chapter ?: 0 }, { it.verseStart ?: 0 }, { it.bulletIndex })
              for (members in byGroup.values) items.add(members.sortedWith(verseKey))
              if (sortMode == "auto") {
                val collOrder = listOf("old_testament", "new_testament", "deuterocanonical", "apocrypha", "pseudepigrapha")
                val bookIndexByColl = HashMap<String, Map<String, Int>>()
                fun bookIndex(coll: String, id: String): Int =
                  bookIndexByColl.getOrPut(coll) {
                    ContentRepo.listBooksLocalized(ctx, coll, prefs.appLanguage)
                      .mapIndexed { i, pair -> pair.first to i }.toMap()
                  }[id] ?: Int.MAX_VALUE
                items.sortedWith(
                  compareBy<List<SavedVerse>>(
                    { collOrder.indexOf(it.first().collection).let { x -> if (x < 0) Int.MAX_VALUE else x } },
                    { bookIndex(it.first().collection, it.first().bookId) },
                    { it.first().chapter ?: 0 },
                    { it.first().verseStart ?: 0 }
                  )
                )
              } else {
                items.sortedWith(
                  compareBy<List<SavedVerse>> { g -> g.minOf { it.sortOrder } }
                    .thenByDescending { g -> g.maxOf { it.timestamp } }
                )
              }
            }

            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth().height(IntrinsicSize.Max).padding(horizontal = 16.dp, vertical = 8.dp)) {
              SegmentedButton(
                modifier = Modifier.fillMaxHeight(),
                selected = sortMode == "auto",
                onClick = { scope.launch { repo.setSavedVerseSort("auto") } },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
              ) { Text(stringResource(Res.string.saved_sort_auto), maxLines = 2, style = MaterialTheme.typography.labelSmall) }
              SegmentedButton(
                modifier = Modifier.fillMaxHeight(),
                selected = isCustom,
                onClick = { scope.launch { repo.setSavedVerseSort("custom") } },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
              ) { Text(stringResource(Res.string.saved_sort_custom), maxLines = 2, style = MaterialTheme.typography.labelSmall) }
            }

            val displayGroups = remember(groups) { groups.toMutableStateList() }
            val displayGroupsRef = rememberUpdatedState(displayGroups)
            var needsPersist by remember { mutableStateOf(false) }
            val lazyListState = rememberLazyListState()
            val reorderState = rememberReorderableLazyListState(lazyListState) { from, to ->
              val list = displayGroupsRef.value
              val moved = list.removeAt(from.index)
              list.add(to.index, moved)
              needsPersist = true
            }
            LaunchedEffect(reorderState.isAnyItemDragging) {
              if (!reorderState.isAnyItemDragging && needsPersist) {
                needsPersist = false
                // Flatten groups in display order; ascending sortOrder keeps
                // groups contiguous and verses in their in-group order.
                var order = 1
                val reordered = displayGroups.flatMap { g -> g.map { it.copy(sortOrder = order++) } }
                repo.reorderSavedVerses(reordered)
              }
            }
            LazyColumn(
              state = lazyListState,
              modifier = Modifier.weight(1f),
              contentPadding = PaddingValues(16.dp),
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              items(
                items = displayGroups,
                key = { it.first().groupId ?: savedVerseUiKey(it.first()) }
              ) { group ->
                ReorderableItem(reorderState, key = group.first().groupId ?: savedVerseUiKey(group.first())) { isDragging ->
                  val head = group.first()
                  val hlColor = highlightBgColor(head.highlightColor)
                  val verseLabels = labels.filter { l -> group.any { l.id in it.labels } }
                  val barColor = when (head.highlightColor) {
                    "yellow" -> Color(0xFFFBC02D)
                    "green" -> Color(0xFF66BB6A)
                    "blue" -> Color(0xFF42A5F5)
                    "pink" -> Color(0xFFEC407A)
                    else -> MaterialTheme.colorScheme.primary
                  }
                  val elevation = if (isDragging) 8.dp else 0.dp
                  Card(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenSavedVerse(head) },
                    elevation = CardDefaults.cardElevation(defaultElevation = elevation)
                  ) {
                    Row(
                      Modifier
                        .background(hlColor)
                        .height(IntrinsicSize.Min)
                        .padding(end = 4.dp),
                      verticalAlignment = Alignment.Top
                    ) {
                      Box(
                        Modifier
                          .width(6.dp)
                          .fillMaxHeight()
                          .background(barColor)
                      )
                      Column(
                        Modifier
                          .weight(1f)
                          .padding(start = 12.dp, top = 12.dp, bottom = 12.dp)
                      ) {
                        for (sv in group) {
                          ScriptureRefs.ClickableRefsText(
                            text = sv.text,
                            collection = sv.collection,
                            prefs = prefs,
                            referenceEditionId = sv.scriptureEdition(),
                            referenceLanguage = sv.scriptureLanguage(),
                            defaultBook = sv.bookId,
                            allowRelativeInParensOnly = true,
                            textStyle = MaterialTheme.typography.bodyMedium,
                            onNonLinkClick = { onOpenSavedVerse(head) }
                          )
                          if (sv !== group.last()) Spacer(Modifier.height(6.dp))
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                          ScriptureRefs.localizeRef(groupReference(group)),
                          style = MaterialTheme.typography.bodySmall,
                          color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (verseLabels.isNotEmpty()) {
                          FlowRow(
                            modifier = Modifier.padding(top = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                          ) {
                            for (lbl in verseLabels) {
                              Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = labelColor(lbl.color).copy(alpha = 0.15f),
                                border = BorderStroke(1.dp, labelColor(lbl.color).copy(alpha = 0.4f))
                              ) {
                                Text(
                                  lbl.name,
                                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                  style = MaterialTheme.typography.labelSmall,
                                  color = labelColor(lbl.color)
                                )
                              }
                            }
                          }
                        }
                      }
                      IconButton(onClick = {
                        labelEditorKey = group.first().groupId ?: savedVerseUiKey(group.first())
                      }) {
                        Icon(
                          Icons.AutoMirrored.Filled.Label,
                          contentDescription = stringResource(Res.string.cd_label),
                          modifier = Modifier.size(18.dp),
                          tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                      }
                      if (isCustom) {
                        IconButton(
                          modifier = Modifier.draggableHandle(),
                          onClick = {}
                        ) {
                          Icon(
                            Icons.Filled.DragHandle,
                            contentDescription = stringResource(Res.string.cd_reorder_saved_verse),
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                          )
                        }
                      }
                      IconButton(onClick = {
                        scope.launch { for (sv in group) repo.removeSavedVerse(sv) }
                      }) {
                        Icon(Icons.Filled.Close, contentDescription = stringResource(Res.string.cd_remove_saved_verse), modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                      }
                    }
                  }
                }
              }
            }
          }
        }
        2 -> {
          var editingLabel by remember { mutableStateOf<Label?>(null) }
          var newLabelName by remember { mutableStateOf("") }
          var newLabelColor by remember { mutableStateOf("blue") }
          val colorOptions = listOf("red", "orange", "yellow", "green", "blue", "indigo", "purple", "pink")

          LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            items(items = labels, key = { it.id }) { lbl ->
              val versesWithLabel = savedVerses.filter { lbl.id in it.labels }
              Card(
                modifier = Modifier.fillMaxWidth().clickable {
                  if (editingLabel?.id == lbl.id) editingLabel = null else editingLabel = lbl
                }
              ) {
                Column(Modifier.padding(12.dp)) {
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(12.dp).background(labelColor(lbl.color), CircleShape))
                    Spacer(Modifier.width(10.dp))
                    Text(lbl.name, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                    Text(
                      "${versesWithLabel.size}",
                      style = MaterialTheme.typography.labelMedium,
                      color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    IconButton(onClick = {
                      if (versesWithLabel.isEmpty() || skipDeleteConfirm) {
                        scope.launch { repo.removeLabel(lbl.id) }
                      } else {
                        confirmDeleteLabel = lbl
                      }
                    }) {
                      Icon(Icons.Filled.Close, contentDescription = stringResource(Res.string.cd_remove_label), modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.error)
                    }
                  }
                  AnimatedVisibility(visible = editingLabel?.id == lbl.id) {
                    Column(Modifier.padding(top = 8.dp)) {
                      // Recolor this label in place; its id and every verse tagged with it are kept.
                      FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(bottom = 8.dp)
                      ) {
                        for (c in colorOptions) {
                          Surface(
                            onClick = { scope.launch { repo.updateLabel(lbl.id, lbl.name, c) } },
                            shape = CircleShape,
                            color = labelColor(c),
                            border = if (c == lbl.color) BorderStroke(2.dp, MaterialTheme.colorScheme.onSurface) else null,
                            modifier = Modifier.size(32.dp)
                          ) {}
                        }
                      }
                      if (versesWithLabel.isEmpty()) {
                        Text(
                          stringResource(Res.string.no_labels_yet),
                          style = MaterialTheme.typography.bodySmall,
                          color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                      } else {
                        for (sv in versesWithLabel.take(10)) {
                          Row(
                            Modifier
                              .fillMaxWidth()
                              .clickable { onOpenSavedVerse(sv) }
                              .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                          ) {
                            Column(Modifier.weight(1f)) {
                              Text(
                                stripScriptureInlineTags(sv.text),
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                              )
                              Text(ScriptureRefs.localizeRef(sv.displayReference()), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = {
                              scope.launch { repo.removeLabelFromVerse(sv, lbl.id) }
                            }) {
                              Icon(Icons.Filled.Close, contentDescription = stringResource(Res.string.cd_remove_verse_label), modifier = Modifier.size(14.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                          }
                        }
                        if (versesWithLabel.size > 10) {
                          Text(
                            "+${versesWithLabel.size - 10} more",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                          )
                        }
                      }
                    }
                  }
                }
              }
            }
            item {
              Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                  Text(stringResource(Res.string.new_label), style = MaterialTheme.typography.titleSmall)
                  Spacer(Modifier.height(8.dp))
                  OutlinedTextField(
                    value = newLabelName,
                    onValueChange = { newLabelName = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(stringResource(Res.string.label_name)) },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium
                  )
                  Spacer(Modifier.height(8.dp))
                  Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (c in colorOptions) {
                      Surface(
                        onClick = { newLabelColor = c },
                        shape = CircleShape,
                        color = labelColor(c),
                        border = if (c == newLabelColor) BorderStroke(2.dp, MaterialTheme.colorScheme.onSurface) else null,
                        modifier = Modifier.size(48.dp)
                      ) {}
                    }
                  }
                  Spacer(Modifier.height(8.dp))
                  FilledTonalButton(
                    onClick = {
                      if (newLabelName.isNotBlank()) {
                        scope.launch {
                          val id = newLabelName.trim().lowercase().replace(Regex("[^a-z0-9]"), "_") + "_" + currentTimeMillis()
                          repo.addLabel(Label(id = id, name = newLabelName.trim(), color = newLabelColor, timestamp = currentTimeMillis()))
                          newLabelName = ""
                        }
                      }
                    },
                    enabled = newLabelName.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                  ) { Text(stringResource(Res.string.add_label)) }
                }
              }
            }
          }
        }
      }
    }
  }

  confirmDeleteLabel?.let { lbl ->
    val count = savedVerses.count { lbl.id in it.labels }
    var dontAskAgain by remember { mutableStateOf(false) }
    AlertDialog(
      onDismissRequest = { confirmDeleteLabel = null },
      title = { Text(stringResource(Res.string.delete_label)) },
      text = {
        Column {
          Text(
            stringResource(Res.string.delete_label_confirm).replace("%1\$s", lbl.name).replace("%1\$d", count.toString())
          )
          Spacer(Modifier.height(12.dp))
          Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = dontAskAgain, onCheckedChange = { dontAskAgain = it })
            Spacer(Modifier.width(4.dp))
            Text(stringResource(Res.string.dont_ask_again), style = MaterialTheme.typography.bodySmall)
          }
        }
      },
      confirmButton = {
        Button(onClick = {
          if (dontAskAgain) skipDeleteConfirm = true
          scope.launch { repo.removeLabel(lbl.id) }
          confirmDeleteLabel = null
        }) { Text(stringResource(Res.string.delete_label)) }
      },
      dismissButton = {
        TextButton(onClick = { confirmDeleteLabel = null }) {
          Text(stringResource(Res.string.back))
        }
      }
    )
  }

  labelEditorKey?.let { key ->
    val members = savedVerses.filter { (it.groupId ?: savedVerseUiKey(it)) == key }
    if (members.isEmpty()) return@let
    var newLabelName by remember { mutableStateOf("") }
    AlertDialog(
      onDismissRequest = { labelEditorKey = null },
      title = { Text(stringResource(Res.string.add_label)) },
      text = {
        Column {
          if (labels.isEmpty()) {
            Text(
              stringResource(Res.string.no_labels_yet),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          } else {
            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
              for (lbl in labels) {
                val applied = members.any { lbl.id in it.labels }
                FilterChip(
                  selected = applied,
                  onClick = {
                    scope.launch {
                      for (sv in members) {
                        if (applied) repo.removeLabelFromVerse(sv, lbl.id)
                        else repo.addLabelToVerse(sv, lbl.id)
                      }
                    }
                  },
                  label = { Text(lbl.name, style = MaterialTheme.typography.labelSmall) },
                  leadingIcon = { Box(Modifier.size(8.dp).background(labelColor(lbl.color), CircleShape)) }
                )
              }
            }
          }
          Spacer(Modifier.height(8.dp))
          Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
              value = newLabelName,
              onValueChange = { newLabelName = it },
              modifier = Modifier.weight(1f),
              placeholder = { Text(stringResource(Res.string.new_label), style = MaterialTheme.typography.labelSmall) },
              singleLine = true,
              textStyle = MaterialTheme.typography.labelSmall
            )
            Spacer(Modifier.width(8.dp))
            FilledTonalButton(
              onClick = {
                val name = newLabelName.trim()
                if (name.isNotBlank()) {
                  scope.launch {
                    val id = name.lowercase().replace(Regex("[^a-z0-9]"), "_") + "_" + currentTimeMillis()
                    repo.addLabel(Label(id = id, name = name, timestamp = currentTimeMillis()))
                    for (sv in members) repo.addLabelToVerse(sv, id)
                    newLabelName = ""
                  }
                }
              },
              enabled = newLabelName.isNotBlank()
            ) { Text("+") }
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { labelEditorKey = null }) {
          Text(stringResource(Res.string.done))
        }
      }
    )
  }
}

/** Markdown that NotesMarkdown can flatten to clean text for sharing. */
private fun buildStoryMarkdown(
  story: Story, keyTakeawayLabel: String, crossRefsLabel: String,
  prefs: PrefsState, collection: String
): String = buildString {
  fun visible(source: String): String = stripScriptureInlineTags(applyDivineName(
    source, prefs.divineName, LocaleUtils.effectiveAssetTag(prefs.appLanguage),
    colorActive = false, collection = collection
  ))
  appendLine("# ${story.title}")
  if (story.refs.isNotEmpty()) {
    appendLine()
    story.refs.forEach { appendLine(ScriptureRefs.localizeRef(it)) }
  }
  if (story.summaryBullets.isNotEmpty()) {
    appendLine()
    story.summaryBullets.forEach { appendLine("- ${visible(it)}") }
  }
  if (story.keyTakeaway.isNotBlank()) {
    appendLine()
    appendLine("**$keyTakeawayLabel:** ${visible(story.keyTakeaway)}")
  }
  if (story.crossRefs.isNotEmpty()) {
    appendLine()
    appendLine("**$crossRefsLabel**")
    story.crossRefs.forEach { appendLine("- ${visible(it)}") }
  }
}.trimEnd()

// ---------------- TTS text cleaning ----------------

private val trailingVerseRefPattern = Regex(
  """\s*\(\s*\d+\s*:\s*\d+(?:\s*[-–]\s*\d+)?(?:\s*,\s*\d+\s*:\s*\d+(?:\s*[-–]\s*\d+)?)*\s*\)\s*\.?\s*$"""
)

internal fun ttsCleanBullet(
  bullet: String,
  divineNameMode: String,
  appLanguageTag: String,
  divineNameColorActive: Boolean,
  collection: String
): String {
  val prepared = applyDivineName(
    bullet, divineNameMode, LocaleUtils.effectiveAssetTag(appLanguageTag),
    divineNameColorActive, collection
  )
  val stripped = stripScriptureInlineTags(prepared).replace(trailingVerseRefPattern, "")
  val core = stripped.trimEnd(',', ';', ' ', '.', '—', '–', '-', '\t', ' ')
  return when {
    core.isEmpty() -> ""
    core.endsWith('?') || core.endsWith('!') -> core
    else -> "$core."
  }
}

private fun ttsOrdinalWord(n: Int, lang: String): String = when (lang.lowercase()) {
  "en" -> when (n) { 1 -> "First"; 2 -> "Second"; 3 -> "Third"; else -> n.toString() }
  "es" -> when (n) { 1 -> "Primera"; 2 -> "Segunda"; 3 -> "Tercera"; else -> n.toString() }
  "fr" -> when (n) { 1 -> "Première"; 2 -> "Deuxième"; 3 -> "Troisième"; else -> n.toString() }
  "de" -> when (n) { 1 -> "Erster"; 2 -> "Zweiter"; 3 -> "Dritter"; else -> n.toString() }
  "it" -> when (n) { 1 -> "Prima"; 2 -> "Seconda"; 3 -> "Terza"; else -> n.toString() }
  "pt" -> when (n) { 1 -> "Primeira"; 2 -> "Segunda"; 3 -> "Terceira"; else -> n.toString() }
  "ru" -> when (n) { 1 -> "Первое"; 2 -> "Второе"; 3 -> "Третье"; else -> n.toString() }
  "ar" -> when (n) { 1 -> "الأول"; 2 -> "الثاني"; 3 -> "الثالث"; else -> n.toString() }
  "hi" -> when (n) { 1 -> "पहला"; 2 -> "दूसरा"; 3 -> "तीसरा"; else -> n.toString() }
  "ja" -> when (n) { 1 -> "第一"; 2 -> "第二"; 3 -> "第三"; else -> n.toString() }
  "ko" -> when (n) { 1 -> "첫째"; 2 -> "둘째"; 3 -> "셋째"; else -> n.toString() }
  "zh-hans", "zh-hant" -> when (n) { 1 -> "第一"; 2 -> "第二"; 3 -> "第三"; else -> n.toString() }
  else -> n.toString()
}

private fun ttsChapterWord(lang: String): String? = when (lang.lowercase()) {
  "en" -> "Chapter"
  "es" -> "Capítulo"
  "fr" -> "Chapitre"
  "de" -> "Kapitel"
  "it" -> "Capitolo"
  "pt" -> "Capítulo"
  "ru" -> "Глава"
  "ar" -> "الفصل"
  "hi" -> "अध्याय"
  "ja" -> "章"
  "ko" -> "장"
  "zh-hans", "zh-hant" -> "章"
  else -> null
}

private fun ttsTransformTitle(rawTitle: String, appLanguageTag: String): String {
  val stripped = rawTitle.replace(Regex("""^[^\p{L}\p{N}]+"""), "").trim()
  if (stripped.isEmpty()) return stripped
  val lang = LocaleUtils.effectiveAssetTag(appLanguageTag).lowercase()
  val chapterWord = ttsChapterWord(lang)

  val ordMatch = Regex("""^(\d+)\.?\s+(.+?)\s+(\d+)$""").find(stripped)
  if (ordMatch != null) {
    val ord = ordMatch.groupValues[1].toIntOrNull() ?: return stripped
    val book = ordMatch.groupValues[2].trim()
    val chap = ordMatch.groupValues[3]
    val ordWord = ttsOrdinalWord(ord, lang)
    return if (chapterWord != null) "$ordWord $book $chapterWord $chap" else "$ordWord $book $chap"
  }

  val plain = Regex("""^(.+?)\s+(\d+)$""").find(stripped)
  if (plain != null && chapterWord != null) {
    val book = plain.groupValues[1].trim()
    val chap = plain.groupValues[2]
    return "$book $chapterWord $chap"
  }

  return stripped
}

// Same words, in the same order, as the single string the reader used to speak:
// the spoken title, then every verse that cleans to non-empty text. Each verse is
// its own segment, keyed by its bullet index, so playback can report which verse
// is being read. Blank verses are skipped without shifting any index.
internal fun ttsChapterSegments(
  story: Story,
  appLanguageTag: String,
  divineNameMode: String,
  divineNameColorActive: Boolean,
  collection: String
): List<TtsSegment> = buildList {
  val title = ttsTransformTitle(story.title, appLanguageTag)
  if (title.isNotBlank()) add(TtsSegment(-1, "$title."))
  story.summaryBullets.forEachIndexed { index, bullet ->
    val cleaned = ttsCleanBullet(
      bullet, divineNameMode, appLanguageTag, divineNameColorActive, collection
    )
    if (cleaned.isNotBlank()) add(TtsSegment(index, cleaned))
  }
}

// The book intro, one segment per paragraph (the same "\n\n" split IntroCard
// renders), so skip back and forward can step through it like verses.
internal fun ttsIntroSegments(
  intro: String,
  divineNameMode: String,
  languageTag: String,
  divineNameColorActive: Boolean,
  collection: String
): List<TtsSegment> = intro.split("\n\n").mapIndexedNotNull { index, paragraph ->
  val spoken = stripScriptureInlineTags(
    applyDivineName(paragraph.trim(), divineNameMode, languageTag, divineNameColorActive, collection)
  ).trim()
  spoken.takeIf { it.isNotBlank() }?.let { TtsSegment(index, it) }
}

private fun ttsBuildKeyTakeawayText(story: Story, appLanguageTag: String): String {
  val title = ttsTransformTitle(story.title, appLanguageTag)
  val body = story.keyTakeaway.trim()
  if (body.isBlank()) return ""
  return "$title. $body"
}

private fun ttsBuildCrossRefsText(story: Story): String = buildString {
  story.crossRefs.forEach { line ->
    val t = line.trim()
    if (t.isNotEmpty()) {
      append(t)
      if (!t.endsWith('.') && !t.endsWith('!') && !t.endsWith('?')) append('.')
      append(' ')
    }
  }
}.trim()

private fun ttsBuildTranslationNotesText(story: Story): String = buildString {
  story.translationNotes.forEach { tn ->
    val term = tn.term.trim()
    val note = tn.note.trim()
    if (term.isNotEmpty()) {
      append(term)
      if (!term.endsWith('.') && !term.endsWith(':')) append('.')
      append(' ')
    }
    if (note.isNotEmpty()) {
      append(note)
      if (!note.endsWith('.') && !note.endsWith('!') && !note.endsWith('?')) append('.')
      append(' ')
    }
  }
}.trim()

private fun ttsBuildManuscriptVariantsText(story: Story): String = buildString {
  story.manuscriptVariants.forEach { mv ->
    val text = mv.text.trim()
    if (text.isNotEmpty()) {
      append(text)
      if (!text.endsWith('.') && !text.endsWith('!') && !text.endsWith('?')) append('.')
      append(' ')
    }
  }
}.trim()


// ---------------- Settings & About ----------------

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(prefs: PrefsState, repo: PrefsRepo, onBack: () -> Unit) {
  val scope = rememberCoroutineScope()
  val settingsScroll = rememberScrollState()
  val sectionOffsets = remember { mutableStateMapOf<String, Int>() }
  val secAppearance = stringResource(Res.string.appearance)
  val secContent = stringResource(Res.string.content_section)
  val secSearch = stringResource(Res.string.search_section)
  val secDaily = stringResource(Res.string.daily_notification_title)
  val secAccessibility = stringResource(Res.string.accessibility_section)
  val secTts = stringResource(Res.string.tts_section)
  val secData = stringResource(Res.string.data_section)
  val secSupport = stringResource(Res.string.support)
  val settingsSections = listOf(secAppearance, secContent, secSearch, secDaily, secAccessibility, secTts, secData, secSupport)
  val ctx = LocalPlatformContext.current
  val notificationPermissionDenied by DailyVerseNotificationBridge.permissionRequestDenied.collectAsState()
  var notificationPermissionPending by remember { mutableStateOf(false) }
  var showNotificationTime by rememberSaveable { mutableStateOf(false) }
  val notificationAllowed by DailyVerseNotificationBridge.permissionAllowed.collectAsState()
  if (showNotificationTime) {
    val minutes = prefs.dailyVerseNotificationMinuteOfDay.coerceIn(0, 1439)
    var use24Hour by rememberSaveable { mutableStateOf(prefs.dailyVerseNotification24Hour) }
    val time = rememberTimePickerState(minutes / 60, minutes % 60, is24Hour = use24Hour)
    AlertDialog(
      onDismissRequest = { showNotificationTime = false },
      title = { Text(stringResource(Res.string.daily_notification_time)) },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
          SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth().height(IntrinsicSize.Max)) {
            listOf(false, true).forEachIndexed { index, format24Hour ->
              SegmentedButton(
                modifier = Modifier.fillMaxHeight(),
                selected = use24Hour == format24Hour,
                onClick = {
                  time.is24hour = format24Hour
                  use24Hour = format24Hour
                },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = 2)
              ) {
                Text(stringResource(if (format24Hour) Res.string.daily_notification_clock_24
                  else Res.string.daily_notification_clock_12))
              }
            }
          }
          // Recreate the input fields when switching formats so 23 becomes 11 PM,
          // while the shared picker state keeps the actual hour and minute.
          key(use24Hour) { TimeInput(state = time) }
        }
      },
      confirmButton = {
        TextButton(onClick = {
          scope.launch {
            repo.setDailyVerseNotificationTime(time.hour * 60 + time.minute)
            repo.setDailyVerseNotification24Hour(use24Hour)
          }
          showNotificationTime = false
        }) { Text(stringResource(Res.string.daily_notification_save)) }
      },
      dismissButton = {
        TextButton(onClick = { showNotificationTime = false }) { Text(stringResource(Res.string.cancel)) }
      }
    )
  }

  // Bible.com (YouVersion) catalog — every code here must be mapped in
  // Linker.youVersionIdByCode. Ordered roughly by popularity per language.
  val versionsByLang = mapOf(
    "en" to listOf(
      "NIV","ESV","NRSVUE","KJV","NKJV","NASB","NASB1995","NASB2020","NLT","CSB","HCSB",
      "NIVUK","NIRV","AMP","AMPC","RSV","NET","MSG","GNT","GNTD","ICB","NCV","TPT","CEB",
      "CEV","CEVUK","CEVDCI","CJB","DARBY","DRC1752","EASY","BSB","EHV","FNVNT","FBV",
      "GW","JUB","LEB","LSB","LSV","MEV","NABRE","NMV","NLTCE","NRSV-CI","RSVCI","TLV",
      "WEB","WEBBE","WMB","WMBBE","WYC","YLT","AFV","ASV","CPDV","CSBA","GNV","KJVAAE","KJVAE"
    ),
    "es" to listOf(
      "RVR1960","NVI","LBLA","NBLA","NTV","RVR1995","RVR09","NBV","RVA-2015","RVA","RVC","JBS",
      "BDO1573","DHH","DHH94PC","DHH23ST","DHHDK","DHHS94","GLOSSSP","BHTI","PDT","BLPH","NVIS","TLA","TLAI"
    ),
    "fr" to listOf(
      "LSG","SG21","BDS","NEG1979",
      "BFC","PDV2017","NFC","BCC1923","JND","BEX2004","FMAR","NBS","NEG79",
      "NVS78P","OST","THU","TFM","NEG","SACY"
    ),
    "it" to listOf(
      "NR06","NR94","IRB20","DB1885","ICL00P","ICL00D","RDV24"
    ),
    "ru" to listOf(
      "RST","SYNO","NRT",
      "DROT","CSLAV","BTI","CARS","CARSA","CARST","CASS70","RSP","CAROS","ROT","RU167"
    ),
    "pt" to listOf(
      "NVI-PT","ARA","ARC","NVT","NAA","NTLH","A21","BLT","VFL","NBV-P","MZNVI","TB","BPT09DC","AVM"
    ),
    "de" to listOf(
      "LUT","ELB","SCH2000","GANTP","BIBELHEUTE","SCH1951","ELB71","ELBBK",
      "HFA","LUTHEUTE","DELUT","NGU2011","TKW"
    ),
    "zh-Hans" to listOf(
      "CUVS","RCUVSS","CCB","CUNPSS","CSBS","CNVS"
    ),
    "zh-Hant" to listOf(
      "CUNP","RCUV","CCB_T","TCV2019T","CSBT","CCCBST","CNV","ZHDC1889"
    ),
    "ja" to listOf(
      "JCB","JA1955","ERV","JA1819"
    ),
    "ko" to listOf(
      "KRV","RNKSV","KLB","KOERV","NLTNK"
    ),
    "hi" to listOf(
      "HERV","HSS","IRVHIN","HSB","HINCLBSI","HINOVBSI","HHBD"
    ),
        "sw" to listOf("SUV"),
        "ar" to listOf(
      "SAB","QNAV","AVDDV","FAOV","GOV","GNADC25"
    )
  )

  // BibleGateway catalog — codes from https://www.biblegateway.com/versions/ (scraped).
  // Only put codes here that BibleGateway actually serves, otherwise the search page
  // returns HTTP 200 with an empty body and users see a blank page.
  val bgVersionsByLang = mapOf(
    "en" to listOf(
      "NIV","ESV","NRSVUE","KJV","NKJV","NASB","NLT","CSB","NASB1995","NIRV","NIVUK",
      "NRSVA","NRSVACE","NRSVCE","ESVUK","CSBA","AMP","AMPC","AKJV","KJ21","ASV",
      "CEB","CEV","CJB","DARBY","DLNT","DRA","EASY","ERV","EHV","EXB","GW","GNT","GNV",
      "HCSB","ICB","ISV","JUB","LSB","LEB","TLB","MEV","MSG","MOUNCE","NABRE","NCB",
      "NCV","NET","NLV","NMB","NOG","NTFE","OJB","PHILLIPS","RGT","RSV","RSVCE","TLV",
      "VOICE","WEB","WE","WYC","YLT","BRG"
    ),
    "es" to listOf(
      "NVI","RVR1960","RVR1995","LBLA","NBLA","NTV","DHH","NBV","CST","PDT","BLP","BLPH",
      "RVA","RVA-2015","RVC","RVR1977","JBS","SRV-BRG","TLA"
    ),
    "fr" to listOf("LSG","BDS","SG21","NEG1979"),
    "it" to listOf("CEI","NR2006","NR1994","LND","BDG"),
    "pt" to listOf("NVI-PT","NVT","ARC","NTLH","OL","VFL"),
    "de" to listOf("HOF","SCH2000","LUTH1545","SCH1951","NGU-DE"),
    "ru" to listOf("NRT","RUSV","CARS","CARST","CARSA","ERV-RU"),
    "zh-Hans" to listOf("CUVS","CCB","CNVS","CSBS","CUVMPS","ERV-ZH","RCU17SS"),
    "zh-Hant" to listOf("CUV","CCBT","CNVT","CSBT","CUVMPT","RCU17TS"),
    "ja" to listOf("JLB","JERV"),
    "ko" to listOf("KLB","KOERV"),
    "hi" to listOf("ERV-HI","SHB"),
    "ar" to listOf("NAV","ERV-AR")
  )

  // One place decides the default external version when the language or the
  // reader destination changes, so both call sites stay in sync.
  fun externalVersionDefaultOrNull(eff: String, mode: String): String? {
    if (mode == "internal") return null
    val key = if (eff.startsWith("zh")) {
      if (eff.contains("hant", ignoreCase = true)) "zh-Hant" else "zh-Hans"
    } else eff.substringBefore('-')
    val list = if (mode == "biblecom") versionsByLang[key] ?: versionsByLang["en"].orEmpty()
               else bgVersionsByLang[key] ?: bgVersionsByLang["en"].orEmpty()
    if (prefs.translation in list) return null
    return if (mode == "biblecom") Linker.defaultVersionForLanguage(eff)
           else Linker.defaultGatewayVersionForLanguage(eff)
  }

  Scaffold(
    topBar = {
      CenterAlignedTopAppBar(
        title = { Text(stringResource(Res.string.settings)) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(Res.string.back))
          }
        }
      )
    }
  ) { pad ->
    Column(Modifier.padding(pad)) {
      // Quick-select: jump the long settings list to a section. A dropdown
      // keeps this one row tall (the chip row wrapped to three lines on a
      // phone and ate the screen) and lists every section, so none hide off
      // the edge with no hint they are there.
      var jumpMenuOpen by remember { mutableStateOf(false) }
      Box(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)) {
        OutlinedButton(onClick = { jumpMenuOpen = true }) {
          Text(stringResource(Res.string.jump_to_section))
          Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
        }
        DropdownMenu(expanded = jumpMenuOpen, onDismissRequest = { jumpMenuOpen = false }) {
          for (sectionTitle in settingsSections) {
            DropdownMenuItem(
              text = { Text(sectionTitle) },
              onClick = {
                jumpMenuOpen = false
                scope.launch { settingsScroll.animateScrollTo(sectionOffsets[sectionTitle] ?: 0) }
              }
            )
          }
        }
      }
      FadingScrollColumn(
        scrollState = settingsScroll,
        modifier = Modifier.weight(1f),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
      // ─── APPEARANCE SECTION ───
      SectionHeader(stringResource(Res.string.appearance), sectionOffsets)

      // Theme
      Text(stringResource(Res.string.theme), style = MaterialTheme.typography.titleSmall)
      val themeOptions = listOf(
        "system" to stringResource(Res.string.theme_system),
        "light"  to stringResource(Res.string.theme_light),
        "dark"   to stringResource(Res.string.theme_dark)
      )
      val selectedThemeKey = when (prefs.theme.lowercase()) {
        "light" -> "light"
        "dark" -> "dark"
        else -> "system"
      }
      FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        themeOptions.forEach { (key, label) ->
          FilterChip(
            selected = selectedThemeKey == key,
            onClick = { scope.launch { repo.setTheme(key) } },
            label = { Text(label) }
          )
        }
      }

      Spacer(Modifier.height(8.dp))

      // ─── Color theme ───
      Text(stringResource(Res.string.color_theme), style = MaterialTheme.typography.titleSmall)
      Text(
        stringResource(Res.string.color_theme_subtitle),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      val selectedPreset = ThemePreset.fromKey(prefs.themePreset)
      val previewDark = when (prefs.theme.lowercase()) {
        "dark" -> true
        "light" -> false
        else -> isSystemInDarkTheme()
      }
      val dynamicSupported = platformSupportsDynamicColor()
      val presets = buildList {
        add(ThemePreset.Parchment to stringResource(Res.string.theme_parchment))
        add(ThemePreset.Sage to stringResource(Res.string.theme_sage))
        add(ThemePreset.Indigo to stringResource(Res.string.theme_indigo))
        add(ThemePreset.Ink to stringResource(Res.string.theme_ink))
        if (dynamicSupported) add(ThemePreset.Dynamic to stringResource(Res.string.theme_dynamic))
        add(ThemePreset.Custom to stringResource(Res.string.theme_custom))
      }
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        presets.forEach { (preset, label) ->
          val previewScheme = if (preset == ThemePreset.Dynamic) {
            platformDynamicColorScheme(previewDark) ?: colorSchemeFor(
              preset,
              previewDark,
              prefs.customThemeHue,
              prefs.customThemeSaturation,
              prefs.customThemeLightness,
              prefs.customThemeSecondary,
              prefs.customThemeTertiary
            )
          } else colorSchemeFor(
            preset,
            previewDark,
            prefs.customThemeHue,
            prefs.customThemeSaturation,
            prefs.customThemeLightness,
            prefs.customThemeSecondary,
            prefs.customThemeTertiary
          )
          ThemeSwatchChip(
            label = label,
            scheme = previewScheme,
            isSelected = selectedPreset == preset,
            onClick = { scope.launch { repo.setThemePreset(preset.key) } }
          )
        }
      }

      AnimatedVisibility(visible = selectedPreset == ThemePreset.Custom) {
        CustomThemePalettePicker(
          prefs = prefs,
          dark = previewDark,
          onColorSelected = { role, color ->
            scope.launch { repo.setCustomThemeAccent(role, color) }
          },
          onMatchAccents = { scope.launch { repo.resetCustomThemeAccents() } }
        )
      }

      Spacer(Modifier.height(4.dp))

      // Font
      Text(stringResource(Res.string.font_label), style = MaterialTheme.typography.titleSmall)
      var fontExpanded by remember { mutableStateOf(false) }
      val currentFontLabel = if (prefs.fontMode == "serif")
        stringResource(Res.string.font_serif)
      else
        stringResource(Res.string.font_sans)
      val fontCd = stringResource(Res.string.font_label) + ", " + currentFontLabel
      Box {
        OutlinedButton(onClick = { fontExpanded = true }, modifier = Modifier.fillMaxWidth().semantics { contentDescription = fontCd }) {
          Text(currentFontLabel, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.clearAndSetSemantics {})
        }
        DropdownMenu(expanded = fontExpanded, onDismissRequest = { fontExpanded = false }) {
          DropdownMenuItem(
            text = { Text(stringResource(Res.string.font_sans)) },
            onClick = { fontExpanded = false; scope.launch { repo.setFontMode("sans") } }
          )
          DropdownMenuItem(
            text = { Text(stringResource(Res.string.font_serif)) },
            onClick = { fontExpanded = false; scope.launch { repo.setFontMode("serif") } }
          )
        }
      }

      Spacer(Modifier.height(4.dp))

      // Text Size
      Text(stringResource(Res.string.text_size), style = MaterialTheme.typography.titleSmall)
      var sliderScale by remember(prefs.textSizeScale) { mutableStateOf(prefs.textSizeScale) }
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          "A",
          style = MaterialTheme.typography.bodyMedium.copy(
            fontSize = MaterialTheme.typography.bodyMedium.fontSize * sliderScale
          )
        )
        val textSizeCd = stringResource(Res.string.text_size)
        Slider(
          value = sliderScale,
          onValueChange = { v ->
            val snapped = kotlin.math.round(v * 20f) / 20f
            sliderScale = snapped
            scope.launch { repo.setTextSizeScale(snapped) }
          },
          valueRange = 0.8f..1.6f,
          modifier = Modifier.weight(1f).padding(horizontal = 8.dp).semantics { contentDescription = textSizeCd }
        )
        Text(
          "A",
          style = MaterialTheme.typography.titleLarge.copy(
            fontSize = MaterialTheme.typography.titleLarge.fontSize * sliderScale
          )
        )
      }
      Text(
        "${(sliderScale * 100).toInt()}%",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )

      Spacer(Modifier.height(4.dp))

      // Scripture line spacing
      Text(stringResource(Res.string.ui_line_spacing), style = MaterialTheme.typography.titleSmall)
      var lineSpacing by remember(prefs.readingLineSpacing) {
        mutableStateOf(prefs.readingLineSpacing)
      }
      val lineSpacingCd = stringResource(Res.string.ui_line_spacing)
      Slider(
        value = lineSpacing,
        onValueChange = { value ->
          val snapped = kotlin.math.round(value * 20f) / 20f
          lineSpacing = snapped
          scope.launch { repo.setReadingLineSpacing(snapped) }
        },
        valueRange = 1.3f..2.1f,
        modifier = Modifier.fillMaxWidth().semantics { contentDescription = lineSpacingCd }
      )

      Text(
        // Shown relative to the default spacing (1.65x) so the resting default
        // reads 100%; tighter goes below, looser above. Label only; the stored
        // multiplier and the rendered line height are unchanged.
        "${kotlin.math.round(lineSpacing / 1.65f * 100).toInt()}%",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )

      Row(
        modifier = Modifier
          .fillMaxWidth()
          .toggleable(
            value = prefs.versePerLine,
            role = Role.Switch,
            onValueChange = { enabled -> scope.launch { repo.setVersePerLine(enabled) } }
          ),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          stringResource(Res.string.ui_verse_per_line),
          style = MaterialTheme.typography.titleSmall,
          modifier = Modifier.weight(1f)
        )
        Switch(
          checked = prefs.versePerLine,
          onCheckedChange = null
        )
      }

      Spacer(Modifier.height(4.dp))

      // Jesus' words color
      Text(
        text = stringResource(Res.string.pref_jesus_words_color_title),
        style = MaterialTheme.typography.titleSmall
      )

      var jesusColorExpanded by remember { mutableStateOf(false) }

      val jesusColorOptions: List<Pair<String, StringResource>> = listOf(
        "default" to Res.string.color_default,
        "red"     to Res.string.color_red,
        "orange"  to Res.string.color_orange,
        "yellow"  to Res.string.color_yellow,
        "green"   to Res.string.color_green,
        "blue"    to Res.string.color_blue,
        "indigo"  to Res.string.color_indigo,
        "purple"  to Res.string.color_purple
      )

      val currentJesusColorKey = prefs.jesusWordsColor.lowercase()
      val currentJesusColorLabel = jesusColorOptions
        .firstOrNull { it.first == currentJesusColorKey }
        ?.second
        ?.let { stringResource(it) }
        ?: stringResource(Res.string.color_default)

      Box {
        OutlinedButton(onClick = { jesusColorExpanded = true }, modifier = Modifier.fillMaxWidth()) {
          ColorDot(currentJesusColorKey)
          Spacer(Modifier.width(8.dp))
          Text(currentJesusColorLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        DropdownMenu(expanded = jesusColorExpanded, onDismissRequest = { jesusColorExpanded = false }) {
          jesusColorOptions.forEach { (key, resId) ->
            DropdownMenuItem(
              text = { Text(stringResource(resId)) },
              leadingIcon = { ColorDot(key) },
              onClick = { jesusColorExpanded = false; scope.launch { repo.setJesusWordsColor(key) } }
            )
          }
        }
      }

      Spacer(Modifier.height(4.dp))

      // Divine Name rendering
      Text(
        text = stringResource(Res.string.pref_divine_name_title),
        style = MaterialTheme.typography.titleSmall
      )
      Text(
        text = stringResource(Res.string.pref_divine_name_desc),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      val divineNameOptions = listOf(
        "traditional" to stringResource(Res.string.divine_name_traditional),
        "yhwh"        to stringResource(Res.string.divine_name_yhwh),
        "yhvh"        to stringResource(Res.string.divine_name_yhvh),
        "yahweh"      to stringResource(Res.string.divine_name_yahweh)
      )
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        divineNameOptions.forEach { (key, label) ->
          FilterChip(
            selected = prefs.divineName == key,
            onClick = { scope.launch { repo.setDivineName(key) } },
            label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) }
          )
        }
      }

      Spacer(Modifier.height(4.dp))

      // Divine Name highlight color
      Text(
        text = stringResource(Res.string.pref_divine_name_color_title),
        style = MaterialTheme.typography.titleSmall
      )

      var dnColorExpanded by remember { mutableStateOf(false) }

      val dnColorOptions: List<Pair<String, StringResource>> = listOf(
        "default" to Res.string.color_default,
        "red"     to Res.string.color_red,
        "orange"  to Res.string.color_orange,
        "yellow"  to Res.string.color_yellow,
        "green"   to Res.string.color_green,
        "blue"    to Res.string.color_blue,
        "indigo"  to Res.string.color_indigo,
        "purple"  to Res.string.color_purple
      )

      val currentDnColorKey = prefs.divineNameColor.lowercase()
      val currentDnColorLabel = dnColorOptions
        .firstOrNull { it.first == currentDnColorKey }
        ?.second
        ?.let { stringResource(it) }
        ?: stringResource(Res.string.color_default)

      Box {
        OutlinedButton(onClick = { dnColorExpanded = true }, modifier = Modifier.fillMaxWidth()) {
          ColorDot(currentDnColorKey)
          Spacer(Modifier.width(8.dp))
          Text(currentDnColorLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        DropdownMenu(expanded = dnColorExpanded, onDismissRequest = { dnColorExpanded = false }) {
          dnColorOptions.forEach { (key, resId) ->
            DropdownMenuItem(
              text = { Text(stringResource(resId)) },
              leadingIcon = { ColorDot(key) },
              onClick = { dnColorExpanded = false; scope.launch { repo.setDivineNameColor(key) } }
            )
          }
        }
      }

      HorizontalDivider(Modifier.padding(vertical = 8.dp))

      // ─── CONTENT SECTION ───
      SectionHeader(stringResource(Res.string.content_section), sectionOffsets)

      // Language
      Text(stringResource(Res.string.language), style = MaterialTheme.typography.titleSmall)
      var langExpanded by remember { mutableStateOf(false) }
      val languageOptions = listOf(
        "system" to stringResource(Res.string.language_system),
        "en" to "English",
        "es" to "Espa\u00F1ol",
        "zh-Hans" to "\u4E2D\u6587(\u7B80\u4F53)",
        "zh-Hant" to "\u4E2D\u6587(\u7E41\u9AD4)",
        "ja" to "\u65E5\u672C\u8A9E",
        "fr" to "Fran\u00E7ais",
        "it" to "Italiano",
        "ru" to "\u0420\u0443\u0441\u0441\u043A\u0438\u0439",
        "pt" to "Portugu\u00EAs",
        "de" to "Deutsch",
        "ko" to "\uD55C\uAD6D\uC5B4",
        "hi" to "\u0939\u093F\u0928\u094D\u0926\u0940",
        "ar" to "\u0627\u0644\u0639\u0631\u0628\u064A\u0629",
        "sw" to "Kiswahili"
      )
      val currentLangLabel = languageOptions.firstOrNull { it.first == prefs.appLanguage }?.second
        ?: stringResource(Res.string.language_system)

      val languageCd = stringResource(Res.string.language) + ", " + currentLangLabel
      Box {
        OutlinedButton(onClick = { langExpanded = true }, modifier = Modifier.fillMaxWidth().semantics { contentDescription = languageCd }) {
          Text(currentLangLabel, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.clearAndSetSemantics {})
        }
        DropdownMenu(expanded = langExpanded, onDismissRequest = { langExpanded = false }) {
          languageOptions.forEach { (code, label) ->
            DropdownMenuItem(
              text = { Text(label) },
              onClick = {
                langExpanded = false
                val prevLang = prefs.appLanguage
                scope.launch {
                  repo.setAppLanguage(code)
                  val nextReaderMode = if (code == "sw" && prefs.readerMode == "biblegateway") {
                    repo.setReaderMode("internal")
                    "internal"
                  } else prefs.readerMode
                  externalVersionDefaultOrNull(LocaleUtils.effectiveAssetTag(code), nextReaderMode)
                    ?.let { repo.setVersion(it) }

                  // AppCompat recreates Android activities when the locale
                  // changes. Do not request a second explicit recreation.
                  if (code != prevLang) {
                    platformSetAppLocale(code)
                  }
                }
              }
            )
          }
        }
      }

      Spacer(Modifier.height(4.dp))

      val languageKey = run {
        val eff = LocaleUtils.effectiveAssetTag(prefs.appLanguage)
        if (eff.startsWith("zh")) {
          if (eff.contains("hant", ignoreCase = true)) "zh-Hant" else "zh-Hans"
        } else eff.substringBefore('-')
      }

      val isInternal = prefs.readerMode == "internal"
      val versionChoices = if (isInternal) emptyList()
        else if (prefs.readerMode == "biblecom")
          (versionsByLang[languageKey] ?: versionsByLang["en"].orEmpty())
        else
          (bgVersionsByLang[languageKey] ?: bgVersionsByLang["en"].orEmpty())

      // In-app Bible version is independent of where scripture links open: it
      // drives the in-app reader, verse of the day, search, and share text, so
      // it stays visible whichever reader destination is selected.
      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
          text = stringResource(Res.string.in_app_bible_version),
          style = MaterialTheme.typography.titleSmall
        )
        Text(
          text = stringResource(Res.string.in_app_bible_version_desc),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        var internalVersionExpanded by remember { mutableStateOf(false) }
        val internalChoices = bibleEditionOptions(prefs.appLanguage)
        val selectedInternalLabel = internalChoices
          .firstOrNull { it.first == BibleEditions.selectedForLanguage(prefs.appLanguage, prefs.internalBibleVersion) }
          ?.second ?: internalChoices.first().second
        val inAppVersionCd = stringResource(Res.string.in_app_bible_version) + ", " + selectedInternalLabel
        Box {
          OutlinedButton(
            onClick = { internalVersionExpanded = true },
            modifier = Modifier.fillMaxWidth().semantics { contentDescription = inAppVersionCd }
          ) {
            Text(selectedInternalLabel, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.clearAndSetSemantics {})
          }
          DropdownMenu(
            expanded = internalVersionExpanded,
            onDismissRequest = { internalVersionExpanded = false }
          ) {
            internalChoices.forEach { (id, label) ->
              DropdownMenuItem(
                text = { Text(label) },
                onClick = {
                  internalVersionExpanded = false
                  scope.launch { repo.setInternalBibleVersion(id) }
                }
              )
            }
          }
        }
      }

      Spacer(Modifier.height(4.dp))

      Text(stringResource(Res.string.preferred_reader), style = MaterialTheme.typography.titleSmall)
      Text(stringResource(Res.string.preferred_reader_subtitle), style = MaterialTheme.typography.bodySmall)
      val readerModes = if (languageKey == "sw") listOf("internal", "biblecom")
        else listOf("internal", "biblecom", "biblegateway")
      val readerLabels = readerModes.map { mode ->
        when (mode) {
          "internal" -> stringResource(Res.string.reader_internal)
          "biblecom" -> stringResource(Res.string.reader_biblecom)
          else -> stringResource(Res.string.reader_biblegateway)
        }
      }
      SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth().height(IntrinsicSize.Max)) {
        readerModes.forEachIndexed { idx, mode ->
          SegmentedButton(
            modifier = Modifier.fillMaxHeight(),
            selected = prefs.readerMode == mode,
            onClick = {
              if (prefs.readerMode != mode) {
                scope.launch {
                  repo.setReaderMode(mode)
                  externalVersionDefaultOrNull(LocaleUtils.effectiveAssetTag(prefs.appLanguage), mode)
                    ?.let { repo.setVersion(it) }
                }
              }
            },
            shape = SegmentedButtonDefaults.itemShape(index = idx, count = readerModes.size)
          ) { Text(readerLabels[idx], maxLines = 2, style = MaterialTheme.typography.labelSmall) }
        }
      }

      AnimatedVisibility(visible = !isInternal) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Spacer(Modifier.height(4.dp))
          Text(
            text = stringResource(
              if (prefs.readerMode == "biblegateway")
                Res.string.external_biblegateway_version_desc
              else
                Res.string.external_bible_version_desc
            ),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
          Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = stringResource(Res.string.external_bible_version),
              style = MaterialTheme.typography.titleSmall,
              modifier = Modifier.weight(1f)
            )
            Text(
              text = "${versionChoices.size}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          var verExpanded by remember { mutableStateOf(false) }
          val selectedExternalVersion = Linker.selectedVersionForReader(
            currentVersion = prefs.translation,
            readerMode = prefs.readerMode,
            appLanguage = prefs.appLanguage
          ) ?: prefs.translation
          val externalVersionCd = stringResource(Res.string.external_bible_version) + ", " + selectedExternalVersion
          Box {
            OutlinedButton(onClick = { verExpanded = true }, modifier = Modifier.fillMaxWidth().semantics { contentDescription = externalVersionCd }) {
              Text(selectedExternalVersion, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.clearAndSetSemantics {})
            }
            DropdownMenu(expanded = verExpanded, onDismissRequest = { verExpanded = false }) {
              versionChoices.forEach { v ->
                DropdownMenuItem(
                  text = { Text(v) },
                  onClick = { verExpanded = false; scope.launch { repo.setVersion(v) } }
                )
              }
            }
          }
        }
      }

      Spacer(Modifier.height(4.dp))

      AnimatedVisibility(visible = isInternal) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            stringResource(Res.string.verse_share_link_provider),
            style = MaterialTheme.typography.titleSmall
          )
          Text(
            stringResource(Res.string.verse_share_link_provider_desc),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
          val shareProviders = if (languageKey == "sw") listOf("biblecom" to "Bible.com")
            else listOf("biblecom" to "Bible.com", "biblegateway" to "Bible Gateway")
          val selectedShareProvider = if (languageKey == "sw") "biblecom"
            else normalizeVerseShareProvider(prefs.verseShareProvider)
          SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth().height(IntrinsicSize.Max)) {
            shareProviders.forEachIndexed { index, (provider, label) ->
              SegmentedButton(
                modifier = Modifier.fillMaxHeight(),
                selected = selectedShareProvider == provider,
                onClick = { scope.launch { repo.setVerseShareProvider(provider) } },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = shareProviders.size)
              ) {
                Text(label, maxLines = 2, style = MaterialTheme.typography.labelSmall)
              }
            }
          }
        }
      }

      // Collections
      Text(stringResource(Res.string.collections), style = MaterialTheme.typography.titleSmall)
      SettingsSwitch(stringResource(Res.string.pseudepigrapha), prefs.showPseudepigrapha) {
        scope.launch { repo.setPseudepigrapha(it) }
      }
      SettingsSwitch(stringResource(Res.string.deuterocanonical), prefs.showDeutero) {
        scope.launch { repo.setDeutero(it) }
      }
      SettingsSwitch(stringResource(Res.string.apocrypha), prefs.showApoc) {
        scope.launch { repo.setApoc(it) }
      }

      HorizontalDivider(Modifier.padding(vertical = 8.dp))

      // ─── SEARCH SECTION ───
      SectionHeader(stringResource(Res.string.search_section), sectionOffsets)
      SettingsSwitch(stringResource(Res.string.ai_search), prefs.aiSearch) {
        scope.launch { repo.setAiSearch(it) }
      }
      Text(
        stringResource(Res.string.ai_search_desc),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )

      HorizontalDivider(Modifier.padding(vertical = 8.dp))

      // Daily notifications remain between Search and Accessibility.
      SectionHeader(stringResource(Res.string.daily_notification_title), sectionOffsets)
      SettingsSwitch(stringResource(Res.string.daily_notification_toggle), prefs.dailyVerseNotifications) { enabled ->
        if (!notificationPermissionPending) {
          if (!enabled) {
            DailyVerseNotificationBridge.clearPermissionRequestFeedback()
            scope.launch { repo.setDailyVerseNotifications(false) }
          } else {
            notificationPermissionPending = true
            DailyVerseNotificationBridge.requestPermission { granted ->
              notificationPermissionPending = false
              if (granted) scope.launch { repo.setDailyVerseNotifications(true) }
            }
          }
        }
      }
      Text(stringResource(Res.string.daily_notification_desc), style = MaterialTheme.typography.bodySmall)
      TextButton(onClick = { showNotificationTime = true }) {
        val clock = notificationClockTime(prefs.dailyVerseNotificationMinuteOfDay, prefs.dailyVerseNotification24Hour)
        val displayTime = if (prefs.dailyVerseNotification24Hour) clock.digits else stringResource(
          Res.string.daily_notification_time_with_period, clock.digits,
          stringResource(if (clock.isAfternoon) Res.string.daily_notification_pm else Res.string.daily_notification_am)
        )
        Text(stringResource(Res.string.daily_notification_time) + ": " + displayTime)
      }
      if (isApplePlatform) {
        Text(stringResource(Res.string.daily_notification_ios_window), style = MaterialTheme.typography.bodySmall)
      }
      if (notificationPermissionDenied || (prefs.dailyVerseNotifications && notificationAllowed == false)) {
        Text(stringResource(Res.string.daily_notification_permission_denied), style = MaterialTheme.typography.bodySmall)
      }
      if (notificationPermissionDenied || prefs.dailyVerseNotifications) {
        TextButton(onClick = { DailyVerseNotificationBridge.openSettings() }) {
          Text(stringResource(Res.string.daily_notification_system_settings))
        }
      }
      HorizontalDivider(Modifier.padding(vertical = 8.dp))

      // ─── ACCESSIBILITY SECTION ───
      SectionHeader(stringResource(Res.string.accessibility_section), sectionOffsets)
      SettingsSwitch(stringResource(Res.string.haptic_feedback), prefs.hapticEnabled) {
        scope.launch { repo.setHapticEnabled(it) }
      }
      SettingsSwitch(stringResource(Res.string.expand_notes_default), prefs.expandNotesDefault) {
        scope.launch { repo.setExpandNotesDefault(it) }
      }

      HorizontalDivider(Modifier.padding(vertical = 8.dp))

      // ─── TEXT-TO-SPEECH SECTION ───
      SectionHeader(stringResource(Res.string.tts_section), sectionOffsets)
      SettingsSwitch(stringResource(Res.string.tts_auto_continue), prefs.autoContinueTts) {
        scope.launch { repo.setAutoContinueTts(it) }
      }
      SettingsSwitch(stringResource(Res.string.tts_cross_book), prefs.crossBookTts) {
        scope.launch { repo.setCrossBookTts(it) }
      }
      SettingsSwitch(stringResource(Res.string.tts_read_intros), prefs.ttsReadIntros) {
        scope.launch { repo.setTtsReadIntros(it) }
      }

      HorizontalDivider(Modifier.padding(vertical = 8.dp))

      // ─── DATA SECTION ───
      SectionHeader(stringResource(Res.string.data_section), sectionOffsets)
      Text(
        stringResource(Res.string.data_section_desc),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
      Spacer(Modifier.height(8.dp))

      var exportResult by remember { mutableStateOf<String?>(null) }
      var importResult by remember { mutableStateOf<String?>(null) }

      val savedMsg = stringResource(Res.string.backup_saved)
      val successMsg = stringResource(Res.string.import_success)
      val errorMsg = stringResource(Res.string.import_error)

      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = {
          scope.launch {
            // Write the backup to a file the OS save dialog places. The old
            // clipboard copy silently truncated large backups and lost data.
            val backup = repo.exportBackup()
            val saved = runCatching {
              FileKit.openFileSaver(
                bytes = backup.encodeToByteArray(),
                suggestedName = "biblecompanion-backup",
                extension = "json"
              )
            }.getOrNull()
            if (saved != null) exportResult = savedMsg
          }
        }) {
          Text(stringResource(Res.string.export_data))
        }
        OutlinedButton(onClick = {
          scope.launch {
            // Read the chosen backup file instead of a pasted blob, which
            // choked on size the same way the clipboard export did.
            val picked = runCatching {
              FileKit.openFilePicker(type = FileKitType.File("json"))
            }.getOrNull()
            if (picked != null) {
              val text = runCatching { picked.readString() }.getOrNull()
              val ok = text != null && repo.importBackup(text)
              importResult = if (ok) successMsg else errorMsg
            }
          }
        }) {
          Text(stringResource(Res.string.import_data))
        }
      }

      exportResult?.let { msg ->
        Text(msg, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        LaunchedEffect(msg) { delay(3000.milliseconds); exportResult = null }
      }
      importResult?.let { msg ->
        Text(msg, style = MaterialTheme.typography.bodySmall,
          color = if (msg == successMsg) MaterialTheme.colorScheme.primary
                  else MaterialTheme.colorScheme.error)
        LaunchedEffect(msg) { delay(3000.milliseconds); importResult = null }
      }

      HorizontalDivider(Modifier.padding(vertical = 8.dp))

      // ─── SUPPORT SECTION ───
      SectionHeader(stringResource(Res.string.support), sectionOffsets)

      OutlinedButton(
        onClick = {
          val url = if (isApplePlatform)
            "https://apps.apple.com/us/app/bible-companion-offline/id6763134690"
          else
            "https://play.google.com/store/apps/details?id=com.dividesbyzer0.biblecompanion"
          platformOpenUrl(ctx, url)
        }
      ) {
        Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(stringResource(Res.string.rate_app))
      }

      val shareAppSubject = stringResource(Res.string.app_name)
      OutlinedButton(
        onClick = {
          platformShareText(
            ctx,
            shareAppSubject,
            "https://wordinlight.org/biblecompanion"
          )
        }
      ) {
        Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(stringResource(Res.string.share_app))
      }

      // Donate is Android-only by design; iOS shows no donation control.
      if (!isApplePlatform) {
        OutlinedButton(onClick = { platformOpenUrl(ctx, "https://wordinlight.org/donate") }) {
          Icon(Icons.Filled.Favorite, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(Modifier.width(8.dp))
          Text(stringResource(Res.string.donate_button))
        }
      }
    }
    }
  }
}

@Composable
private fun SectionHeader(text: String, offsets: MutableMap<String, Int>? = null) {
  Text(
    text,
    style = MaterialTheme.typography.titleMedium,
    color = MaterialTheme.colorScheme.primary,
    modifier = Modifier
      .onGloballyPositioned { offsets?.put(text, it.positionInParent().y.toInt()) }
      .padding(bottom = 4.dp)
  )
}

@Composable
private fun SettingsSwitch(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
  Row(
    Modifier
      .fillMaxWidth()
      .toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f).padding(end = 8.dp))
    Switch(checked = checked, onCheckedChange = null)
  }
}

/**
 * A miniature native-page preview using the same color scheme as the app.
 * All visual marks are decoration, not sample Scripture or progress data.
 */
@Composable
private fun ThemeSwatchChip(
  label: String,
  scheme: androidx.compose.material3.ColorScheme,
  isSelected: Boolean,
  onClick: () -> Unit
) {
  val borderColor = if (isSelected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.outlineVariant
  val borderWidth = if (isSelected) 2.dp else 1.dp
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(14.dp),
    tonalElevation = if (isSelected) 2.dp else 0.dp,
    border = BorderStroke(borderWidth, borderColor),
    modifier = Modifier.width(136.dp).semantics { selected = isSelected }
  ) {
    Column(
      Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Box(
        Modifier
          .fillMaxWidth()
          .height(82.dp)
          .clip(RoundedCornerShape(8.dp))
          .background(scheme.surface)
      ) {
        Column(Modifier.fillMaxSize().padding(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(12.dp).clip(CircleShape).background(scheme.primary))
            Spacer(Modifier.width(6.dp))
            Box(Modifier.weight(1f).height(5.dp).background(scheme.onSurface.copy(alpha = 0.65f), RoundedCornerShape(3.dp)))
          }
          Box(Modifier.fillMaxWidth().height(22.dp).background(scheme.primaryContainer, RoundedCornerShape(6.dp)))
          Box(Modifier.fillMaxWidth(0.9f).height(4.dp).background(scheme.onSurface.copy(alpha = 0.45f), RoundedCornerShape(2.dp)))
          Box(Modifier.fillMaxWidth(0.7f).height(4.dp).background(scheme.onSurface.copy(alpha = 0.3f), RoundedCornerShape(2.dp)))
        }
      }
      Text(
        label,
        style = MaterialTheme.typography.labelMedium,
        textAlign = TextAlign.Center,
        color = if (isSelected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurface
      )
    }
  }
}

// -------------------- ABOUT Screen ------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(appLanguage: String, onBack: () -> Unit) {
  val ctx = LocalPlatformContext.current
  Scaffold(
    topBar = {
      CenterAlignedTopAppBar(
        title = { Text(stringResource(Res.string.about_title)) },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(Res.string.back))
          }
        }
      )
    }
  ) { pad ->
    FadingScrollColumn(
      modifier = Modifier.padding(pad),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Spacer(Modifier.height(8.dp))

      // App icon — uses the launcher foreground artwork.
      Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = Modifier.size(96.dp)
      ) {
        Image(
          painter = painterResource(Res.drawable.app_icon),
          contentDescription = null,
          modifier = Modifier.fillMaxSize()
        )
      }

      Text(
        stringResource(Res.string.app_name),
        style = MaterialTheme.typography.headlineSmall
      )

      val versionText = remember(ctx) {
        val v = platformAppVersion(ctx)
        val b = platformAppBuild(ctx)
        if (v.isBlank()) "" else if (b.isBlank()) v else "$v ($b)"
      }
      if (versionText.isNotBlank()) {
        Text(
          stringResource(Res.string.version_label, versionText),
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }

      Spacer(Modifier.height(8.dp))

      // Content
      SelectionContainer {
        Column(
          Modifier.fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(12.dp),
          horizontalAlignment = Alignment.Start
        ) {
          Text(stringResource(Res.string.about_what_title), style = MaterialTheme.typography.titleMedium)
          Text(stringResource(Res.string.about_what_text), style = MaterialTheme.typography.bodyLarge)
          Text(stringResource(Res.string.about_features_text), style = MaterialTheme.typography.bodyLarge)
          Text(
            stringResource(Res.string.about_mission_text),
            style = MaterialTheme.typography.bodyLarge
          )
          if (LocaleUtils.effectiveAssetTag(appLanguage) == "sw") {
            Text(stringResource(Res.string.swahili_sources_title), style = MaterialTheme.typography.titleMedium)
            Text(stringResource(Res.string.swahili_onen_attribution), style = MaterialTheme.typography.bodyMedium)
            Text(stringResource(Res.string.swahili_suv_attribution), style = MaterialTheme.typography.bodyMedium)
          }
          Text(
            stringResource(Res.string.about_free_text),
            style = MaterialTheme.typography.titleSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
          )
        }
      }

      Spacer(Modifier.height(16.dp))

      // Rate button — Play Store on Android, App Store on iOS
      OutlinedButton(
        onClick = {
          val url = if (isApplePlatform)
            "https://apps.apple.com/us/app/bible-companion-offline/id6763134690"
          else
            "https://play.google.com/store/apps/details?id=com.dividesbyzer0.biblecompanion"
          platformOpenUrl(ctx, url)
        }
      ) {
        Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(stringResource(Res.string.rate_app))
      }

      // Share app button
      val shareAppSubject = stringResource(Res.string.app_name)
      OutlinedButton(
        onClick = {
          platformShareText(
            ctx,
            shareAppSubject,
            "https://wordinlight.org/biblecompanion"
          )
        }
      ) {
        Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(stringResource(Res.string.share_app))
      }

      // Ministry website, both platforms
      OutlinedButton(onClick = { platformOpenUrl(ctx, "https://wordinlight.org/") }) {
        Icon(Icons.Filled.Public, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(stringResource(Res.string.ministry_link))
      }
    }
  }
}

// -------------------- Generic Notes Screen (replaces 10 identical screens) ------------------
private fun splitMarkdownSections(body: String, headingPrefix: String = "## "): List<Pair<String?, String>> {
  if (body.isBlank()) return listOf(null to body)
  val lines = body.replace("\r\n", "\n").split('\n')
  val sections = mutableListOf<Pair<String?, StringBuilder>>()
  var current: Pair<String?, StringBuilder> = null to StringBuilder()
  // Build the "too deep" prefix to exclude sub-headings (e.g. "### " when splitting on "## ")
  val tooDeep = "$headingPrefix#"
  for (line in lines) {
    if (line.startsWith(headingPrefix) && !line.startsWith(tooDeep)) {
      if (current.second.isNotEmpty() || current.first != null) sections.add(current.first to current.second)
      current = line.removePrefix(headingPrefix).trim() to StringBuilder()
    } else {
      if (current.second.isNotEmpty()) current.second.append('\n')
      current.second.append(line)
    }
  }
  if (current.second.isNotEmpty() || current.first != null) sections.add(current.first to current.second)
  return sections.map { it.first to it.second.toString() }
}

internal fun genericNotesPlainText(
  body: String,
  divineName: String,
  appLanguage: String,
  divineNameColorActive: Boolean
): String {
  fun transform(text: String): String = applyDivineName(
    text = text,
    mode = divineName,
    lang = appLanguage,
    colorActive = divineNameColorActive,
    collection = "old_testament"
  )

  fun isDisplayHeading(line: String): Boolean =
    line.startsWith("# ") ||
      line.startsWith("## ") ||
      line.startsWith("### ") ||
      line.startsWith("#### ")

  // H5/H6 and indented hash-prefixed lines render as body text. Protect their
  // literal hashes from markdownToPlainText's broader heading cleanup.
  val literalHash = '\uFDEF'
  fun protectLiteralHeading(text: String): String = text.lines().joinToString("\n") { line ->
    val hashCount = line.takeWhile { it == '#' }.length
    if (hashCount in 1..6 && line.getOrNull(hashCount)?.isWhitespace() == true) {
      literalHash.toString().repeat(hashCount) + line.substring(hashCount)
    } else {
      line
    }
  }

  val lines = stripMarkdownHtmlComments(body).replace("\r\n", "\n").split('\n')
  val displayBlocks = mutableListOf<String>()
  val tableSeparator = Regex("""^\|\s*:?-{3,}:?\s*(\|\s*:?-{3,}:?\s*)+\|?\s*$""")
  var i = 0
  while (i < lines.size) {
    val raw = lines[i]
    when {
      isDisplayHeading(raw) || raw.trim() == "---" -> {
        displayBlocks += raw
        i++
      }
      raw.trimStart().startsWith(">") -> {
        val quoteLines = mutableListOf<String>()
        var j = i
        while (j < lines.size && lines[j].trimStart().startsWith(">")) {
          quoteLines += lines[j].trimStart().removePrefix(">").removePrefix(" ")
          j++
        }
        displayBlocks += transform(quoteLines.joinToString("\n"))
          .lines().joinToString("\n") { "> $it" }
        i = j
      }
      raw.trimStart().startsWith("- ") -> {
        val indent = raw.takeWhile { it.isWhitespace() }
        val content = raw.trimStart().removePrefix("- ").trim()
        displayBlocks += "$indent- ${transform(content)}"
        i++
      }
      raw.trimStart().matches(Regex("""\d+[.)]\s+.*""")) -> {
        val indent = raw.takeWhile { it.isWhitespace() }
        displayBlocks += indent + transform(raw.trimStart().trim())
        i++
      }
      raw.trimStart().startsWith("|") && raw.contains("|") -> {
        var j = i
        while (j < lines.size && lines[j].trim().startsWith("|") && lines[j].contains("|")) {
          val tableLine = lines[j]
          displayBlocks += if (tableSeparator.matches(tableLine.trim())) {
            tableLine
          } else {
            tableLine.split('|').joinToString("|") { cell -> transform(cell) }
          }
          j++
        }
        i = j
      }
      raw.isNotBlank() -> {
        val paragraph = StringBuilder()
        var j = i
        while (
          j < lines.size &&
          lines[j].isNotBlank() &&
          lines[j].trim() != "---" &&
          (j == i || !isDisplayHeading(lines[j]))
        ) {
          if (paragraph.isNotEmpty()) {
            val previous = lines[j - 1]
            if (previous.length >= 2 && previous.endsWith("  ")) paragraph.append('\n')
            else paragraph.append(' ')
          }
          paragraph.append(lines[j].trim())
          j++
        }
        displayBlocks += protectLiteralHeading(transform(paragraph.toString()))
        i = j
      }
      else -> {
        displayBlocks += ""
        i++
      }
    }
  }

  return markdownToPlainText(displayBlocks.joinToString("\n"))
    .replace(literalHash, '#')
}

@Composable
private fun FullNoteSelectionDialog(
  noteText: String,
  onDismiss: () -> Unit,
  onCopyAll: () -> Unit
) {
  val focusRequester = remember { FocusRequester() }
  var selectedValue by remember(noteText) {
    mutableStateOf(
      TextFieldValue(
        text = noteText,
        selection = TextRange(0, noteText.length)
      )
    )
  }

  LaunchedEffect(noteText) {
    withFrameNanos { }
    focusRequester.requestFocus()
  }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(stringResource(Res.string.select_all)) },
    text = {
      BasicTextField(
        value = selectedValue,
        onValueChange = { next ->
          if (next.text == noteText) selectedValue = next
        },
        readOnly = true,
        textStyle = MaterialTheme.typography.bodyMedium.copy(
          color = MaterialTheme.colorScheme.onSurface
        ),
        modifier = Modifier
          .fillMaxWidth()
          .heightIn(max = 420.dp)
          .focusRequester(focusRequester)
      )
    },
    confirmButton = {
      TextButton(onClick = onCopyAll) {
        Text(stringResource(Res.string.copy_all))
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text(stringResource(Res.string.cancel))
      }
    }
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GenericNotesScreen(
  titleRes: StringResource,
  assetFileName: String,
  prefs: PrefsState,
  repo: PrefsRepo,
  collapsible: Boolean = false,
  headingPrefix: String = "## ",
  // false renders the note as one plain scrolling column with regular markdown
  // headings: no collapsible section cards and no jump-to-section dropdown in
  // the app bar.
  toc: Boolean = true,
  onBack: () -> Unit
) {
  val ctx = LocalPlatformContext.current
  val notesLanguage = LocaleUtils.effectiveAssetTag(prefs.appLanguage)
  val notesKey = notesScreenKey(notesLanguage, assetFileName)
  var body by remember(notesKey) { mutableStateOf("") }

  LaunchedEffect(notesKey) {
    body = readAssetText(ctx, "notes/$notesLanguage/$assetFileName")
      ?: readAssetText(ctx, "notes/en/$assetFileName")
      ?: "\u2014"
  }

  val titleText = stringResource(titleRes)
  val fullNoteText = remember(body, prefs.divineName, prefs.divineNameColor, notesLanguage) {
    genericNotesPlainText(
      body = body,
      divineName = prefs.divineName,
      appLanguage = notesLanguage,
      divineNameColorActive = prefs.divineNameColor != "default"
    )
  }
  val sections = remember(body, headingPrefix) { splitMarkdownSections(body, headingPrefix) }
  val sectionHeaders = remember(sections) { sections.mapNotNull { it.first } }
  val showToc = toc && !collapsible && sectionHeaders.size >= 8

  var noteState by remember(notesKey) {
    mutableStateOf(LiveNotesScreenStates.read(prefs.notesExpandedSectionsJson, notesLanguage, assetFileName))
  }
  val tocListState = rememberSaveable(notesKey, saver = LazyListState.Saver) {
    LazyListState(noteState.firstVisibleItem.coerceAtLeast(0), noteState.firstVisibleOffset.coerceAtLeast(0))
  }
  val collapsibleListState = rememberSaveable(notesKey, saver = LazyListState.Saver) {
    LazyListState(noteState.firstVisibleItem.coerceAtLeast(0), noteState.firstVisibleOffset.coerceAtLeast(0))
  }
  val scope = rememberCoroutineScope()
  val snackbarHostState = remember { SnackbarHostState() }
  val copiedMessage = stringResource(Res.string.copied_to_clipboard)
  var tocDropdownExpanded by remember { mutableStateOf(false) }

  var selectionResetKey by remember(notesKey) { mutableStateOf(0) }
  var selectionGeneration by remember(notesKey) { mutableStateOf(0L) }
  var showDismissButton by remember(notesKey) { mutableStateOf(false) }
  var showFullSelection by remember(notesKey) { mutableStateOf(false) }
  val nativeTextToolbar = androidx.compose.ui.platform.LocalTextToolbar.current
  val nativeClipboard = androidx.compose.ui.platform.LocalClipboard.current
  val notesFocusManager = androidx.compose.ui.platform.LocalFocusManager.current

  fun resetNoteSelectionState() {
    selectionGeneration++
    showDismissButton = false
    selectionResetKey++
    notesFocusManager.clearFocus()
  }

  val noteToolbar = remember(notesKey, nativeTextToolbar, notesFocusManager) {
    NotesSelectionToolbar(
      delegate = nativeTextToolbar,
      onVisibilityChanged = {
        if (it) selectionGeneration++
        showDismissButton = it
      },
      onSelectWholeNote = {
        resetNoteSelectionState()
        showFullSelection = true
      },
      platformFinishesActionCallback = !isApplePlatform
    )
  }
  fun clearNoteSelection() {
    resetNoteSelectionState()
    noteToolbar.hide()
  }
  val noteClipboard = remember(notesKey, nativeClipboard, nativeTextToolbar, notesFocusManager) {
    NotesSelectionClipboard(
      nativeClipboard,
      selectionGeneration = { selectionGeneration }
    ) { clearNoteSelection() }
  }
  DisposableEffect(noteToolbar) {
    onDispose {
      selectionGeneration++
      noteToolbar.hide()
    }
  }
  val noteContentSelectionModifier = Modifier.pointerInput(notesKey) {
    awaitEachGesture {
      awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
      // Native handles live in a popup. A new page gesture hides stale chrome;
      // an actual selection reopens it through the toolbar callback.
      showDismissButton = false
    }
  }

  fun copyAllNote() {
    platformCopyToClipboard(ctx, titleText, fullNoteText)
    clearNoteSelection()
    scope.launch {
      snackbarHostState.currentSnackbarData?.dismiss()
      snackbarHostState.showSnackbar(copiedMessage, duration = SnackbarDuration.Short)
    }
  }

  fun saveNoteState(state: NotesScreenState) {
    LiveNotesScreenStates.record(notesLanguage, assetFileName, state)
    val payload = Json.encodeToString(state)
    // Start the short preference transaction before navigation disposes this
    // scope; finish it even when the user immediately leaves the page.
    scope.launchNoteStateWrite {
      repo.setNoteScreenState(notesLanguage, assetFileName, payload)
    }
  }
  fun updateNoteState(state: NotesScreenState) {
    noteState = state
    saveNoteState(state)
  }
  val activeListState = if (collapsible) collapsibleListState else tocListState
  LaunchedEffect(notesKey, body, collapsible, showToc) {
    if (body.isNotBlank() && (collapsible || showToc)) {
      snapshotFlow { activeListState.firstVisibleItemIndex to activeListState.firstVisibleItemScrollOffset }
        .distinctUntilChanged().collectLatest { (index, offset) ->
          delay(250.milliseconds)
          updateNoteState(noteState.copy(firstVisibleItem = index, firstVisibleOffset = offset))
        }
    }
  }
  DisposableEffect(notesKey, collapsible, showToc) {
    onDispose {
      if (body.isNotBlank() && (collapsible || showToc)) {
        saveNoteState(noteState.copy(firstVisibleItem = activeListState.firstVisibleItemIndex,
          firstVisibleOffset = activeListState.firstVisibleItemScrollOffset))
      }
    }
  }

  val currentSectionTitle = if (showToc) {
    val firstVisible = tocListState.firstVisibleItemIndex
    if (firstVisible < sections.size) sections[firstVisible].first ?: titleText else titleText
  } else titleText

  Scaffold(
    snackbarHost = { SnackbarHost(snackbarHostState) },
    topBar = {
      CenterAlignedTopAppBar(
        title = {
          if (showToc) {
            Box {
              Row(
                Modifier.clickable { tocDropdownExpanded = !tocDropdownExpanded },
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  currentSectionTitle,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier.weight(1f, fill = false)
                )
                Icon(
                  if (tocDropdownExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                  contentDescription = null,
                  modifier = Modifier.size(20.dp)
                )
              }
              DropdownMenu(
                expanded = tocDropdownExpanded,
                onDismissRequest = { tocDropdownExpanded = false }
              ) {
                sectionHeaders.forEach { header ->
                  val sectionItemIdx = sections.indexOfFirst { it.first == header }
                  DropdownMenuItem(
                    text = { Text(header, maxLines = 2, overflow = TextOverflow.Ellipsis) },
                    onClick = {
                      tocDropdownExpanded = false
                      scope.launch { tocListState.animateScrollToItem(sectionItemIdx) }
                    }
                  )
                }
              }
            }
          } else {
            Text(titleText)
          }
        },
        navigationIcon = {
          IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(Res.string.back))
          }
        },
        actions = {
          if (fullNoteText.isNotBlank()) {
            IconButton(onClick = { clearNoteSelection(); showFullSelection = true }) {
              Icon(imageVector = Icons.Filled.SelectAll, contentDescription = stringResource(Res.string.select_all))
            }
            IconButton(onClick = { copyAllNote() }) {
              Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = stringResource(Res.string.copy_all))
            }
            IconButton(onClick = { platformShareText(ctx, titleText, fullNoteText) }) {
              Icon(imageVector = Icons.Filled.Share, contentDescription = stringResource(Res.string.share))
            }
          }
        }
      )
    }
  ) { pad ->
    CompositionLocalProvider(
      androidx.compose.ui.platform.LocalTextToolbar provides noteToolbar,
      androidx.compose.ui.platform.LocalClipboard provides noteClipboard
    ) {
    Box(Modifier.fillMaxSize()) {
    if (collapsible && sectionHeaders.size >= 2) {
      // Collapsible sections mode: each headed section is expandable
      LazyColumn(
        state = collapsibleListState,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(pad).then(noteContentSelectionModifier)
      ) {
        items(
          count = sections.size,
          key = { idx -> sections[idx].first ?: "csection_$idx" }
        ) { idx ->
          val (header, sectionBody) = sections[idx]
          if (header != null) {
            val isExpanded = header in noteState.expandedHeaders
            Card(
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(12.dp),
              colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
              )
            ) {
              Column(Modifier.padding(12.dp)) {
                Row(
                  Modifier.fillMaxWidth().clickable {
                    val next = if (isExpanded) noteState.expandedHeaders - header else noteState.expandedHeaders + header
                    updateNoteState(noteState.copy(expandedHeaders = next))
                  },
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text(
                    mdInline(header),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f)
                  )
                  Icon(
                    if (isExpanded) Icons.Filled.KeyboardArrowUp
                    else Icons.Filled.KeyboardArrowDown,
                    contentDescription = null
                  )
                }
                AnimatedVisibility(visible = isExpanded) {
                  val subSections = remember(sectionBody) { splitMarkdownSections(sectionBody, "### ") }
                  val hasSubHeadings = subSections.any { it.first != null }
                  if (hasSubHeadings) {
                    Column(Modifier.padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                      for ((subIdx, sub) in subSections.withIndex()) {
                        val (subHeader, subBody) = sub
                        if (subHeader != null) {
                          val subKey = notesHeaderPath(header, subHeader)
                          key(subKey) {
                            val subExpanded = subKey in noteState.expandedPaths
                            Card(
                              modifier = Modifier.fillMaxWidth(),
                              shape = RoundedCornerShape(8.dp),
                              colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                              )
                            ) {
                              Column(Modifier.padding(10.dp)) {
                                Row(
                                  Modifier.fillMaxWidth().clickable {
                                    val next = if (subExpanded) noteState.expandedPaths - subKey else noteState.expandedPaths + subKey
                                    updateNoteState(noteState.copy(expandedPaths = next))
                                  },
                                  verticalAlignment = Alignment.CenterVertically
                                ) {
                                  Text(
                                    mdInline(subHeader),
                                    style = MaterialTheme.typography.titleSmall,
                                    modifier = Modifier.weight(1f)
                                  )
                                  Icon(
                                    if (subExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                  )
                                }
                                if (subExpanded) {
                                  Column(Modifier.padding(top = 6.dp)) {
                                    val subSubSections = remember(subBody) { splitMarkdownSections(subBody, "#### ") }
                                    val hasSubSubHeadings = subSubSections.any { it.first != null }
                                    if (hasSubSubHeadings) {
                                      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        for ((ssIdx, ss) in subSubSections.withIndex()) {
                                          val (ssHeader, ssBody) = ss
                                          if (ssHeader != null) {
                                            val ssKey = notesHeaderPath(header, subHeader, ssHeader)
                                            key(ssKey) {
                                              val ssExpanded = ssKey in noteState.expandedPaths
                                              Card(
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(6.dp),
                                                colors = CardDefaults.cardColors(
                                                  containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                                )
                                              ) {
                                                Column(Modifier.padding(8.dp)) {
                                                  Row(
                                                    Modifier.fillMaxWidth().clickable {
                                                      val next = if (ssExpanded) noteState.expandedPaths - ssKey else noteState.expandedPaths + ssKey
                                                      updateNoteState(noteState.copy(expandedPaths = next))
                                                    },
                                                    verticalAlignment = Alignment.CenterVertically
                                                  ) {
                                                    Text(
                                                      mdInline(ssHeader),
                                                      style = MaterialTheme.typography.labelLarge,
                                                      modifier = Modifier.weight(1f)
                                                    )
                                                    Icon(
                                                      if (ssExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                                                      contentDescription = null,
                                                      modifier = Modifier.size(18.dp)
                                                    )
                                                  }
                                                  if (ssExpanded) {
                                                    Column(Modifier.padding(top = 4.dp)) {
                                                      RenderNotesMarkdown(body = ssBody, prefs = prefs, selectionResetKey = selectionResetKey)
                                                    }
                                                  }
                                                }
                                              }
                                            }
                                          } else if (ssBody.isNotBlank()) {
                                            key("$header/$subHeader/inline_$ssIdx") {
                                              RenderNotesMarkdown(body = ssBody, prefs = prefs, selectionResetKey = selectionResetKey)
                                            }
                                          }
                                        }
                                      }
                                    } else {
                                      RenderNotesMarkdown(body = subBody, prefs = prefs, selectionResetKey = selectionResetKey)
                                    }
                                  }
                                }
                              }
                            }
                          }
                        } else if (subBody.isNotBlank()) {
                          key("$header/inline_$subIdx") {
                            RenderNotesMarkdown(body = subBody, prefs = prefs, selectionResetKey = selectionResetKey)
                          }
                        }
                      }
                    }
                  } else {
                    Column(Modifier.padding(top = 8.dp)) {
                      RenderNotesMarkdown(body = sectionBody, prefs = prefs, selectionResetKey = selectionResetKey)
                    }
                  }
                }
              }
            }
          } else {
            // Preamble section (no header): render directly
            if (sectionBody.isNotBlank()) {
              RenderNotesMarkdown(body = sectionBody, prefs = prefs, selectionResetKey = selectionResetKey)
            }
          }
        }
      }
    } else if (!showToc) {
      FadingScrollColumn(
        modifier = Modifier.padding(pad).then(noteContentSelectionModifier),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        RenderNotesMarkdown(body = body, prefs = prefs, selectionResetKey = selectionResetKey)
      }
    } else {
      LazyColumn(
        state = tocListState,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(pad).then(noteContentSelectionModifier)
      ) {
        items(
          count = sections.size,
          key = { idx -> sections[idx].first ?: "section_$idx" }
        ) { idx ->
          val (header, sectionBody) = sections[idx]
          Column {
            if (header != null) {
              Text(
                mdInline(header),
                style = MaterialTheme.typography.titleLarge
              )
              Spacer(Modifier.height(8.dp))
            }
            RenderNotesMarkdown(body = sectionBody, prefs = prefs, selectionResetKey = selectionResetKey)
          }
        }
      }
    }
    AnimatedVisibility(
      visible = showDismissButton,
      modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 24.dp)
    ) {
      SmallFloatingActionButton(
        onClick = { clearNoteSelection() },
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
      ) {
        Icon(Icons.Filled.Close, contentDescription = stringResource(Res.string.cancel), modifier = Modifier.size(18.dp))
      }
    }
    } // Box
    } // Selection toolbar provider
  }

  if (showFullSelection) {
    FullNoteSelectionDialog(
      noteText = fullNoteText,
      onDismiss = { showFullSelection = false },
      onCopyAll = {
        copyAllNote()
        showFullSelection = false
      }
    )
  }
}
