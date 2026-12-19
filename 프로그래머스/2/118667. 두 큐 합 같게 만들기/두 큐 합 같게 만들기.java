import java.util.*;

class Solution {
    public int solution(int[] queue1, int[] queue2) {
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();
        
        long sum1 = 0;
        long sum2 = 0;
        
        for (int num : queue1) {
            q1.add(num);
            sum1 += num;
        }
        
        for (int num : queue2) {
            q2.add(num);
            sum2 += num;
        }
        
        long totalSum = sum1 + sum2;
        
        // 전체 합이 홀수이면 두 큐의 합을 같게 만들 수 없음
        if (totalSum % 2 != 0) {
            return -1;
        }
        
        long target = totalSum / 2;
        int limit = queue1.length * 3;
        int count = 0;
        
        while (sum1 != target) {
            if (count > limit) {
                return -1;
            }
            
            if (sum1 > target) {
                // q1의 합이 더 크면 q1에서 빼서 q2로 이동
                int val = q1.poll();
                sum1 -= val;
                sum2 += val;
                q2.add(val);
            } else {
                // q2의 합이 더 크면 q2에서 빼서 q1로 이동
                int val = q2.poll();
                sum2 -= val;
                sum1 += val;
                q1.add(val);
            }
            
            count++;
        }
        
        return count;
    }
}