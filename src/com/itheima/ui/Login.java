package com.itheima.ui;


import com.itheima.domain.User;
import java.util.ArrayList;
import java.util.Scanner;
public class Login {

    // 这个方法表示的就是登录注册的主页面（是以控制台的形式进行展示的）
    public void start() {
        System.out.println("d=====(￣▽￣*)b-------游戏的登录注册页面启动了~");

        // 定义一个ArrayList集合对象，用于存储注册的用户信息
        // (注意要放在while循环外面，否则每次循环都会创建一个新的集合对象，导致之前注册的用户信息丢失)
        // 传给login、register方法，这样才能实现登录、注册的是同一个集合对象
        ArrayList<User> list = new ArrayList<>(); 


          // 循环展示登录注册页面，直到用户选择退出.
          // ctrl + alt + T ，选择对应语句包裹代码
        while(true){      
            System.out.println("╔════════════════════════════════╗");
            System.out.println("    🎮 欢迎来到文字格斗游戏 🎮   "); 
            System.out.println("╚════════════════════════════════╝");
            System.out.println("请选择操作：1登录 2注册 3退出");

            Scanner sc = new Scanner(System.in);
            String choose = sc.next();

            switch(choose){
                case "1" -> login(list);
                case "2" -> register(list);
                case "3" -> {
                    System.out.println("用户选择了退出操作~");
                    System.exit(0);
                }
                default -> System.out.println("用户输入的操作有误，请重新选择~");
            }
        }
    }

    // 登录的操作
    public void login(ArrayList<User> list){
        System.out.println("用户选择了登录操作~");
    }



    // 注册的操作
    //   键盘录入用户名和密码，然后封装成一个User对象，最后将User对象添加到集合中
    public void register(ArrayList<User> list){ 
        System.out.println("用户选择了注册操作~");
        // 1. 创建一个用户对象，用于存储用户信息(包括id、用户名、密码、状态)
        User u = new User();

        // 2. 键盘录入用户名
        //   2.1 校验用户名是否符合要求
                    // 开发细节：
                       // ①：在验证数据的时候，先验证格式是否正确（本地验证），再验证是否唯一。数据都是存在数据库里面的（联网）
                       // ②：先判断异常的数据，剩下来的都是正确的数据（好处：避免if的嵌套）
                                /*  if的嵌套,石山代码
                                        if(长度3—16位){
                                            if(只能由字母、数字组成，不能是纯数字){
                                                if(用户名唯一){
                                                }
                                            }
                                        }
                                
                                */

        //   2.2 u.setUsername()方法设置用户名
        Scanner sc = new Scanner(System.in);
        while(true){                            // 循环录入用户名，直到用户输入的用户名符合要求。true: 当用户输入的用户名符合要求时，退出循环
            System.out.println("请输入用户名：");
            String username = sc.next();
            
            // 1* 长度必须在3 \~ 16位
            if(!checkLen(3, 16, username)){
                System.out.println("用户名长度不符合要求，必须在3 ~ 16位之间");
                continue;           // 继续下一次循环，重新录入用户名
            }
            
            // 2* 只能由字母、数字组成，不能是纯数字
            if(){
                
            }
            // 3* 用户名唯一
        }


        // 3. 键盘录入密码
        //   3.1 校验密码是否符合要求
        //   3.2 u.setPassword()方法设置密码

        // 4. 将用户（User）对象添加到集合中

        // 5. 提示用户注册成功


        //  作用：判断字符串的长度是否在指定范围内
        //  字符串， 指定的长度范围（最小值，最大值）
    }


    //  作用：判断字符串的长度是否在指定范围内
    //  字符串， 指定的长度范围（最小值，最大值）
    public boolean checkLen(int minLen, int maxLen, String str){
        /*if(str.length() >= minLen && str.length() <= maxLen){
            return true;
        }
        return false;
        */
        return str.length() >= minLen && str.length() <= maxLen;
    }

    //  作用：校验用户名是否符合要求:只能由字母、数字组成，不能是纯数字
    //  字母至少有一个
    //  数字可以有也可以没有
    //  其他字符一定不能有
    public boolean checkUsername(String username){
        int charCount = 0;
        int numCount = 0;
        int otherCount = 0;

        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);        //  charAt方法：获取字符串的指定索引处的字符
            if(c >= 'a' && c <= 'z' || c >= 'A &&' c<= 'Z'){
                charCount++;
            }else if(c >= '0' && c <= '9'){
                numCount++;
            }else{
                otherCount++;
            }
        }
    }
}