package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

/**
 * [LeetCode 316 - Remove Duplicate Letters]
 * <p>
 * https://leetcode.com/problems/remove-duplicate-letters
 * <p>
 * 키워드: greedy, monotonic-stack, string, hash-set
 * <p>
 * 풀이 평가 (2026-12-11)
 * - 총평: 예시 2개 + 추가 엣지 7개 모두 통과. 힌트 2개(남은 개수,
 *   중복 문자 먼저 건너뛰기)를 받아 약 1시간에 해결.
 * - 복잡도: 시간 O(N) / 공간 O(1) (스택·셋 크기는 알파벳 26개 이하)
 * - 개선: continue 뒤 빈 세미콜론 삭제. push 전 if (!set.contains(c))
 *   는 위에서 이미 걸러서 항상 참이라 불필요. countMap 감소를 루프 맨 위 한 곳으로 모으면 깔끔.
 *   Set<Character>/int[128] 대신 boolean[26]/int[26] (c - 'a').
 * - 다음에 시도: 배열 기반으로 다시 짜 보기, Remove K Digits 재도전
 */
public class D11_RemoveDuplicateLetters {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[LeetCode] Remove Duplicate Letters",
                input -> solution.removeDuplicateLetters((String) input[0]),
                new TestCase<>(new Object[]{"bcabc"}, "abc"),
                new TestCase<>(new Object[]{"cbacdcbc"}, "acdb")
        );
    }

    static private class Solution {
        public String removeDuplicateLetters(String s) {
            // 1. 개수 셈
            int[] countMap = new int[128];
            for (char c : s.toCharArray()) {
                countMap[c] += 1;
            }
            // 2. 모노토닉 스택
            Deque<Character> stack = new ArrayDeque<>();
            Set<Character> set = new HashSet<>();
            for (char c : s.toCharArray()) {
                if (set.contains(c)) {
                    countMap[c]--;
                    continue;
                }
                while (!stack.isEmpty() && countMap[stack.peekLast()] > 0 && stack.peekLast() > c) {
                    Character target = stack.pollLast();
                    set.remove(target);
                }
                if (!set.contains(c)) {
                    stack.addLast(c);
                    countMap[c] -= 1;
                    set.add(c);
                }
            }
            StringBuilder sb = new StringBuilder();
            for (char c : stack) {
                sb.append(c);
            }

            return sb.toString();
        }
    }
}
