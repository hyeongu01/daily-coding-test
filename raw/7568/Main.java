import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[][] sizes = new int[n][2];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            sizes[i][0] = Integer.parseInt(st.nextToken());
            sizes[i][1] = Integer.parseInt(st.nextToken());
        }
        int[] biggerCounts = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int comp = compare(sizes[i], sizes[j]);
                if (comp < 0) {
                    biggerCounts[i]++;
                } else if (comp > 0) {
                    biggerCounts[j]++;
                }
            }
        }
        // 결과 출력
        StringBuilder sb = new StringBuilder();
        for (int num: biggerCounts) {
            sb.append(num + 1).append(' ');
        }
        sb.deleteCharAt(sb.length() - 1);
        System.out.println(sb);
    }

    private static int compare(int[] a, int[] b) {
        int w = (int) Math.signum(a[0] - b[0]);
        int h = (int) Math.signum(a[1] - b[1]);
        return w + h;
    }
}
