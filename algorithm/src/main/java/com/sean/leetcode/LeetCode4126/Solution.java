package com.sean.leetcode.LeetCode4126;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-01 19:29
 * @Description: https://leetcode.cn/problems/count-valid-k-distance-strings
 * 4126. 统计有效的 K 距离字符串数目
 * 给你两个整数 n 和 k。
 * 对于一个由小写英文字母组成、长度为 n 的字符串 s，如果对于每个满足 0 <= i < n - k 的下标 i，s[i] 和 s[i + k] 都 不同，则称 s 是 有效 字符串。
 * 返回长度为 n 的有效字符串的 数量 对 10^9 + 7 取模 的结果。
 * 2 <= n <= 10^5
 * 1 <= k < n
 */
public class Solution {

    private static final int MOD = 1_000_000_007;

    public int countValidStrings(int n, int k) {
        return (int) (pow(26, k) * pow(25, n - k) % MOD);
    }

    private long pow(long x, int n) {
        long res = 1;
        while (n > 0) {
            if ((n & 1) == 1) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
            n >>= 1;
        }
        return res;
    }

}
