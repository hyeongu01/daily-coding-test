package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.*;

/**
 * [프로그래머스 - 완주하지 못한 선수]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/42576
 * <p>
 * 키워드: hash-map, sorting
 * <p>
 * 풀이 평가 (2026-12-29)
 * - 총평: 예제 3개 통과, 약 9분(추정). 이름별 인원수를 세어 동명이인까지
 *   정확히 처리한 풀이.
 * - 복잡도: 시간 평균 O(N) / 공간 O(N)
 * - 개선 반영: 개수 세기를 merge 로, 마지막 줄을 iterator().next() 로 변경
 * - 개선: runner 는 counts 처럼 담는 값을 드러내는 이름으로.
 */
public class D29_UnfinishedRunner {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 완주하지 못한 선수",
                input -> solution.solution((String[]) input[0], (String[]) input[1]),
                new TestCase<>(new Object[]{
                        new String[]{"leo", "kiki", "eden"},
                        new String[]{"eden", "kiki"}}, "leo"),
                new TestCase<>(new Object[]{
                        new String[]{"marina", "josipa", "nikola", "vinko", "filipa"},
                        new String[]{"josipa", "filipa", "marina", "nikola"}}, "vinko"),
                new TestCase<>(new Object[]{
                        new String[]{"mislav", "stanko", "mislav", "ana"},
                        new String[]{"stanko", "ana", "mislav"}}, "mislav")
        );
    }

    static private class Solution {

        public String solution(String[] participant, String[] completion) {
            Map<String, Integer> runner = new HashMap<>();

            for (String p: participant) {
                runner.merge(p, 1, Integer::sum);
            }
            for (String c: completion) {
                int count = runner.get(c);
                if (count == 1) {
                    runner.remove(c);
                } else {
                    runner.put(c, count - 1);
                }
            }
            return runner.keySet().iterator().next();
        }
    }
}
