class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1+str2).equals(str2+str1)){
            return "";
        }
        int gcd = findGCD(str1.length(),str2.length());
        return str1.substring(0,gcd);
    }
    public int findGCD(int a,int b){
        int temp =0;
        while(b!=0){
            temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}