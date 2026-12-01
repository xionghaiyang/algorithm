package com.sean.leetcode.LeetCode4127;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-01 19:36
 * @Description: https://leetcode.cn/problems/maximum-billboard-revenue
 * 4127. 最大广告牌收益
 * 给你一个 严格递增 的整数数组 positions，其中 positions[i] 是城市 i 在一条直线上的位置，以及一个整数数组 revenue，其中 revenue[i] 是在城市 i 建造普通广告牌所能获得的收益。
 * 同时给你两个整数 gap 和 boost。
 * 你可以在每个城市 最多 建造一个广告牌。任意两个广告牌之间的距离必须 至少 为 gap，其中城市 i 和城市 j 之间的距离为 abs(positions[i] - positions[j])。
 * 你 最多 可以将其中一个建造的广告牌设为 数字广告牌 。
 * 在城市 i 的数字广告牌可以获得 boost * revenue[i] 的收益，而不是 revenue[i]，但它与任何其他广告牌之间的距离必须 至少 为 2 * gap。
 * 返回所能获得的 最大 总收益。
 * 如果一个数组的每个元素都 严格大于 它 前一个 元素（如果存在），则称该数组是 严格递增 的。
 * 1 <= positions.length == revenue.length <= 10^5
 * 1 <= positions[i], revenue[i] <= 10^5
 * 1 <= gap, boost <= 10^5
 * positions 按严格递增顺序排序
 */
public class Solution {

    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;
        long[][] f = new long[n + 1][3];
        for (int i = 0, k = 0, k2 = 0; i < n; i++) {
            while (positions[k] <= positions[i] - gap) {
                k++;
            }
            while (positions[k2] <= positions[i] - gap * 2) {
                k2++;
            }
            f[i + 1][0] = Math.max(f[i][0], f[k][0] + revenue[i]);
            f[i + 1][1] = Math.max(f[i][1], f[k2][0] + (long) boost * revenue[i]);
            f[i + 1][2] = Math.max(f[i][2], Math.max(f[k][2], f[k2][1]) + revenue[i]);
        }
        return Math.max(f[n][1], f[n][2]);
    }

}
