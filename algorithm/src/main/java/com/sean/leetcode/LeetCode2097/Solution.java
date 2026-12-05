package com.sean.leetcode.LeetCode2097;

import java.util.*;

/**
 * @Author: xionghaiyang
 * @Date: 2024-01-18 14:56
 * @Description: https://leetcode.cn/problems/valid-arrangement-of-pairs
 * 2097. 合法重新排列数对
 * 给你一个下标从 0 开始的二维整数数组 pairs ，其中 pairs[i] = [starti, endi] 。
 * 如果 pairs 的一个重新排列，满足对每一个下标 i （ 1 <= i < pairs.length ）都有 endi-1 == starti ，
 * 那么我们就认为这个重新排列是 pairs 的一个 合法重新排列 。
 * 请你返回 任意一个 pairs 的合法重新排列。
 * 注意：数据保证至少存在一个 pairs 的合法重新排列。
 * 1 <= pairs.length <= 10^5
 * pairs[i].length == 2
 * 0 <= starti, endi <= 10^9
 * starti != endi
 * pairs 中不存在一模一样的数对。
 * 至少 存在 一个合法的 pairs 重新排列。
 */
public class Solution {

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> edges = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        for (int[] pair : pairs) {
            int x = pair[0], y = pair[1];
            edges.computeIfAbsent(x, e -> new ArrayList<>()).add(y);
            inDeg.merge(y, 1, Integer::sum);
            outDeg.merge(x, 1, Integer::sum);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : outDeg.entrySet()) {
            int x = entry.getKey(), occ = entry.getValue();
            if (occ == inDeg.getOrDefault(x, 0) + 1) {
                start = x;
                break;
            }
        }
        List<int[]> res = new ArrayList<>();
        dfs(edges, res, start);
        Collections.reverse(res);
        return res.toArray(new int[0][]);
    }

    private void dfs(Map<Integer, List<Integer>> edges, List<int[]> res, int u) {
        List<Integer> neighbors = edges.getOrDefault(u, new ArrayList<>());
        while (!neighbors.isEmpty()) {
            int v = neighbors.remove(neighbors.size() - 1);
            dfs(edges, res, v);
            res.add(new int[]{u, v});
        }
    }

}
