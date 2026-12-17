package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 미로 탈출]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/159993
 */
public class D00_MazeEscape {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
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
            return 0;
        }
    }
}
