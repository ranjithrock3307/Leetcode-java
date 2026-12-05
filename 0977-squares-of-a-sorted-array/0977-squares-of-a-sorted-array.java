class Solution {
    public int[] sortedSquares(int[] nums) {
        int left=0;
        int right=nums.length-1;
        int[] res=new int[nums.length];
        for( int i=nums.length-1;i>=0;i--){
            int leftsq=nums[left]*nums[left];
            int rightsq=nums[right]*nums[right];
            if( leftsq<rightsq){
                res[i]=rightsq;
                right--;
            }
            else{
                res[i]=leftsq;
                 left++;
            }

        }
        return res;
    }
}