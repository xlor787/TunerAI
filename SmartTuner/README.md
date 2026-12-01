# Smart Tuner
Android 6.0+, Standard и Drop D, автоматический и ручной выбор струны. Java, AudioRecord, YIN-подобный детектор высоты. Интернет не требуется.

## APK через GitHub
Распакуйте архив, загрузите всё содержимое папки SmartTuner (включая скрытую .github) в корень нового репозитория GitHub. Откройте Actions → Build APK → Run workflow (или дождитесь сборки после push). После успешной сборки скачайте артефакт SmartTuner-APK, распакуйте и установите app-debug.apk. Это debug APK, не релиз для Google Play.

## Локальная сборка
Android Studio, JDK 17, Android SDK 35, Gradle 8.9. Откройте проект и выполните gradle assembleDebug либо Build APK в Android Studio. Разрешите микрофон при запуске. Сборка и работа на устройстве в исходной среде не проверены.
