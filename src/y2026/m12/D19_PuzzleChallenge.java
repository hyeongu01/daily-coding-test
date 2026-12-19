package y2026.m12;

import utils.TestCase;
import utils.TestRunner;
import java.util.Arrays;

/**
 * [프로그래머스 - [PCCP 기출문제] 2번 / 퍼즐 게임 챌린지]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/340212
 * <p>
 * 키워드: binary-search(파라메트릭 서치), 실제 풀이는 기울기 누적 스윕
 * <p>
 * 풀이 평가 (2026-12-19)
 * - 총평: 통과. 숙련도 1의 총시간에서 시작해 숙련도를 1씩 올리며
 *   감소량(기울기)만 빼는 스윕 풀이. 의도된 이분탐색과 다른 독창적 접근.
 * - 복잡도: 시간 O(N log N + maxDiff) / 공간 O(N) — 정렬 + 숙련도 스윕
 * - 개선: (diffs[i]-1)*dt 가 int 곱셈이라 최대 약 20억으로 한계에 걸림,
 *   (long) 캐스팅 권장. 정렬 대신 slope[diff] 버킷 배열이면 O(N+maxDiff)
 * - 재풀이(Solution2, 30분): 정렬 대신 ddt[diff] 버킷 배열로 바꿔
 *   O(N + maxDiff), long 캐스팅도 반영. 예시 4개 통과.
 * - 재풀이(Solution3): 판정 함수 getTime + 1~maxDiff 이분탐색으로
 *   정석 풀이 완성. O(N log maxDiff), long 처리도 정확. 예시 4개 통과.
 *   minLevel 은 Math.min 없이 mid 대입으로 충분(오른쪽 끝이 계속 줄어듦)
 * - 다음에 시도: 같은 틀로 입국심사 풀어 보기
 */
