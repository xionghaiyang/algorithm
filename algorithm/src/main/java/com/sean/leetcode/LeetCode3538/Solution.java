package com.sean.leetcode.LeetCode3538;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-14 18:30
 * @Description: https://leetcode.cn/problems/merge-operations-for-minimum-travel-time
 * 3538. 合并得到最小旅行时间
 * 给你一个长度为 l 公里的直路，一个整数 n，一个整数 k 和 两个 长度为 n 的整数数组 position 和 time 。
 * 数组 position 列出了路标的位置（单位：公里），并且是 严格 升序排列的（其中 position[0] = 0 且 position[n - 1] = l）。
 * 每个 time[i] 表示从 position[i] 到 position[i + 1] 之间行驶 1 公里所需的时间（单位：分钟）。
 * 你 必须 执行 恰好 k 次合并操作。
 * 在一次合并中，你可以选择两个相邻的路标，下标为 i 和 i + 1（其中 i > 0 且 i + 1 < n），并且：
 * 更新索引为 i + 1 的路标，使其时间变为 time[i] + time[i + 1]。
 * 删除索引为 i 的路标。
 * 返回经过 恰好 k 次合并后从 0 到 l 的 最小总旅行时间（单位：分钟）。
 * 1 <= l <= 10^5
 * 2 <= n <= min(l + 1, 50)
 * 0 <= k <= min(n - 2, 10)
 * position.length == n
 * position[0] = 0 和 position[n - 1] = l
 * position 是严格升序排列的。
 * time.length == n
 * 1 <= time[i] <= 100​
 * 1 <= sum(time) <= 100​​​​​​
 */
public class Solution {

    public int minTravelTime(int l, int n, int k, int[] position, int[] time) {
        int[] s = new int[n];
        for (int i = 0; i < n - 1; i++) {
            s[i + 1] = s[i] + time[i];
        }
        return dfs(position, s, new int[n - 1][k + 1][k + 1], 0, 0, k);
    }

    private int dfs(int[] position, int[] s, int[][][] memo, int j, int sz, int leftK) {
        int n = position.length;
        if (j == n - 1) {
            return leftK > 0 ? Integer.MAX_VALUE / 2 : 0;
        }
        if (memo[j][sz][leftK] > 0) {
            return memo[j][sz][leftK];
        }
        int res = Integer.MAX_VALUE;
        int t = s[j + 1] - s[j - sz];
        for (int k = j + 1; k < Math.min(n, j + 2 + leftK); k++) {
            res = Math.min(res, dfs(position, s, memo, k, k - j - 1, leftK - (k - j - 1)) + (position[k] - position[j]) * t);
        }
        return memo[j][sz][leftK] = res;
    }

}
