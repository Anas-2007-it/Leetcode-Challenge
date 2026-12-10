import java.util.*;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] op : operations) {
            int ol = op[0];
            int ne = op[1];
            int index = map.get(ol);
            map.remove(ol);
            map.put(ne,index);
        }
        for (int key : map.keySet()) {
            nums[map.get(key)] = key;
        }
        return nums;
    }
}
