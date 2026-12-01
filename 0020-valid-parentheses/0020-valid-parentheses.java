class Solution {
    public boolean isValid(String s) {
        // Using Stack
        Deque<Character> st = new ArrayDeque<>();

        for(char ch: s.toCharArray()){
            // if open bracket then push
            if(ch=='(' || ch=='[' || ch=='{'){
                st.push(ch);
            }
            else{
               if(st.isEmpty()){
                return false;
               }

               if(ch==')' && st.peek()!='('){
                return false;
               }
               else if(ch==']' && st.peek()!='['){
                return false;
               }
               else if(ch=='}' && st.peek()!='{'){
                return false;
               }
               else {
                st.pop();
               }

            }

        }
        return st.isEmpty();


        
        // char[] arr= new char[s.length()];
        // int pointer=-1;

        // for (int i = 0; i < s.length(); i++) {
        //     char ch=s.charAt(i);

        //     if(ch=='(' || ch=='[' || ch=='{'){
        //         pointer++;
        //         arr[pointer]=ch;
        //     }

        //     else{

        //         if(pointer==-1){
        //             return false;
        //         }

        //         char lastOpener = arr[pointer];
        //         pointer--;

        //         if(ch==')' && lastOpener!='(') return false;
        //         if(ch==']' && lastOpener!='[') return false;
        //         if(ch=='}' && lastOpener!='{') return false;

        //     }
        // }
        // return pointer==-1;
    }
}