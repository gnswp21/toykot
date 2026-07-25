# [Kotlin/Spring Boot] main을 클래스 멤버로 넣어서 bootRun이 안 됨

## 문제

`ToykotSpringApplication.kt`에 아래처럼 작성하고 `bootRun`(또는 실행)했는데 애플리케이션이 뜨지 않음.

```kotlin
@SpringBootApplication
class ToykotSpringApplication {
    fun main(args: Array<String>) {
        runApplication<ToykotSpringApplication>(*args)
    }
}
```

## 원인

- JVM은 실행 시작점으로 특정 클래스의 `public static void main(String[] args)`를 찾는다.
- Kotlin에서 `fun main`을 클래스 **안**에 두면 그건 인스턴스 메서드가 될 뿐, JVM이 찾는 static entry point가 아니다.
- 반면 클래스 **밖**(파일 top-level)에 `fun main(...)`을 두면, 컴파일러가 파일명 기반 클래스(예: `ToykotSpringApplicationKt`)를 자동 생성해 그 안에 static 메서드로 넣어준다 — 이게 JVM/Gradle `bootRun`이 실제로 찾는 entry point.
- 즉 `main`이 존재하지 않는 것과 마찬가지 상태였기 때문에 실행할 대상이 없었다.

## 해결

`main`을 클래스 밖으로 빼서 파일 top-level 함수로 선언.

```kotlin
@SpringBootApplication
class ToykotSpringApplication

fun main(args: Array<String>) {
    runApplication<ToykotSpringApplication>(*args)
}
```

## 배운 점

- Kotlin에서 `main`은 클래스의 멤버가 아니라 **파일 레벨(top-level) 함수**로 둬야 JVM 실행 시작점으로 인식된다.
- 클래스 선언과 `@SpringBootApplication` 애노테이션은 그대로 두고, 실행 로직만 파일 top-level로 분리하는 게 Spring Boot Kotlin 프로젝트의 표준 패턴이다.
