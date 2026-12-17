package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 입국심사]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/43238
 */
public class D00_Immigration {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 입국심사",
                input -> solution.solution((int) input[0], (int[]) input[1]),
                new TestCase<>(new Object[]{6, new int[]{7, 10}}, 28L)
        );
    }

    static private class Solution {
        public long solution(int n, int[] times) {
            return 0;
        }
    }
}
