package com.study.aistudy.config;

/**
 * @description: 生成用户id
 */
public class UserId {
    private static int id = 0;
    public static int getId(){
        return id++;
    }
}
