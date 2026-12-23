import java.util.*;
import java.io.*;

public class Main {
    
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
                    if (right - left <= 0) {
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

