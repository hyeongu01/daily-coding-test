package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.*;

/**
 * [프로그래머스 - 가장 큰 수]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/42746
 * <p>
 * 키워드: sorting, string, 커스텀 정렬
 * <p>
 * 풀이 평가 (2026-12-29)
 * - 총평: 예제 2개 통과, 73분. 0~1000 의 모든 두 수 조합과 [0, 0, 0] 도 확인.
 *   처음에는 남은 부분을 다시 비교하는 규칙을 직접 만들어 풀었음.
 * - 복잡도: 시간 O(N log N) (자릿수 <= 4 라 비교는 상수) / 공간 O(N)
 * - 개선 반영: 내림차순 정렬 + String.join 으로 변경, 0 확인은 맨 앞 원소로.
 *   a + b 와 b + a 를 비교하는 improvedCompare 도 작성 (정렬에는 compare 사용)
 */
public class D29_LargestNumber {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 가장 큰 수",
                input -> solution.solution((int[]) input[0]),
                new TestCase<>(new Object[]{new int[]{6, 10, 2}}, "6210"),
                new TestCase<>(new Object[]{new int[]{3, 30, 34, 5, 9}}, "9534330")
        );
    }

    static private class Solution {

        public String solution(int[] numbers) {
            String[] strNums = Arrays.stream(numbers)
                    .mapToObj(String::valueOf)
                    .toArray(String[]::new);

            Arrays.sort(strNums, Solution::compare);
            if (strNums[0].equals("0")) return "0";

            return String.join("", strNums);
        }

        // a 랑 b 비교
        private static int compare(String a, String b) {
            int minLength = Math.min(a.length(), b.length());
            for (int i = 0; i < minLength; i++) {
                int diff = a.charAt(i) - b.charAt(i);
                if (diff != 0) return diff * -1;
            }

            return a.length() == b.length() ? 0
                    : a.length() > b.length() ? compare(a.substring(minLength), b)
                    : compare(a, b.substring(minLength));
        }

        private static int improvedCompare(String a, String b) {
            return (a + b).compareTo(b + a) * -1; // reverseOrder
        }
    }
}
