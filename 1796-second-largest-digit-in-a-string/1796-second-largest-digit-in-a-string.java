class Solution {
    public int secondHighest(String s) {
        int lar=-1;
        int seclar=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num=s.charAt(i)-'0';
                if(num>lar){
                    seclar=lar;
                    lar=num;
                }
                else if(num<lar && num>seclar){
                    seclar=num;
                }
            }
        }
       return seclar; 
    }
}