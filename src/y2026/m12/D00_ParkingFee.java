package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 주차 요금 계산]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/92341
 */
public class D00_ParkingFee {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 주차 요금 계산",
                input -> solution.solution((int[]) input[0], (String[]) input[1]),
                new TestCase<>(new Object[]{new int[]{180, 5000, 10, 600}, new String[]{"05:34 5961 IN", "06:00 0000 IN", "06:34 0000 OUT", "07:59 5961 OUT", "07:59 0148 IN", "18:59 0000 IN", "19:09 0148 OUT", "22:59 5961 IN", "23:00 5961 OUT"}}, new int[]{14600, 34400, 5000}),
                new TestCase<>(new Object[]{new int[]{120, 0, 60, 591}, new String[]{"16:00 3961 IN", "16:00 0202 IN", "18:00 3961 OUT", "18:00 0202 OUT", "23:58 3961 IN"}}, new int[]{0, 591}),
                new TestCase<>(new Object[]{new int[]{1, 461, 1, 10}, new String[]{"00:00 1234 IN"}}, new int[]{14841})
        );
    }

    static private class Solution {
        public int[] solution(int[] fees, String[] records) {
            return new int[0];
        }
    }
}
