# Ktree (인사평가 시스템)

Ktree는 직원의 성과 및 프로젝트 기여도를 효율적으로 관리하기 위한 Spring Boot 기반의 인사평가 시스템입니다.

## 📌 주요 기능

- **직원 관리 (Admin)**: 조직도(부서/팀) 및 직원 정보 관리.
- **프로젝트 기여도 평가**: 월별 프로젝트 참여 및 기여도 설정과 다단계(본인, 1차, 2차) 평가 프로세스 제공.
- **성과/가치 평가**: 목표 달성도 및 역량에 따른 종합 인사평가 관리.
- **이의신청 관리**: 평가 결과에 대한 이의신청 및 피드백(의견) 소통 기능.
- **권한 분기**: 일반 사용자 및 관리자(Admin) 권한에 따른 메뉴 접근 제어.

## 🛠 기술 스택

- **Language**: Java 21
- **Framework**: Spring Boot 3.5.x
- **Build Tool**: Maven
- **Persistence**: MyBatis (PostgreSQL)
- **View Engine**: Thymeleaf (with Layout Dialect)
- **Security**: Spring Security 6.x
- **Database**: PostgreSQL

## 📂 프로젝트 구조

```text
src/main/java/kr/co/kpcard/ktree/
├── app/            # 전통적인 애플리케이션 공통 처리 (예외처리 등)
├── config/         # Spring Security, MyBatis 등 설정 클래스
├── controller/     # 웹 요청을 처리하는 컨트롤러 클래스
├── dao/            # 데이터 접근 계층 (MyBatis Mapper Interface)
├── domain/         # DTO, Entity 등 데이터 객체
├── enums/          # 공통 상수 및 상태 코드
├── service/        # 비즈니스 로직 처리 계층
└── utility/        # 공통 유틸리티 클래스

src/main/resources/
├── mappers/        # MyBatis XML 쿼리 파일 (PostgreSQL 최적화)
├── static/         # CSS, JS, Images 등 정적 리소스
└── templates/      # Thymeleaf 뷰 템플릿 파일
```

## 🚀 실행 방법

### 1. 환경 설정
`src/main/resources/application.yaml` 파일에서 데이터베이스 연결 정보를 확인하세요.
`DB_PASSWORD`는 환경 변수 또는 시스템 프로퍼티로 주입해야 합니다.

### 2. 빌드 및 실행
```bash
./mvnw clean spring-boot:run
```
기본적으로 `http://localhost:8080`에서 접속 가능합니다.

## ⚖ 코딩 규칙 및 원칙

이 프로젝트는 다음의 개발 가이드를 준수합니다:
- **Java 21 활용**: Virtual Threads 및 record 등을 적극 활용합니다.
- **Annotation 기반**: 설정보다 어노테이션 기반의 Bean 관리를 지향합니다.
- **Security First**: 모든 엔드포인트에 대한 보안 권한을 검토합니다.
- **Clean Code**: 필드 주입 대신 생성자 주입(@RequiredArgsConstructor)을 사용합니다.
- **Lombok 활용**: 엔티티 및 가변 객체에는 @Getter, @Builder 등을 활용합니다.
