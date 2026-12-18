GORILLA GAME ANALYZER — стартовый проект

Что есть:
- Android-приложение на Kotlin;
- выбор игрового режима;
- переключатели Smart Pick, Ranked Smart Pick и Favorite Only;
- GitHub Actions workflow для облачной сборки debug APK.

Важно:
- Это стартовый интерфейс, а не готовый распознаватель игрового экрана.
- Автоматическое управление персонажем, стрельба и уклонение не реализованы.
- Workflow сам устанавливает Gradle 8.9 и Android SDK в GitHub Actions; Gradle Wrapper не требуется.
- После загрузки файлов в ветку main сборка запустится автоматически.
- Ручной запуск: GitHub -> Actions -> Build Android APK -> Run workflow.
- Готовый APK: открыть успешный запуск workflow и скачать Artifact `GorillaGameAnalyzer-debug`.

Локальная сборка (если установлены Gradle и Android SDK):
  gradle --no-daemon assembleDebug
