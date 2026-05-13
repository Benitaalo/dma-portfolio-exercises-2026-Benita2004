# Programming Portfolio - Student Application


*Please complete this document to confirm the work that has been done. You will also add your reflective report in the space provided*

Please replace ${\color{green}-- todo}$ with ${\color{blue}-- completed}$ once done.

Include an appropriate screenshot from your application to confirm completion. Screenshots should be added to 
the /images folder in the top-level repo.

PLEASE COMMIT TO THE MAIN BRANCH

---

### Student Application ###
(Please note that all these screens are not required - please add/remove as applicable)

|   **Application Screen 1 ${\color{green}-- todo}$**   |   **Application Screen 2 ${\color{green}-- todo}$**    | **Application Screen 3 ${\color{green}-- todo}$**   |
|:-------------------------------------------:|:-------------------------------------------:|:-------------------------------------------:|
| ![application part 1](./images/placeholder.jpg) | ![application part 2](./images/placeholder.jpg) |  ![application part 3](./images/placeholder.jpg) |


|   **Application Screen 4 ${\color{green}-- todo}$** |   **Application Screen 5 ${\color{green}-- todo}$**   |   **Application Screen 6 ${\color{green}-- todo}$**    |
|:-------------------------------------------:|:-------------------------------------------:|:-------------------------------------------:|
| ![application part 4](./images/placeholder.jpg) | ![application part 5](./images/placeholder.jpg) | ![application part 6](./images/placeholder.jpg) |


---



# REFLECTIVE REPORT

# Android Quiz Application Development


# Introduction

This report reflects on the design, development, implementation, and evaluation of a quiz-based Android application developed using Kotlin and Jetpack Compose. The application was created for the Developing Mobile Applications module and was designed to meet the main coursework requirements while also including several extension features. The completed application allows users to select Android-related quiz topics, answer ten multiple-choice questions, receive a final score, review answered questions, and store quiz history locally using ROOM Database.

The project was developed using Android Studio and Kotlin as the primary programming language. Several modern Android development technologies were used throughout the application including Jetpack Compose, MVVM architecture, StateFlow, Navigation Compose, Kotlin Serialization, ROOM Database, coroutines, and LazyColumn (Android Developers, 2025; Kotlin, 2025). Although the application initially started as a relatively simple quiz system, development became more complex as features such as quiz history, answer review screens, ROOM persistence, and multi-screen navigation were added. These created several challenges like state management, recomposition behaviour, navigation flow, and application structure. A large amount of the learning came from debugging these issues and improving how logic was organised between composable screens, the ViewModel, and repository classes. This also provided a stronger understanding of how Android applications manage state and configuration changes across multiple screens.

GitHub was used throughout the project to manage development progress and document changes to the application. A total of 89 commits were created during development, covering feature additions, UI improvements, navigation updates, debugging fixes, and database integration. Maintaining regular commits helped track progression across the project and made it easier to isolate issues during debugging. Overall, the completed application successfully met the coursework requirements while also improving understanding of modern Android development concepts including state management, persistence, reactive UI behaviour, and multi-screen application architecture.

---

# Project Planning and Development Lifecycle

The project followed an incremental development process where the main quiz functionality was completed before more advanced features were introduced. Earlier development focused on topic selection, question loading, answer selection, score calculation, and navigation between quiz screens. Once these systems were working reliably, additional functionality such as answer review summaries, ROOM Database persistence, history filtering, and detailed review screens was added gradually. This approach made debugging easier because individual systems could be tested before the application became more complex. This staged approach became important because several systems depended on each other later in development. For example, it was easier to test navigation flow before introducing database persistence, and score calculation could be validated properly before answer review systems were implemented.

One issue encountered during development involved keeping the application organised as more features were added. Earlier versions of the project placed too much logic directly inside composable screens. Although this initially accelerated development, it later became harder to maintain and debug as the application expanded. As the project expanded, logic was gradually moved into the ViewModel and repository classes to improve structure and reduce repeated code which is why GitHub was an important part of the development process because it allowed changes to be tracked gradually instead of uploading large updates all at once. Features, fixes, and UI improvements were implemented in smaller stages, making debugging easier when issues appeared during development.

