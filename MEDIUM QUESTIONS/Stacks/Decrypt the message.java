class Solution {
    public String decryptMessage(String s) {
        Stack<Character> st=new Stack<>();
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            while(i<n && (ch=s.charAt(i))!='#'){
                st.push(ch);
                i++;
            }
            int num=0;
            if(i<n && ch=='#')i++;
            while(i<n && (ch=s.charAt(i))!=' '){
                int digit=Character.getNumericValue(ch);
                num=num*10 + digit;
                i++;
            }
            num=num%26;            
            for(char c:st){
                char shifted=(char)('a'+((c-'a'-num)%26+26)%26);
                sb.append(shifted);
            }
            st.clear();
            if(i<n && ch==' ')sb.append(' ');
        }
        return sb.toString();
    }
}©leetcode
