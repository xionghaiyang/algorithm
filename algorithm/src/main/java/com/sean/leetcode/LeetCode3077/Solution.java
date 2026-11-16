package com.sean.leetcode.LeetCode3077;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-16 17:07
 * @Description: https://leetcode.cn/problems/maximum-strength-of-k-disjoint-subarrays
 * 3077. K 个不相交子数组的最大能量值
 * 给你一个长度为 n 下标从 0 开始的整数数组 nums 和一个 正奇数 整数 k 。
 * x 个子数组的能量值定义为 strength = sum[1] * x - sum[2] * (x - 1) + sum[3] * (x - 2) - sum[4] * (x - 3) + ... + sum[x] * 1 ，其中 sum[i] 是第 i 个子数组的和。
 * 更正式的，能量值是满足 1 <= i <= x 的所有 i 对应的 (-1)^(i+1) * sum[i] * (x - i + 1) 之和。
 * 你需要在 nums 中选择 k 个 不相交子数组 ，使得 能量值最大 。
 * 请你返回可以得到的 最大能量值 。
 * 注意，选出来的所有子数组 不 需要覆盖整个数组。
 * 1 <= n <= 10^4
 * -10^9 <= nums[i] <= 10^9
 * 1 <= k <= n
 * 1 <= n * k <= 10^6
 * k 是奇数。
 */
public class Solution {

    public long maximumStrength(int[] nums, int k) {
        int n = nums.length;
        long[] preSum = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            preSum[i] = preSum[i - 1] + nums[i - 1];
        }
        //f[i][j]:nums[0,j-1]中选出i个不相交非空连续子数组的最大能量值
        long[][] f = new long[k + 1][n + 1];
        for (int i = 1; i <= k; i++) {
            f[i][i - 1] = Long.MIN_VALUE;
            long max = Long.MIN_VALUE;
            int w = (k - i + 1) * ((i & 1) == 1 ? 1 : -1);
            for (int j = i; j <= n - k + i; j++) {
                max = Math.max(max, f[i - 1][j - 1] - preSum[j - 1] * w);
                f[i][j] = Math.max(f[i][j - 1], preSum[j] * w + max);
            }
        }
        return f[k][n];
    }

}
