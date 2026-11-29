import java.util.HashSet;
import java.util.Set;

class Solution {
    public int solution(String message, int[][] spoiler_ranges) {
        int n = message.length();

        // hidden[i]: message의 i번째 문자가 가려져 있는지
        boolean[] hidden = new boolean[n];

        for (int[] range : spoiler_ranges) {
            // start와 end 모두 구간에 포함됩니다.
            for (int i = range[0]; i <= range[1]; i++) {
                hidden[i] = true;
            }
        }

        // 일부라도 가려져 있는 단어
        Set<String> spoilerWords = new HashSet<>();

        // 처음부터 전체가 공개되어 있는 단어
        Set<String> normalWords = new HashSet<>();

        int index = 0;

        while (index < n) {
            // 공백은 단어가 아니므로 건너뜁니다.
            if (message.charAt(index) == ' ') {
                index++;
                continue;
            }

            int start = index;
            boolean isSpoiler = false;

            // 공백 또는 문자열 끝을 만날 때까지 한 단어를 읽습니다.
            while (index < n && message.charAt(index) != ' ') {
                if (hidden[index]) {
                    isSpoiler = true;
                }

                index++;
            }

            // substring(start, index)는 start부터 index 직전까지 추출합니다.
            String word = message.substring(start, index);

            if (isSpoiler) {
                spoilerWords.add(word);
            } else {
                normalWords.add(word);
            }
        }

        // 처음부터 공개되어 있던 단어는 중요한 단어가 될 수 없습니다.
        spoilerWords.removeAll(normalWords);

        return spoilerWords.size();
    }
}