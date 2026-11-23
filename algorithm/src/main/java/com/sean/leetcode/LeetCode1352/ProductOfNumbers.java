package com.sean.leetcode.LeetCode1352;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: xionghaiyang
 * @Date: 2026-11-23 08:01
 * @Description: https://leetcode.cn/problems/product-of-the-last-k-numbers
 * 1352. 最后 K 个数的乘积
 * 设计一个算法，该算法接受一个整数流并检索该流中最后 k 个整数的乘积。
 * 实现 ProductOfNumbers 类：
 * ProductOfNumbers() 用一个空的流初始化对象。
 * void add(int num) 将数字 num 添加到当前数字列表的最后面。
 * int getProduct(int k) 返回当前数字列表中，最后 k 个数字的乘积。
 * 你可以假设当前列表中始终 至少 包含 k 个数字。
 * 题目数据保证：任何时候，任一连续数字序列的乘积都在 32 位整数范围内，不会溢出。
 * 0 <= num <= 100
 * 1 <= k <= 4 * 10^4
 * add 和 getProduct 最多被调用 4 * 10^4 次。
 * 在任何时间点流的乘积都在 32 位整数范围内。
 * 进阶：您能否 同时 将 GetProduct 和 Add 的实现改为 O(1) 时间复杂度，而不是 O(k) 时间复杂度？
 */
public class ProductOfNumbers {

    private List<Integer> p;

    public ProductOfNumbers() {
        p = new ArrayList<>();
        p.add(1);
    }

    public void add(int num) {
        if (num != 0) {
            p.add(p.get(p.size() - 1) * num);
        } else {
            p.clear();
            p.add(1);
        }
    }

    public int getProduct(int k) {
        int size = p.size();
        if (size <= k) {
            return 0;
        }
        return p.get(size - 1) / p.get(size - 1 - k);
    }

}
