package com.sean.leetcode.LeetCode2088;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-14 09:32
 * @Description: https://leetcode.cn/problems/count-fertile-pyramids-in-a-land
 * 2088. 统计农场中肥沃金字塔的数目
 * 有一个 矩形网格 状的农场，划分为 m 行 n 列的单元格。
 * 每个格子要么是 肥沃的 （用 1 表示），要么是 贫瘠 的（用 0 表示）。
 * 网格图以外的所有与格子都视为贫瘠的。
 * 农场中的 金字塔 区域定义如下：
 * 区域内格子数目 大于 1 且所有格子都是 肥沃的 。
 * 金字塔 顶端 是这个金字塔 最上方 的格子。
 * 金字塔的高度是它所覆盖的行数。
 * 令 (r, c) 为金字塔的顶端且高度为 h ，那么金字塔区域内包含的任一格子 (i, j) 需满足 r <= i <= r + h - 1 且 c - (i - r) <= j <= c + (i - r) 。
 * 一个 倒金字塔 类似定义如下：
 * 区域内格子数目 大于 1 且所有格子都是 肥沃的 。
 * 倒金字塔的 顶端 是这个倒金字塔 最下方 的格子。
 * 倒金字塔的高度是它所覆盖的行数。
 * 令 (r, c) 为金字塔的顶端且高度为 h ，那么金字塔区域内包含的任一格子 (i, j) 需满足 r - h + 1 <= i <= r 且 c - (r - i) <= j <= c + (r - i) 。
 * 下图展示了部分符合定义和不符合定义的金字塔区域。
 * 黑色区域表示肥沃的格子。
 * m == grid.length
 * n == grid[i].length
 * 1 <= m, n <= 1000
 * 1 <= m * n <= 10^5
 * grid[i][j] 要么是 0 ，要么是 1 。
 */
public class Solution {

    public int countPyramids(int[][] grid) {
        int res = process(grid);
        reverse(grid);
        res += process(grid);
        return res;
    }

    private int process(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] memo = new int[m][n];
        int res = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                res += Math.max(dfs(grid, memo, i, j) - 1, 0);
            }
        }
        return res;
    }

    private int dfs(int[][] grid, int[][] memo, int i, int j) {
        if (i == grid.length || j < 0 || j == grid[i].length || grid[i][j] == 0) {
            return 0;
        }
        if (memo[i][j] > 0) {
            return memo[i][j];
        }
        int res1 = dfs(grid, memo, i + 1, j - 1);
        int res2 = dfs(grid, memo, i + 1, j);
        int res3 = dfs(grid, memo, i + 1, j + 1);
        return memo[i][j] = Math.min(Math.min(res1, res2), res3) + 1;
    }

    private void reverse(int[][] arr) {
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            int[] tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

}
