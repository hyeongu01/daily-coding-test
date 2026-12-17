package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 리코쳇 로봇]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/169199
 */
public class D00_RicochetRobot {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 리코쳇 로봇",
                input -> solution.solution((String[]) input[0]),
                new TestCase<>(new Object[]{new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."}}, 7),
                new TestCase<>(new Object[]{new String[]{".D.R", "....", ".G..", "...D"}}, -1)
        );
    }

    static private class Solution {
        public int solution(String[] board) {
            return 0;
        }
    }
}
