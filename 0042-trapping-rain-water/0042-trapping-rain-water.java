class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) return 0;

        int left = 0;
        int right = height.length - 1;
        int total = 0;
        int leftmax = height[left];
        int rightmax = height[right];

        while (left < right) {
            if (height[left] < height[right]) {
                leftmax = Math.max(leftmax, height[left]);
                if (leftmax - height[left] > 0) {
                    total += leftmax - height[left]; // ✅ Fixed: += instead of -
                }
                left++;
            } else {
                rightmax = Math.max(rightmax, height[right]);
                if (rightmax - height[right] > 0) {
                    total += rightmax - height[right];
                }
                right--;
            }
        }
        return total;
    }
}
