package com.sean.leetcode.LeetCode4135;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-08 09:39
 * @Description: https://leetcode.cn/problems/minimum-steps-to-target-cell
 * 4135. 到达目标单元格的最少步数
 * 给你一个大小为 m × n 的二维整数数组 grid 和一个长度为 2 的整数数组 target，其中 target = [tr, tc] 表示目标单元格。
 * 每个单元格 (r, c) 都有四个方向：上、下、左和右。
 * 开放方向表示可以穿过单元格在该方向上的边，封闭方向则无法通行。
 * 这些方向由一个 4 位整数掩码 grid[r][c] 定义，其中置位表示对应方向开放：
 * 位下标	值	方向
 * 0	1	上
 * 1	2	右
 * 2	4	下
 * 3	8	左
 * 你可以沿开放方向从一个单元格移动到相邻单元格。
 * 对于任意两个相邻单元格，它们的公共边在两个单元格中要么都开放，要么都封闭。
 * 你只能从具有朝向网格外部的开放方向的边界单元格进入网格。
 * 进入网格或在相邻单元格之间移动一次，均计为 1 步。
 * 返回到达单元格 target 所需的 最少 步数。
 * 如果无法到达，则返回 -1。
 * 1 <= m == grid.length, n == grid[i].length <= 1000
 * 1 <= m * n <= 10^5
 * 0 <= grid[r][c] <= 15
 * target = [tr, tc]
 * 0 <= tr < m
 * 0 <= tc < n
 * 对于任意两个相邻单元格，它们的公共边在两个单元格中要么都开放，要么都封闭。
 */
public class Solution {

    private static final int[][] DIRS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length, n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int mask = grid[i][j];
                if ((i == 0 && (mask & 1) != 0) ||
                        (j == n - 1 && (mask & 2) != 0) ||
                        (i == m - 1 && (mask & 4) != 0) ||
                        (j == 0 && (mask & 8) != 0)) {
                    queue.offer(new int[]{i, j});
                    visited[i][j] = true;
                }
            }
        }
        int step = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] arr = queue.poll();
                int x = arr[0], y = arr[1];
                if (x == target[0] && y == target[1]) {
                    return step;
                }
                int mask = grid[x][y];
                for (int j = 0; j < 4; j++) {
                    int nx = x + DIRS[j][0], ny = y + DIRS[j][1];
                    if ((mask >> j & 1) != 0 && 0 <= nx && nx < m && 0 <= ny && ny < n && !visited[nx][ny]) {
                        queue.offer(new int[]{nx, ny});
                        visited[nx][ny] = true;
                    }
                }
            }
            step++;
        }
        return -1;
    }

}
