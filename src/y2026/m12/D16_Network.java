package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - 네트워크]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/43162
 * <p>
 * 키워드: graph, dfs, bfs (실제 접근: DFS 로 연결 요소 세기)
 * <p>
 * 풀이 평가 (2026-12-16, 약 20분)
 * - 총평: 예시 2/2 통과. 방문 안 한 곳에서 DFS 를 시작해 덩어리를 세는 정석.
 * - 복잡도: 시간 O(N^2) / 공간 O(N) (입력 행렬 제외)
 * - 개선: Node 의 idx 와 생성자 2개는 없어도 됨. boolean[] visited 면 충분.
 * - 다음에 시도: 유니온 파인드로 다시 풀기.
 */
public class D16_Network {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 네트워크",
                input -> solution.solution((int) input[0], (int[][]) input[1]),
                new TestCase<>(new Object[]{3, new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}}, 2),
                new TestCase<>(new Object[]{3, new int[][]{{1, 1, 0}, {1, 1, 1}, {0, 1, 1}}}, 1)
        );

        TestRunner.run("[프로그래머스] 네트워크",
                input -> new SolutionWithUnionFind().solution((int) input[0], (int[][]) input[1]),
                new TestCase<>(new Object[]{3, new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}}, 2),
                new TestCase<>(new Object[]{3, new int[][]{{1, 1, 0}, {1, 1, 1}, {0, 1, 1}}}, 1)
        );
    }

    static private class Solution {
        private class Node {
            int idx;
            int[] connections;
            int group;

            Node (int idx, int[] connections) {
                this(idx, connections, -1);
            }

            Node (int idx, int[] connections, int group) {
                this.idx = idx;
                this.connections = connections;
                this.group = group;
            }
        }

        public int solution(int n, int[][] computers) {
            Node[] comps = new Node[n];
            for (int i = 0; i < n; i++) {
                comps[i] = new Node(i, computers[i]);
            }

            // group 이 -1 인 애들을 찾아서 네트워크화
            int answer = 0;
            for (int i = 0; i < n; i++) {
                Node node = comps[i];
                if (node.group == -1) {
                    // 네트워크 처리 로직 시작
                    dfs(n, comps, i, answer++);
                }
            }
            return answer;
        }

        // idx 번째 컴퓨터로부터 연결되는 네트워크 탐색, 그룹화
        private void dfs(int n, Node[] comps, int idx, int groupId) {
            Node node = comps[idx];
            node.group = groupId;

            for (int i = 0; i < n; i++) {
                if (node.connections[i] == 1 && comps[i].group == -1) {
                    dfs(n, comps, i, groupId);
                }
            }
        }
    }

    static private class SolutionWithUnionFind {

        /**
         * [1, 1, 1, 1]
         * [1, 1, 1, 1]
         * [1, 1, 1, 1]
         * [1, 1, 1, 1]
         *
         *
         * @param n
         * @param computers
         * @return
         */
        public int solution(int n, int[][] computers) {
            int[] parents = new int[n];
            for (int i = 0; i < n; i++) parents[i] = i;
            for (int i = 0; i < n; i++) {
                // i 번 컴퓨터 기준으로 연결된 모든 컴퓨터 i 로 그룹화
                for (int j = 0; j < n; j++) {
                    if (computers[i][j] == 1) {
                        union(parents, i, j);
                    }
                }
            }
            int result = 0;
            for (int i = 0; i < n; i++) {
                result += parents[i] == i ? 1 : 0;
            }
            return result;
        }

        private int find(int[] parents, int x) {
            if (parents[x] == x) {
                return x;
            } else {
                return find(parents, parents[x]);
            }
        }

        // b 를 a 에 그룹화
        private void union(int[] parents, int a, int b) {
            parents[find(parents, b)] = find(parents, a);
        }
    }
}
