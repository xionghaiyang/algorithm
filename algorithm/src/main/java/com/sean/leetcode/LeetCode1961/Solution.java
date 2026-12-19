package com.sean.leetcode.LeetCode1961;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-19 14:47
 * @Description: https://leetcode.cn/problems/check-if-string-is-a-prefix-of-array
 * 1961. 检查字符串是否为数组前缀
 * 给你一个字符串 s 和一个字符串数组 words ，请你判断 s 是否为 words 的 前缀字符串 。
 * 字符串 s 要成为 words 的 前缀字符串 ，需要满足：s 可以由 words 中的前 k（k 为 正数 ）个字符串按顺序相连得到，且 k 不超过 words.length 。
 * 如果 s 是 words 的 前缀字符串 ，返回 true ；否则，返回 false 。
 * 1 <= words.length <= 100
 * 1 <= words[i].length <= 20
 * 1 <= s.length <= 1000
 * words[i] 和 s 仅由小写英文字母组成
 */
public class Solution {

    public boolean isPrefixString(String s, String[] words) {
        int n = s.length(), i = 0;
        for (String word : words) {
            for (char c : word.toCharArray()) {
                if (i < n && c == s.charAt(i)) {
                    i++;
                } else {
                    return false;
                }
            }
            if (i == n) {
                return true;
            }
        }
        return false;
    }

}
