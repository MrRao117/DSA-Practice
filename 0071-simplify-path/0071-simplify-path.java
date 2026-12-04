class Solution {
    public String simplifyPath(String path) {
        Deque<String> st = new ArrayDeque<>();

        String[] parts = path.split("/");
        for(String part: parts){
            if(part.isEmpty() || part.equals(".")){
                continue;
            }
            else if(part.equals("..") && !st.isEmpty()){
                st.pop();
            }
            else if(part.equals("..") && st.isEmpty()){
                continue;
            }
            else{
                st.push(part);
            }
        }
        if(st.isEmpty()){
            // i am in the root directory
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append("/");
            sb.append(st.removeLast());
            
        }
        return sb.toString();

    }
}