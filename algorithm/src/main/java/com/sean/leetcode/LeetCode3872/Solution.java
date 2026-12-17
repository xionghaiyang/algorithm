package com.sean.leetcode.LeetCode3872;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-17 10:28
 * @Description: https://leetcode.cn/problems/longest-arithmetic-sequence-after-changing-at-most-one-element
 * 3872. 替换最多一个元素后的最长等差子数组
 * 给你一个整数数组 nums。
 * 如果子数组中相邻元素的差值是一个常数，那么这个子数组被称为 等差子数组。
 * 你可以将 nums 中的 最多 一个元素替换为任意一个 整数。
 * 然后，从 nums 中选择一个等差子数组。
 * 返回一个整数，该整数表示你可以选择的 最长 等差子数组的长度。
 * 子数组 是数组中一段连续的元素序列。
 * 4 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^5
 */
public class Solution {

    public int longestArithmetic(int[] nums) {
        int res = 0;
        int n = nums.length, i = 1;
        while (true) {
            int start = i - 1;
            int d = nums[i] - nums[i - 1];
            i++;
            while (i < n && nums[i] - nums[i - 1] == d) {
                i++;
            }
            //[start,i-1]是等差子数组
            //修改nums[start-1]
            if (start >= 2 && nums[start] - nums[start - 2] == d * 2) {
                //等差子数组[start-2,i-1]
                res = Math.max(res, i - start + 2);
            } else {
                //等差子数组[max(start-1,0),i-1]
                res = Math.max(res, i - Math.max(start - 1, 0));
            }
            if (i == n) {
                return res;
            }
            //修改nums[i]
            if (i < n - 1 && nums[i + 1] - nums[i - 1] == d * 2) {
                int j = i + 2;
                while (j < n && nums[j] - nums[j - 1] == d) {
                    j++;
                }
                //等差子数组[start,j-1]
                res = Math.max(res, j - start);
            } else {
                //等差子数组[start,i]
                res = Math.max(res, i - start + 1);
            }
        }
    }

}
