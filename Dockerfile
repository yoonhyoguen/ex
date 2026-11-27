# ---------- 1단계: 빌드 ----------
# 컴파일 도구가 있는 JDK 25 이미지로 시작하고, builder라는 이름 사용
FROM eclipse-temurin:25-jdk AS builder
# 컨테이너 안의 작업 폴더를 /workspace로 정하고, 없으면 만듬
WORKDIR /workspace
# Gradle 실행 스크립트(wrapper)를 작업 폴더로 복사
COPY gradlew .
# wrapper가 사용할 Gradle 버전 정보가 든 gradle/ 폴더를 복사
COPY gradle gradle
# 의존성 목록과 프로젝트 설정 파일을 복사. 소스보다 먼저 복사해서, 소스만 바뀌면 아래 의존성 다운로드 레이어를 캐시로 재사용합니다.
COPY build.gradle settings.gradle ./
# gradlew에 실행 권한을 주고, 라이브러리를 미리 다운로드
# --no-daemon은 한 번 쓰고 끝나는 컨테이너라 백그라운드 Gradle 프로세스를 띄우지 않는 옵션
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon
# 실제 소스 코드를 복사(가장 자주 바뀌는 부분이라 뒤쪽)
COPY src src
# 실행 가능한 jar를 빌드 (-x test: 테스트 생략). 결과물은 /workspace/build/libs/
RUN ./gradlew bootJar -x test --no-daemon

# ---------- 2단계: 실행 ----------
# 새 이미지를 처음부터 다시 시작, 실행에 필요한 JRE만 있는 가벼운 환경
FROM eclipse-temurin:25-jre
# jar를 둘 폴더를 선택
WORKDIR /app
# 빌드 단계에서 만든 jar만 가져옴
COPY --from=builder /workspace/build/libs/*.jar app.jar
# Spring Boot 기본 포트인 8080을 쓴다고 표시
EXPOSE 8080
# 컨테이너가 켜지면 java -jar app.jar로 서버를 실행
ENTRYPOINT ["java", "-jar", "app.jar"]
