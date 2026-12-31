import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] delays = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        for (int i = 0; i < n; i++) {
            delays[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(delays);
        int result = 0;
        for (int i = 0; i < n; i++) {
            result += delays[i] * (n - i);
        }
        System.out.println(result);
    }
}