public class D19_PuzzleChallenge {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 2번 / 퍼즐 게임 챌린지",
                input -> solution.solution((int[]) input[0], (int[]) input[1], (long) input[2]),
                new TestCase<>(new Object[]{new int[]{1, 5, 3}, new int[]{2, 4, 7}, 30L}, 3),
                new TestCase<>(new Object[]{new int[]{1, 4, 4, 2}, new int[]{6, 3, 8, 2}, 59L}, 2),
                new TestCase<>(new Object[]{new int[]{1, 328, 467, 209, 54}, new int[]{2, 7, 1, 4, 3}, 1723L}, 294),
                new TestCase<>(new Object[]{new int[]{1, 99999, 100000, 99995}, new int[]{9999, 9001, 9999, 9001}, 3456789012L}, 39354)
        );

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 2번 / 퍼즐 게임 챌린지",
                input -> new Solution2().solution((int[]) input[0], (int[]) input[1], (long) input[2]),
                new TestCase<>(new Object[]{new int[]{1, 5, 3}, new int[]{2, 4, 7}, 30L}, 3),
                new TestCase<>(new Object[]{new int[]{1, 4, 4, 2}, new int[]{6, 3, 8, 2}, 59L}, 2),
                new TestCase<>(new Object[]{new int[]{1, 328, 467, 209, 54}, new int[]{2, 7, 1, 4, 3}, 1723L}, 294),
                new TestCase<>(new Object[]{new int[]{1, 99999, 100000, 99995}, new int[]{9999, 9001, 9999, 9001}, 3456789012L}, 39354)
        );

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 2번 / 퍼즐 게임 챌린지",
                input -> new Solution3().solution((int[]) input[0], (int[]) input[1], (long) input[2]),
                new TestCase<>(new Object[]{new int[]{1, 5, 3}, new int[]{2, 4, 7}, 30L}, 3),
                new TestCase<>(new Object[]{new int[]{1, 4, 4, 2}, new int[]{6, 3, 8, 2}, 59L}, 2),
                new TestCase<>(new Object[]{new int[]{1, 328, 467, 209, 54}, new int[]{2, 7, 1, 4, 3}, 1723L}, 294),
                new TestCase<>(new Object[]{new int[]{1, 99999, 100000, 99995}, new int[]{9999, 9001, 9999, 9001}, 3456789012L}, 39354)
        );
    }

    static private class Solution {
        public int solution(int[] diffs, int[] times, long limit) {
            int n = diffs.length;
            int[][] diffAndDt = new int[n][2];
            diffAndDt[0][0] = 1; diffAndDt[0][1] = 0; // level 1 의 기울기는 항상 0
            long currentT = times[0];
            long currentDt = 0; // diffs[i] > level 인 기울기 총합

            for (int i = 1; i < n; i++) {
                int dt = times[i - 1] + times[i];
                // currentT 증가
                currentT += (long) (diffs[i] - 1) * dt + times[i];

                // diffAndDt 연산
                diffAndDt[i][0] = diffs[i];
                diffAndDt[i][1] = dt;
                currentDt += dt;
            }
            Arrays.sort(diffAndDt, (a, b) -> a[0] - b[0]);

            int currentPoint = 0;
            int level = 1;
            if (currentT <= limit) return level;

            for (level = 2; level < Integer.MAX_VALUE; level++) {
                // dt 갱신
                while (currentPoint < n && diffAndDt[currentPoint][0] < level) {
                    currentDt -= diffAndDt[currentPoint++][1];
                }
                currentT -= currentDt;
                if (currentT <= limit) break;
            }
            return level;
        }
    }

    /**
     1 ~ max(diffs)

     [1, 5, 3], [2, 4, 7]

     t = 2 + [6 * 4 + 4] + [11 * 2 + 7] = 2 + 28 + 29 = 59
     dt = 6 + 11 = 17
     ddt = [0, 0, 0, 11, 0, 6]

     level = 2
     dt = 17
     t = 59 - 17 = 42

     level = 3
     dt = 17
     t = 25

     level = 4
     dt = 17 - 11 = 6
     t = 25 - 6 = 19
     */
    static private class Solution2 {
        public int solution(int[] diffs, int[] times, long limit) {
            int n = diffs.length;

            // maxDiff 탐색
            int maxDiff = diffs[0];
            for (int diff: diffs) {
                maxDiff = Math.max(diff, maxDiff);
            }

            // level == 1 인 경우
            long dt = 0; // 변경
            long t = times[0]; // 소요 시간
            long[] ddt = new long[maxDiff + 1];

            for (int i = 1; i < n; i++) {
                int currentDt = times[i - 1] + times[i];
                t += (long) (diffs[i] - 1) * currentDt + times[i];
                dt += currentDt;
                ddt[diffs[i]] += currentDt;
            }
            if (t <= limit) return 1;
            dt -= ddt[1];

            // level 올려감
            int level = 2;
            for (; level <= maxDiff; level++) {
                t -= dt;
                dt -= ddt[level];
                if (t <= limit) break;
            }
            return level;
        }
    }

    // 이분탐색으로 풀이
    private static class Solution3 {
        public int solution(int[] diffs, int[] times, long limit) {
            int maxDiff = 0;
            for (int diff: diffs) {
                maxDiff = Math.max(maxDiff, diff);
            }

            int left = 1;
            int right = maxDiff;
            int minLevel = maxDiff;

            while (left <= right) {
                int mid = (left + right) / 2;
                long t = getTime(diffs, times, mid);
                if (t <= limit) {
                    minLevel = Math.min(minLevel, mid);
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            return minLevel;
        }

        // level 일 떄 걸리는 시간 반환
        private long getTime(int[] diffs, int[] times, int level) {
            long t = times[0];

            for (int i = 1; i < diffs.length; i++) {
                t += Math.max(0L, (long) (diffs[i] - level)) * (times[i - 1] + times[i]) + times[i];
            }
            return t;
        }
    }


}
