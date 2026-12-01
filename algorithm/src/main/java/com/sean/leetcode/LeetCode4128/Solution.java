package com.sean.leetcode.LeetCode4128;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-01 19:45
 * @Description: https://leetcode.cn/problems/weighted-range-sum-queries
 * 4128. 查询子数组加权和
 * 给你一个长度为 n 的整数数组 nums 和一个二维整数数组 queries。
 * 按顺序处理这些查询：
 * [1, idxi, vali]：将 nums[idxi] 设置为 vali。
 * [2, li, ri]：计算从 li 到 ri（闭区间）的 子数组 的 加权和 ：
 * nums[li] + 2 * nums[li + 1] + ... + (ri - li + 1) * nums[ri]。
 * 返回一个整数数组，按顺序包含所有类型 2 查询的结果。
 * 子数组 是数组中连续的 非空 元素序列。
 * 1 <= n == nums.length <= 10^5
 * 1 <= nums[i] <= 10^5
 * 1 <= queries.length <= 10^5
 * queries[i] = [1, idxi, vali] 或 queries[i] = [2, li, ri]
 * 0 <= idxi <= n - 1
 * 1 <= vali <= 10^5
 * 0 <= li <= ri <= n - 1
 */
public class Solution {

    public class FenwickTree {
        private final long[] tree;

        public FenwickTree(int n) {
            tree = new long[n + 1];
        }

        //a[i]增加val
        //1<=i<=n
        public void update(int i, long val) {
            while (i < tree.length) {
                tree[i] += val;
                i += i & -i;
            }
        }

        //求前缀和a[1]+...+a[i]
        //1<=i<=n
        public long pre(int i) {
            long res = 0;
            while (i > 0) {
                res += tree[i];
                i &= i - 1;
            }
            return res;
        }

        //a[left]+...+a[right]
        //1<=left<=right<=n
        public long query(int left, int right) {
            return pre(right) - pre(left - 1);
        }
    }

    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        int n = nums.length;
        FenwickTree f1 = new FenwickTree(n);
        FenwickTree f2 = new FenwickTree(n);
        for (int i = 0; i < n; i++) {
            f1.update(i + 1, nums[i]);
            f2.update(i + 1, (long) (i + 1) * nums[i]);
        }
        List<Long> res = new ArrayList<>();
        for (int[] query : queries) {
            if (query[0] == 1) {
                int i = query[1], val = query[2];
                long delta = val - nums[i];
                f1.update(i + 1, delta);
                f2.update(i + 1, (long) (i + 1) * delta);
                nums[i] = val;
            } else {
                int left = query[1], right = query[2];
                long s1 = f1.query(left + 1, right + 1);
                long s2 = f2.query(left + 1, right + 1);
                res.add(s2 - (long) left * s1);
            }
        }
        return res;
    }

}
