class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int s = Math.max(n, m);
        ArrayList<Integer> ls = new ArrayList<>();
        int[] freq1 = new int[1001];
        int[] freq2 = new int[1001];
        for(int i = 0; i < n; i++){
            freq1[nums1[i]]++;
        }
        for(int i = 0; i < m; i++){
            freq2[nums2[i]]++;
        }
        for(int i = 0; i < 1001; i++){
            if(freq1[i] > 0 && freq2[i] > 0){
                ls.add(i);
            }
        }
        int[] result = ls.stream()
                .mapToInt(Integer::intValue)
                .toArray();
        return result;
    }
}