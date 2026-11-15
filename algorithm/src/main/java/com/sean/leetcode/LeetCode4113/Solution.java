package com.sean.leetcode.LeetCode4113;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-15 19:41
 * @Description: https://leetcode.cn/problems/game-of-divisible-sums
 * 4113. 整除和博弈
 * Alice 和 Bob 正在用一个整数数组 nums 玩游戏。Alice 先手。
 * 每个回合，当前玩家可以取走并移除 最左边的一个元素 ，或者在至少还剩两个元素时，取走并移除 最左边的两个元素。
 * 本回合取走的元素之 和 决定接下来由谁行动：
 * 如果该总和能被 3 整除，则接下来由另一位玩家行动。
 * 否则，当前玩家继续行动。
 * 一位玩家的 得分 是其取走的所有元素的值之和。
 * 两位玩家都采用最优策略，各自力求 最大化 自己的得分。
 * 当所有元素都被取走时，游戏结束。
 * 返回 Alice 的得分 减去 Bob 的得分。
 * 1 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^9
 */
public class Solution {

    public long maxDifference(int[] nums) {
        int n = nums.length;
        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = nums[i] % 3 == 0 ? nums[i] - dp[i + 1] : nums[i] + dp[i + 1];
            if (i + 1 < n) {
                int x = nums[i] + nums[i + 1];
                dp[i] = Math.max(dp[i], x % 3 == 0 ? x - dp[i + 2] : x + dp[i + 2]);
            }
        }
        return dp[0];
    }

}
