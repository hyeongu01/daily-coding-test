package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.HashMap;
import java.util.Map;

/**
 * [프로그래머스 - 보석 쇼핑]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/67258
 * <p>
 * 키워드: 슬라이딩 윈도우, 투 포인터, 해시맵
 * <p>
 * 풀이 평가 (2026-12-14, 약 40분)
 * - 총평: 예시 전부 통과, O(N) 정답. 오른쪽을 늘릴 때마다 왼쪽의 중복을
 *   걷어내는 방식이라 윈도우가 항상 그 right 에서 끝나는 가장 짧은 구간이 됨.
 * - 복잡도: 시간 O(N) (left, right 모두 한 방향으로만 이동) / 공간 O(K)
 * - 개선: countMap 은 종류 수만 쓰므로 HashSet 크기를 int 로 저장.
 *   keySet().size() 대신 size(). right=0 부터 돌리면 첫 원소 특수 처리 제거.
 *   while 의 left < right 조건은 없어도 됨(한 칸짜리 윈도우는 개수가 1).
 * - 다음에 시도: 다 모일 때까지 넓히고 다 모여 있는 동안 줄이며
 *   개수가 0 이 된 키는 지우는 방식. LeetCode 76 Minimum Window Substring.
 */
public class D12_JewelryShopping {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 보석 쇼핑",
                input -> solution.solution((String[]) input[0]),
                new TestCase<>(new Object[]{new String[]{"DIA", "RUBY", "RUBY", "DIA", "DIA", "EMERALD", "SAPPHIRE", "DIA"}}, new int[]{3, 7}),
                new TestCase<>(new Object[]{new String[]{"AA", "AB", "AC", "AA", "AC"}}, new int[]{1, 3}),
                new TestCase<>(new Object[]{new String[]{"XYZ", "XYZ", "XYZ"}}, new int[]{1, 1}),
                new TestCase<>(new Object[]{new String[]{"ZZZ", "YYY", "NNNN", "YYY", "BBB"}}, new int[]{1, 5})
        );
    }

    static private class Solution {
        public int[] solution(String[] gems) {
            // 종류와 개수를 셈
            Map<String, Integer> countMap = new HashMap<>();
            for (String gem: gems) {
                countMap.put(gem, countMap.getOrDefault(gem, 0) + 1);
            }

            // 슬라이딩 윈도우
            int[] answer = new int[]{1, gems.length};
            int minLength = gems.length;
            Map<String, Integer> containMap = new HashMap<>();
            int left = 0;
            int right = 1;
            containMap.put(gems[left], 1);
            if (containMap.keySet().size() == countMap.keySet().size()) {
                answer[1] = 1;
                return answer;
            }
            for (; right < gems.length; right ++) {
                String currentKey = gems[right];
                containMap.put(currentKey, containMap.getOrDefault(currentKey, 0) + 1);

                while (left < right) {
                    // 현재 왼쪽 항목의 개수
                    int leftCount = containMap.get(gems[left]);
                    if (leftCount > 1) {
                        containMap.put(gems[left++], leftCount - 1);
                    } else {
                        break;
                    }
                }
                if (containMap.keySet().size() == countMap.keySet().size() && minLength > right - left + 1) {
                    answer[0] = left + 1;
                    answer[1] = right + 1;
                    minLength = right - left + 1;
                }
            }
            return answer;
        }
    }
}
