package com.sean.leetcode.LeetCode3117;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author xionghaiyang
 * @Date 2024-08-16 08:41
 * @Description https://leetcode.cn/problems/minimum-sum-of-values-by-dividing-array
 * 3117. 划分数组得到最小的值之和
 * 给你两个数组 nums 和 andValues，长度分别为 n 和 m。
 * 数组的 值 等于该数组的 最后一个 元素。
 * 你需要将 nums 划分为 m 个 不相交的连续子数组 ，对于第 ith 个子数组 [li, ri]，
 * 子数组元素的按位 AND 运算结果等于 andValues[i]，换句话说，
 * 对所有的 1 <= i <= m，nums[li] & nums[li + 1] & ... & nums[ri] == andValues[i] ，其中 & 表示按位 AND 运算符。
 * 返回将 nums 划分为 m 个子数组所能得到的可能的 最小 子数组 值 之和。
 * 如果无法完成这样的划分，则返回 -1 。
 * 1 <= n == nums.length <= 10^4
 * 1 <= m == andValues.length <= min(n, 10)
 * 1 <= nums[i] < 10^5
 * 0 <= andValues[j] < 10^5
 */
public class Solution {

    public int minimumValueSum(int[] nums, int[] andValues) {
        int res = process(nums, andValues, new HashMap<>(), 0, 0, -1);
        return res < Integer.MAX_VALUE / 2 ? res : -1;
    }

    private int process(int[] nums, int[] andValues, Map<Long, Integer> map, int i, int j, int and) {
        int n = nums.length, m = andValues.length;
        if (n - i < m - j) {
            return Integer.MAX_VALUE / 2;
        }
        if (j == m) {
            return i == n ? 0 : Integer.MAX_VALUE / 2;
        }
        and &= nums[i];
        long mask = (long) i << 36 | (long) j << 32 | and;
        if (map.containsKey(mask)) {
            return map.get(mask);
        }
        int res = process(nums, andValues, map, i + 1, j, and);
        if (and == andValues[j]) {
            res = Math.min(res, process(nums, andValues, map, i + 1, j + 1, -1) + nums[i]);
        }
        map.put(mask, res);
        return res;
    }

}
