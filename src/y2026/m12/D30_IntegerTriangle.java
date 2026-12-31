package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 정수 삼각형]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/43105
 * <p>
 * 키워드: DP, 배열
 * <p>
 * 풀이 평가 (2026-12-31)
 * - 총평: 53분, 통과. 첫 BFS 풀이는 시간초과, 이중 반복문 DP 로 해결.
 * - 복잡도: 시간 O(N^2) / 공간 O(N^2) (N = 삼각형 높이)
 * - 개선: 순서가 정해진 격자 누적은 큐 없이 반복문으로. sums -> maxSum 이
 *   의미가 더 분명함.
 * - 다음에 시도: 아래에서 위로 합치기(마지막 최대값 탐색 불필요), 1차원 배열 DP
 */
public class D30_IntegerTriangle {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 정수 삼각형", solution::solution,
                new TestCase<>(new int[][]{{7}, {3, 8}, {8, 1, 0}, {2, 7, 4, 4}, {4, 5, 2, 6, 5}}, 30)
        );
    }

    static private class Solution {

        public int solution(int[][] triangle) {
            int maxDepth = triangle.length;
            int[][] sums = new int[maxDepth][maxDepth];
            sums[0][0] = triangle[0][0];

            for (int i = 0; i < maxDepth - 1; i++) {
                for (int j = 0; j <= i; j++) {
                    sums[i + 1][j] = Math.max(sums[i + 1][j], sums[i][j] + triangle[i + 1][j]);
                    sums[i + 1][j + 1] = Math.max(sums[i + 1][j + 1], sums[i][j] + triangle[i + 1][j + 1]);
                }
            }
            int max = 0;
            for (int sum: sums[maxDepth - 1]) {
                max = Math.max(max, sum);
            }
            return max;
        }
    }
}
