package com.sean.leetcode.LeetCode4125;

import java.util.HashSet;
import java.util.Set;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-01 19:24
 * @Description: https://leetcode.cn/problems/find-the-mirror-exception
 * 4125. 找出镜像例外
 * 给你一个整数数组 nums。
 * 如果将 nums 中某个整数的各位数字反转（忽略反转后的前导零）后，得到的整数不在 nums 中，那么该整数是一个 镜像例外。
 * 返回镜像例外的 值。如果不存在镜像例外，则返回 -1。
 * 题目保证，在 nums 中至多有一个值是镜像异常的，即使该值出现多次。
 * 1 <= nums.length <= 100
 * 1 <= nums[i] <= 100
 * 题目保证，按 不同的值 计，nums 中 至多 有一个镜像例外。
 */
public class Solution {

    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int num : nums) {
            if (!set.contains(reverse(num))) {
                return num;
            }
        }
        return -1;
    }

    private int reverse(int num) {
        int res = 0;
        while (num > 0) {
            res = res * 10 + num % 10;
            num /= 10;
        }
        return res;
    }

}
