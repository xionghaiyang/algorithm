package com.sean.leetcode.LeetCode1992;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-15 09:23
 * @Description: https://leetcode.cn/problems/find-all-groups-of-farmland
 * 1992. 找到所有的农场组
 * 给你一个下标从 0 开始，大小为 m x n 的二进制矩阵 land ，其中 0 表示一单位的森林土地，1 表示一单位的农场土地。
 * 为了让农场保持有序，农场土地之间以矩形的 农场组 的形式存在。
 * 每一个农场组都 仅 包含农场土地。
 * 且题目保证不会有两个农场组相邻，也就是说一个农场组中的任何一块土地都 不会 与另一个农场组的任何一块土地在四个方向上相邻。
 * land 可以用坐标系统表示，其中 land 左上角坐标为 (0, 0) ，右下角坐标为 (m-1, n-1) 。
 * 请你找到所有 农场组 最左上角和最右下角的坐标。
 * 一个左上角坐标为 (r1, c1) 且右下角坐标为 (r2, c2) 的 农场组 用长度为 4 的数组 [r1, c1, r2, c2] 表示。
 * 请你返回一个二维数组，它包含若干个长度为 4 的子数组，每个子数组表示 land 中的一个 农场组 。
 * 如果没有任何农场组，请你返回一个空数组。
 * 可以以 任意顺序 返回所有农场组。
 * m == land.length
 * n == land[i].length
 * 1 <= m, n <= 300
 * land 只包含 0 和 1 。
 * 农场组都是 矩形 的形状。
 */
public class Solution {

    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0 || (j > 0 && land[i][j - 1] == 1) || (i > 0 && land[i - 1][j] == 1)) {
                    continue;
                }
                int r = i;
                while (r + 1 < m && land[r + 1][j] == 1) {
                    r++;
                }
                int c = j;
                while (c + 1 < n && land[i][c + 1] == 1) {
                    c++;
                }
                list.add(new int[]{i, j, r, c});
            }
        }
        int[][] res = new int[list.size()][];
        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }
        return res;
    }

}
