package com.sean.leetcode.LeetCode3983;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-11 13:42
 * @Description: https://leetcode.cn/problems/subsequence-after-one-replacement
 * 3983. 一次替换后的子序列
 * 给你两个由小写英文字母组成的字符串 s 和 t。
 * 你最多可以选择 s 中的一个下标，并将该下标处的字符 替换 为任意小写英文字母。
 * 如果可以使 s 成为 t 的一个 子序列，则返回 true；否则返回 false。
 * 子序列 是指通过删除另一个字符串中的某些字符或不删除任何字符，并且不改变剩余字符相对顺序后得到的字符串。
 * 1 <= s.length, t.length <= 10^5
 * s 和 t 仅由小写英文字母组成。
 */
public class Solution {

    public boolean canMakeSubsequence(String S, String T) {
        char[] s = S.toCharArray();
        char[] t = T.toCharArray();
        int m = s.length, n = t.length;
        if (m > n) {
            return false;
        }
        int a = 0, b = 0;
        for (int i = 0; i < n; i++) {
            char c = t[i];
            b = Math.max(a + 1, b < m && c == s[b] ? b + 1 : b);
            if (a < m && c == s[a]) {
                a++;
            }
        }
        return b >= m;
    }

}
