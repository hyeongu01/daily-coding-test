package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 2178 - 미로 탐색]
 * <p>
 * https://www.acmicpc.net/problem/2178
 * <p>
 * 키워드: 그래프, BFS, 격자(2차원 배열)
 * <p>
 * 풀이 평가 (2026-12-15)
 * - 총평: 큐로 BFS, 넣을 때 방문 처리해 4/4 통과(30분). 방향도 맞음.
 * - 복잡도: 시간 O(N*M) / 공간 O(N*M), 칸마다 한 번만 큐에 들어감.
 * - 개선: 변수명 stack -> queue(실제로는 큐), visitMap 은 boolean[][],
 *   상하좌우 4개 if 를 dx/dy 배열 + for 문 하나로 합치기.
 * - 다음에 시도: Node 없이 dist[][] 에 거리 기록, BOJ 1012·7576.
 * - 재시도 (같은 날): dx/dy 반복문 + distMap 으로 다시 풂, 4/4 통과.
 *   distMap 이 거리 기록과 방문 확인(0 = 미방문)을 함께 맡아
 *   count 필드·방문 배열·result 변수가 사라짐. 시작 칸을 1 로 두는
 *   게 핵심. 남은 것: 옛 풀이 주석 정리, Node 대신 int[]{x, y}.
 */
public class D15_MazeExploration {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 2178] 미로 탐색", Main::main,
                new TestCase<>("""
                        4 6
                        101111
                        101010
                        101011
                        111011
                        """, """
                        15
                        """),
                new TestCase<>("""
                        4 6
                        110110
                        110110
                        111111
                        111101
                        """, """
                        9
                        """),
                new TestCase<>("""
                        2 25
                        1011101110111011101110111
                        1110111011101110111011101
                        """, """
                        38
                        """),
                new TestCase<>("""
                        7 7
                        1011111
                        1110001
                        1000001
                        1000001
                        1000001
                        1000001
                        1111111
                        """, """
                        13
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
            int[][] matrix = new int[n][m];
            for (int i = 0; i < n; i++) {
                String line = br.readLine();
                for (int j = 0; j < m; j++) {
                    matrix[i][j] = line.charAt(j) - '0';
                }
            }
            System.out.println(getMinRoute(matrix, n, m));
        }

//        private static class Node {
//            int count;
//            int x;
//            int y;
//
//            public Node(int count, int x, int y) {
//                this.count = count;
//                this.x = x;
//                this.y = y;
//            }
//        }
//
//        private static int getMinRoute(int[][] matrix, int n, int m) {
//            Deque<Node> queue = new ArrayDeque<>();
//            int targetX = m - 1;
//            int targetY = n - 1;
//            int[][] visitMap = new int[n][m];
//            int[] dx = {-1, 1, 0, 0};
//            int[] dy = {0, 0, -1, 1};
//
//            queue.addLast(new Node(1, 0, 0));
//            visitMap[0][0] = 1;
//            int result = 0;
//
//            while (!queue.isEmpty()) {
//                Node node = queue.pollFirst();
//                if (node.x == targetX && node.y == targetY) {
//                    result = node.count;
//                    break;
//                }
//
//                for (int i = 0; i < 4; i++) {
//                    int x = node.x + dx[i];
//                    int y = node.y + dy[i];
//
//                    if (x >= 0 && x < m && y >= 0 && y < n && matrix[y][x] == 1 && visitMap[y][x] == 0) {
//                        queue.addLast(new Node(node.count + 1, x, y));
//                        visitMap[y][x] = 1;
//                    }
//                }
//            }
//            return result;
//        }

        private static class Node {
            int x;
            int y;

            public Node(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }

        private static int getMinRoute(int[][] matrix, int n, int m) {
            Deque<Node> queue = new ArrayDeque<>();
            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};
            int[][] distMap = new int[n][m];

            queue.addLast(new Node(0, 0));
            distMap[0][0] = 1;

            while (!queue.isEmpty()) {
                Node node = queue.pollFirst();
                if (node.x == m - 1 && node.y == n - 1) break;

                for (int i = 0; i < 4; i++) {
                    int x = node.x + dx[i];
                    int y = node.y + dy[i];
                    if (x >= 0 && x < m && y >= 0 && y < n && matrix[y][x] == 1 && distMap[y][x] == 0) {
                        distMap[y][x] = distMap[node.y][node.x] + 1;
                        queue.addLast(new Node(x, y));
                    }
                }
            }
            return distMap[n - 1][m - 1];
        }
    }
}
