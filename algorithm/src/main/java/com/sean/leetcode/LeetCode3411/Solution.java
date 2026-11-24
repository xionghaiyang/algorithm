package com.sean.leetcode.LeetCode3411;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-24 09:01
 * @Description: https://leetcode.cn/problems/maximum-subarray-with-equal-products
 * 3411. 最长乘积等价子数组
 * 给你一个由 正整数 组成的数组 nums。
 * 如果一个数组 arr 满足 prod(arr) == lcm(arr) * gcd(arr)，则称其为 乘积等价数组 ，其中：
 * prod(arr) 表示 arr 中所有元素的乘积。
 * gcd(arr) 表示 arr 中所有元素的最大公因数 (GCD)。
 * lcm(arr) 表示 arr 中所有元素的最小公倍数 (LCM)。
 * 返回数组 nums 的 最长 乘积等价 子数组 的长度。
 * 2 <= nums.length <= 100
 * 1 <= nums[i] <= 10
 */
public class Solution {

    public int maxLength(int[] nums) {
        int n = nums.length;
        int res = 2;
        for (int left = 0, right = 0, mul = 1; right < n; right++) {
            while (gcd(mul, nums[right]) > 1) {
                mul /= nums[left++];
            }
            mul *= nums[right];
            res = Math.max(res, right - left + 1);
        }
        return res;
    }

    private int gcd(int a, int b) {
        return a != 0 ? gcd(b % a, a) : b;
    }

}
