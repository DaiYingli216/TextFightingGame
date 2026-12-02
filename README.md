# TextFightingGame


package com.itheima.ui;

import com.itheima.domain.User;
import java.util.ArrayList;
import java.util.Scanner;
public class Login {
        // 登录页面逻辑(控制台形式)
        public void start(){
            System.out.println("欢迎来到登录页面");

            ArrayList<User> list = new ArrayList<>();       // 创建一个集合对象，用于存储注册的用户信息(注意要放在while循环外面，否则每次循环都会创建一个新的集合对象，导致之前注册的用户信息丢失)

            while (true) {
                System.out.println("=============================================");
                System.out.println("       🐾🎮 欢迎来到文字格斗游戏 🎮🐾       ");
                System.out.println("=============================================");
                System.out.println("请选择操作: 1.登录 2.注册 3.退出");
                Scanner sc = new Scanner(System.in);
                String choice = sc.nextLine();
                switch (choice) {
                    
                    case "1" -> login(list);
                    case "2" -> register(list);
                    case "3" -> {
                        System.out.println("用户选择了退出操作");
                        System.exit(0);
                    }
                    default ->System.out.println("无效的选择，请重新输入");
                }
            }
        
    }
            // 登录的操作

            // ArrayList<User>list : 传入一个集合对象，用于存储注册的用户信息。格式为：ArrayList<User>list = new ArrayList<>();
            // ArrayList<User> list 表示：这个方法需要接收一个用于存储 User 对象的 ArrayList 集合。
            public void login(ArrayList<User> list){   
                System.out.println("用户选择了登录操作");
            }
            

            // 注册的操作
            // 键盘录入用户名和密码，然后封装成一个User对象，最后将User对象添加到集合中

            // 5. 提示注册成功
            public void register(ArrayList<User> list){
                System.out.println("用户选择了注册操作");
                // 1. 创建User对象（空参构造方法）
                User u = new User();

                // 2. 键盘录入用户名
                //   2.1 校验用户名是否符合要求
                //   2.2 u.setUsername()方法设置用户名
                Scanner sc = new Scanner(System.in);
                System.out.println("请输入用户名：");
                String username = sc.next();
                u.setUsername(username);

                // 3. 键盘录入密码
                //   3.1 校验密码是否符合要求
                //   3.2 u.setPassword()方法设置密码
                System.out.println("请输入密码：");
                String password = sc.next();
                u.setPassword(password);

                // 4. 将User对象添加到集合中
                list.add(u);

                // 5. 提示注册成功
                System.out.println("注册成功！");
            }
            
        
    
}