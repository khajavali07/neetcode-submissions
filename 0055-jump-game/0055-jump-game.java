class Solution {
    public boolean canJump(int[] nums) {
        int max_app = 0;
        for(int i=0;i<nums.length;i++){
            if(i>max_app){
                return false;
            }
            max_app = Math.max(max_app, i+nums[i]);
            if(max_app==nums.length-1){
                return true;
            }
        }
        return true;
    }
}