package com.sean.leetcode.LeetCode3947;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-28 10:10
 * @Description: https://leetcode.cn/problems/maximum-number-of-items-from-sale-ii
 * 3947. 购买最多物品数目 II
 * 给你一个二维整数数组 items，其中 items[i] = [factori, pricei] 表示下标为 i 的物品。
 * 同时给你一个整数 budget。
 * 每种物品都有无限个可供购买。
 * 你可以购买任意数量的任意物品，但购买物品的总花费最多为 budget。
 * 购买物品后，你可以根据以下规则获得免费的物品：
 * 购买的每一份物品 i 最多 可以让你获得 一份 免费的其他物品 j。
 * 免费物品必须满足 i != j 且 factori 可以整除 factorj。
 * 对于每个有序对 (i, j)，无论你购买了多少个物品 i，你从物品 i 的购买中 最多只能一次 免费获得物品 j。
 * 如果免费物品 j 是通过购买不同种类的物品获得的，那么同一种物品 j 可以被免费获得多次。
 * 返回你在购买物品花费最多为 budget 的前提下，能够获得的 物品最大总数 ，包括购买的物品和免费的物品。
 * 1 <= items.length <= 10^5
 * items[i] = [factori, pricei]
 * 1 <= factori <= items.length
 * 1 <= pricei <= 10^9
 * 1 <= budget <= 10^9
 */
public class Solution {

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cntFactor = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            cntFactor[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }
        int[] cntMulti = new int[n + 1];
        List<int[]> list = new ArrayList<>();
        for (int[] item : items) {
            int factor = item[0], price = item[1];
            if (price >= minPrice * 2) {
                continue;
            }
            if (cntMulti[factor] == 0) {
                for (int j = factor; j <= n; j += factor) {
                    cntMulti[factor] += cntFactor[j];
                }
            }
            int cnt = cntMulti[factor] - 1;
            if (cnt > 0) {
                list.add(new int[]{price, cnt});
            }
        }
        list.sort((a, b) -> a[0] - b[0]);
        int res = 0;
        for (int[] p : list) {
            int price = p[0], cnt = p[1];
            if (budget < price) {
                break;
            }
            int c = Math.min(cnt, budget / price);
            budget -= price * c;
            res += c * 2;
        }
        return res + budget / minPrice;
    }

    public int maximumSaleItems1(int[][] items, int budget) {
        int n = items.length;
        int[] cntFactor = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            cntFactor[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }
        int[] cntMulti = new int[n + 1];
        Map<Integer, Long> map = new TreeMap<>();
        for (int[] item : items) {
            int factor = item[0], price = item[1];
            if (price >= minPrice * 2) {
                continue;
            }
            if (cntMulti[factor] == 0) {
                for (int j = factor; j <= n; j += factor) {
                    cntMulti[factor] += cntFactor[j];
                }
            }
            int cnt = cntMulti[factor] - 1;
            if (cnt > 0) {
                map.merge(price, (long) cnt, Long::sum);
            }
        }
        int res = 0;
        for (Map.Entry<Integer, Long> entry : map.entrySet()) {
            int price = entry.getKey();
            if (budget < price) {
                break;
            }
            int c = (int) Math.min(entry.getValue(), budget / price);
            budget -= price * c;
            res += c * 2;
        }
        return res + budget / minPrice;
    }

}
