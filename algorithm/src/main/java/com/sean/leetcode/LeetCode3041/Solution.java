package com.sean.leetcode.LeetCode3041;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-20 08:52
 * @Description: https://leetcode.cn/problems/maximize-consecutive-elements-in-an-array-after-modification
 * 3041. 修改数组后最大化数组中的连续元素数目
 * 给你一个下标从 0 开始只包含 正 整数的数组 nums 。
 * 一开始，你可以将数组中 任意数量 元素增加 至多 1 。
 * 修改后，你可以从最终数组中选择 一个或者更多 元素，并确保这些元素升序排序后是 连续 的。
 * 比方说，[3, 4, 5] 是连续的，但是 [3, 4, 6] 和 [1, 1, 2, 3] 不是连续的。
 * 请你返回 最多 可以选出的元素数目。
 * 1 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^6
 */
public class Solution {

    public int maxSelectedElements(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num + 1, map.getOrDefault(num, 0) + 1);
            map.put(num, map.getOrDefault(num - 1, 0) + 1);
        }
        return Collections.max(map.values());
    }

    public int maxSelectedElements1(int[] nums) {
        Arrays.sort(nums);
        //f[x-1],f[x],f[x+1]
        int f0 = 0, f1 = 0, f2 = 0;
        int res = 0, pre = 0;
        for (int x : nums) {
            if (x == pre + 1) {
                f0 = f1;
                f1 = f2;
            } else if (x == pre + 2) {
                f0 = f2;
                f1 = 0;
            } else if (x > pre + 2) {
                f0 = 0;
                f1 = 0;
            }
            f2 = f1 + 1;
            f1 = f0 + 1;
            res = Math.max(res, Math.max(f1, f2));
            pre = x;
        }
        return res;
    }

}
