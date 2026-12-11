package com.sean.leetcode.LeetCode3732;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-12 07:40
 * @Description: https://leetcode.cn/problems/maximum-product-of-three-elements-after-one-replacement
 * 3732. 一次替换后的三元素最大乘积
 * 给你一个整数数组 nums。
 * 你 必须 将数组中的 恰好一个 元素替换为范围 [-10^5, 10^5]（包含边界）内的 任意 整数。
 * 在进行这一替换操作后，请确定从修改后的数组中选择 任意三个互不相同的下标 对应的元素所能得到的 最大乘积 。
 * 返回一个整数，表示可以达到的 最大乘积 。
 * 3 <= nums.length <= 10^5
 * -10^5 <= nums[i] <= 10^5
 */
public class Solution {

    public long maxProduct(int[] nums) {
        int max1 = 0, max2 = 0;
        for (int num : nums) {
            num = Math.abs(num);
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }
        return 100_000L * max1 * max2;
    }

}
