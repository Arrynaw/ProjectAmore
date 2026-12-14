package com.amoreproject.nihongozero

import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amoreproject.nihongozero.model.AppTab
import com.amoreproject.nihongozero.ui.components.DynamicIslandToast
import com.amoreproject.nihongozero.ui.components.SplashOverlay
import com.amoreproject.nihongozero.ui.components.WashiBottomNavigation
import com.amoreproject.nihongozero.ui.components.WashiTopHeader
import com.amoreproject.nihongozero.ui.screens.AddVocabBottomSheet
import com.amoreproject.nihongozero.ui.screens.DataStudioScreen
import com.amoreproject.nihongozero.ui.screens.FlashcardScreen
import com.amoreproject.nihongozero.ui.screens.GrammarScreen
import com.amoreproject.nihongozero.ui.screens.HomeScreen
import com.amoreproject.nihongozero.ui.screens.ImportExcelBottomSheet
import com.amoreproject.nihongozero.ui.screens.KanaScreen
import com.amoreproject.nihongozero.ui.screens.KanjiScreen
import com.amoreproject.nihongozero.ui.screens.PracticeScreen
import com.amoreproject.nihongozero.ui.screens.VocabScreen
import com.amoreproject.nihongozero.ui.theme.NihongoZeroTheme
import com.amoreproject.nihongozero.ui.theme.WashiBg
import com.amoreproject.nihongozero.viewmodel.NihongoViewModel
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NihongoZeroTheme {
                val vm: NihongoViewModel = viewModel()
                NihongoZeroApp(
                    vm = vm,
                    resolveDisplayName = ::queryDisplayName,
                    onFinishApp = { finish() }
                )
            }
        }
    }

    private fun queryDisplayName(uri: Uri): String {
        contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0) return cursor.getString(idx) ?: "file.xlsx"
            }
        }
        return uri.lastPathSegment ?: "file.xlsx"
    }
}

