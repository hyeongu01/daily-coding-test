package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 정수 삼각형]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/43105
 */
public class D30_IntegerTriangle {

    // TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 정수 삼각형", solution::solution,
                new TestCase<>(new int[][]{{7}, {3, 8}, {8, 1, 0}, {2, 7, 4, 4}, {4, 5, 2, 6, 5}}, 30)
        );
    }

    static private class Solution {

        public int solution(int[][] triangle) {
            return 0;
        }
    }
}
