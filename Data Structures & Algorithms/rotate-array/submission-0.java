class Solution {
    public void rotate(int[] nums, int k) {
        
        int p = k % nums.length;
        
        reverse(nums,0,nums.length-1);
        reverse(nums,0,p-1);
        reverse(nums,p,nums.length-1);

    }

    static void reverse(int[]arr, int s, int e){
        while(s<e){
            swap(arr,s,e);
            s++;
            e--;
        }
    }

    static void swap(int[]arr,int a,int b){
        int temp = arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}