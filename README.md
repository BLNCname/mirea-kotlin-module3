# Модуль 3 по разработке Android-приложений

Два приложения на Kotlin и Jetpack Compose.

| Модуль | Задания | Что открыть |
| --- | --- | --- |
| app | 1–6 | «Солнечная система». Карточки планет, светлая и тёмная темы, счётчик, два экрана и сетка из списка и деталей в широком окне. |
| todolist | 7–8 | «TodoList». Задачи из локального JSON, переключение состояния, экран деталей, два unit-теста и три Compose UI-теста. |

## Сборка

Откройте корень репозитория в Android Studio. Нужны JDK 17 или 21 и Android SDK 35. В конфигурации запуска выберите app или todolist. Приложения запускаются на Android 9 и новее.

Команды для Windows

```powershell
.\gradlew.bat :app:assembleDebug :todolist:assembleDebug
.\gradlew.bat :todolist:testDebugUnitTest
.\gradlew.bat :todolist:connectedDebugAndroidTest
```

Для последней команды подключите Android-устройство или запустите эмулятор. Для macOS и Linux используйте ./gradlew. Обе сборки и все тесты проверены с Android 15 API 35.

## Проверка приложений

- «Солнечная система». Прокрутите список до Нептуна. Нажмите «Увеличить» несколько раз и поверните устройство. Значение должно сохраниться. Кнопка «Открыть Details» открывает сведения о выбранной планете. В окне шириной от 600 dp карточка обновляет панель справа. Логи жизненного цикла можно смотреть по тегу Module3Lifecycle.
- TodoList. После запуска видны три задачи из assets/todos.json. Чекбокс меняет статус в памяти репозитория. Нажатие на название открывает детали. Полный перезапуск с новым процессом заново загружает начальные статусы из JSON.

## Источники

- Палитра «Солнечной системы» экспортирована из [Material Theme Builder](https://material-foundation.github.io/material-theme-builder/) для исходного цвета #4657A8.
- Manrope из [Google Fonts](https://github.com/google/fonts/tree/main/ofl/manrope), распространяется по [SIL Open Font License](Manrope-OFL.txt).
- Фотографии планет предоставлены NASA. Изображения и сведения о планетах взяты из [каталога NASA Science](https://science.nasa.gov/solar-system/planets/planet-sizes-and-locations-in-our-solar-system/). Подписи к оригиналам приведены там же. [Правила использования изображений NASA](https://www.nasa.gov/nasa-brand-center/images-and-media/).
- Изображение Юпитера обработано Kevin M. Gill (CC BY) по данным NASA/JPL-Caltech/SwRI/MSSS. [Jupiter Marble](https://science.nasa.gov/image-detail/jupiter-marble-pia22946-1920x640/).
