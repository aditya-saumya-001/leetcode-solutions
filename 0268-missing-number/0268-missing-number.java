class Solution {
    public int missingNumber(int[] nums) {
        // //Xor karna hoga 
        // //firstly given array ke lements ka xor then usko rnage k saath xor
        // //xor:0^0,1^1=0 and diff pe 1
        // int xorsum=0;
        // for(int a:nums){
        //     xorsum^=a;
        // }
        // //ab range k elements k saath xor
        // int n= nums.length;
        // for(int i=0;i<=n;i++){
        //     xorsum^=i;
        // }
        // return xorsum;
        int aSum=0;
        for(int a:nums){
            aSum+=a;
        }
        int n=nums.length;
        // int rSum=n*(n+1)/2;
        int rSum=0;
        for(int i=0;i<=n;i++){
            rSum+=i;
            
            
        }
        int diff=rSum-aSum;
        return diff;
        
    }
}