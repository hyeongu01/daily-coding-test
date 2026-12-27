package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 2577 - 숫자의 개수]
 * <p>
 * https://www.acmicpc.net/problem/2577
 * <p>
 * 키워드: math, array, string
 * <p>
 * 풀이 평가 (2026-12-27)
 * - 총평: 예제 통과. 곱을 문자열로 바꿔 자릿수를 배열에 세는 정석 풀이.
 *   곱의 최댓값이 999^3 = 997,002,999 라 int 로 충분함.
 * - 복잡도: 시간 O(D) / 공간 O(D) (D=곱의 자릿수, 최대 9)
 * - 개선: String.format("%d", ...) 대신 String.valueOf(...), 출력은
 *   StringBuilder 로 모으기. 문자 변수 이름은 n 보다 c 계열이 분명함.
 * - 다음에 시도: 문자열로 바꾸지 않고 나머지와 나눗셈만으로 세기.
 */
public class D27_NumberOfDigits {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 2577] 숫자의 개수", Main::main,
                new TestCase<>("""
                        150
                        266
                        427
                        """, """
                        3
                        1
                        0
                        2
                        0
                        0
                        0
                        2
                        0
                        0
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int a = Integer.parseInt(br.readLine());
            int b = Integer.parseInt(br.readLine());
            int c = Integer.parseInt(br.readLine());

            String res = String.valueOf(a * b * c);
            int[] counts = new int[10];
            for (char n: res.toCharArray()) {
                counts[n - '0']++;
            }
            StringBuilder sb = new StringBuilder();
            for (int count : counts) {
                sb.append(count).append('\n');
            }
            System.out.print(sb);
        }
    }
}