@Composable
private fun NihongoZeroApp(
    vm: NihongoViewModel,
    resolveDisplayName: (Uri) -> String,
    onFinishApp: () -> Unit
) {
    val state by vm.uiState.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current

    // System Back handling (matches handleAndroidBack() in source HTML)
    BackHandler(enabled = !state.showSplash) {
        val handled = vm.handleBackPress()
        if (!handled) onFinishApp()
    }

    // Storage Access Framework (SAF) Launchers for Excel & JSON
    val pickExcelLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            val filename = resolveDisplayName(uri)
            context.contentResolver.openInputStream(uri)?.use { stream ->
                vm.parseExcelFile(filename, stream)
            }
        }
    }

    val createTemplateExcelLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                vm.exportExcelTemplate(out)
            }
        }
    }

    val exportVocabExcelLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                vm.exportVocabExcel(out)
            }
        }
    }

    val exportVocabJsonLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                vm.exportVocabJson(out)
            }
        }
    }

    val importVocabJsonLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { reader ->
                vm.importVocabJson(reader.readText())
            }
        }
    }

    val exportQuestionsJsonLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                vm.exportStudioQuestionsJson(out)
            }
        }
    }

    val importQuestionsJsonLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { reader ->
                vm.importStudioQuestionsJson(reader.readText())
            }
        }
    }

    val exportDokkaiJsonLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                vm.exportDokkaiJson(out)
            }
        }
    }

    val importDokkaiJsonLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { reader ->
                vm.importDokkaiJson(reader.readText())
            }
        }
    }

    val headerSubtitle = if (state.activeTab == AppTab.FLASHCARD && state.fcSelectedGroup != null) {
        "Grup ${state.fcSelectedGroup!! + 1} • ${state.fcDeck.size} kosakata"
    } else null

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            containerColor = WashiBg,
            topBar = {
                WashiTopHeader(
                    activeTab = state.activeTab,
                    customSubtitle = headerSubtitle,
                    onKitsuneClick = { vm.switchTab(AppTab.FLASHCARD) },
                    onExcelClick = { vm.openImportExcelSheet() },
                    onJsonClick = { importVocabJsonLauncher.launch(arrayOf("application/json", "*/*")) },
                    onAddVocabClick = { vm.setShowAddVocabSheet(true) }
                )
            },
            bottomBar = {
                WashiBottomNavigation(
                    activeTab = state.activeTab,
                    onSelectTab = { vm.switchTab(it) }
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (state.activeTab) {
                    AppTab.HOME -> {
                        val quote = vm.quotes[state.quoteIndex.coerceIn(vm.quotes.indices)]
                        HomeScreen(
                            vocabList = state.vocabList,
                            masteredIds = state.masteredIds,
                            grammarCount = vm.allGrammar.size,
                            quote = quote,
                            quoteIndex = state.quoteIndex,
                            quoteTotal = vm.quotes.size,
                            onSwitchTab = { vm.switchTab(it) },
                            onPrevQuote = { vm.prevQuote() },
                            onNextQuote = { vm.nextQuote() },
                            onRandomQuote = { vm.randomQuote() },
                            onSpeakQuote = { vm.speakCurrentQuote() },
                            onOpenAddVocab = { vm.setShowAddVocabSheet(true) },
                            onOpenDataStudio = { vm.switchTab(AppTab.DATA_STUDIO) }
                        )
                    }

                    AppTab.KANA -> KanaScreen(
                        script = state.kanaScript,
                        group = state.kanaGroup,
                        items = vm.kanaListFor(state.kanaGroup),
                        quizActive = state.kanaQuizActive,
                        quizScore = state.kanaQuizScore,
                        quizTarget = state.kanaQuizTarget,
                        quizOptions = state.kanaQuizOptions,
                        quizFeedback = state.kanaQuizFeedback,
                        quizFeedbackPositive = state.kanaQuizFeedbackPositive,
                        onScriptChange = { vm.setKanaScript(it) },
                        onGroupChange = { vm.setKanaGroup(it) },
                        onToggleQuiz = { vm.toggleKanaQuiz() },
                        onAnswerQuiz = { vm.answerKanaQuiz(it) },
                        onSpeakChar = { vm.speak(it) }
                    )

                    AppTab.VOCAB -> VocabScreen(
                        vocabList = state.vocabList,
                        masteredIds = state.masteredIds,
                        search = state.vocabSearch,
                        levelFilter = state.vocabLevelFilter,
                        categoryFilter = state.vocabCategoryFilter,
                        statusFilter = state.vocabStatusFilter,
                        onSearchChange = { vm.updateVocabSearch(it) },
                        onLevelFilterChange = { vm.updateVocabLevel(it) },
                        onCategoryFilterChange = { vm.updateVocabCat(it) },
                        onStatusFilterChange = { vm.updateVocabStatus(it) },
                        onSpeak = { vm.speak(it) },
                        onToggleMastered = { vm.toggleVocabMastered(it) },
                        onDeleteCustom = { vm.deleteCustomVocab(it) },
                        isCustomOrImported = { vm.isCustomOrImported(it) },
                        onOpenAddVocab = { vm.setShowAddVocabSheet(true) }
                    )

                    AppTab.GRAMMAR -> GrammarScreen(
                        allGrammar = vm.allGrammar,
                        search = state.grammarSearch,
                        levelFilter = state.grammarLevelFilter,
                        onSearchChange = { vm.updateGrammarSearch(it) },
                        onLevelChange = { vm.setGrammarLevel(it) },
                        onSpeak = { vm.speak(it) }
                    )

                    AppTab.KANJI -> KanjiScreen(
                        allKanji = vm.allKanji,
                        search = state.kanjiSearch,
                        levelFilter = state.kanjiLevelFilter,
                        onSearchChange = { vm.updateKanjiSearch(it) },
                        onLevelChange = { vm.setKanjiLevel(it) },
                        onSpeak = { vm.speak(it) }
                    )

                    AppTab.FLASHCARD -> FlashcardScreen(
                        basePool = vm.getFlashcardBasePool(),
                        masteredIds = state.masteredIds,
                        deckFilter = state.fcDeckFilter,
                        selectedGroup = state.fcSelectedGroup,
                        deck = state.fcDeck,
                        currentIndex = state.fcIndex,
                        flipped = state.fcFlipped,
                        showFurigana = state.fcShowFurigana,
                        showRomaji = state.fcShowRomaji,
                        onDeckFilterChange = { vm.setFlashcardDeckFilter(it) },
                        onSelectGroup = { vm.selectFlashcardGroup(it) },
                        onBackToGroups = { vm.backToFlashcardGroups() },
                        onFlipCard = { vm.flipFlashcard() },
                        onPrevCard = { vm.prevFlashcard() },
                        onNextCard = { vm.nextFlashcard() },
                        onShuffleCards = { vm.shuffleFlashcards() },
                        onSpeak = { vm.speak(it) },
                        onShowFuriganaChange = { vm.setFlashcardFurigana(it) },
                        onShowRomajiChange = { vm.setFlashcardRomaji(it) },
                        onMarkStatus = { vm.markFlashcardStatus(it) }
                    )

                    AppTab.LATIHAN -> PracticeScreen(
                        state = state,
                        allGrammar = vm.allGrammar,
                        onSwitchPracticeType = { vm.switchPracticeType(it) },
                        onVqLevelChange = { vm.setVqLevel(it) },
                        onVqDirectionChange = { vm.setVqDirection(it) },
                        onVqCountChange = { vm.setVqCount(it) },
                        onVqFuriganaChange = { vm.setVqFurigana(it) },
                        onStartVocabQuiz = { vm.startVocabQuiz() },
                        onAnswerVocabQuiz = { vm.answerVocabQuiz(it) },
                        onResetVocabQuiz = { vm.resetVocabQuiz() },
                        onGqModeChange = { vm.setGqMode(it) },
                        onGqLevelChange = { vm.setGqLevel(it) },
                        onGqCountChange = { vm.setGqCount(it) },
                        onStartGrammarQuiz = { vm.startGrammarQuiz() },
                        onToggleGrammarChunk = { vm.toggleGrammarChunk(it) },
                        onSubmitGrammarOrder = { vm.submitGrammarOrder() },
                        onAnswerGrammarOption = { vm.answerGrammarOption(it) },
                        onResetGrammarQuiz = { vm.resetGrammarQuiz() },
                        onOpenDokkaiStory = { vm.openDokkaiStory(it) },
                        onCloseDokkaiReader = { vm.closeDokkaiReader() },
                        onDokkaiFuriganaChange = { vm.setDokkaiFurigana(it) },
                        onDokkaiTranslationChange = { vm.setDokkaiTranslation(it) }
                    )

                    AppTab.DATA_STUDIO -> DataStudioScreen(
                        studioQuestions = state.studioQuestions,
                        studioFilterLevel = state.studioFilterLevel,
                        dokkaiStories = state.dokkaiStories,
                        onBackHome = { vm.switchTab(AppTab.HOME) },
                        onOpenImportExcel = { vm.openImportExcelSheet() },
                        onExportVocabExcel = {
                            exportVocabExcelLauncher.launch("NihongoZero_Kosakata_${LocalDate.now()}.xlsx")
                        },
                        onImportVocabJson = {
                            importVocabJsonLauncher.launch(arrayOf("application/json", "*/*"))
                        },
                        onExportVocabJson = {
                            exportVocabJsonLauncher.launch("NihongoZero_Kosakata_${LocalDate.now()}.json")
                        },
                        onFilterLevelChange = { vm.setStudioFilterLevel(it) },
                        onSaveStudioQuestion = { editingId, level, mode, question, a, b, c, d, ans, pat, exp ->
                            vm.saveStudioQuestion(editingId, level, mode, question, a, b, c, d, ans, pat, exp)
                        },
                        onDeleteStudioQuestion = { vm.deleteStudioQuestion(it) },
                        onExportQuestionsJson = {
                            exportQuestionsJsonLauncher.launch("NihongoZero-Question-Bank.json")
                        },
                        onImportQuestionsJson = {
                            importQuestionsJsonLauncher.launch(arrayOf("application/json", "*/*"))
                        },
                        onSaveDokkaiStory = { editingId, title, level, genre, desc, jp, idText ->
                            vm.saveDokkaiStory(editingId, title, level, genre, desc, jp, idText)
                        },
                        onDeleteDokkaiStory = { vm.deleteDokkaiStory(it) },
                        onExportDokkaiJson = {
                            exportDokkaiJsonLauncher.launch("NihongoZero-Dokkai-Library.json")
                        },
                        onImportDokkaiJson = {
                            importDokkaiJsonLauncher.launch(arrayOf("application/json", "*/*"))
                        }
                    )
                }
            }
        }

        if (state.showAddVocabSheet) {
            AddVocabBottomSheet(
                onDismiss = { vm.setShowAddVocabSheet(false) },
                onSave = { kanji, kana, romaji, meaning, level, category, exJp, exId ->
                    vm.addVocab(kanji, kana, romaji, meaning, level, category, exJp, exId)
                }
            )
        }

        if (state.showImportExcelSheet) {
            ImportExcelBottomSheet(
                preview = state.excelPreview,
                selectedFilename = state.excelFilename,
                skipDuplicates = state.excelSkipDuplicates,
                onDismiss = { vm.closeImportExcelSheet() },
                onDownloadTemplate = {
                    createTemplateExcelLauncher.launch("Template_Kosakata_NihongoZero.xlsx")
                },
                onPickExcelFile = {
                    pickExcelLauncher.launch(
                        arrayOf(
                            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                            "*/*"
                        )
                    )
                },
                onSkipDuplicatesChange = { vm.setExcelSkipDuplicates(it) },
                onConfirmImport = { vm.confirmExcelImport() }
            )
        }

        DynamicIslandToast(toast = state.toast)
        SplashOverlay(visible = state.showSplash)
    }
}
