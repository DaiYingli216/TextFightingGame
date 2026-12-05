package com.itheima.ui;

import com.itheima.domain.EnemyCharacter;
import java.util.ArrayList;
import java.util.Random;

import com.itheima.domain.HeroCharacter;
import java.util.Scanner;

public class FightingGame {

    // 启动游戏
    public void gameStart(String username){          // String username: 表示使用登录的用户名
        // 1. 显示游戏的标题
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("    🎮 " + username + "欢迎来到文字格斗游戏 🎮   ");
        System.out.println("╚════════════════════════════════════════╝");

        // 2. 创建玩家角色（名字 + 属性分配）
        HeroCharacter player = createPlayerCharacter(username);

        // 3. 显示创建角色的信息和技能列表
        System.out.println("角色创建成功！");
        System.out.println("🌟 初始属性为：" + player.show());
        System.out.println("🌟 拥有技能：" + player.showSkill());

        // 4. 创建多个敌人列表
        //  name      hp      attack  defense  skill（变量） 
        // 
        //  初级战士   80       15      10     猛击（150%伤害） 
        //  敏捷刺客   60       20      5      快速攻击（2次50%伤害） 
        //  重装坦克   120      10      20     防御姿态（下回合伤害减半） buff（ boolean defendding） 
        //  神秘法师   70       25      8      火球术（180%伤害） 

        ArrayList<EnemyCharacter> enemyList = new ArrayList();
        enemyList.add(new EnemyCharacter("初级战士", 80, 15, 10, "猛击"));
        enemyList.add(new EnemyCharacter("敏捷刺客", 60, 20, 5, "快速攻击"));
        enemyList.add(new EnemyCharacter("重装坦克", 120, 10, 20, "防御姿态"));
        enemyList.add(new EnemyCharacter("神秘法师", 70, 25, 8, "火球术"));

        // 5. 准备战斗
        int count = 1;  // 记录当前我是跟第几个敌人进行战斗
        int wins = 0;   // 记录胜利了几场

        // 游戏当中，我是依次跟多个敌人进行战斗，直到我方的生命值为0，游戏才结束
        // 外循环：跟多个敌人进行战斗
        // 循环来表示
        while(player.isAlive()){
            // 进入循环，开始准备战斗

            // 5.1 重置敌人的属性，敌人属性每场HP+10, ATK+3, DEF+2（敌人：越来越难打）（第二场的时候）
            if(wins != 0){
                // 获取到每一个敌人的信息，进行属性点的增加
                for(int i = 0; i < enemyList.size(); i++){
                    EnemyCharacter c = enemyList.get(i);
                    // 每场HP+10
                    c.maxHP += 10;
                    // 每场ATK+3
                    c.attack += 3;
                    // 每场DEF+2
                    c.defense += 2;
                    // 每场战斗之前，如果有减伤的buff，我们需要清空
                    c.defending = false;
                }
            }

            // 5.2 随机选择敌人（Random）
            Random r = new Random();
            int index = r.nextInt(enemyList.size());
            EnemyCharacter enemy = enemyList.get(index);
            System.out.println("您当前面对的是敌人：" + enemy.show());

           // 5.3 战斗开始
           System.out.println("═══════════════════════════════════════");
           System.out.println("⚔️   第  "+ count +" 场战斗开始！对手: " + enemy.name);
           
           // 跟当前的敌人是第几回合
           int round = 1;
            // 内循环：跟单个敌人进行多轮战斗，直到有一方的血量为0才结束
           while(player.isAlive()){
            System.out.println("---------------------------------------");
            System.out.println("⚔️   第 【"+ round +"】 回合开始！");
            // 显示双方的状态（生命值）
            // 打印敌我双方的血条
            System.out.println(getHealthBar(player.name,player.HP,player.maxHP));
            System.out.println(getHealthBar(enemy.name,enemy.HP,enemy.maxHP));



            // 5.4 玩家回合：选择行动（1 普通攻击 / 2 强力一击 / 3 生命汲取）
            playerTurn(player, enemy);

            // 5.5 判断敌人是否被击败（判断敌人是否生命值为0）
            if(!enemy.isAlive()){
                // 提示：🎉 你击败了 敏捷刺客！
                System.out.println("🎉 你击败了 " + enemy.name + "！");
                // 我方胜利了
                wins++;
                // 结束循环
                break;
            }
            
            // 5.6 敌人回合：选择行动（ 50%的几率普通攻击 / 50%的几率技能攻击 / 不同的敌人采取不同的技能进行攻击）
            enemyTurn(enemy, player);

            // 5.7 判断玩家是否被击败（判断玩家是否生命值为0）
            if(!player.isAlive()){
                // 提示：💀 你被 敏捷刺客 被击败了！
                System.out.println("💀 你被 " + enemy.name + " 被击败了！游戏结束");
                break; // 战斗停止
            }
            // 如果玩家没有被击败，回合数+1，继续下一个回合
            round++;
           }
        
            // 5.8 跟单个敌人结束战斗(玩家胜利 继续战斗  玩家失败 游戏停止)（结算，回血，3场增加我方人物的属性点，询问y/n  y）
            if(player.isAlive()){
                // 计算玩家要恢复多少点血 20 - 40
                int healHP = r.nextInt(21) + 20;
                // 恢复玩家的生命值
                player.heal(healHP);
                // 💚 战斗结束！你恢复了 37 点生命值
                System.out.println("💚 战斗结束！你恢复了 " + healHP + " 点生命值");
                System.out.println("🏆 当前胜场: " + wins);
                System.out.println("══════════════════════════════════════════════════════════════════════════════");
            }
            // 5.9 每胜利3场，增加我方人物的属性点
            // 当前玩家要存活
            if(player.isAlive() && wins > 0 && wins % 3 == 0){
                System.out.println("⭐ 恭喜！你获得了属性提升！");
                // 提升最大生命值
                player.maxHP += 30;
                player.attack += 5;
                player.defense += 3;
                System.out.println("最大生命值 + 30，攻击力 + 5，防御力 + 3");
                System.out.println("当前属性：" + player.show());

                // 5.10 询问玩家是否继续
                if(player.isAlive()){
                    System.out.println("是否继续下一场战斗？（y/n）");
                    Scanner sc = new Scanner(System.in);
                    String choice = sc.next();
                    if(choice.equalsIgnoreCase("y")){
                        // 继续下一场战斗
                        count++;
                        continue;
                    }else if(choice.equalsIgnoreCase("n")){
                        // 表示玩家不想继续玩了，跳出循环，整个游戏全部结束
                        break;
                    }else{
                        System.out.println("没有这个选项，默认游戏继续");
                        count++;
                        continue;
                    }
                }
                

                // 提升攻击力
                player.attack += 2;

                // 提升防御力
                player.defense += 10;

            }
        }
    
        // 6. 游戏的最终结算
        System.out.println("══════════════════════════════════════════════════════════════════════════════");
        System.out.println("游戏结束！");
        System.out.println("总胜场： " + wins);
        System.out.println("感谢游玩文字格斗游戏~");
        // 停止虚拟机运行
        System.exit(0);
    
} 

     
     






