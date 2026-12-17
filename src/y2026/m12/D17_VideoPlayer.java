package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

/**
 * [프로그래머스 - [PCCP 기출문제] 1번 / 동영상 재생기]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/340213
 * <p>
 * 키워드: simulation, string
 * <p>
 * 풀이 평가 (2026-12-17)
 * - 총평: 예시 3개 통과. 상태와 동작을 VideoPlayer 로 잘 나눴고, 시작 시점의
 *   오프닝 건너뛰기까지 빠짐없이 처리함. 풀이 시간 20분.
 * - 복잡도: 시간 O(N) (N = 명령 수) / 공간 O(1)
 * - 개선 (반영 완료): 시간 출력은 String.format, 메서드 이름 오타 수정,
 *   바뀌지 않는 필드는 final.
 * - 다음에 시도: 같은 크기의 시뮬레이션을 15분 안에 풀어 보기.
 */
public class D17_VideoPlayer {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] [PCCP 기출문제] 1번 / 동영상 재생기",
                input -> solution.solution((String) input[0], (String) input[1], (String) input[2], (String) input[3], (String[]) input[4]),
                new TestCase<>(new Object[]{"34:33", "13:00", "00:55", "02:55", new String[]{"next", "prev"}}, "13:00"),
                new TestCase<>(new Object[]{"10:55", "00:05", "00:15", "06:55", new String[]{"prev", "next", "next"}}, "06:55"),
                new TestCase<>(new Object[]{"07:22", "04:05", "00:15", "04:07", new String[]{"next"}}, "04:17")
        );
    }

    private static class VideoPlayer {
        final int len;
        int pos;
        final int opStart;
        final int opEnd;

        VideoPlayer(int len, int pos, int opStart, int opEnd) {
            this.len = len;
            this.pos = pos;
            this.opStart = opStart;
            this.opEnd = opEnd;
            skipOpening();
        }

        // 10 초 앞으로 이동
        void next() {
            pos = Math.min(len, pos + 10);
            skipOpening();
        }

        // 10 초 뒤로 이동
        void prev() {
            pos = Math.max(0, pos - 10);
            skipOpening();
        }

        private void skipOpening() {
            if (opStart <= pos && opEnd >= pos) pos = opEnd;
        }
    }

    private static class Solution {
        public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
            VideoPlayer vp = new VideoPlayer(strToInt(video_len), strToInt(pos), strToInt(op_start), strToInt(op_end));
            for (String command: commands) {
                if (command.equals("next")) {
                    vp.next();
                } else {
                    vp.prev();
                }
            }
            return intToStr(vp.pos);
        }

        // "mm:ss" -> 초
        private int strToInt(String time) {
            String[] sp = time.split(":");
            int m = Integer.parseInt(sp[0]);
            int s = Integer.parseInt(sp[1]);
            return m * 60 + s;
        }

        // 초 -> "mm:ss"
        private String intToStr(int time) {
            int m = time / 60;
            int s = time % 60;
            return String.format("%02d:%02d", m, s);
        }
    }
}
