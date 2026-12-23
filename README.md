# Daily java leetCode Repo

## 폴더 구조
```
src/
├── y{yyyy}/m{MM}/       # 푼 날짜 기준으로 연/월 폴더에 문제 풀이를 둔다
│   └── D{dd}_{ProblemName}.java
├── algorithems/         # 여러 문제에서 재사용하는 알고리즘 (예: Gcd)
└── utils/               # 풀이와 무관한 공용 코드
    ├── TestCase.java    # 입력 / 기대값 한 쌍
    ├── TestRunner.java  # 테스트 실행 + 결과 출력 자동화
    └── BojRunner.java   # 표준 입출력(BOJ) 풀이용 러너
```

## vim 연습장 (`raw/`)
IDE 와 러너 없이 직접 작성하고 실행하는 공간. 주로 BOJ 문제를 푼다.

```
raw/
└── {문제번호}/          # 예: 1002
    ├── Main.java        # 제출 코드 그대로 (package, utils 없이 public class Main)
    └── in.txt           # 테스트 입력 (예제 입력을 붙여 넣기)
```

```bash
cd raw/1002
javac --release 15 -encoding UTF-8 Main.java && java Main < in.txt
```

- BOJ 는 Java 15 까지 지원하므로 `--release 15` 로 컴파일한다.
- `<` 는 PowerShell 에서 안 된다. `Get-Content in.txt | java Main` 을 쓴다.
- `raw/` 풀이는 문제 추천 기록(`daily-problem`)에 자동으로 반영되지 않는다.

## 파일 형식
- 파일명(= 클래스명)은 `D{dd}_{ProblemName}` — 날짜가 앞이라 폴더 안에서 날짜순으로 정렬된다.
    - 예: `src/y2026/m08/D10_GreatestCommonDivisorOfStrings.java`
- 클래스 위 javadoc 에 문제 링크를 남긴다. (`link: https://leetcode.com/problems/...`)
- BOJ 문제는 표준 입출력을 쓰므로, 제출용 `Main` 을 중첩 클래스로 두고 `BojRunner.run(제목, Main::main, 테스트케이스...)` 로 검사한다.
  제출할 때는 `java.*` import 와 `Main` 클래스만 복사하고 `static class` 를 `public class` 로 바꾼다.
- `main` 에서는 `TestRunner.run(제목, 풀이, 테스트케이스...)` 만 호출한다. 정답 여부 비교와 출력은 러너가 처리한다.

```java
package y2026.m08;

import utils.TestCase;
import utils.TestRunner;

/**
 * link: https://leetcode.com/problems/move-zeroes/
 */
public class D09_MoveZeroes {

    public static void main(String[] args) {
        TestRunner.run("Move Zeroes", D09_MoveZeroes::solve,
                new TestCase<>(new int[]{0, 1, 0, 3, 12}, new int[]{1, 3, 12, 0, 0}),
                new TestCase<>(new int[]{0}, new int[]{0})
        );
    }

    // 풀이 메서드
}
```

출력 예시
```
===== Move Zeroes =====
[1/2] | 정답 | input = [0, 1, 0, 3, 12], result = [1, 3, 12, 0, 0], expected = [1, 3, 12, 0, 0]
[2/2] | 정답 | input = [0], result = [0], expected = [0]
결과: 2/2 통과
```

- 인자가 여러 개인 문제는 배열로 묶어서 넘긴다. 타입이 같으면 `String[]`, 다르면 `Object[]` + 캐스팅.
    - `new TestCase<>(new String[]{"ABCABC", "ABC"}, "ABC")` → `input -> solution.gcdOfStrings(input[0], input[1])`
- 풀이가 입력 배열을 직접 수정하는(in-place) 문제는 복사본에 적용해 반환하는 `solve()` 래퍼를 둔다. (`D09_MoveZeroes` 참고)

## 미해결 문제
- [3348. Smallest Divisible Digit Product II](src/y2026/m08/D07_SmallestDivisibleDigitProduct2.java)
