package com.sean.leetcode.LeetCode3738;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-16 10:00
 * @Description: https://leetcode.cn/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element
 * 3738. 替换至多一个元素后最长非递减子数组
 * 给你一个整数数组 nums。
 * 你被允许 最多 将数组中的一个元素替换为任何其他整数值。
 * 返回在执行至多一次替换后，可以获得的 最长非递减子数组 的长度。
 * 子数组 是数组中的一段连续的元素序列。
 * 如果数组中的每个元素都大于或等于其前一个元素（如果存在），则称该数组为 非递减 的。
 * 1 <= nums.length <= 10^5
 * -10^9 <= nums[i] <= 10^9
 */
public class Solution {

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return 1;
        }
        int[] suf = new int[n];
        suf[n - 1] = 1;
        int res = 2;
        for (int i = n - 2; i > 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suf[i] = suf[i + 1] + 1;
                res = Math.max(res, suf[i] + 1);
            } else {
                suf[i] = 1;
            }
        }
        for (int i = 1, pre = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                res = Math.max(res, pre + 1 + suf[i + 1]);
            }
            if (nums[i - 1] <= nums[i]) {
                pre++;
                res = Math.max(res, pre + 1);
            } else {
                pre = 1;
            }
        }
        return res;
    }

    public int longestSubarray1(int[] nums) {
        int n = nums.length;
        int res = 0;
        for (int i = 0, preStart = 0; i < n; ) {
            int start = i;
            i++;
            while (i < n && nums[i - 1] <= nums[i]) {
                i++;
            }
            if (i - start > 1 && start - preStart > 1 && (nums[start - 2] <= nums[start] || nums[start - 1] <= nums[start + 1])) {
                res = Math.max(res, i - preStart);
            } else {
                res = Math.max(res, Math.min(i - start + 1, n));
            }
            preStart = start;
        }
        return res;
    }

}
