class Solution {
    public int[] sortArray(int[] nums) {
        int low=0;
        int high= nums.length-1;
        mergesort(low,high,nums);
        return nums;
    }
    public void mergesort(int low,int high, int[] nums){
        if(low<high){
            int mid=low+(high-low)/2;
            mergesort(low,mid,nums);
            mergesort(mid+1,high,nums);
            sorting(low,mid,high,nums);
        }
    }
    void sorting(int low,int mid, int high, int[] nums){
        List<Integer> temp=new ArrayList<>();
        int left=low;
        int right=mid+1;
        while(left<=mid && right<=high){
            if(nums[left]<=nums[right]){
                temp.add(nums[left++]);
            }
            else
             temp.add(nums[right++]);
        }
        while(left<=mid)
         temp.add(nums[left++]);
        while(right<=high)
         temp.add(nums[right++]);
        for(int i=low; i<=high; i++)
         nums[i]=temp.get(i-low);
         
    }
}