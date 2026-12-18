class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> dq = new ArrayDeque<>(); // insert indiex
        int[] ans = new int[n-k+1];
        int ansIndex = 0;
        // 1. process 1st window
        for(int i=0; i<k; i++) {
            // right to left traverse and if got smaller element then remove it
            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[i]) {
                    dq.pollLast();
            }

            // insert index index in queue
            dq.offerLast(i);
        } 

        // find ans of first widnow
        ans[ansIndex] = nums[dq.peekFirst()];
        ansIndex++;
        
        //process 2nd window
        for(int i=k; i<n; i++){
            //remove outside the window element
            while(!dq.isEmpty() && dq.peekFirst()<=i-k) {
                dq.pollFirst();
            }
            
            //addition new element and check if there is any smaller elemennt in queue from right to left 
            // if smaller then remove it
            while(!dq.isEmpty() && nums[dq.peekLast()]< nums[i]){
                dq.pollLast();
            } 
 
            // insert current element
            dq.offerLast(i);
            //find ans

            ans[ansIndex] = nums[dq.peekFirst()];
            ansIndex++;
        }

        return ans;


    }
}