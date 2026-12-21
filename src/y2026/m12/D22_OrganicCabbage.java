package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 1012 - 유기농 배추]
 * <p>
 * https://www.acmicpc.net/problem/1012
 * <p>
 * 키워드: DFS, BFS, 그래프 탐색, 격자, 재귀
 * <p>
 * 풀이 평가 (2026-12-22)
 * - 총평: 약 23분, 예제 2개 통과. 재귀 DFS 로 연결된 배추를 지우며 묶음을
 *   세는 정석 풀이. 방문 배열 없이 map 을 0 으로 바꿔 방문 처리.
 * - 복잡도: 케이스당 시간 O(N*M) / 공간 O(N*M) (재귀 깊이 최대 2500)
 * - 개선: 쓰지 않는 반환값 count 제거(void), new int[]{y, x} 대신
 *   int y, int x 로 전달, 이름을 removeGroup 처럼 하는 일에 맞추기.
 * - 다음에 시도: 같은 문제를 큐(BFS)로 다시 풀기, 이후 BOJ 7576 토마토.
 */
public class D22_OrganicCabbage {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 1012] 유기농 배추", Main::main,
                new TestCase<>("""
                        2
                        10 8 17
                        0 0
                        1 0
                        1 1
                        4 2
                        4 3
                        4 5
                        2 4
                        3 4
                        7 4
                        8 4
                        9 4
                        7 5
                        8 5
                        9 5
                        7 6
                        8 6
                        9 6
                        10 10 1
                        5 5
                        """, """
                        5
                        1
                        """),
                new TestCase<>("""
                        1
                        5 3 6
                        0 2
                        1 2
                        2 2
                        3 2
                        4 2
                        4 0
                        """, """
                        2
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {
        static final int[] dx = {-1, 1, 0, 0};
        static final int[] dy = {0, 0, 1, -1};

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int t = Integer.parseInt(br.readLine());

            for (; t > 0; t--) {
                StringTokenizer st = new StringTokenizer(br.readLine(), " ");
                int m = Integer.parseInt(st.nextToken()); // 가로
                int n = Integer.parseInt(st.nextToken()); // 세로
                int k = Integer.parseInt(st.nextToken()); // 배추 개수

                int[][] map = new int[n][m];
                for (int i = 0; i < k; i++) {
                    String[] sp = br.readLine().split(" ");
                    int x = Integer.parseInt(sp[0]);
                    int y = Integer.parseInt(sp[1]);
                    map[y][x] = 1;
                }

                int result = 0;
                for (int i = 0; i < n; i++) {
                    for (int j = 0; j < m; j++) {
                        if (map[i][j] == 1) {
                            map[i][j] = 0;
                            getGroups(map, n, m, new int[]{i, j});
                            result++;
                        }
                    }
                }
                System.out.println(result);
            }
        }

        // point 를 포함하는 그룹 완전탐색하여 제거
        private static int getGroups(int[][] map, int n, int m, int[] point) {
            int count = 1;

            for (int i = 0; i < 4; i++) {
                int x = point[1] + dx[i];
                int y = point[0] + dy[i];
                if (y >= 0 && y < n && x >= 0 && x < m && map[y][x] == 1) {
                    map[y][x] = 0;
                    count += getGroups(map, n, m, new int[]{y, x});
                }
            }
            return count;
        }
    }
}
