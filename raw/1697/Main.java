import java.io.*;
import java.util.*;

public class Main {
    
    /**
     * 수빈이 이동 선택지
     * 1. 걷기 (x -> x + 1 or x -> x - 1)
     * 2. 순간이동 (x -> 2x)
     */
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] sp = br.readLine().split(" ");
        int n = Integer.parseInt(sp[0]);
        int k = Integer.parseInt(sp[1]);
        
        // 동생이 뒤에있다면 그냥 거리만큼 뒤로 가면 됨
        if (k <= n) {
            System.out.println(n - k);
            return;
        }
       
        Deque<Integer> queue = new ArrayDeque<>();
        int[] dist = new int[100_001];
        Arrays.fill(dist, -1);

        queue.offer(n);
        dist[n] = 0;
        int[] moveOptions = new int[3]; // 0: 뒤로, 1: 앞으로, 2: x2

        while (!queue.isEmpty()) {
            int item = queue.poll();
            if (item == k) {
                break;
            }
            moveOptions[0] = item - 1;
            moveOptions[1] = item + 1;
            moveOptions[2] = item * 2;
            for (int option: moveOptions) {
                if (option >= 0 && option < 100_001 && dist[option] == -1) {
                    queue.offer(option);
                    dist[option] = dist[item] + 1;
                }
            }
        }
        System.out.println(dist[k]);
    }
}
