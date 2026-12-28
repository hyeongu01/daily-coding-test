import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] target = new int[n];
        for (int i = 0; i < n; i++) {
            target[i] = Integer.parseInt(br.readLine());
        }

        // logic
        boolean[] result = new boolean[2 * n]; // true: +, false: -
        int idx = 0; // 이제 맞춰야 하는 index
        int currentNumber = 1; // 1 ~ n 까지
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < result.length; i++) {
            if (stack.isEmpty()) {
                stack.push(currentNumber++);
                result[i] = true;
            } else {
                if (stack.peek() > target[idx]) {
                    System.out.println("NO");
                    return;
                } else if (stack.peek() == target[idx]) {
                    stack.pop();
                    result[i] = false;
                    idx++;
                } else {
                    stack.push(currentNumber++);
                    result[i] = true;
                }
            }
        }

        // 결과 출력
        StringBuilder sb = new StringBuilder();
        for (boolean b: result) {
            sb.append(b ? '+' : '-').append('\n');
        }
        System.out.print(sb);
    }
}
