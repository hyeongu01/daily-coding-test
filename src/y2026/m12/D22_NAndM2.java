package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 15650 - N과 M (2)]
 * <p>
 * https://www.acmicpc.net/problem/15650
 * <p>
 * 키워드: 백트래킹, DFS, 스택, 조합
 * <p>
 * 풀이 평가 (2026-12-22)
 * - 총평: 스택 DFS(Main)에 이어 재귀 백트래킹(Main2)도 완성.
 *   Java 15 대상 컴파일, Main2 로 예제 3개 통과.
 * - 복잡도: Main2 시간 O(2^N * M) 이하 / 공간 O(M) (덱 하나 + 재귀).
 *   Main 은 리스트 복사 때문에 공간 O(N * M^2).
 * - 개선: M 개를 못 채우는 가지 쳐내기, isEmpty 검사 제거,
 *   StringBuilder 하나에 모아 마지막에 한 번 출력.
 * - 다음에 시도: N=200, M=199 에서도 바로 끝나게 가지치기.
 * <p>
 * 풀이 평가 (2026-12-23)
 * - 총평: Main, Main2 모두 가지치기 적용. 두 출력이 일치하고
 *   N=200, M=199 도 정상 종료.
 * - 개선: 시작값 반복문도 n - m + 1 까지로 줄이기.
 */
public class D22_NAndM2 {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 15650] N과 M (2)", Main::main,
                new TestCase<>("""
                        3 1
                        """, """
                        1
                        2
                        3
                        """),
                new TestCase<>("""
                        4 2
                        """, """
                        1 2
                        1 3
                        1 4
                        2 3
                        2 4
                        3 4
                        """),
                new TestCase<>("""
                        4 4
                        """, """
                        1 2 3 4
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

            Deque<List<Integer>> stack = new ArrayDeque<>();
            StringBuilder sb = new StringBuilder();
            for (int i = n; i > 0; i--) {
                stack.push(List.of(i));
            }

            while (!stack.isEmpty()) {
                List<Integer> item = stack.pop();
                if (item.size() == m) {
                    for (int num: item) {
                        sb.append(num);
                        sb.append(' ');
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append('\n');
                    continue;
                }
                int max = n + (item.size() + 1) - m;
                for (int i = max; i > item.get(item.size() - 1); i--) { // List.getLast() 는 21버전부터 생김 -> List.get() 으로 변경
                    List<Integer> newItem = new ArrayList<>(item);
                    newItem.add(i);
                    stack.push(newItem);
                }
            }
            System.out.print(sb);
        }
    }

    static class Main2 {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            for (int i = 1; i <= n; i++) {
                dfs(new ArrayDeque<>(List.of(i)), n, m);
            }
        }

        private static void dfs(Deque<Integer> stack, int n, int m) {
            if (stack.isEmpty()) return;
            if (stack.size() == m) {
                StringBuilder sb = new StringBuilder();
                Iterator<Integer> it = stack.descendingIterator();
                while (it.hasNext()) {
                    sb.append(it.next()).append(' ');
                }
                sb.deleteCharAt(sb.length() - 1);
                System.out.println(sb);
            } else {
                // stack 뒤에 넣을 수 있는것들 넣기
                int lastNum = stack.peek();
                int max = n + (stack.size() + 1) - m;
                for (int i = lastNum + 1; i <= max; i++) {
                    stack.push(i);
                    dfs(stack, n, m);
                    stack.pop();
                }
            }
        }
    }
}
