package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - [PCCP 기출문제] 1번 / 붕대 감기]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/250137
 */
public class D00_Bandage {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 1번 / 붕대 감기",
                input -> solution.solution((int[]) input[0], (int) input[1], (int[][]) input[2]),
                new TestCase<>(new Object[]{new int[]{5, 1, 5}, 30, new int[][]{{2, 10}, {9, 15}, {10, 5}, {11, 5}}}, 5),
                new TestCase<>(new Object[]{new int[]{3, 2, 7}, 20, new int[][]{{1, 15}, {5, 16}, {8, 6}}}, -1),
                new TestCase<>(new Object[]{new int[]{4, 2, 7}, 20, new int[][]{{1, 15}, {5, 16}, {8, 6}}}, -1),
                new TestCase<>(new Object[]{new int[]{1, 1, 1}, 5, new int[][]{{1, 2}, {3, 2}}}, 3)
        );
    }

    static private class Solution {
        public int solution(int[] bandage, int health, int[][] attacks) {
            return 0;
        }
    }
}
