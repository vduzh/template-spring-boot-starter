# template-spring-boot-starter

Template project for creating custom Spring Boot starters. Contains a minimal working example — a greeting service (`SampleService`) — that demonstrates all the key patterns: annotation-driven activation, auto-configuration, configuration properties, and explicit bean registration (no `@ComponentScan`).

This is a [GitHub template repository](https://docs.github.com/en/repositories/creating-and-managing-repositories/creating-a-template-repository). Click **"Use this template"** to create your own starter in seconds.

## Getting started

### Create your project

**Option 1 — GitHub UI:**

Click the green **"Use this template"** button at the top of the repository page, then choose **"Create a new repository"**.

**Option 2 — CLI:**

```bash
gh repo create my-awesome-starter --template vduzh/template-spring-boot-starter --public --clone
cd my-awesome-starter
```

### Make it your own

1. Rename the package `io.github.vduzh.sample` to your own (e.g. `com.example.myfeature`)
2. Rename `Sample*` classes to match your domain (e.g. `MyFeatureService`, `@EnableMyFeature`, ...)
3. Update `group` and `version` in `build.gradle.kts`
4. Update the auto-configuration imports file in `META-INF/spring/`
5. Replace the greeting logic with your own and adjust tests

## Requirements

- **JDK 25+**
- **Gradle 9.1** (wrapper included, no need to install)

## Build

```bash
./gradlew build
```

This compiles the code, runs all tests, and produces the library jar in `build/libs/`.

## Publish to local Maven

```bash
./gradlew publishToMavenLocal
```

The artifact is published as `io.github.vduzh:template-spring-boot-starter:0.1.0-SNAPSHOT`.

## How to use in your application

### 1. Add the dependency

**Gradle (Kotlin DSL):**
```kotlin
dependencies {
    implementation("io.github.vduzh:template-spring-boot-starter:0.1.0-SNAPSHOT")
}
```

**Maven:**
```xml
<dependency>
    <groupId>io.github.vduzh</groupId>
    <artifactId>template-spring-boot-starter</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</dependency>
```

### 2. Enable the starter

Add `@EnableSample` to any `@Configuration` class:

```java
@Configuration
@EnableSample
public class MyAppConfig {
}
```

Without this annotation the starter stays completely inactive.

### 3. Inject and use

```java
@Service
public class MyService {

    private final SampleService sampleService;

    public MyService(SampleService sampleService) {
        this.sampleService = sampleService;
    }

    public String hello(String name) {
        return sampleService.greet(name); // "Hello, World!"
    }
}
```

## Configuration

All properties are under the `sample` prefix:

| Property          | Type     | Default   | Description                   |
|-------------------|----------|-----------|-------------------------------|
| `sample.greeting` | `String` | `Hello`   | Greeting prefix used by the service |

Example `application.yml`:

```yaml
sample:
  greeting: Hi
```

With this config `sampleService.greet("World")` returns `"Hi, World!"`.

## Project structure

```
src/main/java/io/github/vduzh/sample/
├── annotation/
│   └── EnableSample.java              — opt-in annotation, imports SampleConfig
├── autoconfigure/
│   ├── SampleAutoConfiguration.java   — activates only when @EnableSample is present
│   └── SampleProperties.java          — binds sample.* properties
├── config/
│   └── SampleConfig.java              — creates beans explicitly (no @ComponentScan)
└── service/
    └── SampleService.java             — greeting service

src/main/resources/
└── META-INF/spring/
    └── org.springframework.boot.autoconfigure.AutoConfiguration.imports

src/test/java/io/github/vduzh/sample/
├── config/
│   └── SampleConfigTest.java          — auto-configuration context tests
└── service/
    └── SampleServiceTest.java         — unit tests
```

## Key design patterns

1. **Annotation-driven activation** — `@EnableSample` is a marker annotation with `@Import(SampleConfig.class)`. The auto-configuration uses `@ConditionalOnBean(annotation = EnableSample.class)` so the starter is only active when explicitly opted in.

2. **Explicit bean registration** — `SampleConfig` creates beans via `@Bean` methods, not `@ComponentScan`. This prevents polluting the host application's component scan.

3. **Auto-configuration entry point** — `SampleAutoConfiguration` is registered in `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports` (Spring Boot 3.x mechanism). Its only job is to bind `SampleProperties`.

4. **Configuration properties** — `SampleProperties` with `@ConfigurationProperties(prefix = "sample")` provides type-safe, IDE-friendly configuration with metadata generated at compile time by `spring-boot-configuration-processor`.

5. **Auto-configuration testing with `ApplicationContextRunner`** — `SampleConfigTest` uses Spring Boot's `ApplicationContextRunner` instead of `@SpringBootTest`. This is the recommended approach for testing auto-configurations: it doesn't start a full application context, runs faster, and lets you verify different configuration scenarios (enabled/disabled, custom properties) within a single test class.

## Tech stack

| Component             | Version |
|-----------------------|---------|
| Spring Boot           | 3.5.11  |
| Gradle                | 9.1     |
| Java                  | 25      |
| Lombok                | managed by Spring Boot BOM |

## License

This is a template project. Use it however you like.
