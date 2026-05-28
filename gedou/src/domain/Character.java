package domain;

public class Character {
    public String name;
    public int HP;
    public int maxHp;
    public int attack;
    public int defense;

    public Character() {
    }

    public Character(String name, int HP, int attack, int defense) {
        this.name = name;
        this.HP = HP;
        this.maxHp= HP;
        this.attack = attack;
        this.defense = defense;
    }
    public boolean lifeAlive(){
        return HP >0;
    }
//    回血
    public void heal(int amount){
        HP+=amount;
        if(HP >maxHp){
            HP =maxHp;
        }
    }
//    受伤
    public void takeDamage(int damage  ) {
        HP -= damage;
        if (HP <= 0) {
            HP = 0;
        }
    }
//    展示人物属性
    public String show(){
        return name+": Hp:"+HP+"攻击力"+attack+"防御力"+defense;
    }














}
