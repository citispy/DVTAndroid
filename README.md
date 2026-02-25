
# Android Mobile Assessment – README

## Project Overview
This project forms part of the Android Mobile Assessment for DVT which requires the development of a weather app using Kotlin and Jetpack compose.

The requirement was to implement one of two designs, one called Forest and the other called Sea. I've decided to implement the Forest design.

Upon launching the app for the first time, you are presented with a screen which asks to allow location permissions. Once allowed you are taken to the forecast screen where the users current location is retrieved, and an API call is made to OpenWeatherMap to retrieve the current weather, and 5 day forecast for the users location. If the user doesn't have internet connectivity, a cached forecast is displayed to them if it exists. Otherwise, an error message is displayed with the ability to retry.

In addition, I've also added the ability for users to add additional locations through the places API. This can be done through the place picker screen which can be accessed on the navigation drawer.

## Build Instructions

API keys have not been commited to the projects repository, they are kept as secrets in Github for the CI pipeline.

To build the project locally, clone it and open the projects `gradle.properties` file. Add the following properties:

```kotlin
        googlePlacesApiKey=YOUR_GOOGLE_PLACES_API_KEY 
        openWeatherApiKey=YOUR_OPEN_WEATHER_API_KEY
```

If you require API keys, please sent an email to [m.yusuf.isaacs@gmail.com](mailto:m.yusuf.isaacs@gmail.com)

## Architecture
I've used a mix of Clean Architecture and MVI, but haven't adhered strictly to these patterns if I felt it wasn't a benefit.

### Clean Architecture
Packages are arranged in the standard clean architecture way and I make use of UseCases for logic heavy operations. I felt like having a UseCase for every repository method would create an unnecessary level of abstraction when all the UseCase would do was to return the result of the repository.
### MVI
I've chosen MVI for the unidirectional flow it brings to the View and ViewModel.

each ViewModel has a single StateFlow that is observed by the View. When the View needs to communicate with the ViewModel, it does so by Sending an event via a single public methods in the ViewModel.

I like this approach because it makes the logic in the ViewModel easier to follow. I see the `ViewModel.onEvent()` method as a sort of table of contents for the ViewModel.
## Module Strategy
I've made the app a single module because of the small size of the app, and the time limits given. 

I prefer multi-module apps because it promotes less coupling in code.

If I were to use a multi-module approach, I would have also implemented the build-logic strategy which makes managing the multiple gradle files much easier.

See the [Now In Android](https://github.com/android/nowinandroid/tree/main/build-logic) app for an example of to implement build-logic. 

## Data Flow
The data flow is as follows:
1. API -> RemoteDataSource -> Repository -> UseCase -> ViewModel -> View
2. API -> RemoteDataSource -> Repository -> ViewModel -> View
3. Database -> DAO -> Repository -> UseCase -> ViewModel -> View
4. Database -> DAO -> Repository -> ViewModel -> View

I've also made use of Data Transfer Objects (DTO'S) which gets mapped to domain layer Models

## Conventions
### Jetpack Compose
- Preferred the use of custom components
- Preferred state hoisting to stateful Composables
- Composables should always have a default Modifier
- Composable methods that return a values should be prefixed with a lower case letter
- Composables that use `remember` should be prefixed with `remember`
- Screens should always have a Preview. Use the created `@ThemePreview` annotation class instead of `@Preview` to render both Light and Dark theme (although the dark theme is disabled)
- Instead of wrapping the previewed composable in `DVTAndroidAssessmentTheme` use the `PreviewTheme` helper
### Threading
Coroutines and flows

### Dependency injection
Hilt

## Third-Party Libraries
| Library | Purpose | Implementation Detail                                    |
| :--- | :--- |:---------------------------------------------------------|
| **Retrofit** | Networking | Used with OkHttp for REST API calls.                     |
| **Hilt** | DI | Scoped to ViewModels for memory efficiency.              |
| **Room** | Local Persistence | Robust abstraction over SQLite with compile-time checks. |
| **MockK** | Testing | Best-in-class for mocking.                               |
