package com.sean.leetcode.LeetCode2478;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-14 17:43
 * @Description: https://leetcode.cn/problems/number-of-beautiful-partitions
 * 2478. 完美分割的方案数
 * 给你一个字符串 s ，每个字符是数字 '1' 到 '9' ，再给你两个整数 k 和 minLength 。
 * 如果对 s 的分割满足以下条件，那么我们认为它是一个 完美 分割：
 * s 被分成 k 段互不相交的子字符串。
 * 每个子字符串长度都 至少 为 minLength 。
 * 每个子字符串的第一个字符都是一个 质数 数字，最后一个字符都是一个 非质数 数字。
 * 质数数字为 '2' ，'3' ，'5' 和 '7' ，剩下的都是非质数数字。
 * 请你返回 s 的 完美 分割数目。
 * 由于答案可能很大，请返回答案对 10^9 + 7 取余 后的结果。
 * 一个 子字符串 是字符串中一段连续字符串序列。
 * 1 <= k, minLength <= s.length <= 1000
 * s 每个字符都为数字 '1' 到 '9' 之一。
 */
public class Solution {

    private static final int MOD = 1_000_000_007;

    public int beautifulPartitions(String s, int k, int minLength) {
        int n = s.length();
        char[] str = s.toCharArray();
        if (minLength * k > n || !isPrime(str[0]) || isPrime(str[n - 1])) {
            return 0;
        }
        //f[i][j]:把s的前j个字符分割成i段的分割数
        int[][] f = new int[k + 1][n + 1];
        f[0][0] = 1;
        for (int i = 1; i <= k; i++) {
            int sum = 0;
            for (int j = minLength * i; j <= n - minLength * (k - i); j++) {
                if (canPartition(str, j - minLength)) {
                    sum = (sum + f[i - 1][j - minLength]) % MOD;
                }
                if (canPartition(str, j)) {
                    f[i][j] = sum;
                }
            }
        }
        return f[k][n];
    }

    private boolean isPrime(char c) {
        return c == '2' || c == '3' || c == '5' || c == '7';
    }

    //判断是否可以在j-1和j之间分割
    private boolean canPartition(char[] str, int j) {
        return j == 0 || j == str.length || (!isPrime(str[j - 1]) && isPrime(str[j]));
    }

}
