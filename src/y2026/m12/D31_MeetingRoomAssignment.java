package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 1931 - 회의실 배정]
 * <p>
 * https://www.acmicpc.net/problem/1931
 * <p>
 * 키워드: 그리디, 정렬
 * <p>
 * 풀이 평가 (2026-12-31)
 * - 총평: 통과. 백트래킹(메모리 초과, 시간초과 2회) 후 힌트를 받아 그리디로
 *   전환. 최종 코드는 정석이며 끝 시간이 같은 경우도 정확히 처리함.
 * - 복잡도: 시간 O(N log N) / 공간 O(N)
 * - 개선: time -> lastEnd 처럼 뜻이 드러나는 이름. 비교식은 Comparator 의
 *   comparingInt / thenComparingInt 로도 쓸 수 있음.
 * - 다음에 시도: 며칠 뒤 힌트 없이 다시 풀기, 정렬 기준 3가지의 반례 설명하기
 */
public class D31_MeetingRoomAssignment {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 1931] 회의실 배정", Main::main,
                new TestCase<>("""
                        11
                        1 4
                        3 5
                        0 6
                        5 7
                        3 8
                        5 9
                        6 10
                        8 11
                        8 12
                        2 13
                        12 14
                        """, """
                        4
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int[][] meetings = new int[n][2];
            for (int i = 0; i < n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine(), " ");
                meetings[i][0] = Integer.parseInt(st.nextToken());
                meetings[i][1] = Integer.parseInt(st.nextToken());
            }
            Arrays.sort(meetings, (a, b) -> a[1] == b[1] ? a[0] - b[0] : a[1] - b[1]);

            int result = 0;
            int time = 0;

            for (int i = 0; i < n; i++) {
                if (meetings[i][0] >= time) {
                    result++;
                    time = meetings[i][1];
                }
            }
            System.out.println(result);
        }
    }
}
