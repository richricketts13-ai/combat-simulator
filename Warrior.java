
public class Warrior extends Character {

    //Constructor
    public Warrior(String name, int health, int attackPower) {
        super(name, health, attackPower);

    }


   @Override
    public void displayStats() {
        System.out.println( this.getName() + " HP: " + this.getHealth() + " AP: " + this.getAttackPower());
    }

    @Override
    public void specialAbility(Character target) {
        System.out.println(this.getName() + " uses their special ability Brace to reduce incoming damage for the next turn!");
        setDamageReduction(0.25);
    }
   
    

}