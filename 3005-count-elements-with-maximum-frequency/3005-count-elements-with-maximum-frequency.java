class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> freq= new HashMap<>();
        for(int num:nums){
            freq.put(num,freq.getOrDefault(num,0)+1);

        }
        int maxf=Integer.MIN_VALUE;
        //maxfreq waali key --> mode
        int mode=-1;
        for(int key:freq.keySet()){
            int currentKey=key;
            int currentFreq=freq.get(key);
            if(currentFreq>maxf){
                maxf=currentFreq;
                mode=currentKey;
            }
        }
        // yaha pe hint lena para thoda... total k liye , but thoda click hua tha count ka but pata ni tha kese karna tha...
        int total=0;
        for(int count:freq.values()){
            if(count==maxf){
                total+=count;
            }
        }
        //mujhe chahiye total no. of keys with highest freq(maxf)
        return total;



    }
}