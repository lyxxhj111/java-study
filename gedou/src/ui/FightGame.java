package ui;

import domain.Consumable;
import domain.EnemyCharacter;
import domain.HeroCharacter;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class FightGame {
    public void gameStart(String username){
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println(username+"欢迎来到文字格斗游戏 ");
        System.out.println("╚════════════════════════════════════════╝");
        HeroCharacter player=creatPlayerCharacter(username);
        System.out.println("角色创建成功！");
        System.out.println("初始属性为："+player.show());
        System.out.println("拥有的技能："+player.showskill());
        ArrayList<EnemyCharacter> e=new ArrayList<>();
        e.add(new EnemyCharacter("初级战士",80,15,10,"猛击"));
        e.add(new EnemyCharacter("敏捷刺客",60,20,5,"快速攻击"));
        e.add(new EnemyCharacter("重装坦克",120,10,20,"防御姿态"));
        e.add(new EnemyCharacter("神秘法师",70,25,8,"火球术"));
        int count =1;
        int wins =0;
        while(player.lifeAlive()){
            if(count>1){
                for (int i = 0; i < e.size(); i++) {
                    EnemyCharacter c = e.get(i);
                    c.maxHp+=10;
                    c.HP=c.maxHp;
                    c.attack+=3;
                    c.defense+=2;
                    c.defending=false;
                }
            }
            Random r=new Random();
            int index = r.nextInt(e.size());
            EnemyCharacter enemy = e.get(index);
            System.out.println(enemy.show());
            System.out.println("═══════════════════════════════════════");
            System.out.println("第 "+count+" 场战斗开始！对手: "+enemy.name);
            System.out.println("---------------------------------------");
            int round = 1;
            while (player.lifeAlive()){
                System.out.println("第 "+round+" 回合开始！");
                System.out.println(getBar(player.name,player.HP,player.maxHp));
                System.out.println(getMpBar(player.name,player.Mp,player.maxMp));
                System.out.println(getBar(enemy.name,enemy.HP,enemy.maxHp));
                playerTurn(player,enemy);
                if(!enemy.lifeAlive()){
                    System.out.println("🎉 你击败了 "+enemy.name+"！");
                    wins++;
                    player.healMp(0.3);  // 恢复30%蓝量
                    break;
                }
                System.out.println("===== "+enemy.name+"的回合 =====");
                enemyTurn(enemy,player);
                if(!player.lifeAlive()){
                    System.out.println("☠️ "+player.name+"被 "+enemy.name+" 击败！");
                    break;
                }
                round++;
            }

            if(player.lifeAlive()){
                int healHP = r.nextInt(20, 41);
                player.heal(healHP);
                player.healMp(0.3);  // 恢复30%蓝量
                System.out.println("💚 战斗结束！你恢复了 "+healHP+" 点生命值");
                System.out.println("💙 你恢复了 "+(int)(player.maxMp*0.3)+" 点蓝量");
                System.out.println("当前蓝量为："+player.Mp);
                int index1 = r.nextInt(1,11);
                if(index1<=3){
                    int index2 = r.nextInt(player.packageList.size());
                    Consumable c = player.packageList.get(index2);
                    System.out.println("恭喜你!获取道具："+c.getName()+" 可恢复您的血量："+c.getNum());
                }
                System.out.println("🏆 当前胜场: "+wins);
                System.out.println("═══════════════════════════════════════");
            }
            if(player.lifeAlive()&&wins>=0&&wins%3==0){
                System.out.println("恭喜你!属性提升了!");
                player.maxHp+=30;
                player.attack+=5;
                player.defense+=3;
                System.out.println("最大生命值+30，攻击力+5，防御力+3");
                System.out.println("当前属性为："+player.show());
            }
            if(player.lifeAlive()) {
                System.out.println("是否继续下一场战斗? (y/n)");
                Scanner sc = new Scanner(System.in);
                String input = sc.next();
                if ("y".equalsIgnoreCase(input)) {
                    count++;
                    continue;
                } else if ("n".equalsIgnoreCase(input)) {
                    System.out.println("游戏结束！");
                    break;
                } else {
                    System.out.println("没有这个选项，默认游戏继续");
                    count++;
                    continue;
                }
            }
            }
        System.out.println("--------------------------");
        System.out.println("游戏结束！");
        System.out.println("总胜场数: "+wins);
        System.out.println("感谢您玩我的游戏！");
        System.exit(0);
        }

//创建玩家
    public HeroCharacter creatPlayerCharacter(String username){
        System.out.println("创建你的角色:");
        System.out.println("您的角色名为: "+username);
        System.out.println("请分配属性点 (共20点):");
        System.out.println("1. 生命值 (每点+10 HP)");
        System.out.println("2. 攻击力 (每点+2 ATK)");
        System.out.println("3. 防御力 (每点+1 DEF)");
        Scanner sc=new Scanner(System.in);
        int points=20;
        String[] shuxing={"生命力","攻击力","防御力"};
        int[] values=new int[3];
        for (int i = 0; i < shuxing.length; i++) {
            if(points<=0){
                values[i]=0;
                System.out.println(shuxing[i] + " 自动分配: " + 0);
                continue;
            }
            if(i==shuxing.length-1){
                values[i]=points;
                System.out.println(shuxing[i] + " 自动分配: " + points);
                break;
            }
            System.out.println("分配点数到"+shuxing[i]+" (剩余点数: "+points+"): ");
            int input=sc.nextInt();
            if(input<0){
                System.out.println("无效输入！默认分配0");
                input=0;
            }
            if(input>points){
                System.out.println("属性点不足！剩余全部分配到："+shuxing[i]);
                input=points;
            }
            points-=input;
            values[i]=input;
        }
        HeroCharacter player=new HeroCharacter(
                username,
                100+values[0]*10,
                10+values[1]*2,
                values[2]
        );
        player.skillList.add("普通攻击");
        player.skillList.add("强力一击");
        player.skillList.add("生命汲取");
        player.packageList.add(new Consumable("桃子",10));
        player.packageList.add(new Consumable("煎蛋",20));
        player.packageList.add(new Consumable("花酿鸡",30));
        player.packageList.add(new Consumable("黑背鲈鱼",40));
        player.packageList.add(new Consumable("白玉汤",50));
        return player;
    }


//血条
    public String getBar(String name,int HP,int maxHP){
        int count=20;
        int bar=(int)(HP*1.0/maxHP*20);
        StringBuilder sb=new StringBuilder();
        sb.append(name+":").append("[");
        for (int i = 0; i < count; i++) {
            if(i<bar){
                sb.append("█");
            }else{
                sb.append(" ");
            }
        }
//        zhangsan: [████████████████████] 100/100 HP
        sb.append("] ").append(HP).append("/").append(maxHP).append(" HP");
        return sb.toString();
    }

//蓝条
    public String getMpBar(String name,int MP,int maxMP){
        int count=20;
        int bar=(int)(MP*1.0/maxMP*20);
        StringBuilder sb=new StringBuilder();
        sb.append(name+" 蓝:").append("[");
        for (int i = 0; i < count; i++) {
            if(i<bar){
                sb.append("▓");
            }else{
                sb.append(" ");
            }
        }
        sb.append("] ").append(MP).append("/").append(maxMP).append(" MP");
        return sb.toString();
    }


//我方的攻击
    public void playerTurn(HeroCharacter player,EnemyCharacter enemy) {
        System.out.println("===== 你的回合 =====");
        System.out.println("1. 普通攻击");
        System.out.println("2. 强力一击 (消耗10MP)");
        System.out.println("3. 生命汲取 (消耗10MP，恢复生命)");
        System.out.println("4.使用道具");
        System.out.println("选择行动 (1-4):");
        Scanner sc=new Scanner(System.in);
        int choice=sc.nextInt();
        switch (choice){
            default:
                System.out.println("无效的选择，默认选择普通攻击！");
            case 1:
               int damage= calaculateDamage(player.attack,enemy.defense);
               enemy.takeDamage(damage);
               System.out.println("💥 你对 "+enemy.name+" 使用了普通攻击，造成 "+damage+" 点伤害！");
                break;
               case 2:
                if(player.Mp>=10){
                    player.takeMp(10);
                    int damage2= calaculateDamage((int)(player.attack*1.8),enemy.defense);
                    enemy.takeDamage(damage2);
                    System.out.println("💥 你对 "+enemy.name+" 使用了强力一击，造成 "+damage2+" 点伤害！");
                }else{
                    System.out.println("你的蓝量不足，无法使用技能！");
                }
                break;
            case 3:
                if(player.Mp>=10){
                    player.takeMp(10);
                    Random r=new Random();
                    int num = r.nextInt(21);
                    player.heal(num);
                    System.out.println("你使用了生命汲取，恢复了"+num+"点生命值！消耗10HP");
                }else{
                    System.out.println("你的蓝量不足，无法使用技能！");
                }
                break;
            case 4:
                if(player.packageList.isEmpty()){
                    System.out.println("你的背包中没有道具！");
                } else{
                        showPackageList(player);
                        System.out.println("请选择行动要使用的道具(或者输入no取消)：");
                        String s=sc.next();
                        if("no".equals(s)){
                            System.out.println("取消使用道具");
                        }else{
                        healPackage(s, player);
                    }
                }
                break;
        }
        }

//敌人的攻击
    public void enemyTurn(EnemyCharacter enemy,HeroCharacter player) {
        String action="普通攻击";
        Random r=new Random();
        int num=r.nextInt(2);
        if(num==0){

        }else{
            action=enemy.skill;
        }
        switch(action){
            case"普通攻击":
                int damage= calaculateDamage(enemy.attack,player.defense);
                player.takeDamage(damage);
                System.out.println("💥 "+enemy.name+" 对你使用了普通攻击，造成 "+damage+" 点伤害！");
                break;
            case"猛击":
                int damage1= calaculateDamage((int)(enemy.attack*1.5),player.defense);
                player.takeDamage(damage1);
                System.out.println("💥 "+enemy.name+" 对你使用了猛击，造成 "+damage1+" 点伤害！");
                break;
            case"快速攻击":
                int alldamage =0;
                for (int i = 0; i < 2; i++) {
                    int damage2= calaculateDamage((int)(enemy.attack*0.5),player.defense);
                    alldamage +=damage2;
                }
                player.takeDamage(alldamage);
                System.out.println("💥 "+enemy.name+" 对你使用了快速攻击，造成 "+alldamage+" 点伤害！");
                break;
            case"防御姿态":
                enemy.defending=true;
                System.out.println("💥 "+enemy.name+" 使用了防御姿态。！");
                break;
            case"火球术":
                int damage3= calaculateDamage((int)(enemy.attack*1.8),player.defense);
                player.takeDamage(damage3);
                System.out.println("💥 "+enemy.name+" 对你使用了火球术，造成 "+damage3+" 点伤害！");
                break;
        }


    }
//作用：用来计算双方战斗的时候，造成的伤害
//普通攻击的调用方式：calculateDamage(我方攻击力，对方的防御力)；
//技能攻击的调用方式：calculateDamage(我方攻击力*百分比，对方的防御力)；I
    public int calaculateDamage(int attack,int defense){
       int damage=attack-defense;
       if(damage<1){
           damage=1;
       }
       return damage;
    }

//道具列表
    public void showPackageList(HeroCharacter player) {
        System.out.println("道具列表：");
        for (int i = 0; i < player.packageList.size(); i++) {
            Consumable c = player.packageList.get(i);
            System.out.println(c.getName() +"(+"+c.getNum()+")");
        }
    }
    public void healPackage(String s,HeroCharacter player){
        Consumable foundItem=null;
        int index=-1;
        for (int i = 0; i < player.packageList.size(); i++) {
            Consumable c=player.packageList.get(i);
            if(c.getName().equals(s)){
                foundItem=c;
                index=i;
                break;
            }
        }
        if(foundItem==null){
            System.out.println("没有这个道具！");
            return;
        }
        player.heal(foundItem.getNum());
        System.out.println("你使用了道具："+s+"，恢复了"+foundItem.getNum()+"点生命值！");
        player.packageList.remove(index);
    }
}