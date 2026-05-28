package domain;

public class EnemyCharacter extends  Character{
    public String skill;
    public boolean defending;//对面人物是否拥有减少伤害的状态
    public EnemyCharacter(){
        super();
    }
    public EnemyCharacter(String name,int Hp,int attack,int defense,String skill) {

        super(name, Hp, attack, defense);
        this.skill = skill;
    }
    public void takeDamage(int damage) {
        if(defending){
            damage = damage/2>1 ? damage/2 : 1;
            defending=false;
        }
//        调用父类的方法扣血
       super.takeDamage(damage);
    }
}
