import java.util.*;
import java.io.*;

public class Main {

    private static final int[] dx = {0, 1, 0, -1};
    private static final int[] dy = {-1, 0, 1, 0};

    /**
     * 청소기, 방의 상태 주어짐. 청소하는 영역 개수
     * 단순 시뮬레이션
     */
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // 최초 위치, 상태 입력
        st = new StringTokenizer(br.readLine(), " ");
        int[] pos = new int[3]; // y, x, direction (0: up, 1: right, 2: down, 3: left)
        for (int i = 0; i < 3; i++) {
            pos[i] = Integer.parseInt(st.nextToken());
        }

        // 방 최초상태 저장
        int[][] map = new int[n][m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            for (int j = 0; j < m; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int result = 0;
        while (true) {
            if (map[pos[0]][pos[1]] == 0) result++;
            map[pos[0]][pos[1]] = 2;

            boolean isAllClean = true;
            for (int k = 0; k < 4; k++) {
                int x = pos[1] + dx[k];
                int y = pos[0] + dy[k];
                if (map[y][x] == 0) {
                    isAllClean = false;
                    break;
                }
            }
            if (isAllClean) {
                // 뒤로 1칸
                int x = pos[1] - dx[pos[2]];
                int y = pos[0] - dy[pos[2]];
                if (map[y][x] == 1) {
                    break;
                } else {
                    pos[1] -= dx[pos[2]];
                    pos[0] -= dy[pos[2]];
                }
            } else {
                // 반시계 90 도 회전
                pos[2] = (pos[2] + 3) % 4;

                int x = pos[1] + dx[pos[2]];
                int y = pos[0] + dy[pos[2]];
                if (map[y][x] == 0) {
                    pos[0] = y;
                    pos[1] = x;
                }
            }
        }
        System.out.println(result);
    }
}
