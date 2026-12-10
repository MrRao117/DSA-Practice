class Solution {
    public int maximalRectangle(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int maxArea = -1;
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(matrix[i][j]=='1'){
                    heights[j]++;
                }
                else{
                    heights[j]=0;
                }
            }

            int area = largestRectangleArea(heights);
            maxArea = Math.max(area, maxArea);
        }

        return maxArea;
    }

    public int largestRectangleArea(int[] heights) {
        //these two array will store the next smaller and previous smaller element index 
        int n = heights.length;
        int[] prev = new int[n];
        int[] next = new int[n];

        findPreviousSmallerIndex(heights, prev);
        findNextSmallerIndex(heights, next);

        int maxArea = -1;
        for(int i=0; i<n; i++){
            int height = heights[i];
            int width = next[i] - prev[i] -1;
            int area = height*width;
            maxArea = Math.max(area, maxArea);
        }

        return maxArea;
    }

    public static void findPreviousSmallerIndex(int[] heights, int[] prev){
        Deque<Integer> st = new ArrayDeque<>();

        for(int i=0; i<heights.length; i++){
            while(!st.isEmpty() && heights[st.peek()]>= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                prev[i] = -1;
            }
            else {
                prev[i] = st.peek();    
            }
            st.push(i);
        }
    }
    public static void findNextSmallerIndex(int[] heights, int[] next){
        Deque<Integer> st = new ArrayDeque<>();
        int n = heights.length;
        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && heights[st.peek()]>= heights[i]){
                st.pop();
            }
            if(st.isEmpty()){
                next[i] = n;
            }
            else {
                next[i] = st.peek();    
            }
            st.push(i);
        }
    }
}