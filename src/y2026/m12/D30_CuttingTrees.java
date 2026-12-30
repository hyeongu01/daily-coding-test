package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 2805 - 나무 자르기]
 * <p>
 * https://www.acmicpc.net/problem/2805
 * <p>
 * 키워드: binary-search(파라메트릭 서치), array, 실제 풀이는 정렬 + 기울기 누적 스윕
 * <p>
 * 풀이 평가 (2026-12-30)
 * - 총평: 가장 높은 나무부터 내려오며 구간 단위로 길이를 누적하고, 마지막은
 *   나눗셈으로 높이를 바로 구해 정답. 의도된 이분탐색과 다른 접근.
 * - 복잡도: 시간 O(N log N) / 공간 O(N)
 * - 막혔던 점: int 곱셈 오버플로, 나눗셈 전에 (int) 캐스팅이 적용된 것
 * - 개선: HashMap 과 Integer[] 대신 int[] 정렬이면 박싱이 없어 가볍고,
 *   m >= 1 이라 m == 0 분기는 불필요
 * - 다음에 시도: 판정 함수 + 높이 범위 이분탐색으로 다시 풀기
 */
public class D30_CuttingTrees {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 2805] 나무 자르기", Main::main,
                new TestCase<>("""
                        4 7
                        20 15 10 17
                        """, """
                        15
                        """),
                new TestCase<>("""
                        5 20
                        4 42 40 26 46
                        """, """
                        36
                        """),
                new TestCase<>("""
                        5 153
                        4 42 40 26 46
                        """, """
                        1
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            Map<Integer, Integer> heights = new HashMap<>();
            heights.put(0, 0);
            int maxHeight = 0;

            st = new StringTokenizer(br.readLine(), " ");
            for (int i = 0; i < n; i++) {
                int height = Integer.parseInt(st.nextToken());
                heights.merge(height, 1, Integer::sum);
                maxHeight = Math.max(maxHeight, height);
            }

            // 최초 높이 maxHeight 부터 시작하여 하나씩 줄여가며 가져갈 수 있는 높이를 판단.
            long takeHeights = 0; // 최초 가져갈 수 있는 길이는 0임
            int dth = 0; // h 가 1씩 감소할 떄마다 늘어나는 가져갈 수 있는 나무 길이 takeHeights
            int h = maxHeight;
            if (m == 0) {
                System.out.println(maxHeight);
                return;
            }

            Integer[] keys = heights.keySet().toArray(Integer[]::new);
            Arrays.sort(keys, Comparator.reverseOrder());

            for (int i = 1; i < keys.length; i++) {
                int dh = h - keys[i];
                dth += heights.getOrDefault(h, 0);
                takeHeights += (long) dh * dth;
                h = keys[i];
                if (takeHeights >= m) break;
            }

            h += (takeHeights - m) / dth;
            System.out.println(h);
        }
    }
}
