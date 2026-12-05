class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> st = new ArrayDeque<>(); // store indexes
        int n = temperatures.length;
        int[] ans = new int[n];
        
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()]){
                //found a warmer day
                int previousDay = st.pop();
                ans[previousDay] = i - previousDay;
            }

            st.push(i);
        }
        return ans;
        // int n = temperatures.length;
        // int[] ans = new int[n];
        // for(int i=0; i<n; i++){
        //     ans[i] = 0;
        //     for(int j=i+1; j<n; j++){
        //         if(temperatures[j]>temperatures[i]){
        //             ans[i] = j-i;
        //             break;
        //         }
        //     }
        // }
        // return ans;
    }
}