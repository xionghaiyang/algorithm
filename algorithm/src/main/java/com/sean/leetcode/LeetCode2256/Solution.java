package com.sean.leetcode.LeetCode2256;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-08 08:37
 * @Description: https://leetcode.cn/problems/minimum-average-difference
 * 2256. 最小平均差
 * 给你一个下标从 0 开始长度为 n 的整数数组 nums 。
 * 下标 i 处的 平均差 指的是 nums 中 前 i + 1 个元素平均值和 后 n - i - 1 个元素平均值的 绝对差 。
 * 两个平均值都需要 向下取整 到最近的整数。
 * 请你返回产生 最小平均差 的下标。
 * 如果有多个下标最小平均差相等，请你返回 最小 的一个下标。
 * 注意：
 * 两个数的 绝对差 是两者差的绝对值。
 * n 个元素的平均值是 n 个元素之 和 除以（整数除法） n 。
 * 0 个元素的平均值视为 0 。
 * 1 <= nums.length <= 10^5
 * 0 <= nums[i] <= 10^5
 */
public class Solution {

    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int num : nums) {
            total += num;
        }
        int res = 0;
        long sum = 0, minDiff = Long.MAX_VALUE;
        for (int i = 0; i < n - 1; i++) {
            sum += nums[i];
            long diff = Math.abs(sum / (i + 1) - (total - sum) / (n - i - 1));
            if (diff < minDiff) {
                minDiff = diff;
                res = i;
            }
        }
        long diff = total / n;
        if (diff < minDiff) {
            res = n - 1;
        }
        return res;
    }

}
