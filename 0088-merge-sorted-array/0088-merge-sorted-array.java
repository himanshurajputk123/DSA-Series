class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0;
        int j  = 0;
        int[] temp = new int[m+n];
        int k = 0;
        while(i < m && j < n){
            if(nums1[i] <= nums2[j]){
                temp[k] = nums1[i];
                i++;
                k++;
            }else{
                temp[k] = nums2[j];
                j++;
                k++;
            }
        }
        while(i < m){
            temp[k] = nums1[i];
            k++;
            i++;
        }
        while(j < n){
            temp[k] = nums2[j];
            k++;
            j++;
        }

        for(int idx = 0; idx < m + n; idx++){
            nums1[idx] = temp[idx];
        }
    }
}