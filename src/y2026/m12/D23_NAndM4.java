package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 15652 - N과 M (4)]
 * <p>
 * https://www.acmicpc.net/problem/15652
 * <p>
 * 키워드: 백트래킹, DFS, 재귀, 스택, 중복 조합
 * <p>
 * 풀이 평가 (2026-12-23)
 * - 총평: 명시적 스택 DFS 로 약 15분 만에 해결. 예제 3개 통과 (Java 15 대상).
 *   역순 push 로 사전순을 지키고, 시작값을 >= 로 바꿔 중복 허용을 처리했다.
 * - 복잡도: 시간 O(M * C(N+M-1, M)) / 보조 공간 O(N * M^2), 출력 버퍼 별도.
 * - 개선: 마지막 원소를 변수로 빼기, println 대신 print (끝 빈 줄 제거).
 * - 다음에 시도: int 배열 하나와 재귀(depth, start)로 리스트 복사 없애기.
 */
public class D23_NAndM4 {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 15652] N과 M (4)", Main::main,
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
                        1 1
                        1 2
                        1 3
                        1 4
                        2 2
                        2 3
                        2 4
                        3 3
                        3 4
                        4 4
                        """),
                new TestCase<>("""
                        3 3
                        """, """
                        1 1 1
                        1 1 2
                        1 1 3
                        1 2 2
                        1 2 3
                        1 3 3
                        2 2 2
                        2 2 3
                        2 3 3
                        3 3 3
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
                    for (int i: item) {
                        sb.append(i).append(' ');
                    }
                    sb.setCharAt(sb.length() - 1, '\n');
                    continue;
                }

                for (int i = n; i >= item.get(item.size() - 1); i--) {
                    List<Integer> newItem = new ArrayList<>(item);
                    newItem.add(i);
                    stack.push(newItem);
                }
            }
            System.out.print(sb);
        }
    }
}
