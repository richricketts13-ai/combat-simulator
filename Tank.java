public class Tank extends Character {

    //Constructor
    public Tank(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    @Override
    public void takeDamage(int damage) {
        int moddedDamage = damage / 3;
        super.takeDamage(moddedDamage);
    }

    @Override
    public void displayStats() {
        System.out.println( this.getName() + " HP: " + this.getHealth() + "AP: " + this.getAttackPower());
    }

    @Override
    public void specialAbility(Character target) {
        System.out.println(this.getName() + " uses their special ability Fortify to heal themselves!");
        this.heal(20);
        


    }




    
}
