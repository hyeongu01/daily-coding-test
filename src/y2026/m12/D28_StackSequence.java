package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 1874 - 스택 수열]
 * <p>
 * https://www.acmicpc.net/problem/1874
 * <p>
 * 키워드: stack, simulation
 * <p>
 * 풀이 평가 (2026-12-28, 18분)
 * - 총평: 예제 2개 통과. 스택 맨 위와 목표 수를 비교해 push / pop / NO 를
 *   정확히 나눔. 연산 횟수가 2N 으로 고정된 점을 잘 활용함.
 * - 복잡도: 시간 O(N) / 공간 O(N)
 * - 개선: isEmpty 분기와 마지막 else 가 같은 동작이라 하나로 합칠 수 있음.
 *   result 배열 없이 StringBuilder 에 바로 담아도 됨.
 * - 다음에 시도: 목표 수를 기준으로 반복문을 도는 방식으로 다시 작성하기.
 */
public class D28_StackSequence {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 1874] 스택 수열", Main::main,
                new TestCase<>("""
                        8
                        4
                        3
                        6
                        8
                        7
                        5
                        2
                        1
                        """, """
                        +
                        +
                        +
                        +
                        -
                        -
                        +
                        +
                        -
                        +
                        +
                        -
                        -
                        -
                        -
                        -
                        """),
                new TestCase<>("""
                        5
                        1
                        2
                        5
                        3
                        4
                        """, """
                        NO
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int[] target = new int[n];
            for (int i = 0; i < n; i++) {
                target[i] = Integer.parseInt(br.readLine());
            }

            // logic
            StringBuilder sb = new StringBuilder();
            int idx = 0; // 이제 맞춰야 하는 index
            int currentNumber = 1; // 1 ~ n 까지
            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = 0; i < 2 * n; i++) {
                if (stack.isEmpty()) {
                    stack.push(currentNumber++);
                    sb.append('+');
                } else {
                    if (stack.peek() > target[idx]) {
                        System.out.println("NO");
                        return;
                    } else if (stack.peek() == target[idx]) {
                        stack.pop();
                        idx++;
                        sb.append('-');
                    } else {
                        stack.push(currentNumber++);
                        sb.append('+');
                    }
                }
                sb.append('\n');
            }

            // 결과 출력
            System.out.print(sb);
        }
    }
}
