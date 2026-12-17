package y2026.m12;

import utils.TestCase;
import utils.TestRunner;

import java.util.*;

/**
 * [프로그래머스 - 개인정보 수집 유효기간]
 * <p>
 * https://school.programmers.co.kr/learn/courses/30/lessons/150370
 * <p>
 * 키워드: string, simulation
 * <p>
 * 풀이 평가 (2026-12-17, 약 30분)
 * - 총평: 예시 2/2 통과. 28일 단위 올림을 (n - 1) 로 정확히 처리했고
 *   약관을 Map 에 담은 것도 적절함.
 * - 복잡도: 시간 O(T + P) / 공간 O(T + P) (T: 약관 수, P: 개인정보 수)
 * - 개선: today 파싱은 반복문 밖에서 한 번만. 안 쓰는 생성자 제거.
 *   isExpire 는 isExpired 로.
 * - 다음에 시도: 날짜를 총 일수 정수 하나로 바꿔 비교하기.
 */
public class D16_PrivacyExpiry {

    public static void main(String[] args) {
        Solution solution = new Solution();

        TestRunner.run("[프로그래머스] 개인정보 수집 유효기간",
                input -> solution.solution((String) input[0], (String[]) input[1], (String[]) input[2]),
                new TestCase<>(new Object[]{"2022.05.19", new String[]{"A 6", "B 12", "C 3"}, new String[]{"2021.05.02 A", "2021.07.01 B", "2022.02.19 C", "2022.02.20 C"}}, new int[]{1, 3}),
                new TestCase<>(new Object[]{"2020.01.01", new String[]{"Z 3", "D 5"}, new String[]{"2019.01.01 D", "2019.11.15 Z", "2019.08.02 D", "2019.07.01 D", "2018.12.28 Z"}}, new int[]{1, 4, 5})
        );
    }

    static private class Solution {

        private class Date {
            int year;
            int month;
            int day;

            Date(int year, int month, int day) {
                this.year = year;
                this.month = month;
                this.day = day;
            }

            // YYYY.MM.dd -> Date 객체
            Date(String date) {
                String[] sp = date.split("\\.");
                this.year = Integer.parseInt(sp[0]);
                this.month = Integer.parseInt(sp[1]);
                this.day = Integer.parseInt(sp[2]);
            }

            // isExpire
            public boolean isExpire(Date today) {
                if (year < today.year) return true;
                else if (year > today.year) return false;

                if (month < today.month) return true;
                else if (month > today.month) return false;

                if (day < today.day) return true;
                return false;
            }

            public void addDays(int days) {
                int newDay = this.day + days;
                this.day = (newDay - 1) % 28 + 1;
                addMonths((newDay - 1) / 28);
            }

            public void addMonths(int months) {
                int newMonth = this.month + months;
                this.month = (newMonth - 1) % 12 + 1;
                this.year += ((newMonth - 1) / 12);
            }

            public String toString() {
                return year + " year " + month + " month " + day;
            }
        }

        public int[] solution(String today, String[] terms, String[] privacies) {
            List<Integer> result = new ArrayList<>();

            // terms to Map
            Map<String, Integer> termMap = new HashMap<>();
            for (String term: terms) {
                String[] sp = term.split(" ");
                termMap.put(sp[0], Integer.parseInt(sp[1]));
            }

            // privacies 파싱 후 만료된 인덱스 + 1 result 에 추가
            for (int i = 0; i < privacies.length; i++) {
                String[] pvcSp = privacies[i].split(" ");
                Date date = new Date(pvcSp[0]);
                int exp = termMap.get(pvcSp[1]);
                date.addDays(exp * 28 - 1);
                Date todayDate = new Date(today);
                if (date.isExpire(todayDate)) result.add(i + 1);
            }
            return result.stream().mapToInt(Integer::intValue).toArray();
        }
    }
}
