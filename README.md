# OpenDota Matches (Jetpack Compose)

Небольшое MVVM-приложение на Jetpack Compose, которое загружает список последних публичных матчей Dota 2 через OpenDota API, показывает детали выбранного матча и позволяет сохранять понравившиеся матчи в локальную базу Room для офлайн-доступа.

## Возможности
- Получение и отображение `/publicMatches` (имена команд, счёт, длительность, время начала, лига).
- Детальный экран `/matches/{match_id}` c результатом, MMR, режимом, типом лобби и ссылкой на повтор.
- Сохранение/удаление матчей с локальным хранением и отдельным экраном избранного.
- Полностью локализованные строки и fallback-значения.
- Корректная навигация через Jetpack Navigation Compose без раздувания бэк-стека.

## Технический стек
- **UI:** Jetpack Compose Material 3, Navigation Compose.
- **DI:** Hilt.
- **Асинхронность:** Kotlin Coroutines + Flow.
- **Data:** Retrofit + OkHttp + Moshi, Room.
- **Архитектура:** MVVM + разделение на data/domain/ui слои.

## Минимальные сситемные требования
- **OS:** Android 5.0+ (API 21).
- **RAM:** 1Gb.
- **CPU:** 1x ARMv7 / ARM64.
- **Хранилище:** 200 Mb.
- **Экран:** 720p.

## Запуск
1. Установите Android Studio Ladybug или новее.
2. Синхронизируйте проект (`File > Sync Project with Gradle Files`).
3. Соберите и запустите `app` (`Run > Run 'app'`).

## Скриншоты
![alt text](image.png) ![alt text](image-1.png)

Интернет-разрешение уже добавлено в `AndroidManifest.xml`, дополнительных API ключей не требуется.
