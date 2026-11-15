package com.sean.leetcode.LeetCode4112;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-15 19:31
 * @Description: https://leetcode.cn/problems/maximize-score-after-zeroing-subtrees
 * 4112. 将子树置零后的最大得分
 * 给你一个长度为 n 的整数数组 parent，表示一棵节点编号从 0 到 n - 1 的有根树，其中 parent[i] 表示节点 i 的父节点。
 * 树的根节点为节点 0，因此 parent[0] = -1。
 * 另给你两个长度均为 n 的整数数组 op 和 score，其中 op[i] 决定节点 i 允许执行的操作，score[i] 表示该节点的分数。
 * 你需要按照以下规则处理每个 非叶节点 i：
 * 如果 op[i] = 0，你可以选择节点 i 的 至多 一个子节点，并将以该子节点为根的 子树 中所有节点的分数设为 0。
 * 如果 op[i] = 1，你必须选择节点 i 的 恰好 一个子节点，并将以该子节点为根的子树中所有节点的分数设为 0。
 * 每个非叶节点都必须恰好处理一次。
 * 你可以按任意顺序处理这些节点。
 * 返回执行这些操作后，所有节点分数之和的 最大可能值。
 * 叶节点 是没有子节点的节点。
 * 以某个节点为根的 子树 由该节点及其所有后代节点组成。
 * 1 <= n <= 10^5
 * n == parent.length == op.length == score.length
 * parent[0] == -1
 * 对于所有 i 在 [1, n - 1] 范围内，均有 0 <= parent[i] <= n - 1
 * 0 <= op[i] <= 1
 * -10^4 <= score[i] <= 10^4
 * 输入保证数组 parent 表示一棵以节点 0 为根的合法树。
 */
public class Solution {

    public int maxScore(int[] parent, int[] op, int[] score) {
        int n = parent.length;
        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, e -> new ArrayList<>());
        for (int i = 1; i < n; i++) {
            g[parent[i]].add(i);
        }
        return process(g, op, score, 0);
    }

    private int process(List<Integer>[] g, int[] op, int[] score, int u) {
        int sum = score[u];
        if (g[u].isEmpty()) {
            return sum;
        }
        int min = Integer.MAX_VALUE;
        for (int v : g[u]) {
            int s = process(g, op, score, v);
            sum += s;
            min = Math.min(min, s);
        }
        if (min < 0 || op[u] > 0) {
            sum -= min;
        }
        return sum;
    }

}
