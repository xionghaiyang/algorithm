package com.sean.leetcode.LeetCode3894;

/**
 * @Author: xionghaiyang
 * @Date: 2026-12-27 12:52
 * @Description: https://leetcode.cn/problems/traffic-signal-color
 * 3894. 交通信号灯的颜色
 * 给你一个整数 timer，表示交通信号灯上的剩余时间（以秒为单位）。
 * 信号灯遵循以下规则：
 * 如果 timer == 0，信号灯为 "Green"
 * 如果 timer == 30，信号灯为 "Orange"
 * 如果 30 < timer <= 90，信号灯为 "Red"
 * 返回信号灯的当前状态。
 * 如果均不满足上述条件，返回 "Invalid"。
 * 0 <= timer <= 1000
 */
public class Solution {

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (30 < timer && timer <= 90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }

}
