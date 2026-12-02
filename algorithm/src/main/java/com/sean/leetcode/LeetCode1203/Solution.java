package com.sean.leetcode.LeetCode1203;

import java.util.*;

/**
 * @Author xionghaiyang
 * @Date 2025-09-03 14:21
 * @Description https://leetcode.cn/problems/sort-items-by-groups-respecting-dependencies
 * 1203. 项目管理
 * 有 n 个项目，每个项目或者不属于任何小组，或者属于 m 个小组之一。
 * group[i] 表示第 i 个项目所属的小组，如果第 i 个项目不属于任何小组，则 group[i] 等于 -1。
 * 项目和小组都是从零开始编号的。
 * 可能存在小组不负责任何项目，即没有任何项目属于这个小组。
 * 请你帮忙按要求安排这些项目的进度，并返回排序后的项目列表：
 * 同一小组的项目，排序后在列表中彼此相邻。
 * 项目之间存在一定的依赖关系，我们用一个列表 beforeItems 来表示，其中 beforeItems[i] 表示在进行第 i 个项目前（位于第 i 个项目左侧）应该完成的所有项目。
 * 如果存在多个解决方案，只需要返回其中任意一个即可。
 * 如果没有合适的解决方案，就请返回一个 空列表 。
 * 1 <= m <= n <= 3 * 10^4
 * group.length == beforeItems.length == n
 * -1 <= group[i] <= m - 1
 * 0 <= beforeItems[i].length <= n - 1
 * 0 <= beforeItems[i][j] <= n - 1
 * i != beforeItems[i][j]
 * beforeItems[i] 不含重复元素
 */
public class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<Integer>[] groupItems = new ArrayList[m + n];
        Arrays.setAll(groupItems, e -> new ArrayList<>());
        for (int i = 0; i < n; i++) {
            int g = group[i];
            if (g == -1) {
                g = group[i] = m++;
            }
            groupItems[g].add(i);
        }
        List<Integer>[] groupG = new ArrayList[m];
        Arrays.setAll(groupG, e -> new ArrayList());
        int[] groupInDeg = new int[m];
        List<Integer>[] itemG = new ArrayList[n];
        Arrays.setAll(itemG, e -> new ArrayList<>());
        int[] itemInDeg = new int[n];
        for (int x = 0; x < n; x++) {
            int gx = group[x];
            for (int y : beforeItems.get(x)) {
                int gy = group[y];
                if (gx != gy) {
                    groupG[gy].add(gx);
                    groupInDeg[gx]++;
                } else {
                    itemG[y].add(x);
                    itemInDeg[x]++;
                }
            }
        }
        List<Integer> groupIds = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            groupIds.add(i);
        }
        int[] groupOrder = topSort(groupG, groupInDeg, groupIds);
        if (groupOrder == null) {
            return new int[0];
        }
        int[] res = new int[n];
        int size = 0;
        for (int i : groupOrder) {
            int[] itemOrder = topSort(itemG, itemInDeg, groupItems[i]);
            if (itemOrder == null) {
                return new int[0];
            }
            for (int j : itemOrder) {
                res[size++] = j;
            }
        }
        return res;
    }

    private int[] topSort(List<Integer>[] g, int[] inDeg, List<Integer> subNodes) {
        Queue<Integer> queue = new LinkedList<>();
        for (int x : subNodes) {
            if (inDeg[x] == 0) {
                queue.offer(x);
            }
        }
        int[] res = new int[subNodes.size()];
        int size = 0;
        while (!queue.isEmpty()) {
            int x = queue.poll();
            res[size++] = x;
            for (int y : g[x]) {
                inDeg[y]--;
                if (inDeg[y] == 0) {
                    queue.offer(y);
                }
            }
        }
        if (size < subNodes.size()) {
            return null;
        }
        return res;
    }

}
