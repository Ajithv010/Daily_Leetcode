class Solution {
    public int missingNumber(int[] nums) {
        int num=nums.length;
        int sum=0;
        int result=num*(num+1)/2;


        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];

        }
        return result - sum;
        
    }
}