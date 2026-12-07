class Solution {
    public int minimumBuckets(String s) {

        char[]ch = s.toCharArray();
        int n = ch.length;
        int buck=0;

        for(int i=0;i<n;i++){
            if(ch[i]!='H')continue;
           if(i>0 && ch[i-1]=='B')continue;
           if(i+1 < n && ch[i+1]=='.'){
            ch[i+1]='B';
            buck++;
           }
           else if(i >  0 && ch[i-1]=='.' ){
            ch[i-1]='B';
            buck++;
           }
           else{
            return -1;
           }


        }
        return buck;

    }
}