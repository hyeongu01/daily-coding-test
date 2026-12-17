package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - [PCCP 기출문제] 2번 / 석유 시추]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/250136
 */
public class D00_OilDrilling {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 2번 / 석유 시추",
                input -> solution.solution((int[][]) input[0]),
                new TestCase<>(new Object[]{new int[][]{{0, 0, 0, 1, 1, 1, 0, 0}, {0, 0, 0, 0, 1, 1, 0, 0}, {1, 1, 0, 0, 0, 1, 1, 0}, {1, 1, 1, 0, 0, 0, 0, 0}, {1, 1, 1, 0, 0, 0, 1, 1}}}, 9),
                new TestCase<>(new Object[]{new int[][]{{1, 0, 1, 0, 1, 1}, {1, 0, 1, 0, 0, 0}, {1, 0, 1, 0, 0, 1}, {1, 0, 0, 1, 0, 0}, {1, 0, 0, 1, 0, 1}, {1, 0, 0, 0, 0, 0}, {1, 1, 1, 1, 1, 1}}}, 16)
        );
    }

    static private class Solution {
        public int solution(int[][] land) {
            return 0;
        }
    }
}
