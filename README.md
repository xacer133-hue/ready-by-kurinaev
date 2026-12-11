# Ready by kurinaev — Minecraft 26.2 client

Fabric-мод для Minecraft **26.2** (Java 25). Исходники восстановлены из обфусцированного
декомпила и полностью очищены от артефактов ремапа/обфускации.

## Что сделано

| Что | Было | Стало |
|---|---|---|
| Классы | `Class_2ZaVm8TGDJ68TnJB` (643 + 442 вложенных) | `ModuleEntry`, `Render2D`, `TargetHud`, `Vec2f`, … |
| Поля | `f_719`, `f_34300` (36 601) | `distanceAtaki`, `value`, `pipeline`, `TEXT_1`, … |
| Методы | `m_777`, `m_9280` (≈8 000) | `disable`, `onEnable`, `isFinished`, `render`, … |
| Параметры | `var1`, `var2` | `text`, `flag`, `entity`, … (где это безопасно) |

Проверка: `grep` по `src/` не находит ни одного `Class_*`, `f_N`, `m_N`.

Локальные переменные в телах методов местами остались `varN` — это осознанно:
javac переиспользует слоты, и массовое переименование ломает семантику
(подробности в `SKILL.md`, раздел про локальные переменные).

## Структура

```
ready/
├── build.gradle          # Loom 1.18-SNAPSHOT, MC 26.2
├── gradle.properties     # версии MC / loader / fabric-api
├── gradlew, gradlew.bat  # Gradle 9.8.0 wrapper
└── src/main/
    ├── java/dev/dimasik/
    │   ├── Dimasik.java              # entrypoint
    │   ├── bootstrap/
    │   ├── client/
    │   │   ├── DimasikClient.java    # ядро клиента
    │   │   ├── manager/              # ModuleManager, ClientManagerRegistry
    │   │   ├── module/               # 200+ модулей: combat / movement / render / misc
    │   │   ├── setting/              # Setting + Slider/Checkbox/Color/Mode/…
    │   │   ├── system/               # рендер, математика, события, сеть, HUD (≈640 классов)
    │   │   └── ui/                   # ClickGUI и экраны
    │   └── mixin/                    # 133 миксина
    └── resources/
        ├── fabric.mod.json
        ├── dimasik.mixins.json
        ├── dimasik.accesswidener
        └── assets/dimasik/           # текстуры, звуки, шейдеры, шрифты
```

## Сборка и запуск

Нужен **JDK 25** (проект использует `record`, `sealed`, `SwitchBootstraps`).

```bash
# из папки ready/
./gradlew compileJava     # компиляция
./gradlew runClient       # запуск клиента с модом
./gradlew build           # production JAR в build/libs/
```

Проверено: `compileJava` — 0 ошибок, `runClient` доходит до главного меню
(инициализируются все модули, ресурсы и шейдеры).

## Замечания по запуску

- `mappings` в `build.gradle` не нужны: MC 26.2 поставляется деобфусцированным
  (официальные имена Mojang), поэтому Yarn не подключается.
- `implementation` вместо `modImplementation`: в Loom 1.18 конфигурация
  `modImplementation` отсутствует.
- В логе могут быть предупреждения о `einstein/subtle_effects` и `voicechat` —
  это `compileOnly`-зависимости, которых нет в dev-окружении.
- ONNX-модель `config/standalone-onnx-aim/aim_gru.onnx` в комплект не входит —
  модуль AI-аима просто работает без модели.

## Оптимизация FPS

В `run/mods/` уже лежат моды (скачаны с Modrinth под MC 26.2 / Fabric):

| Мод | Что даёт |
|---|---|
| Sodium 0.9.4 | новый рендер-бэкенд, +50–200% FPS |
| Sodium Extra | доп. настройки графики (частицы, туман, облака) |
| Lithium | оптимизация тиков ИИ/физики/редстоуна |
| FerriteCore | −30–50% памяти на модели блоков |
| Krypton | оптимизация сетевого стека |
| ImmediatelyFast | быстрый рендер текста/HUD |
| Entity Culling | не рисует невидимые сущности |
| More Culling | отсечение невидимых граней |
| C2ME | многопоточная генерация чанков |
| BadOptimizations | микрооптимизации клиента |
| Dynamic FPS | снижает FPS в фоне |
| Clumps | склеивает дроп-шарики |
| Debugify | фиксы ванильных багов |
| Cloth Config | зависимость More Culling |
| Mod Menu | меню модов |

Loader поднят до **0.20.1** (требование Sodium Extra).

Установка в обычный клиент: скопировать `run/mods/*.jar` в `.minecraft/mods`.

---

## Локальный мост для ИИ (`tools/agent-bridge`)

Сервис на Node без зависимостей: даёт удалённому агенту (Retool) читать, править,
собирать и коммитить этот репозиторий. Работает на твоей машине, наружу торчит
только через туннель.

```powershell
# окно 1 — сам мост, http://127.0.0.1:8787
powershell -ExecutionPolicy Bypass -File tools/agent-bridge/start.ps1

# окно 2 — публичный адрес для облака (нужен, только если агент не локальный)
powershell -ExecutionPolicy Bypass -File tools/agent-bridge/tunnel.ps1
```

Токен генерируется при первом старте и лежит в `tools/agent-bridge/.state/token`
(в git не попадает). Полное описание эндпоинтов, настройка Retool и MCP —
в [`tools/agent-bridge/API.md`](tools/agent-bridge/API.md). OpenAPI-спека:
`/openapi.json`.

Из коробки: 16 MCP-инструментов, песочница по корню репозитория, атомарные
записи с бэкапом в `.state/backups/`, `run_gradle compileJava` для проверки
правок.

Если бесплатные туннели рвутся (а они рвутся), есть второй путь — GitHub как
транспорт, без единого открытого порта:

```powershell
powershell -ExecutionPolicy Bypass -File tools/agent-bridge/sync.ps1
```

Скрипт раз в 10 секунд тянет репозиторий, собирает `compileJava` когда меняется
`HEAD` и коммитит результат в `.bridge/status.json`. Агент работает через
GitHub API и читает статус сборки оттуда. Медленнее живого HTTP, зато работает
на любой сети, где открывается github.com.
