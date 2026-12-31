package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 11399 - ATM]
 * <p>
 * https://www.acmicpc.net/problem/11399
 * <p>
 * 키워드: 그리디, 정렬
 * <p>
 * 풀이 평가 (2026-12-31)
 * - 총평: 통과. 각 사람의 시간이 전체 합에 몇 번 더해지는지로 바꿔
 *   한 번의 순회로 계산한 정석 풀이.
 * - 복잡도: 시간 O(N log N) / 공간 O(N)
 * - 개선: 필수 사항 없음. delays 는 인출 시간이므로 times 가 더 정확함.
 * - 다음에 시도: 짧은 사람이 앞에 서야 하는 이유를 두 사람의 자리를
 *   바꿔 비교하는 방식으로 설명하기
 */
public class D31_ATM {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 11399] ATM", Main::main,
                new TestCase<>("""
                        5
                        3 1 4 3 2
                        """, """
                        32
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int[] delays = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            for (int i = 0; i < n; i++) {
                delays[i] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(delays);
            int result = 0;
            for (int i = 0; i < n; i++) {
                result += delays[i] * (n - i);
            }
            System.out.println(result);
        }
    }
}
