package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.*;

/**
 * [프로그래머스 - 체육복]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/42862
 * <p>
 * 키워드: greedy, array
 * <p>
 * 풀이 평가 (2026-12-29)
 * - 총평: 도난과 여벌을 한 배열에 합산하고, 앞번호부터 빌려주는 풀이로 정답.
 *   n = 2~7 의 모든 입력을 완전탐색 결과와 비교해 전부 일치.
 * - 복잡도: 시간 O(N) / 공간 O(N)
 * - 개선 반영: continue 두 개를 students[i] != 1 조건 하나로 합침
 * - 다음에 시도: 못 입은 학생 기준으로 앞, 뒤 순서로 빌려 오게 뒤집어 풀기
 */
public class D29_GymClothes {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 체육복",
                input -> solution.solution((int) input[0], (int[]) input[1], (int[]) input[2]),
                new TestCase<>(new Object[]{5, new int[]{2, 4}, new int[]{1, 3, 5}}, 5),
                new TestCase<>(new Object[]{5, new int[]{2, 4}, new int[]{3}}, 4),
                new TestCase<>(new Object[]{3, new int[]{3}, new int[]{1}}, 2)
        );
    }

    static private class Solution {

        private static final int[] dx = {-1, 1};

        public int solution(int n, int[] lost, int[] reserve) {
            int[] students = new int[n + 1]; // 1 ~ n - 0: 여벌없음, 1: 여벌 있음, -1: 도난단함
            for (int l: lost) {
                students[l] -= 1;
            }
            for (int r: reserve) {
                students[r] += 1;
            }

            for (int i = 1; i <= n; i++) {
                if (students[i] != 1) continue;
                // 여벌 있는 애들
                for (int k = 0; k < 2; k++) {
                    int x = i + dx[k];
                    if (x > 0 && x <= n && students[x] < 0) {
                        students[x]++;
                        students[i]--;
                        break;
                    }
                }
            }
            return (int) Arrays.stream(students, 1, n + 1).filter(s -> s >= 0).count();
        }
    }
}
