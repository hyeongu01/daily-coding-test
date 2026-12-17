package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 게임 맵 최단거리]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/1844
 */
public class D00_GameMapShortestPath {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 게임 맵 최단거리",
                input -> solution.solution((int[][]) input[0]),
                new TestCase<>(new Object[]{new int[][]{{1, 0, 1, 1, 1}, {1, 0, 1, 0, 1}, {1, 0, 1, 1, 1}, {1, 1, 1, 0, 1}, {0, 0, 0, 0, 1}}}, 11),
                new TestCase<>(new Object[]{new int[][]{{1, 0, 1, 1, 1}, {1, 0, 1, 0, 1}, {1, 0, 1, 1, 1}, {1, 1, 1, 0, 0}, {0, 0, 0, 0, 1}}}, -1)
        );
    }

    static private class Solution {
        public int solution(int[][] maps) {
            return 0;
        }
    }
}
