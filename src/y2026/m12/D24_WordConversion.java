package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * [프로그래머스 - 단어 변환]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/43163
 * <p>
 * 키워드: BFS, graph, string
 * <p>
 * 풀이 평가 (2026-12-24)
 * - 총평: 예제 2개 통과, 20분. 단어를 정점으로 본 BFS 를 정확히 구현했고
 *   target 이 없는 경우와 도달 불가(0)도 처리됨.
 * - 복잡도: 시간 O(N^2 L) (N=단어 수, L=길이) / 공간 O(N)
 * - 개선: isNearBy 는 차이가 2가 되면 바로 false 반환, 이름은
 *   isOneLetterDiff 가 더 분명함.
 * - 재시도: begin 을 words.length 번 자리로 두고 루프를 하나로 합침.
 *   dist 를 한 칸 늘려 예외 처리 없이 거리 0 에서 출발. 2/2 통과.
 */
public class D24_WordConversion {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 단어 변환",
                input -> solution.solution((String) input[0], (String) input[1], (String[]) input[2]),
                new TestCase<>(new Object[]{"hit", "cog",
                        new String[]{"hot", "dot", "dog", "lot", "log", "cog"}}, 4),
                new TestCase<>(new Object[]{"hit", "cog",
                        new String[]{"hot", "dot", "dog", "lot", "log"}}, 0)
        );
    }

    static private class Solution {

        // 최악: 50 * 50 * 10 - 50번 이동, 50개 words, 단어길이: 10 - O(n^2) 도 괜찮을듯!
        public int solution(String begin, String target, String[] words) {
            int targetIdx = -1;
            for (int i = 0; i < words.length; i++) {
                if (target.equals(words[i])) {
                    targetIdx = i;
                    break;
                }
            }
            if (targetIdx == -1) return 0; // words 에 target 이 존재하지 않으면 불가능

            int[] dist = new int[words.length + 1]; // 마지막 요소 (dist[words.legnth]) 는 begin 이 사용할 자리임 0부터 시작.
            Deque<Integer> queue = new ArrayDeque<>();

            queue.offer(words.length); // 최초 시작지점

            while (!queue.isEmpty()) {
                int idx = queue.poll();
                if (idx == targetIdx) break;

                for (int i = 0; i < words.length; i++) {
                    if (dist[i] == 0 && isNearBy((idx == words.length ? begin : words[idx]), words[i])) {
                        dist[i] = dist[idx] + 1;
                        queue.offer(i);
                    }
                }
            }
            return dist[targetIdx];
        }

        // a 와 b 가 알파벳 1개만 다른지, 완전히 같은 경우에도 false 임
        private boolean isNearBy(String a, String b) {
            int diffCount = 0;
            for (int i = 0; i < a.length(); i++) {
                diffCount += a.charAt(i) != b.charAt(i) ? 1 : 0;
            }
            return diffCount == 1;
        }
    }
}
