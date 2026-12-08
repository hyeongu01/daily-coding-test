package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * [프로그래머스 - 더 맵게]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/42626
 * <p>
 * 키워드: 힙(우선순위 큐)
 * <p>
 * 풀이 평가 (2026-12-08)
 * - 총평: 최소 힙 선택이 정확함. long 으로 바꿔 int 오버플로까지 해결.
 *   (예시 통과, 1,000,000 이 128개 & K = 1,000,000,000 → 127 확인)
 * - 복잡도: 시간 O(N log N) / 공간 O(N)
 * - 개선: 변수 min 없이 pq.peek() 로 조건을 써도 됨 (선택 사항).
 * - 다음에 시도: 힙 없이 정렬 배열 + 일반 큐 하나로 풀기.
 */
public class D08_Spicier {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 더 맵게",
                input -> solution.solution((int[]) input[0], (int) input[1]),
                new TestCase<>(new Object[]{new int[]{1, 2, 3, 9, 10, 12}, 7}, 2)
        );
    }

    // 피드백 반영 -> PriorityQueue<Integer> 을 PriorityQueue<Long> 으로 변경함
    static private class Solution {
        public int solution(int[] scoville, int K) {
            PriorityQueue<Long> pq = new PriorityQueue<>(
                    Arrays.stream(scoville)
                            .asLongStream()
                            .boxed()
                            .toList()
            );

            Long min = pq.peek();
            if (min == null) return -1;

            int result = 0;
            while (min < K) {
                Long a = pq.poll(); // 가장 맵지 않은 값
                Long b = pq.poll(); // 두 번째로 맵지 않은 값
                if (a == null || b == null) {
                    result = -1;
                    break;
                }
                long mixed = a + b * 2;
                result ++;
                pq.add(mixed);

                // 최소값 갱신
                min = pq.peek();
            }
            return result;
        }
    }
}
