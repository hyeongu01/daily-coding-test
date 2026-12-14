package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * [BOJ 9012 - 괄호]
 * <p>
 * https://www.acmicpc.net/problem/9012
 * <p>
 * 키워드: 스택, 문자열
 * <p>
 * 풀이 평가 (2026-12-14)
 * - 총평: 스택 풀이(약 10분) 뒤 정수 하나(depth) 풀이로 개선. 둘 다 정확함.
 * - 복잡도: 문자열 하나당 시간 O(L), 추가 변수는 depth 하나
 *   (toCharArray 복사본 O(L) 은 남음).
 * - 개선: Solution -> isValid, 중복 import 정리,
 *   출력은 StringBuilder 로 모으기.
 * - 다음에 시도: BOJ 1874 스택 수열.
 */
public class D14_Parentheses {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 9012] 괄호", Main::main,
                new TestCase<>("""
                        6
                        (())())
                        (((()())()
                        (()())((()))
                        ((()()(()))(((())))()
                        ()()()()(()()())()
                        (()((())()(
                        """, """
                        NO
                        NO
                        YES
                        NO
                        YES
                        NO
                        """),
                new TestCase<>("""
                        3
                        ((
                        ))
                        ())(()
                        """, """
                        NO
                        NO
                        NO
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());

            for (int i = 0; i < n; i++) {
                System.out.println(Solution(br.readLine()) ? "YES" : "NO");
            }
        }

        // 올바른 괄호 문자열인지 판별
//        private static boolean Solution(String str) {
//            Deque<Character> stack = new ArrayDeque<>();
//
//            for (char c : str.toCharArray()) {
//                if (stack.isEmpty() && c == '(') {
//                    stack.addLast(c);
//                } else if (c == '(') {
//                    stack.addLast(c);
//                } else if (c == ')' && !stack.isEmpty() && stack.peekLast() == '(') {
//                    stack.pollLast();
//                } else {
//                    return false;
//                }
//            }
//            return stack.isEmpty();
//        }
        // 올바른 괄호 문자열인지 판별 - 정수 하나로 해결
        private static boolean Solution(String str) {
            int depth = 0;

            for (char c: str.toCharArray()) {
                if (c == '(') {
                    depth ++;
                } else if (c == ')' && depth > 0) {
                    depth --;
                } else {
                    return false;
                }
            }
            return depth == 0;
        }
    }
}
