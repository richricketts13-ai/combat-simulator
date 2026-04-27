public class Assassin extends Character {

    //Constructor
    public Assassin(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }

    //Methods
    
    @Override
    public void attack(Character target) {

        int attackPower = this.getAttackPower() * 3;
        target.takeDamage(attackPower);
    }

    @Override
    public void takeDamage(int damage) { 

         int moddedDamage = (int)(damage * 1.5);
         System.out.println("Assassin Takes " + moddedDamage + " Damage");
         super.takeDamage(moddedDamage);
    }

    @Override
    public void displayStats() {
        System.out.println( this.getName() + " HP: " + this.getHealth() + " AP: " + this.getAttackPower());
    }
      
    
    @Override
    public void specialAbility(Character target) {
        System.out.println(this.getName() + " uses their special ability Shadow Strike to deal massive damage!");
        int shadowDamage = this.getAttackPower() * 5;
        System.out.println("Shadow Strike deals " + shadowDamage + " damage!");
        target.takeDamage(shadowDamage);
    }
}
    
