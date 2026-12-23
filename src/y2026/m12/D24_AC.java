package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 5430 - AC]
 * <p>
 * https://www.acmicpc.net/problem/5430
 * <p>
 * 키워드: deque, string, parsing, simulation, two-pointers
 * <p>
 * 풀이 평가 (2026-12-24)
 * - 총평: 예제·경계(n=1 후 D, n=0 에 R만) 모두 통과. 실제로 뒤집지 않고
 *   방향 플래그 + 양끝 포인터로 처리한 핵심 아이디어가 정확함. 30분 소요.
 * - 복잡도: 시간 O(p + n) / 공간 O(n) — 테스트마다 명령·배열을 한 번씩만 훑음
 * - 개선: 빈 판정은 right - left < 0 대신 left > right 가 읽기 쉬움.
 *   쉼표 처리를 deleteCharAt + 길이 0 보정 대신 "첫 원소가 아니면 앞에
 *   쉼표" 로 바꾸면 빈 배열 분기가 사라짐. 두 출력 루프는 시작·끝·증감만
 *   달라 하나로 합칠 수 있음. 출력은 StringBuilder 하나에 모아 마지막에 1번.
 * - 다음에 시도: 같은 문제를 ArrayDeque(pollFirst/pollLast)로 다시 풀고
 *   지금 배열 + 포인터 방식과 비교해 보기.
 */
public class D24_AC {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 5430] AC", Main::main,
                new TestCase<>("""
                        4
                        RDD
                        4
                        [1,2,3,4]
                        DD
                        1
                        [42]
                        RRD
                        6
                        [1,1,2,3,5,8]
                        D
                        0
                        []
                        """, """
                        [2,1]
                        error
                        [1,2,3,5,8]
                        error
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int t = Integer.parseInt(br.readLine());

            for (; t > 0; t--) {
                String commands = br.readLine();
                int n = Integer.parseInt(br.readLine());
                String numArray = br.readLine();
                StringTokenizer st = new StringTokenizer(numArray.substring(1, numArray.length() - 1), ",");
                int[] arr = new int[n];

                int left = 0;
                int right = n - 1;
                boolean directionFlag = true; // true: left 가 앞, false: right 가 앞
                boolean isError = false;

                for (int i = 0; i < n; i++) {
                    arr[i] = Integer.parseInt(st.nextToken());
                }

                // 여기부터 로직 시작
                for (char c: commands.toCharArray()) {
                    if (c == 'R') {
                        directionFlag = !directionFlag;
                    } else if (c == 'D') {
                        if (right - left < 0) {
                            isError = true;
                            break;
                        }

                        if (directionFlag) {
                            left ++;
                        } else {
                            right --;
                        }
                    }
                }
                if (isError) {
                    System.out.println("error");
                } else {
                    StringBuilder sb = new StringBuilder();

                    sb.append('[');
                    if (directionFlag) {
                        for (int i = left; i <= right; i++) {
                            sb.append(arr[i]).append(',');
                        }
                        sb.deleteCharAt(sb.length() - 1);
                    } else {
                        for (int i = right; i >= left; i--) {
                            sb.append(arr[i]).append(',');
                        }
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    if (sb.length() == 0) sb.append('[');
                    sb.append(']');

                    System.out.println(sb);
                }
            }
        }
    }
}
