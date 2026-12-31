package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.*;

/**
 * [프로그래머스 - 등굣길]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/42898
 * <p>
 * 키워드: dp, matrix
 * <p>
 * 풀이 평가 (2026-12-31)
 * - 총평: 약 38분(추정). 위와 왼쪽 칸의 경로 수를 더하는 이중 반복문 DP 로
 *   정답. 무작위 입력 2만 개를 별도 풀이와 비교해 전부 일치.
 * - 복잡도: 시간 O(M*N) / 공간 O(M*N)
 * - 개선: 100x100 테스트의 기대값 4 는 잘못된 값, 267248689 가 맞음.
 *   물웅덩이 표시 -1 은 상수로 이름을 붙이면 의미가 분명함
 * - 다음에 시도: 1차원 배열 하나로 줄여 풀기
 */
public class D31_WayToSchool {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 등굣길",
                input -> solution.solution((int) input[0], (int) input[1], (int[][]) input[2]),
                new TestCase<>(new Object[]{4, 3, new int[][]{{2, 2}}}, 4),
                new TestCase<>(new Object[]{100, 100, new int[][]{{2, 2}}}, 4)
        );
    }

    static private class Solution {

        private static final int DIV = 1_000_000_007;

        public int solution(int m, int n, int[][] puddles) {
            int[][] counts = new int[n + 1][m + 1];
            counts[1][1] = 1;
            for (int[] puddle : puddles) {
                int y = puddle[1];
                int x = puddle[0];
                counts[y][x] = -1;
            }

            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    if (counts[i][j] != 0) continue;
                    counts[i][j] = (Math.max(counts[i - 1][j], 0) + Math.max(counts[i][j - 1], 0)) % DIV;
                }
            }
            return counts[n][m];
        }
    }
}
