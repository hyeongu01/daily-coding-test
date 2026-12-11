package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * [프로그래머스 - 큰 수 만들기]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/42883
 * <p>
 * 키워드: greedy, monotonic-stack, string
 * <p>
 * 풀이 평가 (2026-12-11)
 * - 총평: 예시 3/3 통과, 10분 풀이. 단조 감소 스택으로 정확하게 풀었고,
 *   다 돌고도 남은 k를 뒤에서 지우는 처리까지 챙겼다.
 * - 복잡도: 시간 O(N) (문자마다 push/pop 최대 1번) / 공간 O(N)
 * - 개선: Deque<Character> 대신 StringBuilder 나 char[]를 스택으로
 *   쓰면 Character 래핑이 없고 마지막 문자열 조립도 필요 없다.
 *   currentK 없이 k를 바로 줄여도 된다.
 * - 다음에 시도: 이 패턴으로 Remove K Digits 재도전 (0으로 시작하는 경우,
 *   결과가 빈 문자열인 경우 처리)
 */
public class D11_MakeBiggestNumber {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 큰 수 만들기",
                input -> solution.solution((String) input[0], (int) input[1]),
                new TestCase<>(new Object[]{"1924", 2}, "94"),
                new TestCase<>(new Object[]{"1231234", 3}, "3234"),
                new TestCase<>(new Object[]{"4177252841", 4}, "775841")
        );
    }

    static private class Solution {
        public String solution(String number, int k) {
            Deque<Character> stack = new ArrayDeque<>(); // 내림차순을 유지하는 스택
            int currentK = k;

            for (char c: number.toCharArray()) {
                while (currentK > 0 && !stack.isEmpty() && stack.peekLast() < c) {
                    currentK --;
                    stack.pollLast();
                }
                stack.addLast(c);
            }
            for (; currentK > 0; currentK --) {
                stack.pollLast();
            }

            StringBuilder sb = new StringBuilder();
            for (Character c: stack) {
                sb.append(c);
            }
            return sb.toString();
        }
    }
}
