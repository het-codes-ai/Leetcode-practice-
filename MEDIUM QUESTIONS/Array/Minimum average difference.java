class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int sum=0;
        int ans=0;
        int mindiff=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        int pn=0;
        int pd=0;
        int sn=sum;
        int sd=n;
        for(int i=0;i<n;i++){
            pn+=nums[i];
            pd++;
            sn-=nums[i];
            sn--;
            int diff=Math.abs((pn/pd)-(sn/sd));
            if(diff<=mindiff){
                mindiff=diff;
                ans=i;
            }
        }
        return ans;
    }
}
