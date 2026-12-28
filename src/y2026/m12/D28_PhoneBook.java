package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.*;

/**
 * [프로그래머스 - 전화번호 목록]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/42577
 * <p>
 * 키워드: hash-set, string, sorting
 * <p>
 * 풀이 평가 (2026-12-28)
 * - 총평: 예제 3개 통과, 약 21분(추정). 존재하는 길이만 골라 접두어를
 *   HashSet 에서 찾는 방식으로 시간 제한 안에 드는 좋은 풀이.
 * - 복잡도: 시간 O(N*D*L) (D=서로 다른 길이 수 <= 20, L <= 20)
 *   / 공간 O(N)
 * - 개선: 두 if 의 길이 조건을 phone.length() > length 하나로 합침.
 *   set, lengthSet 은 numbers, lengths 처럼 담는 값을 드러내기.
 * - 다음에 시도: 정렬한 뒤 어떤 번호끼리만 비교하면 되는지 따져 보기.
 */
public class D28_PhoneBook {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 전화번호 목록",
                input -> solution.solution((String[]) input[0]),
                new TestCase<>(new Object[]{new String[]{"119", "97674223", "1195524421"}}, false),
                new TestCase<>(new Object[]{new String[]{"123", "456", "789"}}, true),
                new TestCase<>(new Object[]{new String[]{"12", "123", "1235", "567", "88"}}, false)
        );
    }

    static private class Solution {

        public boolean solution(String[] phone_book) {
            Set<Integer> lengthSet = new HashSet<>();
            Set<String> set = new HashSet<>();
            for (String phone: phone_book) {
                lengthSet.add(phone.length());
                set.add(phone);
            }

            for (int length: lengthSet) {
                for (String phone: phone_book) {
                    if (phone.length() >= length) {
                        String key = phone.substring(0, length);
                        if (set.contains(key) && phone.length() > length) return false;
                    }
                }
            }
            return true;
        }
    }
}
