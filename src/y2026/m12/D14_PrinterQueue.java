package y2026.m12;

import utils.BojRunner;
import utils.TestCase;

import java.io.*;
import java.util.*;

/**
 * [BOJ 1966 - 프린터 큐]
 * <p>
 * https://www.acmicpc.net/problem/1966
 * <p>
 * 키워드: 큐, 시뮬레이션
 * <p>
 * 풀이 평가 (2026-12-14)
 * - 총평: (원래 위치, 중요도)를 Doc 으로 묶어 위치 갱신 코드가 사라짐.
 *   정확함. (첫 풀이 약 30분)
 * - 복잡도: 시간 O(N) (중요도 9단계) / 공간 O(N)
 * - 개선: 입력 배열 arr 를 거치지 않고 바로 큐에 담을 수 있음.
 * - 다음에 시도: BOJ 1874 스택 수열.
 */
public class D14_PrinterQueue {

    public static void main(String[] args) {
        BojRunner.run("[BOJ 1966] 프린터 큐", Main::main,
                new TestCase<>("""
                        3
                        1 0
                        5
                        4 2
                        1 2 3 4
                        6 0
                        1 1 9 1 1 1
                        """, """
                        1
                        2
                        5
                        """)
        );
    }

    // 제출: java.* import 와 Main 클래스만 복사하고 static class -> public class
    static class Main {
        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int count = Integer.parseInt(br.readLine());
            for (int i = 0; i < count; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine(), " ");
                int n = Integer.parseInt(st.nextToken());
                int m = Integer.parseInt(st.nextToken());
                int[] arr = new int[n];

                st = new StringTokenizer(br.readLine(), " ");
                for (int j = 0; j < n; j++) {
                    arr[j] = Integer.parseInt(st.nextToken());
                }

                System.out.println(solution(arr, m));
            }
        }

//        private static int solution(int[] arr, int targetIdx) {
//            Deque<Integer> queue = new ArrayDeque<>(Arrays.stream(arr).boxed().toList());
//            int[] priorityCount = new int[10]; // 1 ~ 9 의 개수. 0은 사용하지 않음
//            for (int p: arr) {
//                priorityCount[p]++;
//            }
//
//            // 프린터 처리 시작
//            int maxPriority = 9;
//            int currentTargetIdx = targetIdx;
//            int result = 0;
//            while (!queue.isEmpty()) {
//                while (maxPriority > 0 && priorityCount[maxPriority] == 0) {
//                    maxPriority--;
//                }
//
//                int current = queue.pollFirst();
//                if (maxPriority > current) {
//                    queue.addLast(current);
//                    if (currentTargetIdx == 0) {
//                        currentTargetIdx = queue.size() - 1;
//                        continue;
//                    }
//                } else {
//                    priorityCount[current]--;
//                    result++;
//                }
//
//                if (currentTargetIdx == 0) {
//                    break;
//                } else {
//                    currentTargetIdx --;
//                }
//            }
//            return result;
//        }

        static class Doc {
            final int idx, priority;

            Doc(int idx, int priority) {
                this.idx = idx;
                this.priority = priority;
            }
        }

        private static int solution(int[] arr, int targetIdx) {
            Deque<Doc> queue = new ArrayDeque<>();
            int[] priorityCountMap = new int[10]; // 1 ~ 9 개수
            for (int i = 0; i < arr.length; i++) {
                queue.addLast(new Doc(i, arr[i]));
                priorityCountMap[arr[i]]++;
            }

            // 프린터 처리
            int maxP = 9;
            int result = 0;
            while (!queue.isEmpty()) {
                while (maxP > 0 && priorityCountMap[maxP] == 0) {
                    maxP--;
                }

                Doc d = queue.pollFirst();
                if (d.priority < maxP) {
                    queue.addLast(d);
                } else {
                    result++;
                    priorityCountMap[d.priority]--;
                    if (d.idx == targetIdx) break;
                }
            }
            return result;
        }
    }
}
