package com.itheima.domain;

import java.util.ArrayList;
 
public class HeroCharacter extends Character{
    public ArrayList<String> skillList;

    // 顺手把集合的对象也创建了
    // 好处：在外界给我方角色添加技能的时候，不需要考虑集合，直接add即可
    public HeroCharacter(){
        super();
        skillList = new ArrayList<>();
    }
    public HeroCharacter(String name,int HP,int attack,int defense){
        super(name, HP, attack, defense);
        this.skillList = new ArrayList<>();
    }

    // 行为：用来遍历当前的技能列表
    public String showSkill(){
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i < skillList.size();i++){
            sb.append(skillList.get(i));   // 为什么用get方法？  因为集合是有序的，所以可以用索引来获取元素
            // 如果不是最后一个元素，再添加逗号空格
            if(i !=skillList.size() - 1){
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}