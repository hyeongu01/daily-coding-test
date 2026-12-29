package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 9095 - 1, 2, 3 더하기]
 * <p>
 * https://www.acmicpc.net/problem/9095
 * <p>
 * 키워드: DP
 * <p>
 * 풀이 평가 (2026-12-29)
 * - 총평: 마지막에 더한 수로 경우를 나눈 상향식 DP 로 정답. n=1~3 도 확인.
 * - 복잡도: 전처리 O(N) + 질의당 O(1) / 공간 O(N)
 * - 개선: 꼭 고칠 점 없음. counts[0] = 1 로 두면 초기값을 줄일 수 있음
 * - 다음에 시도: 같은 점화식을 재귀 + 메모이제이션(하향식)으로 풀기
 */
public class D29_OneTwoThreeAddition {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 9095] 1, 2, 3 더하기", Main::main,
                new TestCase<>("""
                        3
                        4
                        7
                        10
                        """, """
                        7
                        44
                        274
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        private static final int MAX_N = 10;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int t = Integer.parseInt(br.readLine());

            StringBuilder sb = new StringBuilder();
            int[] counts = new int[MAX_N + 1];
            counts[1] = 1; // 1
            counts[2] = 2; // 1 + 1, 2
            counts[3] = 4; // 1 + 1 + 1, 1 + 2, 2 + 1, 3

            for (int i = 4; i < MAX_N + 1; i++) {
                for (int j = 1; j <= 3; j++) {
                    counts[i] += counts[i - j];
                }
            }
            for (; t > 0; t--) {
                sb.append(counts[Integer.parseInt(br.readLine())]).append('\n');
            }
            System.out.print(sb);
        }
    }
}