Example commits included:

```
Started setting up ROOM database for quiz history extension
Connected ROOM database to QuizViewModel
Implemented NavHost navigation and improved ROOM quiz history system
Connected history cards to detailed quiz review with saved answers
Improved HistoryScreen UI and added clickable history navigation
Updated colour code in TopicScreen
```

The commit history showed how the application developed over time, beginning with quiz functionality and UI design before later expanding into ROOM persistence, navigation handling, answer review systems, and debugging improvements. Features were usually tested immediately after implementation to check that quiz progression, navigation flow, score calculation, and database behaviour were functioning correctly before moving onto additional functionality. This made debugging easier because issues could be identified earlier while systems were still relatively isolated. 

---

# Application Architecture and State Management

The application followed the MVVM (Model-View-ViewModel) architecture pattern, which separates UI logic from application behaviour to improve maintainability (Android Developers, 2025).

The composable screens were mainly responsible for displaying information and handling user interaction, while the ViewModel controlled quiz behaviour such as score calculation, question progression, state updates, and persistence operations.

```kotlin 
private val _uiState = MutableStateFlow(QuizUiState())

val uiState: StateFlow<QuizUiState> =
    _uiState.asStateFlow()
```

The Gradle build configuration also supported this architecture by enabling Jetpack Compose and including the required dependencies for Navigation Compose, Kotlin Serialization, and ROOM Database. This ensured that the project had the correct framework support for declarative UI development, JSON question loading, multi-screen navigation, and local persistence.

```kotlin
buildFeatures {
    compose = true
}

implementation("androidx.navigation:navigation-compose:2.8.5")
implementation(libs.kotlinx.serialization.json)

implementation("androidx.room:room-runtime:2.8.0")
implementation("androidx.room:room-ktx:2.8.0")
kapt("androidx.room:room-compiler:2.8.0")
```

StateFlow was used to manage quiz state reactively and automatically update composables whenever quiz data changed (Android Developers, 2025).

The project also used a dedicated `QuizUiState` data class:

```kotlin 
data class QuizUiState(
    val topicName: String = "",
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val quizFinished: Boolean = false,
    val answeredQuestions: List<AnswerResult> = emptyList()
)
```

Using a single state object improved organisation by keeping quiz progression, score tracking, selected topics, and answered questions within one structured model. This made state updates easier to manage across different screens.

One of the main learning experiences during development involved understanding Compose recomposition behaviour. Earlier implementations occasionally caused unnecessary recomposition because application logic was not organised clearly between composables and the ViewModel. In some cases, answer updates behaved unexpectedly when too much logic was handled directly inside screens. As development continued, quiz behaviour was moved into the ViewModel and managed through StateFlow. This improved consistency across screens and reduced unexpected UI behaviour during navigation and quiz progression. The project also improved understanding of lifecycle-aware state management. Because the ViewModel survives configuration changes independently from composables, quiz progress could remain intact during screen rotation without losing user progress.

Application performance became more important as additional screens and features were added. Unnecessary recomposition and repeated UI updates occasionally affected behaviour during development, particularly when working with larger lists. Using LazyColumn helped improve efficiency because only visible items are rendered on screen at a given time. Although the performance difference was not highly noticeable with smaller datasets, this introduced better scalability practices for handling larger collections of quiz history data.

Database operations were also executed asynchronously using coroutines:

```kotlin 
viewModelScope.launch {
    val quizHistoryId =
        historyRepository.insertQuizResult(quizHistory).toInt()

    historyRepository.insertQuizAnswers(savedAnswers)
}
```

This prevented database operations from blocking the main thread and improved responsiveness when saving or retrieving quiz history data through asynchronous coroutine execution (Kotlin, 2025).

Although the architecture improved significantly throughout development, some composables still became larger than intended once more features were added. If the project were extended further, additional reusable composables would likely be extracted to improve maintainability and reduce repeated UI code. Overall, implementing MVVM and StateFlow became one of the most valuable parts of the project because it improved understanding of how Android applications manage UI state, lifecycle behaviour, and reactive updates more reliably.

