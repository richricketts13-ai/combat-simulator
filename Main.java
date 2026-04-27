import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            Character player = selectCharacter(input);
            Character enemy = selectEnemy();

            System.out.println("Enemy Chosen: " + enemy.getName());
            player.displayStats();
            System.out.println();
            enemy.displayStats();
            System.out.println();

            runCombat(input,player, enemy);
        }
    }

    public static void characterMenu() {
        System.out.println("Character Menu");
        System.out.println("1. Warrior");
        System.out.println("2. Mage");
        System.out.println("3. Assassin");
        System.out.println("4. Tank");
        System.out.println("5. Exit");
        System.out.println("Enter a number to select a character");
    }

    public static Character selectCharacter(Scanner input) {
        Character player = null;
        while (player == null) {
            characterMenu();
            int choice = input.nextInt();
            input.nextLine(); // Consume the newline character

            switch (choice) {
                case 1 -> player = new Warrior("Warrior", 100, 10);
                case 2 -> player = new Mage("Mage", 100, 10);
                case 3 -> player = new Assassin("Assassin", 100, 10);
                case 4 -> player = new Tank("Tank", 100, 10);
                default -> System.out.println("Invalid Choice");
            }
        }
        
        return player;
    }

    public static Character selectEnemy() {
        Character enemy = null;

        int rand = (int)(Math.random() * 4) + 1;

        switch (rand) {
            case 1 -> enemy = new Warrior("Warrior", 100, 10);
            case 2 -> enemy = new Mage("Mage", 100, 10);
            case 3 -> enemy = new Assassin("Assassin", 100, 10);
            case 4 -> enemy = new Tank("Tank", 100, 10);
        }
        return enemy;
    }


    public static void runCombat(Scanner input,Character player, Character enemy) {
        int round = 1;

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("Round " + round + " Battle!");

            System.out.println("1. Attack");
            System.out.println("2. Defend");
            System.out.println("3.Special Ability");

            int choice = input.nextInt();
            input.nextLine(); // Consume the newline character

            switch (choice) {
                case 1 -> player.attack(enemy);
                case 2 -> player.defend();
                case 3 -> player.specialAbility(enemy);
                default -> System.out.println("Invalid Choice");
            }

            System.out.println();

            System.out.println("enemy HP: " + enemy.getHealth());
            System.out.println();

            if (enemy.isAlive()) {

                switch ((int)(Math.random() * 3) + 1) {
                    case 1 -> {
                        enemy.attack(player); 
                        System.out.println(enemy.getName() + " Attacks!");
                    }
                    case 2 -> {
                        System.out.println(enemy.getName() + " Defends!");
                        enemy.defend();
                    } 
                    case 3 -> {
                        System.out.println(enemy.getName() + " uses their special ability!");
                        enemy.specialAbility(player);
                    }
                }

    

               
                System.out.println();

                System.out.println("player HP: " + player.getHealth());
                System.out.println();
            }
            round++;
        }

        if (player.isAlive()) {
            System.out.println("You Win!");
        } else {
            System.out.println("You Lose!");
        }

    }
}