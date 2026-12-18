package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - [PCCP 기출문제] 1번 / 붕대 감기]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/250137
 * <p>
 * 키워드: simulation
 * <p>
 * 풀이 평가 (2026-12-18)
 * - 총평: 예시 4개 통과. 공격 사이 구간을 한 번에 계산한 효율적인 풀이. 15분.
 * - 복잡도: 시간 O(A) / 공간 O(1) (A = 공격 횟수)
 * - 개선: banding -> heal 로 이름 변경, Math.max(-1, ..) 는 생략 가능.
 * - 다음에 시도: 클래스 없이 지역 변수와 반복문만으로 10분 안에 작성.
 */
public class D18_Bandage {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 1번 / 붕대 감기",
                input -> solution.solution((int[]) input[0], (int) input[1], (int[][]) input[2]),
                new TestCase<>(new Object[]{new int[]{5, 1, 5}, 30, new int[][]{{2, 10}, {9, 15}, {10, 5}, {11, 5}}}, 5),
                new TestCase<>(new Object[]{new int[]{3, 2, 7}, 20, new int[][]{{1, 15}, {5, 16}, {8, 6}}}, -1),
                new TestCase<>(new Object[]{new int[]{4, 2, 7}, 20, new int[][]{{1, 15}, {5, 16}, {8, 6}}}, -1),
                new TestCase<>(new Object[]{new int[]{1, 1, 1}, 5, new int[][]{{1, 2}, {3, 2}}}, 3)
        );
    }

    static private class Solution {
        private static class Bandage {
            final int t; // 시전 시간
            final int x; // 초당 회복량
            final int y; // 추가 회복량
            final int maxHealth;
            int health;
            int currentTime;

            Bandage(int t, int x, int y, int health) {
                this.t = t;
                this.x = x;
                this.y = y;
                this.maxHealth = health;
                this.health = health;
                this.currentTime = 0;
            }

            public void attack(int time, int damage) {
                // time - currentTime 동안 체력 회복
                banding(time - currentTime - 1);
                this.health = Math.max(-1, this.health - damage);
                this.currentTime = time;
            }

            // t 초동안 밴드 묶음
            private void banding(int time) {
                // t s => 1y + ts
                this.health = Math.min(maxHealth, this.health + (time / t) * y + time * x);
            }
        }

        public int solution(int[] bandage, int health, int[][] attacks) {
            Bandage band = new Bandage(bandage[0], bandage[1], bandage[2], health);

            for (int[] attack: attacks) {
                band.attack(attack[0], attack[1]);
                if (band.health <= 0) break;
            }

            return band.health <= 0 ? -1 : band.health;
        }
    }
}