---

# Jetpack Compose and User Interface Development

The user interface was developed entirely using Jetpack Compose instead of traditional XML layouts. Compose uses a declarative approach, meaning the interface updates automatically when application state changes(Android Developers, 2025). One of the main advantages during development was that UI layouts, interaction handling, and state observation could all be managed directly inside Kotlin files. This made the project easier to organise and reduced the amount of boilerplate code compared to traditional XML-based Android development.

The topic selection screen used a `LazyColumn` to display quiz categories dynamically:

```kotlin
LazyColumn(
    verticalArrangement = Arrangement.spacedBy(10.dp),
    modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
        .padding(horizontal = 20.dp)
)
```

This improved scalability because additional topics could be added easily without redesigning the layout structure. LazyColumn also improved efficiency because only visible items are rendered on screen at a given time(Android Developers, 2025). Compose also made interface experimentation easier throughout development. Adjustments involving colours, typography, spacing, and layouts could be tested quickly while refining the interface.

The application used a consistent visual style with rounded cards, themed buttons, custom fonts, and consistent spacing across screens. The Bebas Neue font was used for headings to give the interface a more distinctive quiz-style appearance:

```kotlin 
Text(
    text = "ANDROID TOPICS",
    fontFamily = BebasFont,
    fontSize = 36.sp,
    letterSpacing = 2.5.sp
)
```

Answer review screens also used colour-coded feedback to distinguish correct and incorrect answers:

```kotlin 
val cardColour = if (answerResult.isCorrect) {
    Color(0xFFA8E89B)
} else {
    Color(0xFFF29B95)
}
```

One issue noticed later in development was colour management across different screens. Some colours were hardcoded directly inside composables, which made consistency harder to maintain as the application expanded. For example, the earlier topic screen initially used a white background while later screens used a different shared colour style because colour values were not centralised during earlier development stages. With more time, colours and theme values would be organised more centrally using a dedicated theme structure or MaterialTheme configuration. This would improve consistency across the application and make future UI updates easier to manage.

```kotlin 
.background(Color(0xFFFFF7F1))
```

Accessibility was one area that received limited attention during development. Features such as larger text support, screen reader compatibility, and colour contrast were not tested extensively across different devices and accessibility settings. The application also relies heavily on colour to display correct and incorrect answers, which may create usability issues for some users, for example, people with colour blindness who may struggle to distinguish between red and green answer cards.

Another challenge involved adapting to declarative UI development in Jetpack Compose. Earlier development experience relied more heavily on manually changing interface elements and controlling UI behaviour directly. Compose worked differently because the interface updates automatically based on application state changes. This was difficult initially, especially when debugging recomposition behaviour and unexpected UI updates, but became easier with continued development and experimentation. Overall, working with Compose improved understanding of how modern Android applications manage UI updates, state handling, and screen behaviour more efficiently.

---

# Question Loading, Serialization, and Quiz Logic

Quiz questions were stored externally as JSON files inside the application assets folder. Kotlin Serialization was used to convert JSON data into Kotlin objects(Kotlin, 2025).

Each quiz topic linked to a different JSON file:

```kotlin 
val topics = listOf(
    "Activity & Intent" to "activity_&_intent.json",
    "Jetpack Compose" to "jetpack_compose.json",
    "Kotlin" to "kotlin.json",
    "ViewModel & Room" to "viewmodel_&_room.json"
)
```

When users selected a topic, the correct file was loaded through the ViewModel:

```kotlin 
viewModel.startQuiz(
    context,
    name,
    file
)
```

Questions were then shuffled and limited to ten:

```kotlin 
val loadedQuestions =
    repository.loadQuestions(context, fileName)
        .questions
        .shuffled()
        .take(10)
```
This structure improved maintainability because new quiz categories could be added without modifying composable screens or quiz logic. Separating question data from the interface also created a cleaner architecture compared to hardcoding questions directly inside Kotlin files.

