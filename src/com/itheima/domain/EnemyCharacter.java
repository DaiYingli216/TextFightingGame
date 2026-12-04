package com.itheima.domain;

// 敌人游戏的角色
public class EnemyCharacter extends Character {
    public String skill;  //  敌人角色的技能
    public boolean defending;  //  当前游戏人物是否拥有减少伤害的状态

    public EnemyCharacter(){
        super();
    }
    public EnemyCharacter(String name,int HP,int attack,int defense,String skill){
        super(name,HP,attack,defense);
        this.skill = skill;
    }

    // 重写一下父类的方法
    @Override 
    public void takeDamage(int damage){
        // 如果处于防御状态，伤害减半
        // true: 处于防御状态   false: 不处于防御状态
        if(defending){
          damage = damage / 2 > 1 ? damage / 2 : 1;
          defending = false;
        }
        // 扣血
        // 调用父类的方法,实现扣血
        super.takeDamage(damage);
    }

    
}
