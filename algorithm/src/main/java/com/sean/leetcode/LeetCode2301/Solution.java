package com.sean.leetcode.LeetCode2301;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-09 07:45
 * @Description: https://leetcode.cn/problems/match-substring-after-replacement
 * 2301. 替换字符后匹配
 * 给你两个字符串 s 和 sub 。
 * 同时给你一个二维字符数组 mappings ，其中 mappings[i] = [oldi, newi] 表示你可以将 sub 中任意数目的 oldi 字符替换为 newi 。
 * sub 中每个字符 不能 被替换超过一次。
 * 如果使用 mappings 替换 0 个或者若干个字符，可以将 sub 变成 s 的一个子字符串，请你返回 true，否则返回 false 。
 * 一个 子字符串 是字符串中连续非空的字符序列。
 * 1 <= sub.length <= s.length <= 5000
 * 0 <= mappings.length <= 1000
 * mappings[i].length == 2
 * oldi != newi
 * s 和 sub 只包含大写和小写英文字母和数字。
 * oldi 和 newi 是大写、小写字母或者是个数字。
 */
public class Solution {

    public boolean matchReplacement(String S, String SUB, char[][] mappings) {
        boolean[][] canReplace = new boolean['z' + 1]['z' + 1];
        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }
        char[] s = S.toCharArray();
        char[] sub = SUB.toCharArray();
        int m = s.length, n = sub.length;
        next:
        for (int i = 0; i <= m - n; i++) {
            for (int j = 0; j < n; j++) {
                char c = s[i + j];
                if (sub[j] != c && !canReplace[sub[j]][c]) {
                    continue next;
                }
            }
            return true;
        }
        return false;
    }

}
