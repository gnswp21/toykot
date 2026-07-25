# [Gradle] jvmToolchain(23) 빌드 실패 — JDK 자동 다운로드가 사내망 인증서 문제로 막힘

## 문제

`./gradlew build` 실행 시 아래 에러로 실패.

```
Could not determine the dependencies of task ':bootJar'.
> Could not resolve all dependencies for configuration ':runtimeClasspath'.
   > Failed to calculate the value of task ':compileJava' property 'javaCompiler'.
      > Cannot find a Java installation on your machine (Mac OS X aarch64) matching:
        {languageVersion=23, vendor=any vendor, implementation=vendor-specific, nativeImageCapable=false}.
        Some toolchain resolvers had internal failures: foojay
        ((certificate_unknown) PKIX path building failed:
         sun.security.provider.certpath.SunCertPathBuilderException:
         unable to find valid certification path to requested target).
```

## 원인

- `build.gradle.kts`에 `kotlin { jvmToolchain(23) }`로 JDK 23을 요구하도록 설정했는데, 로컬 머신에는 JDK 21(Temurin)과 11(Homebrew)만 설치돼 있고 23은 없었음.
- Gradle은 요구한 버전이 로컬에 없으면 `foojay` 리졸버를 통해 자동으로 다운로드를 시도하는데, 이 다운로드 과정이 TLS 인증서 검증(`PKIX path building failed`)에서 실패함 — 사내망 SSL 인터셉트 환경에서 흔히 발생하는 문제.
- 즉 코드 문제가 아니라 **"요구한 JDK 버전이 로컬에 없고, 자동 설치도 막혀있는" 환경 문제**였음.

## 해결

`kotlin { jvmToolchain(23) }`를 로컬에 이미 설치돼 있던 JDK 21을 쓰도록 명시적인 `java` 툴체인 설정으로 교체:

```kotlin
// before
kotlin {
    jvmToolchain(23)
}

// after
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}
```

- `kotlin { jvmToolchain(n) }`은 `java { toolchain { languageVersion = ... } }`의 축약 문법일 뿐, 기능은 동일함.
- 21로 낮춘 이유는 단순히 로컬에 있어서만이 아니라, **볼트봇(voltbot) 컨벤션과 동일**하기 때문:
  - `voltbot/backend/build.gradle.kts:24-28` — `java { toolchain { languageVersion = JavaLanguageVersion.of(21) } }`
  - `voltbot/Dockerfile` — 빌드/런타임 이미지 모두 `eclipse-temurin:21`

## 배운 점

- Gradle의 "toolchain"은 Gradle 실행 JVM과 별개로, **프로젝트를 컴파일·테스트·실행할 JDK 버전을 못박는 설정**이다. 로컬에 없으면 자동 다운로드를 시도하고, 그게 막히면 여기서 본 것처럼 실패한다.
- 사내망에서 작업할 땐 툴체인 버전을 임의로 최신으로 잡지 말고, 로컬에 이미 있는 버전이나 실제 서비스 repo(voltbot)가 쓰는 버전에 맞추는 게 안전하다.