A short delay was also introduced after answer selection so users could briefly see which option they selected before the application progressed automatically to the next question. This improved the overall quiz flow and created a smoother user experience during navigation between questions.

```kotlin
scope.launch {
    delay(1250)
    viewModel.submitAnswer(index)
}
```
Answer handling logic was managed inside the ViewModel. When answers were selected, the application checked correctness, updated scores, stored answer summaries, and progressed to the next question.

```kotlin 
val isCorrect =
    selectedAnswerIndex == currentQuestion.correctAnswerIndex
```

The application also stored answer review information so that the user’s selected answers could be displayed again after the quiz was completed. This was important because the summary and history screens needed more than just the final score. They also needed to show which questions were answered correctly or incorrectly, which was one of the extension requirements within the coursework specification.

The following code snippet allowed answer information to be stored for later review:
```kotlin 
val answerResult = AnswerResult(
    question = currentQuestion,
    selectedAnswerIndex = selectedAnswerIndex,
    isCorrect = isCorrect
)
```

Several issues appeared during JSON loading and quiz logic implementation. Small formatting mistakes inside JSON files occasionally caused runtime errors when questions were loaded into the application. Debugging these problems improved understanding of how structured data is handled inside Android applications and highlighted the importance of validating external data before displaying it within the interface.

Another important improvement involved separating quiz behaviour from UI rendering. Earlier implementations occasionally handled answer checking and progression directly inside composables, but this became harder to manage once answer review systems and quiz history persistence were introduced. Moving quiz logic into the ViewModel made the application easier to organise and reduced repeated behaviour across multiple screens.

One limitation of the current implementation is that the application assumes quiz data is always formatted correctly. The JSON files are expected to load successfully and contain valid question and answer indexes during execution. Additional validation and exception handling would improve reliability by helping prevent crashes caused by missing or incorrectly formatted data. Collectively, implementing external question loading and quiz logic improved understanding of how Android applications manage structured data, state updates, and application behaviour more cleanly across multiple screens.

---

# ROOM Database and Persistence

One of the most technically challenging parts of the project involved implementing ROOM Database persistence. The database system was introduced to support quiz history storage and answer review functionality. ROOM was selected because it simplifies local database management within Android applications while providing an abstraction layer over SQLite (Abbas et al., 2025).

Two entities were created. 

The first stored completed quiz attempts:

```kotlin 
@Entity(tableName = "quiz_history")
data class QuizHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val topic: String,
    val score: Int,
    val totalQuestions: Int,
    val date: String
)
```

The second stored answer-level review information:

```kotlin 
@Entity(tableName = "quiz_answers")
data class QuizAnswerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val quizHistoryId: Int,
    val questionText: String,
    val correctAnswer: String,
    val selectedAnswer: String,
    val isCorrect: Boolean
)
```

The `quizHistoryId` linked answers to the correct quiz attempt so that review screens could retrieve the correct information.
DAO interfaces managed insert and retrieval operations:

```kotlin 
@Query("SELECT * FROM quiz_answers WHERE quizHistoryId = :quizHistoryId ORDER BY id ASC")
fun getAnswersForQuiz(quizHistoryId: Int): Flow<List<QuizAnswerEntity>>
```
The use of Flow allowed the interface to update automatically whenever database content changed.
One of the most valuable features added to the application was the quiz history and answer review system. The application allowed users to revisit previous attempts, review saved answers, and identify which questions were answered correctly or incorrectly after completing a quiz. Each saved attempt also included the topic, score, and the date and time the quiz was completed. This made the application feel more complete and improved its usefulness as a revision and learning tool.

The history screen displayed quiz attempts using a LazyColumn:

```kotlin 
items(filteredList) { history ->
    HistoryCard(
        history = history,
        onClick = {
            onHistoryClicked(history.id)
        }
    )
}
```
Users could then open detailed review screens to inspect saved answers from previous quizzes.

Implementing ROOM improved understanding of persistence systems, relational data handling, repositories, coroutines, and reactive data observation.

Initially, understanding how entities, DAO interfaces, repositories, ViewModels, and coroutines worked together was difficult because several parts of the database system depended on each other. As development continued, it became easier to understand how data moved between the database, repository layer, ViewModel, and UI screens.

