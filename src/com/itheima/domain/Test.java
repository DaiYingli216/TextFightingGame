package com.itheima.domain;

import java.util.Random;
import java.util.ArrayList;
public class Test {
    public static void main(String[] args) {
        System.out.println(getCode());
    }

    // 生成一个验证码
    public static String getCode(){
        /*
        验证码规则：
            长度为5
​            由4位大写或者小写字母和1位数字组成，同一个字母可重复
​            数字可以出现在任意位置
            比如：aQa1K
        */
       // 1. 把所有的大写和小写的字母都放到一个容器中
       ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char)('a' + i));
            list.add((char)('A' + i));
        }
       // 2. 从集合中随机抽取字母（4次）
       Random r = new Random();
       StringBuilder sb = new StringBuilder();
       for (int i = 0; i < 4; i++) {
        // 随机获取集合中的索引
        int index = r.nextInt(list.size());         // list.size(): 表示集合中元素的个数 52
        char c = list.get(index);
        sb.append(c);
       }

       // 3. 随机获取一个数字(0-9)
        sb.append(r.nextInt(10));

        // 4. 数字的位置可以是任意的
        // 先把sb变成字符串，调用toCharArray()的方法，变成字符数组
        char[] arr = sb.toString().toCharArray();

        // 把最大索引上的数据，跟一个随机的索引进行交换，因为最大索引上的数据是数字，所以交换后，数字的位置就是随机的了
        int i = r.nextInt(arr.length);
        // 交换    最大索引：arr.length - 1   随机索引：i
        char temp = arr[i];
        arr[i] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;

        // 5. 把字符串数组中的数据变回字符串
        String code = new String(arr);      // String(arr)的作用：把字符数组中的数据，变成字符串
        return code;
        
    }
}
