package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 7576 - 토마토]
 * <p>
 * https://www.acmicpc.net/problem/7576
 * <p>
 * 키워드: BFS, 다중 시작점, 격자(2차원 배열), 레벨(날짜) 단위 탐색
 * <p>
 * 풀이 평가 (2026-12-22)
 * - 총평: 예제 5개 통과. 총 45분(시간초과 -> 메모리초과 -> 통과).
 *   원인은 큐 중복 삽입이었고, 방문 표시를 큐에 넣는 순간으로 옮겨 해결.
 * - 복잡도: 시간 O(NM) / 공간 O(NM)
 * - 개선: for(;i<MAX;) 대신 while, 마지막 전체 스캔 생략 가능.
 * - 다음에 시도: 단일 큐 + 거리 저장 / 안 익은 개수 세기.
 */
public class D22_Tomato {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 7576] 토마토", Main::main,
                new TestCase<>("""
                        6 4
                        0 0 0 0 0 0
                        0 0 0 0 0 0
                        0 0 0 0 0 0
                        0 0 0 0 0 1
                        """, """
                        8
                        """),
                new TestCase<>("""
                        6 4
                        0 -1 0 0 0 0
                        -1 0 0 0 0 0
                        0 0 0 0 0 0
                        0 0 0 0 0 1
                        """, """
                        -1
                        """),
                new TestCase<>("""
                        6 4
                        1 -1 0 0 0 0
                        0 -1 0 0 0 0
                        0 0 0 0 -1 0
                        0 0 0 0 -1 1
                        """, """
                        6
                        """),
                new TestCase<>("""
                        5 5
                        -1 1 0 0 0
                        0 -1 -1 -1 0
                        0 -1 -1 -1 0
                        0 -1 -1 -1 0
                        0 0 0 0 0
                        """, """
                        14
                        """),
                new TestCase<>("""
                        2 2
                        1 -1
                        -1 1
                        """, """
                        0
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        static final int[] dx = {-1, 1, 0, 0};
        static final int[] dy = {0, 0, -1, 1};

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String[] xAndY = br.readLine().split(" ");
            int x = Integer.parseInt(xAndY[0]);
            int y = Integer.parseInt(xAndY[1]);
            int[][] boxMap = new int[y][x];
            Deque<int[]> newRipen = new ArrayDeque<>();
            for (int i = 0; i < y; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine(), " ");
                for (int j = 0; j < x; j++) {
                    boxMap[i][j] = Integer.parseInt(st.nextToken());
                    if (boxMap[i][j] == 1) newRipen.addLast(new int[]{i, j});
                }
            }
            // bfs 의 깊이!
            int i = 0;
            for (; i < Integer.MAX_VALUE; i++) {
                newRipen = nextDay(boxMap, y, x, newRipen);
                if (newRipen.isEmpty()) break;
            }
            if (isAllRipen(boxMap, y, x)) {
                System.out.println(i);
            } else {
                System.out.println(-1);
            }
        }

        private static Deque<int[]> nextDay(int[][] boxMap, int y, int x, Deque<int[]> targets) {
            Deque<int[]> ripening = new ArrayDeque<>();

            for (int[] target: targets) {
                for (int i = 0; i < 4; i++) {
                    int newX = target[1] + dx[i];
                    int newY = target[0] + dy[i];

                    if (newX >= 0 && newX < x && newY >= 0 && newY < y && boxMap[newY][newX] == 0) {
                        boxMap[newY][newX] = 1;
                        ripening.addLast(new int[]{newY, newX});
                    }
                }
            }
            return ripening;
        }

        private static boolean isAllRipen(int[][] boxMap, int y, int x) {
            for (int i = 0; i < y; i++) {
                for (int j = 0; j < x; j++) {
                    if (boxMap[i][j] == 0) return false;
                }
            }
            return true;
        }
    }
}
