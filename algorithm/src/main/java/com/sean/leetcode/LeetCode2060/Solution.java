package com.sean.leetcode.LeetCode2060;

import java.util.Arrays;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-21 12:51
 * @Description: https://leetcode.cn/problems/check-if-an-original-string-exists-given-two-encoded-strings
 * 2060. 同源字符串检测
 * 原字符串由小写字母组成，可以按下述步骤编码：
 * 任意将其 分割 为由若干 非空 子字符串组成的一个 序列 。
 * 任意选择序列中的一些元素（也可能不选择），然后将这些元素替换为元素各自的长度（作为一个数字型的字符串）。
 * 重新 顺次连接 序列，得到编码后的字符串。
 * 例如，编码 "abcdefghijklmnop" 的一种方法可以描述为：
 * 将原字符串分割得到一个序列：["ab", "cdefghijklmn", "o", "p"] 。
 * 选出其中第二个和第三个元素并分别替换为它们自身的长度。
 * 序列变为 ["ab", "12", "1", "p"] 。
 * 重新顺次连接序列中的元素，得到编码后的字符串："ab121p" 。
 * 给你两个编码后的字符串 s1 和 s2 ，由小写英文字母和数字 1-9 组成。
 * 如果存在能够同时编码得到 s1 和 s2 原字符串，返回 true ；否则，返回 false。
 * 注意：生成的测试用例满足 s1 和 s2 中连续数字数不超过 3 。
 * 1 <= s1.length, s2.length <= 40
 * s1 和 s2 仅由数字 1-9 和小写英文字母组成
 * s1 和 s2 中连续数字数不超过 3
 */
public class Solution {

    public boolean possiblyEquals(String s1, String s2) {
        char[] str1 = s1.toCharArray();
        char[] str2 = s2.toCharArray();
        int m = str1.length, n = str2.length;
        int[][][][] memo = new int[m + 1][n + 1][2][1000];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                for (int k = 0; k < 2; k++) {
                    Arrays.fill(memo[i][j][k], -1);
                }
            }
        }
        return dfs(str1, str2, memo, 0, 0, 0, 0);
    }

    private boolean dfs(char[] str1, char[] str2, int[][][][] memo, int i, int j, int which, int rest) {
        int m = str1.length, n = str2.length;
        if (memo[i][j][which][rest] != -1) {
            return memo[i][j][which][rest] == 1;
        }
        boolean res = false;
        if (which == 0) {
            if (j == n) {
                res = (i == m && rest == 0);
            } else if (Character.isLetter(str2[j])) {
                if (rest == 0 && i != m && Character.isLetter(str1[i])) {
                    res = (str1[i] == str2[j] ? dfs(str1, str2, memo, i + 1, j + 1, 0, 0) : false);
                } else {
                    res = (rest >= 1 ? dfs(str1, str2, memo, i, j + 1, 0, rest - 1) : dfs(str1, str2, memo, i, j + 1, 1, 1));
                }
            } else {
                int x = 0, k = j;
                while (k < n && Character.isDigit(str2[k])) {
                    x = x * 10 + (str2[k] - '0');
                    if ((rest >= x && dfs(str1, str2, memo, i, k + 1, 0, rest - x)) || (rest < x && dfs(str1, str2, memo, i, k + 1, 1, x - rest))) {
                        res = true;
                        break;
                    }
                    k++;
                }
            }
        } else {
            if (i == m) {
                res = (j == n && rest == 0);
            } else if (Character.isLetter(str1[i])) {
                if (rest == 0 && j != n && Character.isLetter(str2[j])) {
                    res = (str1[i] == str2[j] ? dfs(str1, str2, memo, i + 1, j + 1, 0, 0) : false);
                } else {
                    res = (rest >= 1 ? dfs(str1, str2, memo, i + 1, j, 1, rest - 1) : dfs(str1, str2, memo, i + 1, j, 0, 1));
                }
            } else {
                int x = 0, k = i;
                while (k < m && Character.isDigit(str1[k])) {
                    x = x * 10 + (str1[k] - '0');
                    if ((rest >= x && dfs(str1, str2, memo, k + 1, j, 1, rest - x)) || (rest < x && dfs(str1, str2, memo, k + 1, j, 0, x - rest))) {
                        res = true;
                        break;
                    }
                    k++;
                }
            }
        }
        memo[i][j][which][rest] = res ? 1 : 0;
        return res;
    }

}
