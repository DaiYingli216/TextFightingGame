package com.itheima.domain;

public class Character {
    public String name;  // 角色名称
    public int HP;      // 角色的当前生命值
    public int maxHP;   // 角色的最大生命值
    public int attack;  // 角色的攻击值
    public int defense; // 角色的防御值

    public Character(){
       
    }
     // 刚创建人物的时候，血是满的
    public Character(String name,int HP,int attack,int defense){
        this.name = name;
        this.HP = HP;
        this.maxHP = HP;
        this.attack = attack;
        this.defense = defense;
    }
// 行为：判断人物是否存活、恢复血量、受到伤害、展示人物的属性值
    // 1. 判断是否存活
    public boolean isAlive(){
        return HP > 0;
    }

    // 2. 恢复血量
    // 作用：恢复血量
    //  形参：具体回多少血
    public void heal(int amount){
        HP += amount;
        if(HP > maxHP){
            HP = maxHP;
        }
    }
    // 3. 受到伤害
    // 作用：受到了N点伤害之后，还有多少点血
    //  形参：具体受到多少伤害
       public void takeDamage(int damage){
        HP -= damage;
        if(HP < 0){
            HP = 0;
        }
    }


    // 4. 展示任务属性
    public String show(){
        return name + "[当前生命：" + HP + ", 攻击：" + attack + ", 防御：" + defense + "]";
    
    }
} 