    // 作用：用来创建一个玩家的角色
    // 参数：用户名
    // 返回值（结果）：创建好的玩家角色
    public HeroCharacter createPlayerCharacter(String username){
        System.out.println("创建您的角色：");
        System.out.println("您的角色名为：" + username);

        // 属性分配
        int points = 20;
        
        // 提示：
        System.out.println("请分配属性点（共20点）");
        System.out.println("1. 生命值（每点 + 10PH）");
        System.out.println("2. 攻击力（每点 + 2 ATK）");
        System.out.println("3. 防御力（每点 + 10 DEF）");

        Scanner sc = new Scanner(System.in);
        
        // 定义数组把要提示的语句存起来
        String[] attributes = {"生命值", "攻击力", "防御力"};
        // 定义数组记录三个属性分配到的属性点
        int[] values = new int[attributes.length];              // 三个属性的分配点  

        // 利用一个循环分配属性点
        for (int i = 0; i < attributes.length; i++) {
            System.out.println("分配点数到" + attributes[i] + "（剩余点数：" + points + "):");
            // input: 表示当前用户键盘录入的数据（要分配的属性点）
            int input = sc.nextInt();

            // 如果要分配的属性点为负
            if(input < 0){
                System.out.println("无效输入！默认分配0点");
                input = 0;
            }
            
            // 如果分配的点数超出剩余点数
            if(input > points){
            System.out.println("属性点不足！剩余属性点全部分配到: " + attributes[i]);
            input = points;
        }
            // 计算还有多少个属性点
            points = points - input;

            // 记录分配到的属性点
            values[i] = input;


        }

        // 此时我已经知道了玩家的角色的属性分配点----->values【0】:生命命值，values【1】:攻击力，values【2】:防御力
        
        // 3. 创建玩家角色对象
        HeroCharacter player = new HeroCharacter(
            username,
            100 + values[0] * 10,
            10 + values[1] * 2,
            10 + values[2] * 1
        );

        // 4. 给玩家角色添加技能
        player.skillList.add("普通攻击");
        player.skillList.add("强力一击");
        player.skillList.add("生命汲取");
        
        // 5. 返回创建好的角色对象
        // 为什么return player?  因为我要在游戏主界面展示玩家角色的属性
        // 而玩家角色的属性在createPlayerCharacter方法中创建的，所以我要返回玩家角色对象
        return player;                 

    }



