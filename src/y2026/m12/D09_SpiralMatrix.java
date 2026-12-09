package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.ArrayList;
import java.util.List;

/**
 * https://leetcode.com/problems/spiral-matrix
 * <p>
 * 키워드: matrix, simulation (경계 4개를 좁혀 가는 레이어 순회)
 * <p>
 * 풀이 평가 (2026-12-09)
 * - 총평: 예시 통과, 한 행/한 열/종료 시점도 추적상 정상.
 * - 복잡도: 시간 O(M*N) / 공간 O(1) (결과 리스트 제외)
 * - 개선: 삼항 연산 대신 dx/dy 배열이나 4방향 for 문으로 단순화.
 * - 다음에 시도: 방향 배열 + visited(또는 경계 축소) 방식으로 재작성.
 */
public class D09_SpiralMatrix {

    public static void main(String[] args) {
        D09_SpiralMatrix solution = new D09_SpiralMatrix();

        TestRunner.run("Spiral Matrix",
                solution::spiralOrder,
                new TestCase<>(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                        List.of(1, 2, 3, 6, 9, 8, 7, 4, 5)),
                new TestCase<>(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}},
                        List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7))
        );
    }

    /**
     * flag 로 방향 판단.
     * flag: 0: x ++, y, 루프 종료 시 yStart ++, y ++;
     * flag: 1: x, y++, 루프 종료 시 xEnd --, x--;
     * flag: 2: x--, y, 루프 종료 시 yEnd --, y--;
     * flag: 3: x, y--, 루프 종료 시 xStart ++, x++;
     * @param matrix
     * @return
     */
    public List<Integer> spiralOrder(int[][] matrix) {
        int xStart = 0; int yStart = 0;
        int xEnd = matrix[0].length - 1; int yEnd = matrix.length - 1;

        int x = 0; int y = 0;
        int flag = 0; // 0: >, 1: v, 2: <, 3: ㅅ

        List<Integer> result = new ArrayList<>();
        while (
            (xStart <= x && xEnd >= x) && (yStart <= y && yEnd >= y)
        ) {
            while (true) {
                result.add(matrix[y][x]);
                if (flag == 0 && x == xEnd) break;
                if (flag == 1 && y == yEnd) break;
                if (flag == 2 && x == xStart) break;
                if (flag == 3 && y == yStart) break;

                x += flag == 0 ? 1 : flag == 2 ? -1 : 0;
                y += flag == 1 ? 1 : flag == 3 ? -1 : 0;
            }
            xStart += flag == 3 ? 1 : 0;
            xEnd -= flag == 1 ? 1 : 0;
            yStart += flag == 0 ? 1 : 0;
            yEnd -= flag == 2 ? 1 : 0;

            x += flag == 1 ? -1 : flag == 3 ? 1 : 0;
            y += flag == 0 ? 1 : flag == 2 ? -1 : 0;

            flag = (flag + 1) % 4;
        }
        return result;
    }
}
