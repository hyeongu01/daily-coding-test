import java.util.*;
import java.io.*;

public class Main {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();
        for (; t > 0; t--) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int r1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());
            int r2 = Integer.parseInt(st.nextToken());

            double dist = Math.sqrt(Math.pow(y2 - y1, 2) + Math.pow(x2 - x1, 2));
            int diff = Math.abs(r2 - r1);
            int sum = r1 + r2;

            if (dist == 0) sb.append(diff == 0 ? -1 : 0);
            else if (diff < dist && dist < sum) sb.append(2);
            else if (diff == dist || sum == dist) sb.append(1);
            else sb.append(0);
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
