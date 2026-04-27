
public class Character {

    //Fields
    private final String name;
    private int health;
    private final int attackPower;
    private double damageReduction = 1.0;
    private final int maxHealth;

    //Constructor
    public Character(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.attackPower = attackPower;
    }

    //Methods
    public void attack(Character target) {

        int crit = (int)(Math.random() * 5) + 1;

        int damage = this.getAttackPower();

        if (crit == 5) {
            System.out.println(name + " lands a critical hit!");
            damage *= 2;
        }

        target.takeDamage(damage);

        

       System.out.println(name + " attacks " + target.getName() + " for " + damage + " damage!");
       
    
       
    }



    public void takeDamage(int damage) {
        
        damage = (int)(damage * damageReduction);
        health -= damage;

        damageReduction = 1.0;

        if (health < 0) {
            health = 0;
        }
    }


    public boolean isAlive() {
        return health > 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackPower() {
        return attackPower;
    }


    public void displayStats() {
        System.out.println(name + " HP: " + health + " AP: " + attackPower);
    }

    public void defend() {
        damageReduction = 0.5;
        System.out.println(name + " is defending!");
    }

    public void heal(int amount ) {

        int oldHealth = health;

        health += amount;

        if (health > maxHealth) {
            health = maxHealth;
        }

        int healed = health - oldHealth;

        
        System.out.println(name + " heals for " + healed + " HP!");
    }


    public void specialAbility(Character target) {
        System.out.println(name + " has no special ability.");
    }


    public void setDamageReduction(double reduction) {
        this.damageReduction = reduction;
       
    }
}