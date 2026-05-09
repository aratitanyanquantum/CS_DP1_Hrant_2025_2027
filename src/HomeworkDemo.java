//INITIALLY GIVEN CODE

class Monster {

    public static final int ICE_MONSTER_TYPE = 1;
    public static final int WATER_MONSTER_TYPE = 2;
    public static final int FIRE_MONSTER_TYPE = 3;
    public String name = "Unknown";
    public int health = 100;
    public int strength = 10;
    public int monsterType = 0;


    public Monster(String name, int health, int monsterType) {
        this.name = name;
        this.health = health;
        this.monsterType = monsterType;
    }


    //ATTACK
    public void attack(Monster defender) {
        int damage = rollDice();
        defender.health -= damage;
        if (defender.health<=0){
            defender.health=0;
            System.out.println("name:" + defender+  " Must leave game");
        }
        if (defender.health>0){
            output("defender name: " + defender.name+" " + "Damage: " + damage + " " + "remaining health: " + defender.health);
        }
    }
    //ROLL DICE
    private static int rollDice() {
        return new java.util.Random().nextInt(12) + 1;
    }

    public static void output(String message) {
        System.out.println(message);
    }

}
class WaterMonster extends Monster {
    public WaterMonster(String name, int health) {
        super(name, health, Monster.WATER_MONSTER_TYPE);
    }

    void ability2(Monster defender){
        System.out.println("water bending Malevolent Shrine");
    }
    void ability3(Monster defender){

    }
}

class FireMonster extends Monster {

        public FireMonster(String name, int health) {
            super(name, health, Monster.FIRE_MONSTER_TYPE);
        }



        void ability3(Monster defender){}

}

    class Squishy extends WaterMonster{
    public Squishy(String name, int health) {
        super(name, health);
    }
    void ability1(Monster defender){
            System.out.println("Heal a driend");
        }
    void ability2(Monster defender){
            System.out.println("Put out fire");
        }
        void ability3 (Monster defender){
            System.out.println("Clean");
        }

    }
class Splashy extends WaterMonster{
    public Splashy(String name, int health) {
        super(name, health);
    }
    void ability1(Monster defender){
        System.out.println("Heal a friend");
    }
    void ability2(Monster defender){
        System.out.println("Put out fire");
    }
    void ability3 (Monster defender){
        System.out.println("Soak");
    }

}
class Flamey extends FireMonster{
    public Flamey(String name, int health) {
        super(name, health);
    }
    void ability1(Monster defender){
        System.out.println("Heal a friend");
    }
    void ability2(Monster defender){
        System.out.println("Heat water");
    }
    void ability3 (Monster defender){
        System.out.println("Burn");
    }

}



 class Arena {
    public Monster[] monsters = new Monster [10];
    int monsterCount = 0; //the number of monsters currently

    public void addMonster (Monster M){
        boolean spacevalidation;
        if(monsterCount<10) {spacevalidation = true;        }
        else {spacevalidation = false;}
        boolean existvalidation=true;
        for (int i = 0; i < monsterCount; i++) {
            if (monsters[i] == M){
                existvalidation = false;
                break;
            }
        }
        if (spacevalidation && existvalidation){
            monsters[monsterCount]=M;
            monsterCount++;
        }
        if (spacevalidation){System.out.println("Error: the army is full");}
        if (!existvalidation){System.out.println("Error: this Monster already exists");}
    }

    public void removeMonster (Monster M) {
        int Mindex=0;
        for (int i = 0; i < monsters.length; i++) {
            if (monsters[i]==M){
                Mindex = i;
                break;
            }
        }
        for (int i = Mindex; i <monsters.length-1 ; i++) {
            monsters[Mindex] = monsters[Mindex+1];
        }
        monsterCount++;
    }
        public void doOneOnOneBattle (Monster A, Monster B) {
            while (A.health > 0 && B.health > 0) {
                A.attack(B);
                System.out.println("Alfredo atacked BrBrPatapim");
                B.attack(A);
                System.out.println("BrBrPatapim atacked Alfredo");

            }
            if (A.health > B.health) {

                output(A.name + " WINS!");

                removeMonster(B);

            } else if (B.health > A.health){

                output(B.name + "WINS!");

                removeMonster(A);

            } else {
                output("IT IS A DRAW!");
            }
        }
        public static void output (String message) {

            System.out.println(message);
        }
    }

    public class HomeworkDemo {
        public static void main(String[] args) {
            FireMonster f1 = new FireMonster("Flamey", 40);
        }

    }

