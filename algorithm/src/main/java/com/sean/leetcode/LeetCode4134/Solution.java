package com.sean.leetcode.LeetCode4134;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-08 09:32
 * @Description: https://leetcode.cn/problems/k-step-array-simulation
 * 4134. K 步数组模拟
 * 给你一个长度为 n 的整数数组 nums 和一个整数 k。
 * 初始时，updated 是 nums 的一个副本。
 * 每一步都根据 nums 修改 updated。
 * 对于每个下标 i，分别应用以下规则：
 * 如果 i > 0 且 nums[i] > nums[i - 1]，则将 updated[i] 加 1。
 * 如果 i < n - 1 且 nums[i] <= nums[i + 1]，则将 updated[i] 减 1。
 * 所有更新都 同时 进行，每一处的变化都仅根据当前数组 nums 中的值确定。
 * 计算出当前步骤的 updated 数组后，令 nums = updated，供下一步使用。
 * 返回 恰好 执行 k 步后的 nums。
 * 2 <= n == nums.length <= 100
 * 1 <= nums[i] <= 100
 * 1 <= k <= 100
 */
public class Solution {

    public int[] simulateArray(int[] nums, int k) {
        nums = simulate(nums, 1);
        nums = simulate(nums, k - 1);
        return nums;
    }

    private int[] simulate(int[] nums, int k) {
        int n = nums.length;
        int[] updated = nums.clone();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (i > 0 && x > nums[i - 1]) {
                updated[i] += k;
            }
            if (i < n - 1 && x <= nums[i + 1]) {
                updated[i] -= k;
            }
        }
        return updated;
    }

}
