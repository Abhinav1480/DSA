import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n-k+1];
        int j = 0;

        Deque<Integer> dq = new ArrayDeque<>();
        for(int i=0; i<k; i++){
            while(dq.size()>0 && nums[dq.peekLast()] <= nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
        }

        for(int i=k; i<n; i++){
            res[j++] = nums[dq.peekFirst()];
            while(dq.size()>0 && dq.peekFirst() <= i-k){
                dq.pollFirst();
            }
            while(dq.size()>0 && nums[dq.peekLast()] <= nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
        }

        res[j] = nums[dq.peekFirst()];

        return res;
    }
}