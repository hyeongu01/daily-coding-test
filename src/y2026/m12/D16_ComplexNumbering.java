package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 2667 - 단지번호붙이기]
 * <p>
 * https://www.acmicpc.net/problem/2667
 * <p>
 * 키워드: graph, dfs, bfs, matrix
 * <p>
 * 풀이 평가 (2026-12-16, 40분)
 * - 총평: 스택 DFS 로 푼 뒤 재귀 DFS 로 다시 풀었다. 둘 다 정확하다.
 * - 복잡도: 시간 O(N^2 + K log K) (K = 단지 수) / 공간 O(N^2)
 * - 좋아진 점: 바깥 stack 을 없앴고, 반환값으로 칸 수를 합산해 간결하다.
 * - 개선: dx, dy 는 호출마다 만들지 말고 static final 상수로 둔다.
 * - 다음에 시도: BFS 로도 풀어 보기
 */
public class D16_ComplexNumbering {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 2667] 단지번호붙이기", MainByRecursiveFunc::main,
                new TestCase<>("""
                        7
                        0110100
                        0110101
                        1110101
                        0000111
                        0100000
                        0111110
                        0111000
                        """, """
                        3
                        7
                        8
                        9
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int[][] matrix = new int[n][n];
            for (int i = 0; i < n; i++) {
                String line = br.readLine();
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = line.charAt(j) - '0';
                }
            }
            List<Integer> res = groupCount(n, matrix);
            System.out.println(res.size());
            res.sort(null);
            for (int count: res) {
                System.out.println(count);
            }
        }

        // 애초에 Set 으로 입력을 받으면 더 깔끔할 것 같지만, main 함수는 raw 한것을 준다는 가정하에 이렇게 구현을 고정하였다.
        private static List<Integer> groupCount(int n, int[][] matrix) {
            // 전체 탐색하여 1인 좌표 집어넣기
            Deque<int[]> stack = new ArrayDeque<>();
            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (matrix[i][j] == 1) stack.addLast(new int[]{i, j});
                }
            }
            List<Integer> countList = new ArrayList<>();

            while (!stack.isEmpty()) {
                // 하나를 꺼내서 dfs/bfs 를 진행
                int[] node = stack.pollLast();
                // 이미 방문한 노드면 pass
                if (matrix[node[0]][node[1]] == 0) {
                    continue;
                }

                Deque<int[]> innerStack = new ArrayDeque<>();
                innerStack.addLast(node);
                matrix[node[0]][node[1]] = 0; // 방문한 것으로 체크
                int count = 0;

                while (!innerStack.isEmpty()) {
                    int[] iNode = innerStack.pollLast();
                    count++;
                    // 인접한것을 확인
                    for (int i = 0; i < 4; i++) {
                        int y = iNode[0] + dy[i];
                        int x = iNode[1] + dx[i];

                        if (x >= 0 && x < n && y >= 0 && y < n && matrix[y][x] == 1) {
                            innerStack.addLast(new int[]{y, x});
                            matrix[y][x] = 0;
                        }
                    }
                }
                countList.add(count);
            }
            return countList;
        }
    }

    // recursive dfs 로 다시 풀이
    static class MainByRecursiveFunc {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int[][] matrix = new int[n][n];
            for (int i = 0; i < n; i++) {
                String line = br.readLine();
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = line.charAt(j) - '0';
                }
            }
            List<Integer> res = groupCount(n, matrix);
            System.out.println(res.size());
            res.sort(null);
            for (int count: res) {
                System.out.println(count);
            }
        }

        private static List<Integer> groupCount(int n, int[][] matrix) {
            List<Integer> resList = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (matrix[i][j] == 1) {
                        // 노드 탐색 시작
                        int count = dfs(n, matrix, i, j);
                        resList.add(count);
                    }
                }
            }
            return resList;
        }

        // i, j 가 포함된 그룹 수 구함 & 방문 체크
        private static int dfs(int n, int[][] matrix, int i, int j) {
            int count = 1;
            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};
            matrix[i][j] = 0;

            for (int k = 0; k < 4; k++) {
                int x = j + dx[k];
                int y = i + dy[k];
                if (x >= 0 && x < n && y >= 0 && y < n && matrix[y][x] == 1) {
                    count += dfs(n, matrix, y, x);
                }
            }
            return count;
        }
    }
}
