package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * [LeetCode 402 - Remove K Digits]
 * <p>
 * https://leetcode.com/problems/remove-k-digits
 * <p>
 * 키워드: 모노토닉 스택, 그리디, 문자열 (내 접근: 구간 최솟값 그리디 선택 → O(n·k) 시간초과)
 * <p>
 * 풀이 평가 (2026-12-08, 힌트 보고 재풀이)
 * - 총평: 단조 스택으로 O(n) 달성, 예시 3/3 통과. 남은 k 처리, 앞자리 0,
 *   빈 결과까지 모두 정확함. 이전 풀이와 같은 그리디를 숫자당 1번씩만 판단하게 바꿈.
 * - 복잡도: 시간 O(n) (각 숫자 push/pop 최대 1번) / 공간 O(n)
 * - 개선: (반영함) 중복 if 제거, 앞자리 0 조건을 한 줄로 정리.
 *   변수명 queue → stack 도 반영함.
 * - 다음에 시도: Deque<Integer> 대신 StringBuilder 나 char[] 를 스택으로 써서
 *   박싱 없이 풀기.
 */
// TODO(daily-problem): 풀이 완료 후 이 줄을 삭제하세요
public class D08_RemoveKDigits {

    public static void main(String[] args) {
        D08_RemoveKDigits solution = new D08_RemoveKDigits();

        TestRunner.run("Remove K Digits",
                input -> solution.removeKdigits((String) input[0], (int) input[1]),
                new TestCase<>(new Object[]{"1432219", 3}, "1219"),
                new TestCase<>(new Object[]{"10200", 1}, "200"),
                new TestCase<>(new Object[]{"10", 2}, "0")
        );
    }

    //    /**
//     * 앞자리를 최대한 작게 만들어야함.
//     *
//     * currentK = k;
//     * num[0] ~ num[k + 1] 에서 최소값 위치 찾음. 해당 위치 앞의 값을 모두 차지함.
//     * ex) num[2] 가 최소 => 0, 1 을 뻄 -> currentK -= 2;
//     *
//     * k 가 0이 될때까지 진행
//    */
//    public String removeKdigits(String num, int k) {
//        if (num.length() == k) return "0";
//
//        StringBuilder sb = new StringBuilder();
//        int currentK = k;
//        int pointer = 0;
//
//        while (currentK > 0) {
//            // 찾아야할 범위가 num 안에 있는지 확인
//            int range = pointer + currentK; // 총 currentK + 1개 봐야함.
//            if (range >= num.length()) {
//                pointer = num.length();
//                break;
//            }
//            int minValue = num.charAt(pointer) - '0';
//            int minPointer = pointer;
//            for (int i = pointer + 1; i <= range; i++) {
//                int currentN = num.charAt(i) - '0';
//                if (currentN < minValue) {
//                    minValue = currentN;
//                    minPointer = i;
//                }
//            }
//            currentK -= (minPointer - pointer);
//            pointer = minPointer + 1;
//            if (minValue != 0 || !sb.isEmpty()) sb.append(minValue);
//        }
//        for (int i = pointer; i < num.length(); i++) {
//            if (num.charAt(i) != '0' || !sb.isEmpty()) sb.append(num.charAt(i));
//        }
//
//        return sb.isEmpty() ? "0" : sb.toString();
//    }
    public String removeKdigits(String num, int k) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (char c: num.toCharArray()) {
            int n = c - '0';
            while (k > 0 && !stack.isEmpty() && stack.peekLast() > n) {
                stack.pollLast();
                k --;
            }
            if (!stack.isEmpty() || n != 0) stack.addLast(n);
        }
        for (int i = 0; i < k; i++) {
            stack.pollLast();
        }

        StringBuilder sb = new StringBuilder();
        for (int n: stack) {
            sb.append(n);
        }
        return sb.isEmpty() ? "0" : sb.toString();
    }
}
