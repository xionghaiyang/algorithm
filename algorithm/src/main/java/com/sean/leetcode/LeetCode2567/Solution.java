package com.sean.leetcode.LeetCode2567;

import java.util.Arrays;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-19 07:33
 * @Description: https://leetcode.cn/problems/minimum-score-by-changing-two-elements
 * 2567. 修改两个元素的最小分数
 * 给你一个下标从 0 开始的整数数组 nums 。
 * nums 的 最小 得分是满足 0 <= i < j < nums.length 的 |nums[i] - nums[j]| 的最小值。
 * nums的 最大 得分是满足 0 <= i < j < nums.length 的 |nums[i] - nums[j]| 的最大值。
 * nums 的分数是 最大 得分与 最小 得分的和。
 * 我们的目标是最小化 nums 的分数。
 * 你 最多 可以修改 nums 中 2 个元素的值。
 * 请你返回修改 nums 中 至多两个 元素的值后，可以得到的 最小分数 。
 * |x| 表示 x 的绝对值。
 * 3 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^9
 */
public class Solution {

    public int minimizeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        return Math.min(Math.min(nums[n - 3] - nums[0], nums[n - 1] - nums[2]), nums[n - 2] - nums[1]);
    }

    public int minimizeSum1(int[] nums) {
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE, min3 = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE, max3 = Integer.MIN_VALUE;
        for (int num : nums) {
            if (num < min1) {
                min3 = min2;
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min3 = min2;
                min2 = num;
            } else if (num < min3) {
                min3 = num;
            }
            if (num > max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max3 = max2;
                max2 = num;
            } else if (num > max3) {
                max3 = num;
            }
        }
        return Math.min(Math.min(max1 - min3, max2 - min2), max3 - min1);
    }

}
