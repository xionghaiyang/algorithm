package com.sean.leetcode.LeetCode4111;

import java.util.*;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-15 18:58
 * @Description: https://leetcode.cn/problems/count-consistent-subarrays-i
 * 4111. 统计一致子数组数目 I
 * 给你一个整数数组 nums。
 * 如果一个子数组中所有元素的 按位与 运算结果等于该子数组的 最小值 ，则称该子数组为 一致子数组 。
 * 返回 nums 中 一致子数组 的个数。
 * 子数组 是数组中一个连续、非空的元素序列。
 * 1 <= nums.length <= 100
 * 0 <= nums[i] <= 100
 */
public class Solution {

    public int countConsistent(int[] nums) {
        int n = nums.length;
        List<int[]> list = new ArrayList<>();
        List<Integer> stack = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        int res = 0;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            while (!stack.isEmpty() && stack.get(stack.size() - 1) >= x) {
                map.remove(stack.remove(stack.size() - 1));
            }
            stack.add(x);
            map.put(x, i);
            for (int[] p : list) {
                p[0] &= x;
            }
            list.add(new int[]{x, i});
            int m = 1;
            for (int j = 1; j < list.size(); j++) {
                if (list.get(j)[0] != list.get(j - 1)[0]) {
                    list.set(m++, list.get(j));
                }
            }
            list.subList(m, list.size()).clear();
            for (int k = 0; k < m; k++) {
                int andVal = list.get(k)[0];
                Integer j = map.get(andVal);
                if (j == null) {
                    continue;
                }
                int left = list.get(k)[1];
                int right = k < m - 1 ? list.get(k + 1)[1] - 1 : i;
                right = Math.min(right, j);
                res += Math.max(right - left + 1, 0);
            }
        }
        return res;
    }

    public int countConsistent1(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            while (stack.size() > 1 && (nums[stack.peek()] & x) == x) {
                stack.pop();
            }
            left[i] = stack.peek();
            stack.push(i);
        }
        stack.clear();
        stack.push(n);
        int res = 0;
        for (int i = n - 1; i >= 0; i--) {
            int x = nums[i];
            while (stack.size() > 1 && nums[stack.peek()] != x && (nums[stack.peek()] & x) == x) {
                stack.pop();
            }
            int right = stack.peek();
            stack.push(i);
            res += (i - left[i]) * (right - i);
        }
        return res;
    }

}
