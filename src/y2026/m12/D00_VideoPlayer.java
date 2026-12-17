package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - [PCCP 기출문제] 1번 / 동영상 재생기]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/340213
 */
public class D00_VideoPlayer {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 1번 / 동영상 재생기",
                input -> solution.solution((String) input[0], (String) input[1], (String) input[2], (String) input[3], (String[]) input[4]),
                new TestCase<>(new Object[]{"34:33", "13:00", "00:55", "02:55", new String[]{"next", "prev"}}, "13:00"),
                new TestCase<>(new Object[]{"10:55", "00:05", "00:15", "06:55", new String[]{"prev", "next", "next"}}, "06:55"),
                new TestCase<>(new Object[]{"07:22", "04:05", "00:15", "04:07", new String[]{"next"}}, "04:17")
        );
    }

    static private class Solution {
        public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
            return "";
        }
    }
}
