package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 11724 - 연결 요소의 개수]
 * <p>
 * https://www.acmicpc.net/problem/11724
 * <p>
 * 키워드: graph, dfs, graph-traversal
 * <p>
 * 풀이 평가 (2026-12-28, 약 17분 추정)
 * - 총평: 예제 2개 통과. 방문 안 한 정점에서 DFS 를 시작한 횟수를 세는
 *   정석 풀이를 검색 없이 작성함. 스택 버전(Main2)도 예제 2개 통과.
 * - 복잡도: 시간 O(N^2 + M) / 공간 O(N^2) (두 방식 동일)
 * - 스택: push 할 때 방문 처리해 같은 정점이 중복으로 쌓이지 않음.
 *   제출하려면 클래스 이름을 Main 으로 바꿔야 함.
 * - 개선: 고칠 버그 없음. dfs 주석을 "idx 와 이어진 정점을 모두 방문 처리"
 *   처럼 구체적으로.
 * - 다음에 시도: 인접 리스트로 바꿔 O(N + M) 으로 풀기.
 */
public class D28_ConnectedComponents {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 11724] 연결 요소의 개수", Main::main,
                new TestCase<>("""
                        6 5
                        1 2
                        2 5
                        5 1
                        3 4
                        4 6
                        """, """
                        2
                        """),
                new TestCase<>("""
                        6 8
                        1 2
                        2 5
                        5 1
                        3 4
                        4 6
                        5 4
                        2 4
                        2 3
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

            boolean[][] links = new boolean[n][n];
            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine(), " ");
                int a = Integer.parseInt(st.nextToken()) - 1;
                int b = Integer.parseInt(st.nextToken()) - 1;
                links[a][b] = true;
                links[b][a] = true;
            }

            int result = 0;
            boolean[] visits = new boolean[n];
            for (int i = 0; i < n; i++) {
                if (visits[i]) continue;
                dfs(links, visits, i);
                result++;
            }
            System.out.println(result);
        }

        private static void dfs(boolean[][] links, boolean[] visits, int idx) {
            // idx 연결을 재귀적으로 함
            visits[idx] = true;
            for (int i = 0; i < visits.length; i++) {
                if (links[idx][i] && !visits[i]) dfs(links, visits, i);
            }
        }
    }

    static class Main2 {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            boolean[][] links = new boolean[n][n];
            for (int i = 0; i < m; i++) {
                st = new StringTokenizer(br.readLine(), " ");
                int a = Integer.parseInt(st.nextToken()) - 1;
                int b = Integer.parseInt(st.nextToken()) - 1;
                links[a][b] = true;
                links[b][a] = true;
            }

            boolean[] visits = new boolean[n];
            int result = 0;

            for (int i = 0; i < n; i++) {
                if (visits[i]) continue;
                dfs(links, visits, i);
                result++;
            }
            System.out.println(result);
        }

        private static void dfs(boolean[][] links, boolean[] visits, int idx) {
            Deque<Integer> stack = new ArrayDeque<>();
            visits[idx] = true;
            stack.push(idx);

            while (!stack.isEmpty()) {
                int node = stack.pop();
                for (int i = 0; i < visits.length; i++) {
                    if (links[node][i] && !visits[i]) {
                        visits[i] = true;
                        stack.push(i);
                    }
                }
            }
        }
    }
}
