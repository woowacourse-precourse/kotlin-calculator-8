# 🚀 Kotlin 문자열 계산기

## 📖 소개

문자열로 입력된 숫자들을 파싱하여 덧셈을 수행하는 간단한 콘솔 기반 계산기 애플리케이션입니다.
단순한 기능 구현을 넘어, MVC 패턴, 스트래티지 패턴, 팩토리 메서드 패턴 등 다양한 디자인 패턴을 적용하여 점진적인 리팩토링을 진행했습니다.

---

## ✨ 주요 기능

### 기본 연산 기능
- 쉼표(`,`) 또는 콜론(`:`)을 구분자로 사용하여 숫자를 분리하고 합산합니다.
  - 예시: `"1,2:3"` → `6`
- 숫자와 구분자 사이에 다양한 공백이 있어도 정상적으로 처리합니다.
  - 예시: `"1, 2 : 3 ,  4"` → `10`

### 커스텀 구분자 지원
- `//`와 `\n` 사이에 원하는 문자열을 넣어 커스텀 구분자를 지정할 수 있습니다.
  - 단일 문자 구분자: `//;\n1;2;3` → `6`
  - 다중 문자 구분자: `//;;\n1;;2;;3` → `6`
- 커스텀 구분자와 기본 구분자(`,`, `:`)를 함께 사용할 수 있습니다.
  - 예시: `//;\n1;2,3:4` → `10`
- 정규식 특수 문자도 안전하게 커스텀 구분자로 사용할 수 있습니다. (`Pattern.quote` 활용)
  - 예시: `//.\n1.2.3` → `6` (`.`을 "모든 문자"가 아닌, 문자 그대로의 점으로 인식)
  - 예시: `//\\n1\\2\\3` → `6` (백슬래시 `\`를 구분자로 사용)

### 강력한 예외 처리
다음과 같은 잘못된 입력에 대해 `IllegalArgumentException`을 발생시키고 애플리케이션을 종료합니다.
- **음수 입력**: `"-1,2,3"`
- **숫자가 아닌 값 포함**: `"1,a,3"`
- **구분자 사이에 값이 없는 경우**: `"1,:2,3"`, `"1,2,"`

---

##  아키텍처 및 디자인 패턴



### 1. MVC (Model-View-Controller) 패턴

애플리케이션의 각 부분을 Model, View, Controller 세 가지 역할로 분리.

- Model (`/model` 패키지)
  - 역할: 데이터와 비즈니스 로직을 담당합니다. (계산 규칙, 오류 종류 정의 등)
  - 특징: View나 Controller의 존재를 전혀 알지 못하는 순수한 계산기 입니다.

- View (`/view` 패키지)
  - 역할: 사용자 인터페이스(UI)를 담당합니다. (콘솔 입출력)
  - 특징: 화면에 무엇을 보여줄지, 사용자에게 어떤 입력을 받을지만 책임집니다.

- Controller (`/controller` 패키지)
  - 역할: Model과 View 사이의 중재자 역할을 합니다.
  - 특징: View로부터 입력을 받아 Model에 처리를 요청하고, Model의 처리 결과를 다시 View에 전달하여 화면에 표시하도록 지시합니다.

### 2. 전략 패턴 (Strategy Pattern)

- 적용: 구분자 처리 로직에 적용되었습니다. (`DelimiterStrategy.kt`)
- 내용: `Delimiter` 인터페이스를 정의하고, `Default`와 `Custom`이라는 두 가지 구체적인 알고리즘(전략)을 구현했습니다. 이를 통해 구분자 규칙이 변경되거나 추가되어도, 새로운 전략 객체만 추가하면 되므로 확장이 매우 용이합니다.

### 3. 팩토리 메서드 패턴 (Factory Method Pattern)

- 적용: 스트래티지 객체를 생성하는 과정에 적용되었습니다. (`Delimiter.getStrategy()`)
- 내용: `getStrategy()` 메서드가 입력값을 분석하여, 어떤 스트래티지 객체(`Default` 또는 `Custom`)를 생성할지 결정하는 '공장' 역할. 이를 통해 객체의 생성과 사용 로직을 분리했습니다.

### 4. Result 패턴

- 적용: Model과 Controller 사이의 데이터 전달 방식에 적용되었습니다.
- 내용: Model이 예외를 직접 던지는 대신, 계산의 성공(`Success`) 또는 실패(`Failure`)를 나타내는 `CalculationResult` 객체를 반환. 
- 이를 통해 Controller는 비지니스 로직과 예외 처리를 분리할 수 있었으며
- 예외 처리(`try-catch`)가 아닌, 
- `when` 식으로 결과를 처리하여 코드의 가독성 향상

---

## 🚀 실행 및 테스트 방법

### 애플리케이션 실행
- `src/main/kotlin/calculator/Application.kt` 파일의 `main` 함수를 실행

### 테스트 실행
- 프로젝트 루트 디렉토리에서 아래의 명령어를 실행

```shell
# Windows
.\gradlew.bat clean test

# macOS / Linux
./gradlew clean test
```
- **환경 변수**: 테스트 실행을 위해서는 `JAVA_HOME` 환경 변수가 올바르게 설정되어 있어야 합니다.

---

## 📁 프로젝트 구조

```
.
└── src
    ├── main
    │   └── kotlin
    │       └── calculator
    │           ├── Application.kt          # 애플리케이션 시작점
    │           ├── controller
    │           │   └── CalculatorController.kt # 컨트롤러
    │           ├── model
    │           │   ├── CalculationError.kt   # 모델 (오류 타입)
    │           │   ├── CalculationResult.kt  # 모델 (결과 타입)
    │           │   ├── DelimiterStrategy.kt  # 모델 (스트래티지 패턴 구현)
    │           │   └── StringCalculator.kt   # 모델 (Public API)
    │           └── view
    │               ├── InputView.kt          # 뷰 (입력)
    │               └── OutputView.kt         # 뷰 (출력)
    └── test
        └── kotlin
            └── calculator
                └── ApplicationTest.kt      # 통합 테스트
```
