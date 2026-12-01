package com.sean.leetcode.LeetCode1201;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-01 08:18
 * @Description: https://leetcode.cn/problems/ugly-number-iii
 * 1201. 丑数 III
 * 丑数是可以被 a 或 b 或 c 整除的 正整数 。
 * 给你四个整数：n 、a 、b 、c ，请你设计一个算法来找出第 n 个丑数。
 * 1 <= n, a, b, c <= 10^9
 * 1 <= a * b * c <= 10^18
 * 本题结果在 [1, 2 * 10^9] 的范围内
 */
public class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {
        long lab = lcm(a, b), lac = lcm(a, c), lbc = lcm(b, c), labc = lcm(lab, c);
        long left = 1, right = 2_000_000_000L, res = -1;
        while (left <= right) {
            long mid = left + ((right - left) >> 1);
            if (count(a, b, c, lab, lac, lbc, labc, mid) >= n) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return (int) res;
    }

    private long count(long a, long b, long c, long lab, long lac, long lbc, long labc, long x) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    private long gcd(long x, long y) {
        return x != 0 ? gcd(y % x, x) : y;
    }

}
