package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - [PCCP 기출문제] 3번 / 충돌위험 찾기]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/340211
 */
public class D00_CollisionRisk {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 3번 / 충돌위험 찾기",
                input -> solution.solution((int[][]) input[0], (int[][]) input[1]),
                new TestCase<>(new Object[]{new int[][]{{3, 2}, {6, 4}, {4, 7}, {1, 4}}, new int[][]{{4, 2}, {1, 3}, {2, 4}}}, 1),
                new TestCase<>(new Object[]{new int[][]{{3, 2}, {6, 4}, {4, 7}, {1, 4}}, new int[][]{{4, 2}, {1, 3}, {4, 2}, {4, 3}}}, 9),
                new TestCase<>(new Object[]{new int[][]{{2, 2}, {2, 3}, {2, 7}, {6, 6}, {5, 2}}, new int[][]{{2, 3, 4, 5}, {1, 3, 4, 5}}}, 0)
        );
    }

    static private class Solution {
        public int solution(int[][] points, int[][] routes) {
            return 0;
        }
    }
}
