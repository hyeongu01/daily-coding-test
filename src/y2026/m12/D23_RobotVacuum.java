package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 14503 - 로봇 청소기]
 * <p>
 * https://www.acmicpc.net/problem/14503
 * <p>
 * 키워드: simulation, matrix
 * <p>
 * 풀이 평가 (2026-12-23, 약 60분 추정)
 * - 총평: 정답(예제 1, 2 통과). 문제의 동작 순서를 그대로 잘 옮김.
 *   처음에는 방향 배열의 위아래가 뒤집혀 있었음.
 * - 복잡도: 시간 O(N*M) / 공간 O(N*M)
 * - 개선: pos 배열 대신 r, c, d 변수. 벽/청소 상태 값은 상수로. 후진할 때
 *   계산한 x, y 재사용.
 * - 다음에 시도: BOJ 14499 주사위 굴리기
 */
public class D23_RobotVacuum {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 14503] 로봇 청소기", Main::main,
                new TestCase<>("""
                        3 3
                        1 1 0
                        1 1 1
                        1 0 1
                        1 1 1
                        """, """
                        1
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        private static final int[] dx = {0, 1, 0, -1};
        private static final int[] dy = {-1, 0, 1, 0};

        /**
         * 청소기, 방의 상태 주어짐. 청소하는 영역 개수
         * 단순 시뮬레이션
         */
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            // 최초 위치, 상태 입력
            st = new StringTokenizer(br.readLine(), " ");
            int[] pos = new int[3]; // y, x, direction (0: up, 1: right, 2: down, 3: left)
            for (int i = 0; i < 3; i++) {
                pos[i] = Integer.parseInt(st.nextToken());
            }

            // 방 최초상태 저장
            int[][] map = new int[n][m];
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine(), " ");
                for (int j = 0; j < m; j++) {
                    map[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            int result = 0;
            while (true) {
                if (map[pos[0]][pos[1]] == 0) result++;
                map[pos[0]][pos[1]] = 2;

                boolean isAllClean = true;
                for (int k = 0; k < 4; k++) {
                    int x = pos[1] + dx[k];
                    int y = pos[0] + dy[k];
                    if (map[y][x] == 0) {
                        isAllClean = false;
                        break;
                    }
                }
                if (isAllClean) {
                    // 뒤로 1칸
                    int x = pos[1] - dx[pos[2]];
                    int y = pos[0] - dy[pos[2]];
                    if (map[y][x] == 1) {
                        break;
                    } else {
                        pos[1] -= dx[pos[2]];
                        pos[0] -= dy[pos[2]];
                    }
                } else {
                    // 반시계 90 도 회전
                    pos[2] = (pos[2] + 3) % 4;

                    int x = pos[1] + dx[pos[2]];
                    int y = pos[0] + dy[pos[2]];
                    if (map[y][x] == 0) {
                        pos[0] = y;
                        pos[1] = x;
                    }
                }
            }
            System.out.println(result);
        }
    }
}
