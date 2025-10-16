# Spider Framework 🕷️

**Spider** - это легковесный фреймворк для управления лицензиями в Minecraft плагинах. Основная идея - предоставить разработчикам простой, но криптографически надёжный инструмент для защиты своих продуктов.

## Быстрый старт (MVP)

Эта инструкция поможет вам быстро интегрировать Spider в ваш проект.

### Шаг 1: Генерация ключей

1. Скачайте последнюю версию `spider-devkit-[VERSION].jar` из раздела **[Releases](https://github.com/foxdevtime/spider-framework/releases)** и перенести его в удобный для вас каталог.
2. В папке с файлом выполните команду (!!!замените [VERSION] на версию последнего релиза!!!):
   ```bash
   java -jar spider-devkit-[VERSION].jar generate-keys
   ```
3. Появятся два файла:
    - `private.key` — **ваш СЕКРЕТНЫЙ ключ**. Храните его надёжно, никому не показывайте и не передавайте. Он нужен для создания лицензий. Украли его = взломали плагин.
    - `public.key` — публичный ключ. Его содержимое нужно будет вставить в ваш проект.

### Шаг 2: Установка Spider-Core

Выберите инструкцию для вашего инструмента сборки: **Maven** или **Gradle**.

<details>
<summary><strong>🔵 Для пользователей Maven (pom.xml)</strong></summary>

**1. Добавьте репозиторий JitPack:**

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```

**2. Добавьте зависимость Spider-Core:**

```xml
<dependencies>
    <dependency>
        <groupId>com.github.foxdevtime.spider-framework</groupId>
        <artifactId>spider-core</artifactId>
       <!-- Стараюсь обновлять, но лучше сверьте с актуальной версией -->
        <version>1.0.0-MVP</version>
    </dependency>
</dependencies>
```

</details>

<details>
<summary><strong>🟢 Для пользователей Gradle (build.gradle / build.gradle.kts)</strong></summary>

**1. Добавьте репозиторий JitPack:**

В ваш файл `build.gradle` (Groovy DSL):
```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}
```

Или в `build.gradle.kts` (Kotlin DSL):
```kotlin
repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}
```

**2. Добавьте зависимость Spider-Core:**

В ваш файл `build.gradle` (Groovy DSL):
```groovy
dependencies {
   // Стараюсь обновлять, но лучше сверьте с актуальной версией 
    implementation 'com.github.foxdevtime.spider-framework:spider-core:1.0.0-MVP'
}
```

Или в `build.gradle.kts` (Kotlin DSL):
```kotlin
dependencies {
    // Стараюсь обновлять, но лучше сверьте с актуальной версией 
    implementation("com.github.foxdevtime.spider-framework:spider-core:1.0.0-MVP")
}
```

</details>

### Шаг 3: Настройка в плагине

1. Поместите ваш публичный ключ в конфигурационный файл `spider.yml` в ресурсах вашего проекта:
   ```yml
   public-key: "PUBLIC.KEY"
   ```
2. Убедитесь, что `spider.yml` содержится в итоговом `.jar` вашего плагина после компиляции. (ПКМ -> Открыть `.jar` в виде архива -> Найти `spider.yml`)

### Шаг 4: Генерация лицензии

1. Снова используйте DevKit для создания файла лицензии:
   ```bash
   java -jar spider-devkit-[VERSION].jar sign
   ```
2. Программа запросит ID клиента и срок действия, после чего создаст файл `license.key`.
3. Передайте этот файл вашему клиенту (покупателю). Он должен поместить его в папку вашего плагина.

### Шаг 5: Проверка лицензии в коде

Инициализируйте Spider в методе `onEnable` вашего плагина и вызовите проверку.

```java
import xyz.foxdevtime.spider.Spider;
import xyz.foxdevtime.spider.LicenseStatus;
import org.bukkit.plugin.java.JavaPlugin;

public class SuperPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // Убедитесь, что папка плагина существует
        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }

        Spider spider = new Spider(getDataFolder().toPath());
        LicenseStatus status = spider.validate();

        if (status != LicenseStatus.VALID) {
            getLogger().severe("Лицензия недействительна! Статус: " + status);
            // Здесь ваша логика отключения плагина (Сделайте её сложнее)
            // В будущем Spider будет помогать вам с этим. Ожидайте апдейтов!
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        getLogger().info("Лицензия успешно прошла проверку!");
        // Далее логика плагина..
    }
}
```

> **ВАЖНОЕ ПРИМЕЧАНИЕ:**
> Spider обеспечивает криптографическую проверку лицензии, но не защищает ваш код от декомпиляции. Для реальной защиты настоятельно рекомендуется использовать проверенные временем **обфускаторы** (например: ProGuard, Zelix KlassMaster и др), чтобы усложнить жизнь хакеру! ;)
 
---
### ☕ Понравился проект?

Если Spider или другой мой проект оказался для вас полезным, вы можете поддержать его разработку и угостить меня чашечкой кофе. Это очень мотивирует добавлять новые фичи и продолжать разработку! 🦊

Актуальных реквизитов для пожертвований пока нет, но вы можете подписаться на ТГ-канал, чтобы ничего не пропустить.

**👉 [Мой телеграм-канал](https://t.me/lisyahata)**

Спасибо за вашу поддержку!