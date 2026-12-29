package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 9663 - N-Queen]
 * <p>
 * https://www.acmicpc.net/problem/9663
 * <p>
 * 키워드: 백트래킹, 브루트포스
 * <p>
 * 풀이 평가 (2026-12-29)
 * - 총평: 열마다 퀸을 하나씩 놓는 백트래킹으로 정답. N=1~4, 8, 14 확인.
 * - 복잡도: 탐색 O(N!) 이내, 노드마다 표시·복원 O(N) / 공간 O(N^2)
 * - 개선 반영: 복원을 칠한 줄만 확인하도록 변경 (N=14 약 3.2초 -> 2.0초)
 * - 다음에 시도: 칸을 칠하지 않고 행·대각선 사용 여부 배열로 O(1) 판정
 */
public class D29_NQueen {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 9663] N-Queen", Main::main,
                new TestCase<>("""
                        8
                        """, """
                        92
                        """),
                new TestCase<>("""
                        14
                        """, """
                        365596
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {
        public static void main(String[] args) throws IOException {
            int n = new Scanner(System.in).nextInt();
            int[][] board = new int[n][n];
            System.out.println(dfs(n, board, 1));
        }

        // numQueen 을 재귀적으로 넣음. numQueen 은 1 ~ n
        private static int dfs(int n, int[][] board, int numQueen) {
            if (numQueen > n) return 1;

            int count = 0;
            // 하나를 놓고, 그 이후에 놓지 못하게 되는 칸을 모두 적음
            for (int i = 0; i < n; i++) {
                int j = numQueen - 1;
                if (board[i][j] > 0) continue;
                // 자리 할당
                for (int k = 1; k < n - j; k++) {
                    // 우
                    if (board[i][j + k] == 0) board[i][j + k] = numQueen;
                    // 대각선
                    int yp = i + k;
                    int ym = i - k;
                    int xp = j + k;
                    if (yp >= 0 && yp < n && xp >= 0 && xp < n && board[yp][xp] == 0) board[yp][xp] = numQueen;
                    if (ym >= 0 && ym < n && xp >= 0 && xp < n && board[ym][xp] == 0) board[ym][xp] = numQueen;
                }
                count += dfs(n, board, numQueen + 1);
                // 복원
                for (int k = 1; k < n - j; k++) {
                    // 우 복원
                    if (board[i][j + k] == numQueen) board[i][j + k] = 0;
                    // 대각선 복원
                    int yp = i + k;
                    int ym = i - k;
                    int xp = j + k;
                    if (yp >= 0 && yp < n && board[yp][xp] == numQueen) board[yp][xp] = 0;
                    if (ym >= 0 && ym < n && board[ym][xp] == numQueen) board[ym][xp] = 0;
                }
            }
            return count;
        }
    }
}
