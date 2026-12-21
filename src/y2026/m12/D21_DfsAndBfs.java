package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 1260 - DFS와 BFS]
 * <p>
 * https://www.acmicpc.net/problem/1260
 * <p>
 * 키워드: 그래프, DFS, BFS, 인접 리스트(정렬)
 * <p>
 * 풀이 평가 (2026-12-21)
 * - 총평: 예제 3개 통과, 로직 정확. 검색 참고 + 1시간 초과라 복습 대상.
 * - 복잡도: 시간 O(N^2) / 공간 O(N^2) (인접 행렬, N<=1000 이라 충분)
 * - 개선: dfs 결과 끝 공백 미제거(bfs 는 제거). 두 함수 처리 통일.
 * - 다음에 시도: 인접 리스트 + 정렬 / 재귀 DFS 로 다시 풀기.
 */
public class D21_DfsAndBfs {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 1260] DFS와 BFS", Main::main,
                new TestCase<>("""
                        4 5 1
                        1 2
                        1 3
                        1 4
                        2 4
                        3 4
                        """, """
                        1 2 4 3
                        1 2 3 4
                        """),
                new TestCase<>("""
                        5 5 3
                        5 4
                        5 2
                        1 2
                        3 4
                        3 1
                        """, """
                        3 1 2 5 4
                        3 1 4 2 5
                        """),
                new TestCase<>("""
                        1000 1 1000
                        999 1000
                        """, """
                        1000 999
                        1000 999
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
            int v = Integer.parseInt(st.nextToken());

            int[][] links = new int[n + 1][n + 1];
            for (int i = 0; i < m; i++) {
                String[] sp = br.readLine().split(" ");
                int a = Integer.parseInt(sp[0]);
                int b = Integer.parseInt(sp[1]);
                links[a][b] = 1;
                links[b][a] = 1;
            }
            System.out.println(dfs(n, links, v));
            System.out.println(bfs(n, links, v));
        }

        private static StringBuilder dfs(int n, int[][] links, int v) {
            StringBuilder sb = new StringBuilder();
            Deque<Integer> stack = new ArrayDeque<>();
            int[] visits = new int[n + 1];

            stack.addLast(v);

            while (!stack.isEmpty()) {
                int node = stack.pollLast();
                if (visits[node] == 1) {
                    continue;
                }
                visits[node] = 1;
                sb.append(node);
                sb.append(' ');

                for (int i = n; i >= 1; i--) {
                    if (links[node][i] == 1 && visits[i] == 0) {
                        stack.addLast(i);
                    }
                }
            }
            return sb;
        }

        private static StringBuilder bfs(int n, int[][] links, int v) {
            StringBuilder sb = new StringBuilder();
            Deque<Integer> queue = new ArrayDeque<>();
            int[] visits = new int[n + 1];

            queue.addFirst(v);

            while (!queue.isEmpty()) {
                int node = queue.pollLast();
                if (visits[node] == 1) continue;
                visits[node] = 1;
                sb.append(node);
                sb.append(' ');

                for (int i = 1; i <= n; i++) {
                    if (links[node][i] == 1 && visits[i] == 0) {
                        queue.addFirst(i);
                    }
                }
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb;
        }
    }
}
