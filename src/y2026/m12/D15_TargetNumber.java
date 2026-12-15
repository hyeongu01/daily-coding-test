package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 타겟 넘버]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/43165
 * <p>
 * 키워드: 완전탐색, 비트마스크 (대표 접근: DFS)
 * <p>
 * 풀이 평가 (2026-12-15, 약 20분)
 * - 총평: 비트마스크 풀이 후 DFS 두 가지로 다시 풀어 모두 예시 통과.
 *   마지막 DFS 는 개수를 반환값으로 모으고 시작 호출도 한 번.
 * - 복잡도: 비트마스크 시간 O(N * 2^N) / DFS2 시간 O(2^N), 공간 O(N)
 * - 개선: DFS2 종료 조건을 index == numbers.length 로 바꿈 (반영 완료).
 *   남은 것은 주석 처리한 옛 코드 지우기.
 * - 다음에 시도: 고르고 되돌리는 재귀(순열, 조합)로 넘어가기.
 */
public class D15_TargetNumber {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 타겟 넘버",
                input -> solution.solution((int[]) input[0], (int) input[1]),
                new TestCase<>(new Object[]{new int[]{1, 1, 1, 1, 1}, 3}, 5),
                new TestCase<>(new Object[]{new int[]{4, 1, 2, 1}, 4}, 2)
        );

        SolutionWithDFS solutionWithDFS = new SolutionWithDFS();

        TestRunner.run("[프로그래머스] 타겟 넘버",
                input -> solutionWithDFS.solution((int[]) input[0], (int) input[1]),
                new TestCase<>(new Object[]{new int[]{1, 1, 1, 1, 1}, 3}, 5),
                new TestCase<>(new Object[]{new int[]{4, 1, 2, 1}, 4}, 2)
        );

        SolutionWithDFS2 solutionWithDFS2 = new SolutionWithDFS2();

        TestRunner.run("[프로그래머스] 타겟 넘버",
                input -> solutionWithDFS2.solution((int[]) input[0], (int) input[1]),
                new TestCase<>(new Object[]{new int[]{1, 1, 1, 1, 1}, 3}, 5),
                new TestCase<>(new Object[]{new int[]{4, 1, 2, 1}, 4}, 2)
        );
    }

    // ex) 20 개의 부호를 결정
    // ____ ____ ____ ____ ____ 으로 부호 결정 (0: -1, 1: +1)
    // 0 ~ 2^20
    static private class Solution {
        public int solution(int[] numbers, int target) {
//            int MAX_VALUE = (int) (Math.pow(2, numbers.length));
            int total = 1 << numbers.length;
            int answer = 0;

            for (int i = 0; i < total; i++) {
                int sum = 0;
                for (int j = 0; j < numbers.length; j++) {
//                    int mask = (int) (Math.pow(2, j));
//                    int mask = 1 << j;
//                    int sign = (mask & i) >> j;
                    int sign = (i >> j) & 1;
                    sum += (sign == 0 ? -1 : 1) * numbers[j];
                }
                answer += (sum == target) ? 1 : 0;
            }
            return answer;
        }
    }

    // DFS 로 다시풀기
    static private class SolutionWithDFS {

        public int solution(int[] numbers, int target) {
            return dfs(-1, 1, 0, numbers, target) + dfs(-1, -1, 0, numbers, target);
        }

        private int dfs(int index, int sign, int sum, int[] numbers, int target) {
            sum += sign * numbers[++index];
            if (index == numbers.length - 1) {
                return sum == target ? 1 : 0;
            } else {
                return dfs(index, 1, sum, numbers, target) + dfs(index, -1, sum, numbers, target);
            }
        }
    }

    // DFS 로 다시풀기2
    static private class SolutionWithDFS2 {

        public int solution(int[] numbers, int target) {
            return dfs(0, 0, numbers, target);
        }

        private int dfs(int index, int sum, int[] numbers, int target) {
            if(index == numbers.length) {
                return target == sum ? 1 : 0;
            }
            int minusSum = sum - numbers[index];
            int plusSum = sum + numbers[index];
            return dfs(index + 1, minusSum, numbers, target) + dfs(index + 1, plusSum, numbers, target);
        }
    }
}
