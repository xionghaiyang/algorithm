package com.sean.leetcode.LeetCode1524;

/**
 * @Author xionghaiyang
 * @Date 2024-05-08 20:21
 * @Description https://leetcode.cn/problems/number-of-sub-arrays-with-odd-sum
 * 1524. 和为奇数的子数组数目
 * 给你一个整数数组 arr 。
 * 请你返回和为 奇数 的子数组数目。
 * 由于答案可能会很大，请你将结果对 10^9 + 7 取余后返回。
 * 1 <= arr.length <= 10^5
 * 1 <= arr[i] <= 100
 */
public class Solution {

    private static final int MOD = 1_000_000_007;

    public int numOfSubarrays(int[] arr) {
        long res = 0;
        int[] cnt = {1, 0};
        int s = 0;
        for (int num : arr) {
            s = (s + num) & 1;
            res = (res + cnt[s ^ 1]) % MOD;
            cnt[s]++;
        }
        return (int) res;
    }

}
