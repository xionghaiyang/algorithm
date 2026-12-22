package com.sean.leetcode.LeetCode3545;

import java.util.Arrays;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-22 09:44
 * @Description: https://leetcode.cn/problems/minimum-deletions-for-at-most-k-distinct-characters
 * 3545. 不同字符数量最多为 K 时的最少删除数
 * 给你一个字符串 s（由小写英文字母组成）和一个整数 k。
 * 你的任务是删除字符串中的一些字符（可以不删除任何字符），使得结果字符串中的 不同字符数量 最多为 k。
 * 返回为达到上述目标所需删除的 最小 字符数量。
 * 1 <= s.length <= 16
 * 1 <= k <= 16
 * s 仅由小写英文字母组成。
 */
public class Solution {

    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }
        Arrays.sort(cnt);
        int res = 0;
        for (int i = 0; i < 26 - k; i++) {
            res += cnt[i];
        }
        return res;
    }

}
