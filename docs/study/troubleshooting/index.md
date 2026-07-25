# 트러블슈팅 인덱스

연습 중 마주친 환경/빌드 문제를 요약해서 찾아보기 쉽게 모아둔 목록. 새 문서를 추가할 때마다 아래 표에 한 줄 추가.

| 날짜 | 문서 | 한 줄 요약 |
|---|---|---|
| 2026-07-25 | [jdk-toolchain-build-fail](2026-07-25-jdk-toolchain-build-fail.md) | `jvmToolchain(23)`이 로컬에 없는 JDK를 요구 + foojay 인증서 실패로 빌드 실패 → 로컬에 있는 21로 낮추고 볼트봇 컨벤션과 일치시켜 해결 |
| 2026-07-25 | [kotlin-top-level-main](2026-07-25-kotlin-top-level-main.md) | `main`을 클래스 멤버로 넣어서 JVM entry point가 없어 bootRun 실패 → top-level 함수로 빼서 해결 |
