package com.sean.leetcode.LeetCode2086;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-07 09:53
 * @Description: https://leetcode.cn/problems/minimum-number-of-food-buckets-to-feed-the-hamsters
 * 2086. 喂食仓鼠的最小食物桶数
 * 给你一个下标从 0 开始的字符串 hamsters ，其中 hamsters[i]  要么是：
 * 'H' 表示有一个仓鼠在下标 i ，或者
 * '.' 表示下标 i 是空的。
 * 你将要在空的位置上添加一定数量的食物桶来喂养仓鼠。
 * 如果仓鼠的左边或右边至少有一个食物桶，就可以喂食它。
 * 更正式地说，如果你在位置 i - 1 或者 i + 1 放置一个食物桶，就可以喂养位置为 i 处的仓鼠。
 * 在 空的位置 放置食物桶以喂养所有仓鼠的前提下，请你返回需要的 最少 食物桶数。
 * 如果无解请返回 -1 。
 */
public class Solution {

    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    res++;
                    i += 2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    res++;
                } else {
                    return -1;
                }
            }
        }
        return res;
    }

}