Using a repository also helped separate database operations from the ViewModel, which made the application easier to organise once quiz history and answer review features were added. Although the database system worked correctly for the application, some limitations still remain. Answer information is currently stored as repeated text values instead of using a more structured relationship between questions and answers. This works for the current project, but a larger application would likely need a more advanced database structure to manage data more efficiently.

Another possible improvement would involve adding deletion functionality and more filtering options within the history system so users could manage saved quiz attempts more easily. Implementing ROOM Database provided practical experience with local data persistence, asynchronous operations using coroutines, and displaying stored data across multiple screens within the application.

---

# Navigation and Application Flow

Navigation within the application was implemented using Navigation Compose(Android Developers, 2025). 

The final application structure included multiple screens:
* Topic Screen
* Quiz Screen
* Summary Screen
* History Screen
* History Detail Screen

The navigation graph was managed using NavHost:

```kotlin 
NavHost(
    navController = navController,
    startDestination = "topic"
)
```

Managing navigation and back stack behaviour became more difficult as additional screens were added to the application. Earlier navigation implementations occasionally allowed users to press the back button and return to completed quiz sessions, which caused inconsistent quiz behaviour because old quiz state was still stored in memory. In some cases, repeated navigation actions also created duplicated screens within the back stack, making navigation flow less predictable. These issues became more noticeable once the history and review screens were introduced because the application contained more navigation routes and state transitions between screens.

To resolve this, `popUpTo()` was used during quiz restart behaviour:

```kotlin 
navController.navigate("topic") {
    popUpTo("topic") {
        inclusive = true
    }
}
```

This removed old quiz states from the back stack and prevented invalid navigation behaviour.

Navigation became more difficult to manage once additional review and history screens were introduced because quiz state needed to remain consistent while also preventing users from returning to invalid quiz sessions through the back stack. This improved understanding of how Navigation Compose manages screen state and navigation history across larger multi-screen applications.

```kotlin 
route = "historyDetail/{historyId}"
```
This allowed specific history records to be loaded dynamically when users selected quiz attempts from the history screen.

---

# Testing, Debugging, and Reflection

Testing and debugging became a major part of development throughout the project lifecycle. Several technical issues appeared during implementation including:

* recomposition inconsistencies
* navigation flow problems
* incorrect score updates
* state reset issues
* ROOM insertion errors
* JSON loading failures
* UI alignment problems

Logcat became one of the main debugging tools used throughout development because it helped identify errors that caused the application to crash or behave unexpectedly. Error messages and stack traces were especially useful when problems occurred during JSON loading, navigation handling, and ROOM database operations. One lesson learned during development was the importance of debugging features individually. Problems became much harder to identify when navigation, database logic, and UI behaviour were all being modified at the same time. Testing smaller sections individually made debugging more manageable throughout development.

Compose recomposition also created several confusing issues during earlier stages of the project. Some composables updated unexpectedly because state was not always managed consistently between screens and the ViewModel. After more experimentation with StateFlow and Compose state handling, these behaviours became easier to understand and control. Features were tested repeatedly  after implementation to check that navigation, quiz progression, database persistence, and answer review systems were functioning correctly across different screens.

However, the lack of automated testing remains one of the main limitations of the project. Unit testing for score calculation, ViewModel behaviour, and navigation flow would improve reliability and long-term maintainability. UI testing would also improve confidence in screen behaviour and lifecycle handling.

Earlier development stages focused mainly on implementing core functionality quickly. As more functionality was added, some parts of the application became harder to manage and later needed refactoring to improve organisation and reduce repeated logic. Despite these challenges, debugging was one of the most valuable learning experiences within the project because it improved understanding of Android behaviour and application structure beyond simply implementing visible features.

