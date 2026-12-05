class Solution {
    public String resultingString(String s) {
        int n=s.length();
        StringBuilder str=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int len=str.length();
            if(len>0 && (Math.abs(str.charAt(len-1)-ch)==1 || Math.abs(str.charAt(len-1)-ch)==25)) str.deleteCharAt(len-1);
            else
            str.append(ch);
        }
      return  str.toString();
    }
}