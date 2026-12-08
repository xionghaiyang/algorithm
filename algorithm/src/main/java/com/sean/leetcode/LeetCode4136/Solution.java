package com.sean.leetcode.LeetCode4136;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-08 10:07
 * @Description: https://leetcode.cn/problems/minimum-operations-to-make-array-palindromic
 * 4136. 使数组变为回文数组的最少操作次数
 * 给你一个整数数组 nums。
 * 你可以执行下述操作 任意 次（包括零次）：
 * 选择两个整数 x 和 y，将 nums 中所有值为 x 的元素替换为 y。
 * 返回将 nums 变成 回文数组 所需的 最少操作次数。
 * 如果一个数组从左到右和从右到左读取的结果相同，则称它为 回文数组。
 * 1 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^9
 */
public class Solution {

    private Map<Integer, Integer> parent = new HashMap<>();

    private int find(int x) {
        parent.putIfAbsent(x, x);
        if (x != parent.get(x)) {
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }

    public int minOperations(int[] nums) {
        int res = 0;
        for (int left = 0, right = nums.length - 1; left < right; left++, right--) {
            int x = find(nums[left]), y = find(nums[right]);
            if (x != y) {
                parent.put(x, y);
                res++;
            }
        }
        return res;
    }

}
