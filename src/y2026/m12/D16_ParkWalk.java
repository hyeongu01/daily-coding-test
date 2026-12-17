package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 공원 산책]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/172928
 * <p>
 * 키워드: simulation, matrix
 * <p>
 * 풀이 평가 (2026-12-16, 약 30분)
 * - 총평: 예시 3/3 통과. 한 칸씩 확인하고 막히면 명령 전체를 취소하는
 *   처리가 정확함. move() 분리도 좋음.
 * - 복잡도: 시간 O(H*W + R*D) / 공간 O(1) (R: 명령 수, D: 이동 거리)
 * - 개선: signI/signJ 는 di/dj 가 뜻에 맞음. if 조건은 뒤집어 바로 return.
 * - 다음에 시도: 방향 문자를 인덱스로 바꾸는 부분을 "EWSN".indexOf 로.
 */
public class D16_ParkWalk {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 공원 산책",
                input -> solution.solution((String[]) input[0], (String[]) input[1]),
                new TestCase<>(new Object[]{new String[]{"SOO", "OOO", "OOO"}, new String[]{"E 2", "S 2", "W 1"}}, new int[]{2, 1}),
                new TestCase<>(new Object[]{new String[]{"SOO", "OXX", "OOO"}, new String[]{"E 2", "S 2", "W 1"}}, new int[]{0, 1}),
                new TestCase<>(new Object[]{new String[]{"OSO", "OOO", "OXO", "OOO"}, new String[]{"E 2", "S 3", "W 1"}}, new int[]{0, 0})
        );
    }

    static private class Solution {

        int[] signI = {0, 0, 1, -1};
        int[] signJ = {1, -1, 0, 0};

        public int[] solution(String[] park, String[] routes) {
            int[] currentPos = new int[2];
            // 시작 위치 찾기
            for (int i = 0; i < park.length; i++) {
                for (int j = 0; j < park[0].length(); j++) {
                    if (park[i].charAt(j) == 'S') currentPos = new int[]{i, j};
                }
            }
            for (String route: routes) {
                String[] sp = route.split(" ");
                char d = sp[0].charAt(0);
                int direction = d == 'E' ? 0 : d == 'W' ? 1 : d == 'S' ? 2 : 3;
                int distance = Integer.parseInt(sp[1]);
                currentPos = move(park, currentPos[0], currentPos[1], direction, distance);
            }

            return currentPos;
        }

        // 명령 수행 후 다음 위치 반환
        // direction - 0: E (j++), 1: W (j--), 2: S (i++), 3 (i--)
        private int[] move(String[] park, int i, int j, int direction, int distance) {
            int height = park.length;
            int width = park[0].length();
            int x = j;
            int y = i;

            for (int k = 0; k < distance; k++) {
                x += signJ[direction];
                y += signI[direction];

                if (x >= 0 && x < width && y >= 0 && y < height && park[y].charAt(x) != 'X') {
                    continue;
                }
                return new int[]{i, j};
            }
            return new int[]{y, x};
        }
    }
}
