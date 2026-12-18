class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int l=m-1;
        int r=n-1;
        int len=nums1.length-1;
        while(l>=0 && r>=0){
           if(nums1[l]>nums2[r]){
             nums1[len--]=nums1[l--];
           }
           else
            nums1[len--]=nums2[r--];
        }
        while(r >= 0) {
           nums1[len--] = nums2[r--];
        }

    }
}