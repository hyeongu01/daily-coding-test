package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 1697 - 숨바꼭질]
 * <p>
 * https://www.acmicpc.net/problem/1697
 * <p>
 * 키워드: bfs, graph-traversal
 * <p>
 * 풀이 평가 (2026-12-23, 26분)
 * - 총평: 정답. 격자가 아닌 1차원 위치를 그래프로 보고 BFS 를 정확히 적용.
 * - 복잡도: 시간 O(M) / 공간 O(M), M = 100,001 (각 위치는 한 번만 큐에 들어감)
 * - 개선: 범위 상수화(MAX_AREA)는 반영됨. moveOptions 는 for 문에서 바로
 *   생성해도 됨.
 * - 다음에 시도: BOJ 13913 숨바꼭질 4 (이동 경로까지 출력하기)
 */
public class D23_HideAndSeek {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 1697] 숨바꼭질", Main::main,
                new TestCase<>("""
                        5 17
                        """, """
                        4
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        private final static int MAX_AREA = 100_000;

        /**
         * 수빈이 이동 선택지
         * 1. 걷기 (x -> x + 1 or x -> x - 1)
         * 2. 순간이동 (x -> 2x)
         */
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String[] sp = br.readLine().split(" ");
            int n = Integer.parseInt(sp[0]);
            int k = Integer.parseInt(sp[1]);

            // 동생이 뒤에있다면 그냥 거리만큼 뒤로 가면 됨
            if (k <= n) {
                System.out.println(n - k);
                return;
            }

            Deque<Integer> queue = new ArrayDeque<>();
            int[] dist = new int[MAX_AREA + 1];
            Arrays.fill(dist, -1);

            queue.offer(n);
            dist[n] = 0;
            int[] moveOptions = new int[3]; // 0: 뒤로, 1: 앞으로, 2: x2

            while (!queue.isEmpty()) {
                int item = queue.poll();
                if (item == k) {
                    break;
                }
                moveOptions[0] = item - 1;
                moveOptions[1] = item + 1;
                moveOptions[2] = item * 2;
                for (int option: moveOptions) {
                    if (option >= 0 && option <= MAX_AREA && dist[option] == -1) {
                        queue.offer(option);
                        dist[option] = dist[item] + 1;
                    }
                }
            }
            System.out.println(dist[k]);
        }
    }
}
