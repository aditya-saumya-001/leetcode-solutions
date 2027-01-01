class Solution {
    public int singleNumber(int[] nums) {
        //xor kardo har ek element ko khudse hee
        int a=0;
        for(int i=0;i<nums.length;i++){
            a^=nums[i];
        }
        return a;
    }
}