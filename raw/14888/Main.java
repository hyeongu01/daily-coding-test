import java.util.*;
import java.io.*;

public class Main {

    // -10억 ~ +10억 - int 로도 충분함
    // 원본 배열을 건들지 말고 value, idx, exes (연산자 개수 int[4]) 를 유지함
    // 완전탐색을 해서 최대, 최소를 구해야함. int[6] 으로 상태를 표시 
    // int[6] 형태: [value, idx, exes[0], exes[1], exes[2], exes[3]]
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(st.nextToken());
        }
        int[] exes = new int[4]; // [+, -, *, /]
        st = new StringTokenizer(br.readLine(), " ");
        for (int i = 0; i < 4; i++) {
            exes[i] = Integer.parseInt(st.nextToken());
        }

        // 로직 시작
        int minValue = Integer.MAX_VALUE;
        int maxValue = Integer.MIN_VALUE;
        Deque<int[]> stack = new ArrayDeque<>();

        stack.push(new int[]{nums[0], 1, exes[0], exes[1], exes[2], exes[3]});

        while (!stack.isEmpty()) {
            int[] node = stack.pop();
            if (node[1] == n) {
                minValue = Math.min(minValue, node[0]);
                maxValue = Math.max(maxValue, node[0]);
                continue;
            }
            
            for (int i = 2; i < 6; i++) {
                if (node[i] > 0) {
                    int value = node[0];
                    if (i == 2) value += nums[node[1]];
                    else if (i == 3) value -= nums[node[1]];
                    else if (i == 4) value *= nums[node[1]];
                    else {
                        int sign = value < 0 ? -1 : value == 0 ? 0 : 1; // a () b 에서 b 는 무조건 양수임
                        if (sign == 0) value = 0;
                        else {
                            value = Math.abs(value) / nums[node[1]] * sign;
                        }
                    }
                    node[i]--;
                    stack.push(new int[]{value, node[1] + 1, node[2], node[3], node[4], node[5]});
                    node[i]++;
                }
            }
        }
        System.out.println(String.format("%d\n%d", maxValue, minValue));
        
    }
}
