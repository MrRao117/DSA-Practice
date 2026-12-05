class Solution {
    public String decodeString(String s) {
        String ans = "";
        return decode(s, ans, 0);
    }

    public String decode(String s,String ans, int number){
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();
        number=0;
        StringBuilder curr = new StringBuilder();

        for(char ch: s.toCharArray()){
            //case 1
            if(Character.isDigit(ch)){
                number = number*10 + (ch-'0');
            }
            //case 2
            else if(ch=='['){
                countStack.push(number);
                stringStack.push(curr);
                
                //initialise new values
                number = 0;
                curr = new StringBuilder();
            }
            //case 3
            else if(ch==']'){
                int repeatCount = countStack.pop();
                StringBuilder prev =  stringStack.pop();

                //now add curr to prev with repeatCount times
                for(int i=1; i<=repeatCount; i++){
                    prev.append(curr);
                }

                //most importnat
                curr = prev;  
            }
            //case 4
            else{
                //ch-> alphabet string
                curr.append(ch);
            }
        }

        return curr.toString();
    }
}