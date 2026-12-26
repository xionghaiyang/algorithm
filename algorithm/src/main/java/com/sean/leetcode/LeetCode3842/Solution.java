package com.sean.leetcode.LeetCode3842;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-26 12:47
 * @Description: https://leetcode.cn/problems/toggle-light-bulbs
 * 3842. 切换打开灯泡
 * 给你一个整数数组 bulbs，其中每个元素的取值范围为 1 到 100。
 * 有 100 个电灯泡，按从 1 到 100 编号，初始时所有灯泡均为关闭状态。
 * 对于数组 bulbs 中的每一个元素 bulbs[i]，执行以下操作：
 * 如果第 bulbs[i] 个灯泡当前是关闭状态，将其打开。
 * 如果第 bulbs[i] 个灯泡当前是打开状态，将其关闭。
 * 返回一个整数列表，表示最终处于打开状态的灯泡编号，按升序排列。
 * 如果没有灯泡是打开的，返回一个空列表。
 * 1 <= bulbs.length <= 100
 * 1 <= bulbs[i] <= 100
 */
public class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] cnt = new boolean[101];
        for (int bulb : bulbs) {
            cnt[bulb] = !cnt[bulb];
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (cnt[i]) {
                res.add(i);
            }
        }
        return res;
    }

}
