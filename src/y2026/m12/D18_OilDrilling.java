package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.*;

/**
 * [프로그래머스 - [PCCP 기출문제] 2번 / 석유 시추]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/250136
 * <p>
 * 키워드: bfs, matrix, dfs, stack
 * <p>
 * 풀이 평가 (2026-12-18)
 * - 총평: 예시 통과. 덩어리를 한 번만 탐색하고 열 범위에 더하는 좋은 풀이.
 *   재귀 40분, 스택 전환 5분.
 * - 복잡도: 시간 O(N*M) / 공간 O(N*M). 500x500 전부 1인 입력도 통과.
 * - 개선: dfs 위의 "재귀적" 주석 수정, dx/dy 는 static final 필드로,
 *   addPoint 의 안 쓰는 i 제거.
 * - 다음에 시도: 덩어리 목록 없이, 탐색이 끝나는 즉시 totals 에 더하기.
 */
public class D18_OilDrilling {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 2번 / 석유 시추",
                input -> solution.solution((int[][]) input[0]),
                new TestCase<>(new Object[]{new int[][]{{0, 0, 0, 1, 1, 1, 0, 0}, {0, 0, 0, 0, 1, 1, 0, 0}, {1, 1, 0, 0, 0, 1, 1, 0}, {1, 1, 1, 0, 0, 0, 0, 0}, {1, 1, 1, 0, 0, 0, 1, 1}}}, 9),
                new TestCase<>(new Object[]{new int[][]{{1, 0, 1, 0, 1, 1}, {1, 0, 1, 0, 0, 0}, {1, 0, 1, 0, 0, 1}, {1, 0, 0, 1, 0, 0}, {1, 0, 0, 1, 0, 1}, {1, 0, 0, 0, 0, 0}, {1, 1, 1, 1, 1, 1}}}, 16)
        );
    }

    static private class Solution {
        private static class OilSpot {
            int start;
            int end;
            int amount;

            OilSpot(int x) {
                this.start = x;
                this.end = x;
                this.amount = 0;
            }

            // i: y축, j: x축
            public void addPoint(int i, int j) {
                this.start = Math.min(j, this.start);
                this.end = Math.max(j, this.end);
                amount++;
            }
        }

        public int solution(int[][] land) {
            List<OilSpot> oilSpotList = new ArrayList<>();

            for (int i = 0; i < land.length; i++) {
                for (int j = 0; j < land[0].length; j++) {
                    if (land[i][j] == 1) {
                        OilSpot spot = dfs(land, i, j);
                        oilSpotList.add(spot);
                    }
                }
            }
            int[] totals = new int[land[0].length];
            for (OilSpot spot: oilSpotList) {
                for (int i = spot.start; i <= spot.end; i++) {
                    totals[i] += spot.amount;
                }
            }

            int max = totals[0];
            for (int i = 1; i < totals.length; i++) {
                max = Math.max(totals[i], max);
            }
            return max;
        }

        // i, j 에 포함하는 모든 석유 개수 재귀적으로 반환
        private OilSpot dfs(int[][] land, int i, int j) {
            Deque<int[]> stack = new ArrayDeque<>();
            OilSpot spot = new OilSpot(j);

            stack.addLast(new int[]{i, j});
            land[i][j] = 0;

            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            while (!stack.isEmpty()) {
                int[] point = stack.pollLast();
                spot.addPoint(point[0], point[1]);

                for (int k = 0; k < 4; k++) {
                    int x = point[1] + dx[k];
                    int y = point[0] + dy[k];
                    if (x >= 0 && x < land[0].length && y >= 0 && y < land.length && land[y][x] == 1) {
                        land[y][x] = 0;
                        stack.addLast(new int[]{y, x});
                    }
                }
            }
            return spot;
        }
    }
}
