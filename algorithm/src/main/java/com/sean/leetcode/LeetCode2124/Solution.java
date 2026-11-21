package com.sean.leetcode.LeetCode2124;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-22 07:21
 * @Description: https://leetcode.cn/problems/check-if-all-as-appears-before-all-bs
 * 2124. 检查是否所有 A 都在 B 之前
 * 给你一个 仅 由字符 'a' 和 'b' 组成的字符串  s 。
 * 如果字符串中 每个 'a' 都出现在 每个 'b' 之前，返回 true ；否则，返回 false 。
 * 1 <= s.length <= 100
 * s[i] 为 'a' 或 'b'
 */
public class Solution {

    public boolean checkString(String s) {
        boolean findB = false;
        for (char c : s.toCharArray()) {
            if (c == 'a') {
                if (findB) {
                    return false;
                }
            } else {
                findB = true;
            }
        }
        return true;
    }

}
