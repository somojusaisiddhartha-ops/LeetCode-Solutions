class Solution {
    public String longestPalindrome(String s) {
        int n=s.length();
        int max=Integer.MIN_VALUE;
        String ans="";
        for(int i=0;i<n;i++)
        {
            int p1=i;
            int p2=i;
            int c=-1;
            while(p1>=0 && p2<n && s.charAt(p1)==s.charAt(p2))
            {
                c=c+2;
                p1--;
                p2++;
                if(max<c)
            {
                max=c;
                ans=s.substring(p1+1,p2);
            }
            }
            
        }
        for(int i=0;i<n-1;i++)
        {
            int p1=i;
            int p2=i+1;
            int c=0;
            while(p1>=0 && p2<n && s.charAt(p1)==s.charAt(p2))
            {
                c=c+2;
                p1--;
                p2++;
                if(max<c)
            {
                max=c;
                ans=s.substring(p1+1,p2);
            }
            }
            
        }
        return ans;
        
    }
}