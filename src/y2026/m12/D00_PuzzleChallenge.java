package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - [PCCP 기출문제] 2번 / 퍼즐 게임 챌린지]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/340212
 */
public class D00_PuzzleChallenge {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 2번 / 퍼즐 게임 챌린지",
                input -> solution.solution((int[]) input[0], (int[]) input[1], (long) input[2]),
                new TestCase<>(new Object[]{new int[]{1, 5, 3}, new int[]{2, 4, 7}, 30L}, 3),
                new TestCase<>(new Object[]{new int[]{1, 4, 4, 2}, new int[]{6, 3, 8, 2}, 59L}, 2),
                new TestCase<>(new Object[]{new int[]{1, 328, 467, 209, 54}, new int[]{2, 7, 1, 4, 3}, 1723L}, 294),
                new TestCase<>(new Object[]{new int[]{1, 99999, 100000, 99995}, new int[]{9999, 9001, 9999, 9001}, 3456789012L}, 39354)
        );
    }

    static private class Solution {
        public int solution(int[] diffs, int[] times, long limit) {
            return 0;
        }
    }
}
