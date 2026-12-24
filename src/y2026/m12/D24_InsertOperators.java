package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 14888 - 연산자 끼워넣기]
 * <p>
 * https://www.acmicpc.net/problem/14888
 * <p>
 * 키워드: backtracking, brute-force
 * <p>
 * 풀이 평가 (2026-12-24, 첫 풀이 35분 + 재귀로 다시 풀이)
 * - 총평: 두 풀이 모두 예제 3개 통과. 재귀 풀이(Main2)는 배열 하나를
 *   줄였다가 되돌리는 백트래킹이 정확하고, 상태 복사가 없어 더 간결함.
 * - 복잡도: 시간 O(4^(N-1)) 이하 (실제 잎은 최대 25200개) / 공간 O(N)
 * - 개선: idx++ / idx-- 대신 dfs(newValue, idx + 1). 나눗셈은
 *   value / nums[idx] 로 충분함 (자바는 0 쪽으로 버림).
 * - 다음에 시도: 연산 부분을 메서드나 switch 식으로 분리하기.
 */
public class D24_InsertOperators {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 14888] 연산자 끼워넣기", Main::main,
                new TestCase<>("""
                        2
                        5 6
                        0 0 1 0
                        """, """
                        30
                        30
                        """),
                new TestCase<>("""
                        3
                        3 4 5
                        1 0 1 0
                        """, """
                        35
                        17
                        """),
                new TestCase<>("""
                        6
                        1 2 3 4 5 6
                        2 1 1 1
                        """, """
                        54
                        -24
                        """)
        );
        BojRunner.run("[BOJ 14888] 연산자 끼워넣기", Main2::main,
                new TestCase<>("""
                        2
                        5 6
                        0 0 1 0
                        """, """
                        30
                        30
                        """),
                new TestCase<>("""
                        3
                        3 4 5
                        1 0 1 0
                        """, """
                        35
                        17
                        """),
                new TestCase<>("""
                        6
                        1 2 3 4 5 6
                        2 1 1 1
                        """, """
                        54
                        -24
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        // -10억 ~ +10억 - int 로도 충분함
        // 원본 배열을 건들지 말고 value, idx, exes (연산자 개수 int[4]) 를 유지함
        // 완전탐색을 해서 최대, 최소를 구해야함. int[6] 으로 상태를 표시
        // int[6] 형태: [value, idx, exes[0], exes[1], exes[2], exes[3]]
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = Integer.parseInt(st.nextToken());
            }
            int[] exes = new int[4]; // [+, -, *, /]
            st = new StringTokenizer(br.readLine(), " ");
            for (int i = 0; i < 4; i++) {
                exes[i] = Integer.parseInt(st.nextToken());
            }

            // 로직 시작
            int minValue = Integer.MAX_VALUE;
            int maxValue = Integer.MIN_VALUE;
            Deque<int[]> stack = new ArrayDeque<>();

            stack.push(new int[]{nums[0], 1, exes[0], exes[1], exes[2], exes[3]});

            while (!stack.isEmpty()) {
                int[] node = stack.pop();
                if (node[1] == n) {
                    minValue = Math.min(minValue, node[0]);
                    maxValue = Math.max(maxValue, node[0]);
                    continue;
                }

                for (int i = 2; i < 6; i++) {
                    if (node[i] > 0) {
                        int value = node[0];
                        if (i == 2) value += nums[node[1]];
                        else if (i == 3) value -= nums[node[1]];
                        else if (i == 4) value *= nums[node[1]];
                        else {
                            int sign = value < 0 ? -1 : value == 0 ? 0 : 1; // a () b 에서 b 는 무조건 양수임
                            if (sign == 0) value = 0;
                            else {
                                value = Math.abs(value) / nums[node[1]] * sign;
                            }
                        }
                        node[i]--;
                        stack.push(new int[]{value, node[1] + 1, node[2], node[3], node[4], node[5]});
                        node[i]++;
                    }
                }
            }
            System.out.println(String.format("%d\n%d", maxValue, minValue));
        }
    }

    // 재귀 방식으로 다시 풀이
    static class Main2 {

        private static int minValue;
        private static int maxValue;

        private static int[] nums;
        private static int[] exes;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = Integer.parseInt(st.nextToken());
            }
            exes = new int[4]; // [+, -, *, /]
            st = new StringTokenizer(br.readLine(), " ");
            for (int i = 0; i < 4; i++) {
                exes[i] = Integer.parseInt(st.nextToken());
            }

            // 로직 시작
            minValue = Integer.MAX_VALUE;
            maxValue = Integer.MIN_VALUE;
            dfs(nums[0], 1);
            System.out.printf("%d\n%d\n", maxValue, minValue);
        }

        // nums 는 변경하지 않는다. exes 는 깊이가 깊어질 때 변경하고, 다시 돌아올 때 복구한다.
        private static void dfs(int value, int idx) {
            if (idx >= nums.length) {
                minValue = Math.min(minValue, value);
                maxValue = Math.max(maxValue, value);
                return;
            }

            for (int i = 0; i < 4; i++) {
                if (exes[i] > 0) {
                    int newValue = value;
                    if (i == 0) newValue += nums[idx];
                    else if (i == 1) newValue -= nums[idx];
                    else if (i == 2) newValue *= nums[idx];
                    else {
                        int sign = Integer.compare(newValue, 0);
                        newValue = sign * Math.abs(newValue) / nums[idx];
                    }
                    idx++;
                    exes[i]--;
                    dfs(newValue, idx);
                    idx--;
                    exes[i]++;
                }
            }
        }
    }
}
