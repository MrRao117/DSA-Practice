class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        if(n<=k){
            return "0";
        }

        Deque<Character> st = new ArrayDeque<>();
        int removed = 0;
        for (int i = 0; i < n; i++) {
            char ch = num.charAt(i);
            while (!st.isEmpty() && removed < k && st.peek() > ch) {
                st.pop();
                removed++;
            }
            st.push(ch);
        }

        while (!st.isEmpty() && removed < k) {
            st.pop();
            removed++;
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.removeLast());
        }

        int idx = 0;
        while (idx < sb.length() && sb.charAt(idx) == '0') {
            idx++;
        }
        String ans = sb.substring(idx);
        return ans.isEmpty() ? "0" : ans;
    }
}