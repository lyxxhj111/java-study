package domain;

import java.util.ArrayList;

public class HeroCharacter extends Character{
    public int Mp;
    public int maxMp;
    public ArrayList<String> skillList;
//    解释：人物背包，用于装当前人物所有的消耗品
    public ArrayList<Consumable> packageList;

//    顺手吧集合对象也创建了
    public HeroCharacter() {
        super();
        Mp = 100;
        maxMp = 100;
        skillList = new ArrayList<>();
        packageList = new ArrayList<>();
    }
    public HeroCharacter(String name,int Hp,int attack,int defense) {
        super(name, Hp,attack,defense);
        Mp = 100;
        maxMp = 100;
        skillList = new ArrayList<>();
        packageList = new ArrayList<>();
    }
//    展示有什么技能
    public String showskill(){
        StringBuilder sb=new StringBuilder();
        for (int i = 0; i < skillList.size(); i++) {
            sb.append(skillList.get(i));
            if(i!=skillList.size()-1){
                sb.append(", ");
            }
        }
        return "技能："+sb.toString();
    }
//    计算蓝量
    public void takeMp( int showMp ){
        Mp-=showMp;
        if (Mp <= 0) {
            Mp = 0;
        }
    }
    public void healMp(double heal) {
       int count=(int)(maxMp*heal);
       Mp+=count;
        if (Mp > maxMp) {
            Mp = maxMp;
        }
    }
    public String show(){
        return name+": Hp:"+HP+" Mp:"+Mp+" 攻击力:"+attack+" 防御力:"+defense;
    }
}
