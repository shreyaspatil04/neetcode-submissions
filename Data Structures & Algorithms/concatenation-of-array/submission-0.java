class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length*2;
        int[]temp = new int[len];

        for(int i=0; i<nums.length; i++){
            temp[i]=nums[i];
          //  temp[i+nums.length]=nums[i];
        }
         int k = 0;
        for(int j=nums.length; j<len; j++){
             temp[j]=nums[k];
             k++;
        }
        return temp;
    }
}