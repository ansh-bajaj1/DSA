class Solution {
    HashMap<Integer, Integer> map = new HashMap<>();
    public int[] findFrequentTreeSum(TreeNode root) {
        helper(root);
        int max = 0;
        for (int c : map.values()) {
            max = Math.max(max, c);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int key : map.keySet()) {
            if (map.get(key) == max) {
                ans.add(key);
            }
        }
        int[] res = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            res[i] = ans.get(i);
        }
        return res;
    }

    public int helper(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int l = helper(root.left);
        int r = helper(root.right);
        int sum = l + r + root.val;

        map.put(sum, map.getOrDefault(sum, 0) + 1);
        return sum;
    }
}