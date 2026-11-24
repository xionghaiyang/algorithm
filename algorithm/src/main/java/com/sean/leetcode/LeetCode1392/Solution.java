package com.sean.leetcode.LeetCode1392;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-25 05:55
 * @Description: https://leetcode.cn/problems/longest-happy-prefix
 * 1392. 最长快乐前缀
 * 「快乐前缀」 是在原字符串中既是 非空 前缀也是后缀（不包括原字符串自身）的字符串。
 * 给你一个字符串 s，请你返回它的 最长快乐前缀。
 * 如果不存在满足题意的前缀，则返回一个空字符串 "" 。
 * 1 <= s.length <= 10^5
 * s 只含有小写英文字母
 */
public class Solution {

    public String longestPrefix(String s) {
        int n = s.length();
        long prefix = 0, suffix = 0, base = 31, mod = 1_000_000_007, mul = 1;
        int happy = 0;
        for (int i = 1; i < n; i++) {
            prefix = (prefix * base + (s.charAt(i - 1) - 'a')) % mod;
            suffix = (suffix + (s.charAt(n - i) - 'a') * mul) % mod;
            if (prefix == suffix) {
                happy = i;
            }
            mul = mul * base % mod;
        }
        return s.substring(0, happy);
    }

}
