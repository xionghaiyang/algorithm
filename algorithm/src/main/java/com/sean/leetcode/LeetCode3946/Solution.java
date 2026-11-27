package com.sean.leetcode.LeetCode3946;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-27 08:36
 * @Description: https://leetcode.cn/problems/maximum-number-of-items-from-sale-i
 * 3946. 购买最多物品数目 I
 * 给你一个二维整数数组 items，其中 items[i] = [factori, pricei] 表示下标为 i 的物品。
 * 同时给你一个整数 budget。
 * 每种物品都有无限个可供购买。
 * 你可以购买任意数量的任意物品，但购买物品的总花费最多为 budget。
 * 购买物品后，你可以根据以下规则获得免费的物品：
 * 如果你购买了若干个物品 i，所有满足 j != i 且 factori 可以整除 factorj 的物品 j ，你都能 免费 获得一份。
 * 重复购买物品 i 不能 再获取额外的免费物品。
 * 如果免费物品 j 是通过购买不同种类的物品获得的，那么同一种物品 j 可以被免费获得多次。
 * 返回你在购买物品花费最多为 budget 的前提下，能够获得的 物品最大总数 ，包括购买的物品和免费的物品。
 * 1 <= items.length <= 1000
 * items[i] = [factori, pricei]
 * 1 <= factori, pricei <= 1500
 * 1 <= budget <= 1500
 */
public class Solution {

    public int maximumSaleItems(int[][] items, int budget) {
        int maxFactor = 0, minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }
        int[] cntFactor = new int[maxFactor + 1];
        for (int[] item : items) {
            cntFactor[item[0]]++;
        }
        int[] cntMulti = new int[maxFactor + 1];
        int[] f = new int[budget + 1];
        int sumPrice = 0;
        for (int[] item : items) {
            int factor = item[0], price = item[1];
            if (cntMulti[factor] == 0) {
                for (int j = factor; j <= maxFactor; j += factor) {
                    cntMulti[factor] += cntFactor[j];
                }
            }
            int cnt = cntMulti[factor];
            sumPrice = Math.min(sumPrice + price, budget);
            for (int j = sumPrice; j >= price; j--) {
                f[j] = Math.max(f[j], f[j - price] + cnt);
            }
        }
        int res = 0;
        for (int i = 0; i <= budget; i++) {
            res = Math.max(res, f[i] + (budget - i) / minPrice);
        }
        return res;
    }

}
