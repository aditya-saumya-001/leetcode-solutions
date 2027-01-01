class Solution {
    public int singleNumber(int[] nums) {
        //xor kardo har ek element ko khudse hee
        int xorsum=0;
        for(int a:nums){
            xorsum^=a;
        }
        return xorsum;
    }
}