# TodoList

Приложение на Kotlin и Jetpack Compose для работы со списком задач. Практические задания 7 и 8 модуля 3.

На первом экране отображаются три задачи из [todos.json](todolist/src/main/assets/todos.json). Нажатие на флажок меняет статус, на карточку — открывает описание. Отметки сохраняются при повороте экрана и сбрасываются после завершения процесса.

## Структура

- [Data](todolist/src/main/java/com/example/todolist/data) читает JSON и хранит изменения в памяти.
- [Domain](todolist/src/main/java/com/example/todolist/domain) содержит модель, интерфейс репозитория и операции получения списка и переключения статуса.
- [Presentation](todolist/src/main/java/com/example/todolist/presentation) содержит ViewModel и экраны списка и деталей.
- [Navigation](todolist/src/main/java/com/example/todolist/navigation) связывает экраны через NavHost.

## Запуск

Откройте корень проекта в Android Studio. Для сборки нужны JDK 17 или 21 и Android SDK 36. Запустите модуль `todolist` на устройстве с Android 7.0 (API 24) или новее.

## Тесты

[Два модульных теста](todolist/src/test/java/com/example/todolist/TodoUseCaseTest.kt) проверяют количество задач и изменение статуса. [Три UI-теста](todolist/src/androidTest/java/com/example/todolist/TodoUiTest.kt) проверяют загрузку данных, переключение флажка и переход к деталям с возвратом в список.

```sh
bash gradlew :todolist:assembleDebug
bash gradlew :todolist:testDebugUnitTest
bash gradlew :todolist:connectedDebugAndroidTest
```

Для последней команды подключите устройство или запустите эмулятор. В Windows используйте `gradlew.bat` вместо `bash gradlew`.
