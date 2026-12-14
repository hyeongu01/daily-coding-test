package utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * 표준 입출력을 쓰는 BOJ 풀이용 러너. 케이스마다 입력 문자열을 System.in 으로 넣고,
 * System.out 출력을 모아 기대 출력과 비교한다. (줄 끝 공백과 마지막 빈 줄은 무시)
 *
 * <pre>
 * BojRunner.run("[BOJ 1000] A+B", Main::main,
 *         new TestCase&lt;&gt;("1 2\n", "3\n"));
 * </pre>
 *
 * 풀이 클래스의 static 필드는 케이스 사이에 초기화되지 않으므로,
 * 리더·라이터·배열 등은 main 안에서 새로 만들어야 한다.
 */
public class BojRunner {

    /** 풀이의 main 메서드. */
    public interface Program {
        void run(String[] args) throws Exception;
    }

    @SafeVarargs
    public static boolean run(String title, Program program, TestCase<String, String>... cases) {
        System.out.println("===== " + title + " =====");

        int passed = 0;
        for (int i = 0; i < cases.length; i++) {
            TestCase<String, String> tc = cases[i];
            InputStream originalIn = System.in;
            PrintStream originalOut = System.out;
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            Throwable error = null;

            try {
                System.setIn(new ByteArrayInputStream(tc.input.getBytes(StandardCharsets.UTF_8)));
                System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
                program.run(new String[0]);
                System.out.flush();
            } catch (Throwable e) {
                error = e;
            } finally {
                System.setIn(originalIn);
                System.setOut(originalOut);
            }

            String result = normalize(buffer.toString(StandardCharsets.UTF_8));
            String expected = normalize(tc.output);
            boolean correct = error == null && result.equals(expected);
            if (correct) {
                passed++;
            }

            System.out.printf("[%d/%d] | %s%n", i + 1, cases.length,
                    error != null ? "에러" : correct ? "정답" : "오답");
            System.out.printf("--- input ---%n%s%n--- result ---%n%s%n--- expected ---%n%s%n",
                    normalize(tc.input), result, expected);
            if (error != null) {
                error.printStackTrace(System.out);
            }
        }

        System.out.printf("결과: %d/%d 통과%n%n", passed, cases.length);
        return passed == cases.length;
    }

    private static String normalize(String text) {
        return text.replace("\r", "")
                .replaceAll("(?m)[ \t]+$", "")
                .stripTrailing();
    }
}
