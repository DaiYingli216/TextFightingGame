package com.itheima.ui;


import com.itheima.domain.User;
import java.util.ArrayList;
import java.util.Random;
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

        // 判断用户名是否存在  
        //      不存在：提示未注册     
        //      存在：禁用，提示联系客服~
        //       存在：验证验证码（防止用机器直接注册）
        //       验证密码是否正确（三次）

        // 1. 键盘录入用户名
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名：");
        String username = sc.next();

        // 2. 校验用户名是否存在
        if(!contains(list,username)){
            System.out.println("用户名"+username+"不存在，请先注册~");
            // 如果用户名不存在，结束登录的行为，回到选择界面当中去注册
            return;
        }

        // 3. 存在 禁用，提示联系客服~
        // 通过username, 获取到当前的用户对象，再看账户的状态
        int index = findIndex(list, username);
        User u = list.get(index);       // list.get(index): 表示获取到当前的用户对象
        if(!u.isStatus()){
            System.out.println("用户名"+username+"已被禁用，请联系客服58888888888~");
            // 如果用户名已被禁用，结束登录的行为，回到选择界面当中去联系客服
            return;
        }

        // 4. 让用户继续键盘录入验证码和密码
        
        //  校验密码是否正确
        String rightPassword = u.getPassword();
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入密码：");
            String password = sc.next();

            // 每次验证密码的时候，都要输入验证码
            while(true){
                // 先生成一个正确的验证码
                String rightCode = getCode();
                System.out.println("正确的验证码是："+rightCode);

                System.out.println("请输入验证码：");
                String code = sc.next();

                if(rightCode.equalsIgnoreCase(code)){
                    System.out.println("验证码输入正确~");
                    // 如果验证码输入正确，跳出循环，继续判断密码
                    break;
                }else{
                    System.out.println("验证码输入错误~");
                    // 如果验证码输入错误，继续循环，重新输入验证码
                    continue;
                }
            }
        
        // 密码
            if(password.equals(rightPassword)){
                System.out.println("登录成功，游戏启动~");
                break;
            }else{
                System.out.println("登录失败,密码输入错误~");
                if(i == 2){
                    // 三次机会全部都用完了~   账户锁定
                    u.setStatus(false);
                    System.out.println("用户名"+username+"已被锁定,请联系客服58888888888~");  
                    return;
                }else{
                    // 三次机会还有，继续循环，重新输入密码
                    System.out.println("密码错误，还剩下"+(2-i)+"次机会");
                }
            }
        }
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
            if(!checkUsername(username)){
                System.out.println("用户名只能由字母、数字组成，不能是纯数字");
                continue;           // 继续下一次循环，重新录入用户名
            }

            // 3* 用户名唯一
            // username 到list集合中查找，如果找到，说明用户名已存在
            if(contains(list, username)){                       // 当用户名存在时，返回true
                System.out.println("用户名已存在");
                continue;           // 继续下一次循环，重新录入用户名
            }

            //  当代码执行到这里，表示用户名username长度、内容符合要求，而且是唯一的，所以可以退出循环
            u.setUsername(username);
                break;
        }


        // 3. 键盘录入密码
        while(true){
            //   3.1 校验密码是否符合要求
            //   3.2 u.setPassword()方法设置密码
            System.out.println("请输入密码：");
            String password1 = sc.next();
            System.out.println("请再次输入密码：");
            String password2 = sc.next();
            
            /*
            密码要求：
            a 长度3 \~ 8位
            b 只能是字母加数字的组合，不能有其他字符 (字母至少有一个，数字至少有一个，其他字符一定不能有)
            */
            if(!checkLen(3, 8, password1)){
                System.out.println("密码长度不符合要求，必须在3 ~ 8位之间");
                continue;           // 继续下一次循环，重新录入密码
            }

            if(!checkPassword(password1)){
                System.out.println("密码只能由字母、数字组成，不能有其他字符");
                continue;           // 继续下一次循环，重新录入密码
            }
            
            // 校验两次输入的密码是否一致
            if(!password1.equals(password2)){
                System.out.println("两次输入的密码不一致");
                continue;           // 继续下一次循环，重新录入密码
            }

            //  当代码执行到这里，表示密码password1长度、内容符合要求，所以可以退出循环
            u.setPassword(password1);  // 表示将密码password1赋值给用户对象u的密码属性password
                break;
        }

        // 4. 将用户（User）对象添加到集合中
        list.add(u);
        
        // 5. 提示用户注册成功
        System.out.println("当前用户"+u.getUsername()+"注册成功");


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

    
    // 作用：统计字符串中，字母、数字、其他字符的个数
    public int[] getCount(String userInfo){
        int charCount = 0;
        int numCount = 0;
        int otherCount = 0;
        for (int i = 0; i < userInfo.length(); i++) {
            char c = userInfo.charAt(i);        //  charAt方法：获取字符串的指定索引处的字符
            if(c >= 'a' && c <= 'z' || c >= 'A' && c<= 'Z'){
                charCount++;
            }else if(c >= '0' && c <= '9'){
                numCount++;
            }else{
                otherCount++;
            }
        }
        return new int[]{charCount, numCount, otherCount};
    }

    //  作用：校验用户名是否符合要求:只能由字母、数字组成，不能是纯数字
    //  字母至少有一个
    //  数字可以有也可以没有
    //  其他字符一定不能有
    public boolean checkUsername(String username){
       int arr[] = getCount(username);
       // 0: 字母个数
       // 1: 数字个数
       // 2: 其他字符个数
        return arr[0] > 0 && arr[1] >= 0 && arr[2] == 0;
    }

    // 校验密码是否符合要求
    // 只能是字母加数字的组合，不能有其他字符 (字母至少有一个，数字至少有一个，其他字符一定不能有)
    public boolean checkPassword(String password){
        int[] arr = getCount(password);
        // 0: 字母个数
        // 1: 数字个数
        // 2: 其他字符个数
        return arr[0] > 0 && arr[1] > 0 && arr[2] == 0;
    }
    // 作用：判断用户名在集合当中是否包含
    public boolean contains(ArrayList<User> list, String username){
        for(int i = 0; i < list.size(); i++){
            User u = list.get(i);
            if(u.getUsername().equals(username)){
                return true;        // 说明用户名已存在
            }
        }
        return false;        // 说明用户名不存在
    }


    // 作用：生成验证码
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
 
    
    // 作用：在集合当中去找username所在的索引
    // zhangsan   123 true
    //  lisi      786 false
    //  wangwu    1253 true
    public int findIndex(ArrayList<User> list, String username){
         for(int i = 0; i < list.size(); i++){
            User u = list.get(i);
            if(u.getUsername().equals(username)){
                return i;        // 说明用户名已存在, 结束当前方法，可以返回结果
            }
        }
            return -1;        // 说明用户名不存在

    }
}