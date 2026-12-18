package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.Deque;
import java.util.ArrayDeque;

/**
 * [프로그래머스 - 미로 탈출]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/159993
 * <p>
 * 키워드: bfs, matrix
 * <p>
 * 풀이 평가 (2026-12-19)
 * - 총평: 통과. S→L, L→E 로 나눠 BFS 를 두 번 돌린 정석 풀이.
 *   구간마다 방문 배열을 새로 만들어 되돌아가는 경로도 정확히 처리.
 * - 복잡도: 시간 O(NM) / 공간 O(NM) — BFS 2회, 각 칸 최대 1번 방문
 * - 개선: addFirst/pollLast 대신 offer/poll 로 큐 의도 드러내기,
 *   -1 초기화는 Arrays.fill, labber → lever 오타, route 배열 없이
 *   maps 의 charAt 으로 벽 판정 가능
 * - 다음에 시도: 레버 상태(0/1)를 좌표에 붙인 visited[2][N][M] 으로
 *   BFS 한 번에 풀어 보기 (BOJ 2206 의 선행 연습)
 */
public class D19_MazeEscape {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 미로 탈출",
                input -> solution.solution((String[]) input[0]),
                new TestCase<>(new Object[]{new String[]{"SOOOL", "XXXXO", "OOOOO", "OXXXX", "OOOOE"}}, 16),
                new TestCase<>(new Object[]{new String[]{"LOOXS", "OOOOX", "OOOOO", "OOOOO", "EOOOO"}}, -1)
        );
    }

    static private class Solution {
        public int solution(String[] maps) {
            int[][] route = new int[maps.length][maps[0].length()]; // 0: 통로, 1: 벽
            int[] start = new int[2];
            int[] labber = new int[2];
            int[] end = new int[2];

            // route, start, end, labber 탐색
            for (int i = 0; i < maps.length; i++) {
                for (int j = 0; j < maps[0].length(); j++) {
                    char point = maps[i].charAt(j);
                    route[i][j] = point == 'X' ? 1 : 0;

                    if (point == 'S') {
                        start[0] = i;
                        start[1] = j;
                    }
                    if (point == 'L') {
                        labber[0] = i;
                        labber[1] = j;
                    }
                    if (point == 'E') {
                        end[0] = i;
                        end[1] = j;
                    }
                }
            }

            // start -> labber 찾기
            int startToLabber = bfs(route, start, labber);
            if (startToLabber == -1) return -1;

            // labber -> end 찾기
            int labberToEnd = bfs(route, labber, end);
            if (labberToEnd == -1) return -1;

            return startToLabber + labberToEnd;
        }

        // start -> end 의 최단거리 계산, 함수 인자를 수정하지 않음
        private int bfs(int[][] route, int[] start, int[] end) {
            int[][] visitMap = new int[route.length][route[0].length];
//            for (int i = 0; i < route.length; i++) {
//                for (int j = 0; j < route[0].length; j++) {
//                    visitMap[i][j] = -1;
//                }
//            }
            Deque<int[]> queue = new ArrayDeque<>(); // addFirst, pollLast, peekLast 만 사용함

            queue.addFirst(start);
            visitMap[start[0]][start[1]] = 0;

            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            while (!queue.isEmpty()) {
                int[] point = queue.pollLast();
                int count = visitMap[point[0]][point[1]];

                if (point[0] == end[0] && point[1] == end[1]) {
                    break;
                }

                for (int i = 0; i < 4; i++) {
                    int x = point[1] + dx[i];
                    int y = point[0] + dy[i];
                    if (x >= 0 && x < route[0].length && y >= 0 && y < route.length && route[y][x] == 0 && visitMap[y][x] == -1) {
                        visitMap[y][x] = count + 1;
                        queue.addFirst(new int[]{y, x});
                    }
                }
            }
            return visitMap[end[0]][end[1]];
        }
    }
}
