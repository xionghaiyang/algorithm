package com.sean.leetcode.LeetCode1796;

/**
 * @Author: xionghaiyang
 * @Date: 2022-12-03 22:19
 * @Description: https://leetcode.cn/problems/second-largest-digit-in-a-string
 * 1796. 字符串中第二大的数字
 * 给你一个混合字符串 s ，请你返回 s 中 第二大 的数字，如果不存在第二大的数字，请你返回 -1 。
 * 混合字符串 由小写英文字母和数字组成。
 * 1 <= s.length <= 500
 * s 只包含小写英文字母和（或）数字。
 */
public class Solution {

    public int secondHighest(String s) {
        int first = -1, second = -1;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int cur = c - '0';
                if (cur > first) {
                    second = first;
                    first = cur;
                } else if (cur < first && cur > second) {
                    second = cur;
                }
            }
        }
        return second;
    }

}
