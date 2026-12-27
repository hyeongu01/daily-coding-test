package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 3190 - 뱀]
 * <p>
 * https://www.acmicpc.net/problem/3190
 * <p>
 * 키워드: simulation, matrix, queue, deque
 * <p>
 * 풀이 평가 (2026-12-27, 1시간)
 * - 총평: 예제 3개 통과. 몸이 지나간 칸에 진행 방향을 적어 두고 꼬리가 그
 *   방향을 따라가게 해서, 몸 좌표 목록 없이 머리와 꼬리만으로 풀었음.
 * - 복잡도: 시간 O(N^2 + K + T) (T=게임 시간, 최대 10000) / 공간 O(N^2 + X)
 * - 개선: 칸 값 1, 2, 3 을 이름 있는 상수로 빼고, 현재 방향은 map 에서
 *   매번 복원하지 말고 변수로 유지하기.
 * - 다음에 시도: 몸의 좌표를 순서대로 담아 두는 방식으로 다시 풀기.
 */
public class D25_Snake {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 3190] 뱀", Main::main,
                new TestCase<>("""
                        6
                        3
                        3 4
                        2 5
                        5 3
                        3
                        3 D
                        15 L
                        17 D
                        """, """
                        9
                        """),
                new TestCase<>("""
                        10
                        4
                        1 2
                        1 3
                        1 4
                        1 5
                        4
                        8 D
                        10 D
                        11 D
                        13 L
                        """, """
                        21
                        """),
                new TestCase<>("""
                        10
                        5
                        1 5
                        1 3
                        1 2
                        1 6
                        1 7
                        4
                        8 D
                        10 D
                        11 D
                        13 L
                        """, """
                        13
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        private final static int[] dx = {1, 0, -1, 0};
        private final static int[] dy = {0, 1, 0, -1};

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int[][] map = new int[n + 2][n + 2]; // 0: 길, 1: 벽, 2: 사과, 3: 뱀 (right), 4: 뱀 (down), 5: 뱀 (left) 6: 뱀 (up)
            for (int i = 0; i < n + 2; i+= n + 1) {
                for (int j = 0; j < n + 2; j++) {
                    map[i][j] = 1;
                    map[j][i] = 1;
                }
            }
            int k = Integer.parseInt(br.readLine()); // 사과 개수
            for (; k > 0; k--) {
                StringTokenizer st = new StringTokenizer(br.readLine(), " ");
                int y = Integer.parseInt(st.nextToken());
                int x = Integer.parseInt(st.nextToken());
                map[y][x] = 2;
            }

            int[] turns = new int[10_001];
            int l = Integer.parseInt(br.readLine());
            for (; l > 0; l--) {
                StringTokenizer st = new StringTokenizer(br.readLine(), " ");
                int x = Integer.parseInt(st.nextToken());
                char c = st.nextToken().charAt(0);
                turns[x] = (c == 'D') ? 1 : 3;
            }

            // 뱀 초기 위치는 오른쪽 바라본 1, 1 위치
            int[] head = {1, 1};
            int[] tail = {1, 1};
            map[1][1] = 3;

            int time = 0;
            while (true) {
                time++;

                int direction = map[head[0]][head[1]] - 3;
                int y = head[0] + dy[direction];
                int x = head[1] + dx[direction];

                if (map[y][x] == 1 || map[y][x] >= 3) break;

                head[0] = y;
                head[1] = x;

                if (map[y][x] == 0) {
                    int tailDirection = map[tail[0]][tail[1]] - 3;
                    map[tail[0]][tail[1]] = 0;
                    tail[0] += dy[tailDirection];
                    tail[1] += dx[tailDirection];
                }

                direction = (direction + turns[time]) % 4;
                map[y][x] = 3 + direction;
            }
            System.out.println(time);
        }
    }
}
