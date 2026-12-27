import java.util.*;
import java.io.*;

public class Main {

    private final static int[] dx = {1, 0, -1, 0};
    private final static int[] dy = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[][] map = new int[n + 2][n + 2]; // 0: 길, 1: 벽, 2: 사과, 3: 뱀 (right), 4: 뱀 (down), 5: 뱀 (left) 6: 뱀 (up)
        for (int i = 0; i < n + 2; i+= n + 1) {
            for (int j = 0; j < n + 2; j++) {
                map[i][j] = 1;
                map[j][i] = 1;
            }
        }
        int k = Integer.parseInt(br.readLine()); // 사과 개수
        for (; k > 0; k--) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int y = Integer.parseInt(st.nextToken());
            int x = Integer.parseInt(st.nextToken());
            map[y][x] = 2;
        }

        int[] turns = new int[10_001];
        int l = Integer.parseInt(br.readLine());
        for (; l > 0; l--) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int x = Integer.parseInt(st.nextToken());
            char c = st.nextToken().charAt(0);
            turns[x] = (c == 'D') ? 1 : 3;
        }

        // 뱀 초기 위치는 오른쪽 바라본 1, 1 위치
        int[] head = {1, 1};
        int[] tail = {1, 1};
        map[1][1] = 3;

        int time = 0;
        while (true) {
            time++;

            int direction = map[head[0]][head[1]] - 3;
            int y = head[0] + dy[direction];
            int x = head[1] + dx[direction];

            if (map[y][x] == 1 || map[y][x] >= 3) break;

            head[0] = y;
            head[1] = x;

            if (map[y][x] == 0) {
                int tailDirection = map[tail[0]][tail[1]] - 3;
                map[tail[0]][tail[1]] = 0;
                tail[0] += dy[tailDirection];
                tail[1] += dx[tailDirection];
            }

            direction = (direction + turns[time]) % 4;
            map[y][x] = 3 + direction;
        }
        System.out.println(time);
    }
}
