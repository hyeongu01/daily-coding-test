package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 15649 - N과 M (1)]
 * <p>
 * https://www.acmicpc.net/problem/15649
 * <p>
 * 키워드: 백트래킹, DFS, 재귀, 순열
 * <p>
 * 풀이 평가 (2026-12-21)
 * - 총평: 첫 풀이(약 30분)는 재귀로 순열을 만들고 contains 로 방문 체크,
 *   호출마다 리스트를 복사해 결과를 모두 저장. 예제 3개 통과.
 *   이후 개선: 리스트 하나를 공유하며 add/remove 로 되돌리기,
 *   visits 배열로 방문 체크, 만들면서 바로 StringBuilder 에 출력.
 * - 복잡도: 시간 O(P(N,M) * M) (출력해야 하는 양이 곧 하한)
 *   / 공간 O(N) (출력 버퍼 제외, 방문 배열과 재귀 깊이 M).
 * - 개선: 메서드명 bfs -> dfs, int[] visits -> boolean[] visited,
 *   끝의 println(sb) 는 줄바꿈이 하나 더 붙음.
 *   (참고: 속도는 N, M 이 작아 BOJ 시간 차이가 거의 없음)
 * - 다음에 시도: BOJ 15650 N과 M (2) (조합, 시작 번호 넘기기).
 */
public class D21_NAndM1 {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 15649] N과 M (1)", Main::main,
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
                        2 1
                        2 3
                        2 4
                        3 1
                        3 2
                        3 4
                        4 1
                        4 2
                        4 3
                        """),
                new TestCase<>("""
                        3 3
                        """, """
                        1 2 3
                        1 3 2
                        2 1 3
                        2 3 1
                        3 1 2
                        3 2 1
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

            StringBuilder sb = new StringBuilder();
            int[] visits = new int[n + 1];
            dfs(sb, n, m, new ArrayList<>(), visits);
            System.out.println(sb);
        }

        private static void dfs(StringBuilder sb, int n, int m, List<Integer> arr, int[] visits) {
            if (arr.size() == m) {
                for (int i = 0; i < arr.size(); i++) {
                    if (i != 0) sb.append(' ');
                    sb.append(arr.get(i));
                }
                sb.append('\n');
                return;
            }
            for (int i = 1; i <= n; i++) {
                if (visits[i] == 0) {
                    arr.add(i);
                    visits[i] = 1;
                    dfs(sb, n, m, arr, visits);
                    arr.remove(arr.size() - 1); // java 21 에서 List.removeLast(), List.removeFirst() 가 추가됨
                    visits[i] = 0;
                }
            }
        }
    }
}
