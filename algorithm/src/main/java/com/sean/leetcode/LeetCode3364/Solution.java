package com.sean.leetcode.LeetCode3364;

import java.util.List;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-14 06:28
 * @Description: https://leetcode.cn/problems/minimum-positive-sum-subarray
 * 3364. 最小正和子数组
 * 给你一个整数数组 nums 和 两个 整数 l 和 r。
 * 你的任务是找到一个长度在 l 和 r 之间（包含）且和大于 0 的 子数组 的 最小 和。
 * 返回满足条件的子数组的 最小 和。
 * 如果不存在这样的子数组，则返回 -1。
 * 子数组 是数组中的一个连续 非空 元素序列。
 * 1 <= nums.length <= 100
 * 1 <= l <= r <= nums.length
 * -1000 <= nums[i] <= 1000
 */
public class Solution {

    public int minimumSumSubarray(List<Integer> nums, int L, int R) {
        int n = nums.size();
        int[] preSum = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            preSum[i] = preSum[i - 1] + nums.get(i - 1);
        }
        int res = Integer.MAX_VALUE;
        for (int right = L - 1; right < n; right++) {
            for (int len = L; len <= Math.min(R, right + 1); len++) {
                int val = preSum[right + 1] - preSum[right + 1 - len];
                if (val > 0) {
                    res = Math.min(res, val);
                }
            }
        }
        return res == Integer.MAX_VALUE ? -1 : res;
    }

}
