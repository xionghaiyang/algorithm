package com.sean.leetcode.LeetCode2295;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-10 07:57
 * @Description: https://leetcode.cn/problems/replace-elements-in-an-array
 * 2295. 替换数组中的元素
 * 给你一个下标从 0 开始的数组 nums ，它包含 n 个 互不相同 的正整数。
 * 请你对这个数组执行 m 个操作，在第 i 个操作中，你需要将数字 operations[i][0] 替换成 operations[i][1] 。
 * 题目保证在第 i 个操作中：
 * operations[i][0] 在 nums 中存在。
 * operations[i][1] 在 nums 中不存在。
 * 请你返回执行完所有操作后的数组。
 * n == nums.length
 * m == operations.length
 * 1 <= n, m <= 10^5
 * nums 中所有数字 互不相同 。
 * operations[i].length == 2
 * 1 <= nums[i], operations[i][0], operations[i][1] <= 106
 * 在执行第 i 个操作时，operations[i][0] 在 nums 中存在。
 * 在执行第 i 个操作时，operations[i][1] 在 nums 中不存在。
 */
public class Solution {

    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }
        for (int[] operation : operations) {
            int i = map.remove(operation[0]), v = operation[1];
            nums[i] = v;
            map.put(v, i);
        }
        return nums;
    }

}