    // 定义一个方法打印敌我双方的血条
    // 满血： 【████████████████████】
    // 半血： 【██████████          】
    // 残血： 【█                   】
    // zhangsan: [████████████████████] 100/100 HP
    // 初级战士: [████████████████████] 80/80 HP
    public String getHealthBar(String name, int HP, int maxHP){
        // 满血状态下，打印20个方块
        int barLength = 20;

        // 计算在不同的血量当中，一共打印多少个方块
        // 最大血量 200
        // 当前血量 100
        int filled = (int)((HP * 1.0 / maxHP) * barLength);
        

        StringBuilder sb = new StringBuilder();
        sb.append(name).append(": [");
        for (int i = 0; i < barLength; i++) {
            if(i < filled){
                sb.append("█");
            }else{
                sb.append(" ");
            }
        }

        // ] 100/100 HP
       sb.append("]").append(HP).append("/").append(maxHP).append(" HP");
       return sb.toString();
    }

    //  玩家回合：选择行动（1 普通攻击 / 2 强力一击 / 3 生命汲取）
    // 我打电脑（）
    public void playerTurn(HeroCharacter player, EnemyCharacter enemy){
        System.out.println("===== 你的回合 =====");
        System.out.println("1. 普通攻击");
        System.out.println("2. 强力一击");
        System.out.println("3. 生命汲取");
        System.out.println("选择行动（1 - 3）：");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch (choice) {
            default:
                System.out.println("没有这个操作，默认使用普通攻击");
            case 1:
                // 我方的攻击 - 对方的防御力 = 实际伤害值
                int damage1 = calculateDamage(player.attack, enemy.defense);
                System.out.println("⚔️ 你对 " + enemy.name + " 使用了普通攻击，造成 " + damage1 + " 点伤害！");
                // 扣血的操作
                enemy.takeDamage(damage1);
                break;
            case 2:
                // 先判断当前的生命值是否足够
                if(player.HP > 10){
                    // 消耗我方10HP
                    player.takeDamage(10);
                    // 计算我方的技能给对方造成的伤害
                    int damage2 = calculateDamage((int)(player.attack * 1.8), enemy.defense);
                    // 提示
                    System.out.println("💥 消耗10HP， 你对 " + enemy.name + " 使用了强力一击，造成 " + damage2 + " 点伤害！");
                    // 扣血的操作
                    enemy.takeDamage(damage2);
                }else{
                    System.out.println("体力不足，攻击失败~");
                }

                break;
            case 3:
                if(player.HP > 10){
                    // 消耗我方10HP
                    player.takeDamage(10);
                    // 计算恢复的血量 0 - 20
                    Random r = new Random();
                    int healHP = r.nextInt(21);
                    // 真正给我方恢复血量
                    player.heal(healHP);
                    // 提示
                    // ❤️‍🩹 消耗10HP， 你使用了生命汲取，恢复了10点生命值！
                    System.out.println(" ❤️‍🩹 消耗10HP， 你使用了生命汲取，恢复了" + healHP + "点生命值！");
                }else{
                    System.out.println("体力不足，恢复生命失败~");
                }
                break;
            
        }
    }

