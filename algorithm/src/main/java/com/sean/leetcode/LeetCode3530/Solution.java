package com.sean.leetcode.LeetCode3530;

import java.util.*;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-29 14:21
 * @Description: https://leetcode.cn/problems/maximum-profit-from-valid-topological-order-in-dag
 * 3530. 有向无环图中合法拓扑排序的最大利润
 * 给你一个由 n 个节点组成的有向无环图（DAG），节点编号从 0 到 n - 1，通过二维数组 edges 表示，其中 edges[i] = [ui, vi] 表示一条从节点 ui 指向节点 vi 的有向边。
 * 每个节点都有一个对应的 得分 ，由数组 score 给出，其中 score[i] 表示节点 i 的得分。
 * 你需要以 有效的拓扑排序 顺序处理这些节点。
 * 每个节点在处理顺序中被分配一个编号从 1 开始的位置。
 * 将每个节点的得分乘以其在拓扑排序中的位置，然后求和，得到的值称为 利润。
 * 请返回在所有合法拓扑排序中可获得的 最大利润 。
 * 拓扑排序 是一个对 DAG 中所有节点的线性排序，使得每条有向边 u → v 中，节点 u 都出现在 v 之前。
 * 1 <= n == score.length <= 22
 * 1 <= score[i] <= 10^5
 * 0 <= edges.length <= n * (n - 1) / 2
 * edges[i] == [ui, vi] 表示一条从 ui 到 vi 的有向边。
 * 0 <= ui, vi < n
 * ui != vi
 * 输入图 保证 是一个 DAG。
 * 不存在重复的边。
 */
public class Solution {

    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            Arrays.sort(score);
            int res = 0;
            for (int i = 0; i < n; i++) {
                res += score[i] * (i + 1);
            }
            return res;
        }
        int[] pre = new int[n];
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            pre[v] |= 1 << u;
        }
        int[] memo = new int[1 << n];
        return dfs(pre, score, memo, 0);
    }

    private int dfs(int[] pre, int[] score, int[] memo, int s) {
        if (memo[s] > 0) {
            return memo[s];
        }
        int res = 0;
        int i = Integer.bitCount(s);
        for (int j = 0; j < pre.length; j++) {
            if ((s >> j & 1) == 0 && (s | pre[j]) == s) {
                res = Math.max(res, dfs(pre, score, memo, s | 1 << j) + score[j] * (i + 1));
            }
        }
        return memo[s] = res;
    }

}
