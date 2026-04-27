public class Mage extends Character {
    
    //Constructor
    public Mage(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }


    @Override
    public void attack(Character target) {
        
        int attackPower = this.getAttackPower() * 2;
        target.takeDamage(attackPower);
        
        
    }

    @Override
    public void takeDamage(int damage) {
        System.out.println("Mage Takes " + damage + " Damage");
        damage *= 2;
        super.takeDamage(damage);
    }

    @Override
    public void specialAbility(Character target) {
        System.out.println(this.getName() + " casts a powerful spell!" );
        int spellDamage = this.getAttackPower() * 4;
        System.out.println("The spell deals " + spellDamage + " damage!");
        target.takeDamage(spellDamage);
    }



}