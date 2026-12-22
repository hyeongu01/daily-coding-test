package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.Deque;
import java.util.ArrayDeque;

/**
 * [프로그래머스 - 게임 맵 최단거리]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/1844
 * <p>
 * 키워드: BFS, 격자 최단거리, 거리 배열 겸용 방문 처리
 * <p>
 * 풀이 평가 (2026-12-22)
 * - 총평: 예제 2개 통과. 약 24분(파일 시각 기준 추정). 입력 배열에
 *   거리를 직접 기록해 방문 표시를 겸한 깔끔한 BFS.
 * - 복잡도: 시간 O(NM) / 공간 O(NM) (큐)
 * - 개선: 도착 칸이 벽(0)이면 0 이 반환됨(-1 이어야 함), assert 줄 불필요,
 *   도착하면 조기 종료 가능, main 과 Solution 사이 빈 줄.
 * - 다음에 시도: 입력 배열을 건드리지 않고 dist 배열을 따로 두고 풀기.
 */
public class D22_GameMapShortestPath {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 게임 맵 최단거리",
                input -> solution.solution((int[][]) input[0]),
                new TestCase<>(new Object[]{new int[][]{
                        {1, 0, 1, 1, 1},
                        {1, 0, 1, 0, 1},
                        {1, 0, 1, 1, 1},
                        {1, 1, 1, 0, 1},
                        {0, 0, 0, 0, 1}}}, 11),
                new TestCase<>(new Object[]{new int[][]{
                        {1, 0, 1, 1, 1},
                        {1, 0, 1, 0, 1},
                        {1, 0, 1, 1, 1},
                        {1, 1, 1, 0, 0},
                        {0, 0, 0, 0, 1}}}, -1)
        );
    }
    // 지도 map 에 아직 도달불가능: -1, 0: 벽, 1 ~ : 도달 가능한 최소 숫자
    static private class Solution {

        static final int[] dx = {-1, 1, 0, 0};
        static final int[] dy = {0, 0, -1, 1};

        // bfs 를 큐로 구현
        public int solution(int[][] maps) {
            // maps 에서 1인 애들을 -1 로 변경
            for (int i = 0; i < maps.length; i++) {
                for (int j = 0; j < maps[0].length; j++) {
                    if (maps[i][j] == 1) maps[i][j] = -1;
                }
            }

            // bfs 를 위한 큐
            Deque<int[]> queue = new ArrayDeque<>();
            queue.offer(new int[]{0, 0});
            maps[0][0] = 1;

            while (!queue.isEmpty()) {
                int[] point = queue.poll();
                assert point != null;

                for (int k = 0; k < 4; k++) {
                    int x = point[1] + dx[k];
                    int y = point[0] + dy[k];

                    if (x >= 0 && x < maps[0].length && y >= 0 && y < maps.length && maps[y][x] == -1) {
                        maps[y][x] = maps[point[0]][point[1]] + 1;
                        queue.offer(new int[]{y, x});
                    }
                }
            }

            return maps[maps.length - 1][maps[0].length - 1];
        }
    }
}
