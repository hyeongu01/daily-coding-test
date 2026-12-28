package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 14502 - 연구소]
 * <p>
 * https://www.acmicpc.net/problem/14502
 * <p>
 * 키워드: simulation, matrix, graph, dfs, brute-force
 * <p>
 * 풀이 평가 (2026-12-28, 1시간, 구상 40분)
 * - 총평: 예제 3개 통과. 칸 번호 하나로 2차원 지도를 훑어 벽 3개를 중복 없이
 *   고르고, 복사본에 감염을 퍼뜨리는 구성이 정확함.
 * - 복잡도: 시간 O(C(N*M, 3) * N*M) / 공간 O(N*M)
 * - 개선: 0, 1 대신 선언해 둔 ROAD, WALL 상수 쓰기. 3중 반복문은 같은 코드가
 *   세 번 반복되어 인덱스 오타가 나기 쉬움.
 * - 다음에 시도: 벽 고르기를 (시작 칸, 놓은 개수) 를 받는 재귀 하나로 바꾸기.
 */
public class D28_Laboratory {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 14502] 연구소", Main::main,
                new TestCase<>("""
                        7 7
                        2 0 0 0 1 1 0
                        0 0 1 0 1 2 0
                        0 1 1 0 1 0 0
                        0 1 0 0 0 0 0
                        0 0 0 0 0 1 1
                        0 1 0 0 0 0 0
                        0 1 0 0 0 0 0
                        """, """
                        27
                        """),
                new TestCase<>("""
                        4 6
                        0 0 0 0 0 0
                        1 0 0 0 0 2
                        1 1 1 0 0 2
                        0 0 0 0 0 2
                        """, """
                        9
                        """),
                new TestCase<>("""
                        8 8
                        2 0 0 0 0 0 0 2
                        2 0 0 0 0 0 0 2
                        2 0 0 0 0 0 0 2
                        2 0 0 0 0 0 0 2
                        2 0 0 0 0 0 0 2
                        0 0 0 0 0 0 0 0
                        0 0 0 0 0 0 0 0
                        0 0 0 0 0 0 0 0
                        """, """
                        3
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        private static final int[] dx = {1, -1, 0, 0};
        private static final int[] dy = {0, 0, 1, -1};

        private static final int NON_SAFE_AREA = 3;
        private static final int WALL = 1;
        private static final int VIRUS = 2;
        private static final int ROAD = 0;

        /**
         * 안전영역 크기 구하는거 하나, 벽 3개 세우는거 하나
         * @param args
         * @throws IOException
         */
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int n = Integer.parseInt(st.nextToken()); // 세로
            int m = Integer.parseInt(st.nextToken()); // 가로

            int[][] map = new int[n][m]; // 0: 빈 칸, 1: 벽, 2: 바이러스, 3: 비 안전영역
            int areaCount = 0;
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine(), " ");
                for (int j = 0; j < m; j++) {
                    map[i][j] = Integer.parseInt(st.nextToken());
                    areaCount += map[i][j] != 1 ? 1 : 0;
                }
            }

            int minUnsafeAreaCount = n * m; // 비 안전영역 최소 개수
            for (int i = 0; i < n * m; i++) {
                int y = i / m;
                int x = i % m;
                if (map[y][x] == 0) {
                    map[y][x] = 1;
                    for (int j = i + 1; j < n * m; j++) {
                        int secondY = j / m;
                        int secondX = j % m;
                        if (map[secondY][secondX] == 0) {
                            map[secondY][secondX] = 1;
                            for (int k = j + 1; k < n * m; k++) {
                                int thirdY = k / m;
                                int thirdX = k % m;
                                if (map[thirdY][thirdX] == 0) {
                                    map[thirdY][thirdX] = 1;
                                    minUnsafeAreaCount = Math.min(infectionCount(map), minUnsafeAreaCount);
                                    map[thirdY][thirdX] = 0;
                                }
                            }
                            map[secondY][secondX] = 0;
                        }
                    }
                    map[y][x] = 0;
                }
            }
            System.out.println(areaCount - 3 - minUnsafeAreaCount);
        }

        // 바이러스 감염 개수 반환
        private static int infectionCount(int[][] map) {
            int[][] copyMap = new int[map.length][map[0].length];
            for (int i = 0; i < map.length; i++) {
                copyMap[i] = Arrays.copyOf(map[i], map[i].length);
            }

            // copyMap 만 사용하도록
            int count = 0;
            for (int i = 0; i < copyMap.length; i++) {
                for (int j = 0; j < copyMap[0].length; j++) {
                    if (copyMap[i][j] == VIRUS) count += dfsInfectionCount(copyMap, i, j);
                }
            }
            return count;
        }

        // y, x 좌표와 인접한 모든 그룹 카운트
        private static int dfsInfectionCount(int[][] map, int y, int x) {
            map[y][x] = NON_SAFE_AREA;
            int count = 1; // 본인 카운트

            for (int i = 0; i < 4; i ++) {
                int newY = y + dy[i];
                int newX = x + dx[i];

                if (newX >= 0 && newX < map[0].length && newY >= 0 && newY < map.length && map[newY][newX] == ROAD) {
                    count += dfsInfectionCount(map, newY, newX);
                }
            }
            return count;
        }
    }
}