    // 作用：用来计算双方战斗的时候，造成的伤害
    // 普通攻击的调用方式：int damage = calculateDamage(player.attack, enemy.defense); calculateDamage（我方的攻击力，对方的防御力）
    // 技能的调用方式：int damage = calculateDamage(player.attack * 百分比, enemy.defense * 0.5); calculateDamage（我方的攻击力 * 1.8，对方的防御力 * 0.5）
    public int calculateDamage(int attack, int defense){
        // 攻击力 - 防御力 = 造成的伤害
        int damage = attack - defense;
        if(damage <= 0){
            damage = 1;
        }

        return damage;
    }

    // 敌人的回合
    public void enemyTurn(EnemyCharacter enemy, HeroCharacter player){
        System.out.println("===== " + enemy.name + " 的回合 =====");
        // 计算当前是普通攻击还是技能攻击
        // 50%的几率普通攻击 / 50%的几率技能攻击（猛击  快速攻击  防御姿态  火球术）
        String action = "普通攻击";
        // 进行几率的计算
        Random r = new Random();
        int num = r.nextInt(10); // 0,1,2,3,4 普通攻击   5,6,7,8,9 技能攻击
        if(num >= 5){
            action = enemy.skill;
        }
        // 根据不同的情况，采取不同的攻击手段
        switch(action){
            case "普通攻击":
                System.out.println("敌人采取了普通攻击");
                // 计算敌人用普通攻击给我造成的伤害值
                int damage1 = calculateDamage(enemy.attack, player.defense);
                // 提示: ⚔️ 敏捷刺客 对你使用了普通攻击，造成 15 点伤害！
                System.out.println("⚔️ " + enemy.name + " 对你使用了普通攻击，造成 " + damage1 + " 点伤害！");
                player.takeDamage(damage1);
                break;
            case "猛击":
                System.out.println("当前的战士采取了猛击");
                int damage2 = calculateDamage((int)(enemy.attack * 1.5), player.defense);
                // 提示: 💥 敏捷刺客 对你使用了猛击，造成 25 点伤害！
                System.out.println("💥 " + enemy.name + " 对你使用了猛击，造成 " + damage2 + " 点伤害！");
                player.takeDamage(damage2);
                break;
            case "快速攻击":
                System.out.println("当前的刺客采取了快速攻击");
                // 打两次
                int damage3 = 0;
                for (int i = 0; i < 2; i++) {
                    int temp = calculateDamage(enemy.attack / 2, player.defense);
                    damage3 += temp;
                    }
                    // 提示: 💣 敏捷刺客 对你使用了快速攻击，造成 15 点伤害！
                    System.out.println("💣 " + enemy.name + " 对你使用了快速攻击，造成 " + damage3 + " 点伤害！");
                    player.takeDamage(damage3);
                break;
            case "防御姿态":
                System.out.println("当前的坦克采取了防御姿态");
                // 修改变量，切换防御姿态
                enemy.defending = true;
                // 提示: 🛡️ 敏捷刺客 对你使用了防御姿态，防御力增加 10 点！
                System.out.println("🛡️ " + enemy.name + " 摆出了防御姿态！");
                break;
            case "火球术":
                System.out.println("当前的法师采取了火球术");
                // 计算敌人用火球术给我造成的伤害值
                int damage4 = calculateDamage((int)(enemy.attack * 1.8), player.defense);
                // 提示: 🔥 敏捷刺客 对你使用了火球术，造成 10 点伤害！
                System.out.println("🔥 " + enemy.name + " 对你使用了火球术，造成 " + damage4 + " 点伤害！");
                player.takeDamage(damage4);
                break;
        }
    }
}
