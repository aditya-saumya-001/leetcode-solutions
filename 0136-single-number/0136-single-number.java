class Solution {
    public int singleNumber(int[] nums) {
        //xor kardo har ek element ko khudse hee
        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor^=nums[i];
        }
        return xor;
    }
}