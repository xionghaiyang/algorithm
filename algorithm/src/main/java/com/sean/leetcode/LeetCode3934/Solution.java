package com.sean.leetcode.LeetCode3934;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-25 05:40
 * @Description: https://leetcode.cn/problems/smallest-unique-subarray
 * 3934. 最短唯一子数组
 * 给你一个整数数组 nums 。
 * 找出 nums 中与其他任何 子数组 均 不 相同 的 子数组 的 最小 长度。
 * 返回一个整数，表示此类 子数组 的 最小可能长度 。
 * 子数组 是数组中的一个连续的非空元素序列。
 * 如果两个 子数组 具有相同的长度，并且对应位置的元素也相同，则认为这两个 子数组 是相同的。
 * 1 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^5
 */
public class Solution {

    public int smallestUniqueSubarray(int[] nums) {
        final long mod = 1_000_000_007L;
        final long base = 911_382_323L;
        int n = nums.length;
        long[] h = new long[n + 1];
        long[] p = new long[n + 1];
        p[0] = 1;
        for (int i = 0; i < n; i++) {
            h[i + 1] = (h[i] * base + nums[i]) % mod;
            p[i + 1] = p[i] * base % mod;
        }
        int left = 1, right = n, res = 1;
        while (left <= right) {
            int mid = left + ((right - left) >> 1);
            if (check(h, p, mod, n, mid)) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return res;
    }

    private boolean check(long[] h, long[] p, long mod, int n, int len) {
        Map<Long, Integer> map = new HashMap<>();
        for (int left = 0; left + len <= n; left++) {
            int right = left + len;
            long key = (h[right] - h[left] * p[len] % mod + mod) % mod;
            map.merge(key, 1, Integer::sum);
        }
        for (int times : map.values()) {
            if (times == 1) {
                return true;
            }
        }
        return false;
    }

}
