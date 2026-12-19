package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.Set;
import java.util.HashSet;
import java.util.Objects;

/**
 * [프로그래머스 - [PCCP 기출문제] 3번 / 충돌위험 찾기]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/340211
 * <p>
 * 키워드: simulation, hash-map
 * <p>
 * 풀이 평가 (2026-12-19)
 * - 총평: 통과(50분). (시각, 좌표)를 키로 한 HashSet 두 개로 처음 본 칸과
 *   충돌 칸을 나눠, 3대 이상 겹쳐도 한 번만 세는 조건을 깔끔히 처리.
 * - 복잡도: 시간 O(R × L × 200) / 공간 같음 — 최악 약 200만 개 Pos 저장
 * - 개선: 같은 contains/add 블록이 3번 반복 → 메서드로 분리.
 *   Pos 를 Set 에 넣은 뒤 필드를 바꾸면 깨지는 구조라 불변 객체가 안전.
 *   Objects.hash 는 박싱 비용, t*10201 + y*101 + x 같은 정수 키도 가능
 * - 재풀이(Solution2): 정수 키 t*10201 + y*101 + x 로 Pos 클래스 제거,
 *   예시 3개 통과. 남은 것: contains/add 3회 반복 →
 *   if (!posSet.add(key)) impactSet.add(key) 한 줄 또는 메서드로
 */
public class D19_CollisionRisk {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 3번 / 충돌위험 찾기",
                input -> solution.solution((int[][]) input[0], (int[][]) input[1]),
                new TestCase<>(new Object[]{new int[][]{{3, 2}, {6, 4}, {4, 7}, {1, 4}}, new int[][]{{4, 2}, {1, 3}, {2, 4}}}, 1),
                new TestCase<>(new Object[]{new int[][]{{3, 2}, {6, 4}, {4, 7}, {1, 4}}, new int[][]{{4, 2}, {1, 3}, {4, 2}, {4, 3}}}, 9),
                new TestCase<>(new Object[]{new int[][]{{2, 2}, {2, 3}, {2, 7}, {6, 6}, {5, 2}}, new int[][]{{2, 3, 4, 5}, {1, 3, 4, 5}}}, 0)
        );
        TestRunner.run("[프로그래머스] [PCCP 기출문제] 3번 / 충돌위험 찾기",
                input -> new Solution2().solution((int[][]) input[0], (int[][]) input[1]),
                new TestCase<>(new Object[]{new int[][]{{3, 2}, {6, 4}, {4, 7}, {1, 4}}, new int[][]{{4, 2}, {1, 3}, {2, 4}}}, 1),
                new TestCase<>(new Object[]{new int[][]{{3, 2}, {6, 4}, {4, 7}, {1, 4}}, new int[][]{{4, 2}, {1, 3}, {4, 2}, {4, 3}}}, 9),
                new TestCase<>(new Object[]{new int[][]{{2, 2}, {2, 3}, {2, 7}, {6, 6}, {5, 2}}, new int[][]{{2, 3, 4, 5}, {1, 3, 4, 5}}}, 0)
        );
    }

    static private class Solution {

        private static class Pos {
            int t;
            int y;
            int x;

            Pos(int t, int y, int x) {
                this.t = t;
                this.y = y;
                this.x = x;
            }

            @Override
            public boolean equals(Object o) {
                if (o == this) return true;
                if (!(o instanceof Pos)) return false;
                Pos pos = (Pos) o;
                return pos.x == x && pos.y == y && pos.t == t;
            }

            @Override
            public int hashCode() {
                return Objects.hash(t, y, x);
            }
        }

        public int solution(int[][] points, int[][] routes) {
            Set<Pos> posSet = new HashSet<>(); // t, y, x 을 키로 가짐
            Set<Pos> impactSet = new HashSet<>(); // t, y, x 을 키로 가짐

            for (int i = 0; i < routes.length; i++) {
                Pos pos = new Pos(1, points[routes[i][0] - 1][0], points[routes[i][0] - 1][1]);

                if (posSet.contains(pos)) {
                    impactSet.add(pos);
                } else {
                    posSet.add(pos);
                }
                pos = new Pos(pos.t + 1, pos.y, pos.x);
                // routes 대로 이동
                for (int j = 1; j < routes[i].length; j++) {
                    int destIdx = routes[i][j] - 1;
                    int destY = points[destIdx][0];
                    int destX = points[destIdx][1];

                    // y 차이만큼 이동
                    while (pos.y != destY) {
                        pos.y += pos.y < destY ? 1 : -1;

                        if (posSet.contains(pos)) {
                            impactSet.add(pos);
                        } else {
                            posSet.add(pos);
                        }
                        pos = new Pos(pos.t + 1, pos.y, pos.x);
                    }

                    // x 차이만큼 이동
                    while (pos.x != destX) {
                        pos.x += pos.x < destX ? 1 : -1;
                        if (posSet.contains(pos)) {
                            impactSet.add(pos);
                        } else {
                            posSet.add(pos);
                        }
                        pos = new Pos(pos.t + 1, pos.y, pos.x);
                    }
                }
            }

            return impactSet.size();
        }
    }

    private static class Solution2 {

        public int solution(int[][] points, int[][] routes) {
            Set<Integer> posSet = new HashSet<>(); // t, y, x 을 키로 가짐
            Set<Integer> impactSet = new HashSet<>(); // t, y, x 을 키로 가짐

            for (int i = 0; i < routes.length; i++) {
                int t = 1;
                int x = points[routes[i][0] - 1][1];
                int y = points[routes[i][0] - 1][0];

                Integer key = toHash(t, y, x);
                if (posSet.contains(key)) {
                    impactSet.add(key);
                } else {
                    posSet.add(key);
                }
                t ++;
                // routes 대로 이동
                for (int j = 1; j < routes[i].length; j++) {
                    int destIdx = routes[i][j] - 1;
                    int destY = points[destIdx][0];
                    int destX = points[destIdx][1];

                    // y 차이만큼 이동
                    while (y != destY) {
                        y += y < destY ? 1 : -1;

                        key = toHash(t, y, x);
                        if (posSet.contains(key)) {
                            impactSet.add(key);
                        } else {
                            posSet.add(key);
                        }
                        t++;
                    }

                    // x 차이만큼 이동
                    while (x != destX) {
                        x += x < destX ? 1 : -1;
                        key = toHash(t, y, x);
                        if (posSet.contains(key)) {
                            impactSet.add(key);
                        } else {
                            posSet.add(key);
                        }
                        t++;
                    }
                }
            }
            return impactSet.size();
        }

        // x, y 는 1 ~ 100
        private Integer toHash(int t, int y, int x) {
            return t * 10_201 + y * 101 + x;
        }
    }
}
