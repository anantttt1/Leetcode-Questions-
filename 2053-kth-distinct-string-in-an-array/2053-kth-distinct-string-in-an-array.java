class Solution {
    public String kthDistinct(String[] arr, int k) {
        java.util.Map<String, Integer> cnt = new java.util.HashMap<>();
        for (String s : arr) {
            cnt.merge(s, 1, Integer::sum);
        }
        for (String s : arr) {
            if (cnt.get(s) == 1 && --k == 0) {
                return s;
            }
        }
        return "";
    }
}
