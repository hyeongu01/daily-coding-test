package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 11659 - 구간 합 구하기 4]
 * <p>
 * https://www.acmicpc.net/problem/11659
 * <p>
 * 키워드: 누적합(prefix sum), array
 * <p>
 * 풀이 평가 (2026-12-29)
 * - 총평: 누적합을 미리 구해 질의마다 뺄셈 한 번으로 답해 정답.
 * - 복잡도: 시간 O(N + M) / 공간 O(N)
 * - 개선: 누적합 배열을 n + 1 크기로 두고 sums[0] = 0 으로 시작하면
 *   i = 1 일 때의 삼항 연산자와 인덱스 -1 보정이 사라짐
 * - 다음에 시도: 1-based 누적합으로 다시 쓰기, 2차원 누적합으로 확장
 */
public class D29_RangeSum4 {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 11659] 구간 합 구하기 4", Main::main,
                new TestCase<>("""
                        5 3
                        5 4 3 2 1
                        1 3
                        2 4
                        5 5
                        """, """
                        12
                        9
                        1
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[] sums = new int[n];
            int sum = 0;
            st = new StringTokenizer(br.readLine(), " ");
            for (int i = 0; i < n; i++) {
                sum += Integer.parseInt(st.nextToken());
                sums[i] = sum;
            }

            StringBuilder sb = new StringBuilder();
            while (m-- > 0) {
                st = new StringTokenizer(br.readLine(), " ");
                int i = Integer.parseInt(st.nextToken()) - 1;
                int j = Integer.parseInt(st.nextToken()) - 1;
                sb.append(sums[j] - (i - 1 < 0 ? 0 : sums[i - 1])).append('\n');
            }
            System.out.print(sb);
        }
    }
}