---
# AI Usage
| Area                       | How AI Was Used                                                                                                                                                         | Outcome                                                                                                |
| -------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------ |
| Debugging Support          | Used occasionally to help identify possible causes of Compose, navigation, and ROOM Database issues.                                                                    | Helped narrow down errors more quickly during development and testing.                                 |
| Concept Explanation        | Used to explain Android concepts such as MVVM architecture, StateFlow, coroutines, recomposition, and Navigation Compose.                                               | Improved understanding of how different Android components interacted within the application.          |
| Code Review and Refinement | Used to review sections of code and suggest cleaner ways to organise logic between composables, ViewModels, and repositories.                                           | Assisted with improving code structure and reducing repeated logic.                                    |
| Reflective Report Support  | Used to help refine technical explanations, improve clarity, and structure reflective writing more effectively.                                                         | Helped improve readability and organisation of the final report.                                       |
| Independent Development    | All implementation, debugging, testing, architectural decisions, and final submitted work were reviewed, modified, and understood independently throughout the project. | Ensured the final application and report reflected independent understanding of the technologies used. |

# Conclusion

The Android quiz application provided valuable practical experience across several areas of modern Android development including Jetpack Compose, MVVM architecture, StateFlow, Navigation Compose, Kotlin Serialization, ROOM Database persistence, and reactive UI behaviour. One of the most important learning experiences involved understanding the importance of clean architecture and organised state management. Earlier implementations occasionally relied on tightly coupled UI and logic structures, but refactoring the application using MVVM principles improved maintainability and reduced complexity as additional functionality was introduced(Android Developers, 2025; Phillips, Stewart and Hardy, 2024).

The project also demonstrated the importance of iterative development, debugging, and continuous testing. Many of the most useful learning experiences came from solving implementation issues involving recomposition, navigation flow, and database persistence. Jetpack Compose was a crucial part of the project because it introduced declarative UI development and reactive rendering concepts that differed significantly from traditional Android XML layouts. ROOM Database implementation also improved understanding of persistence systems and asynchronous application behaviour(Android Developers, 2025).

Although the application successfully met the coursework requirements and included several extension features, there are still areas that could be improved further. These include accessibility support, automated testing, more consistent theme management, and a stronger database structure for handling relationships between questions and answers. Overall, the project significantly improved practical understanding of Android development while also providing experience with mobile architecture, reactive programming principles, debugging workflows, persistence systems, and multi-screen application design.

# REFERENCE LIST

Abbas, M., Amjad, M.U., Zubair, S., Amin, A., Arif, S. and Khan, M.A.I. (2025) ‘Unraveling database choices in Android Studio: A comparative analysis of SQLite and Room Persistence Library’, Contemporary Journal of Social Science Review, 3(1), pp. 602–611. Available at: https://contemporaryjournal.com/index.php/14/article/view/346 (Accessed: 13 May 2026).

Android Developers (2025) Guide to app architecture. Available at: https://developer.android.com/topic/architecture (Accessed: 13 May 2026).

Android Developers (2025) Jetpack Compose documentation. Available at: https://developer.android.com/jetpack/compose (Accessed: 13 May 2026).

Android Developers (2025) Lists and grids in Compose. Available at: https://developer.android.com/develop/ui/compose/lists (Accessed: 13 May 2026).

Android Developers (2025) Navigation in Jetpack Compose. Available at: https://developer.android.com/develop/ui/compose/navigation (Accessed: 13 May 2026).

Android Developers (2025) Save data in a local database using Room. Available at: https://developer.android.com/training/data-storage/room (Accessed: 13 May 2026).

Android Developers (2025) StateFlow and SharedFlow. Available at: https://developer.android.com/kotlin/flow/stateflow-and-sharedflow (Accessed: 13 May 2026).

GitHub (2025) GitHub documentation. Available at: https://docs.github.com/en (Accessed: 13 May 2026).

Kotlin (2025) Coroutines Guide. Available at: https://kotlinlang.org/docs/coroutines-guide.html (Accessed: 13 May 2026).

Kotlin (2025) Kotlin Serialization Guide. Available at: https://kotlinlang.org/docs/serialization.html (Accessed: 13 May 2026).

Phillips, B., Stewart, C. and Hardy, K. (2024) Android Programming: The Big Nerd Ranch Guide. 6th edn. Boston: Pearson.


