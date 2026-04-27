# RPG Combat Simulator
A turn-based combat game built in Java that demonstrates core object-oriented programming concepts such as inheritance, polymorphism, and encapsulation.
This project simulates battles between different character classes, each with unique abilities and behaviors.
---
## 🎮 Features
### ⚔️ Combat System
- Turn-based battle loop
- Player vs Enemy combat
- Health tracking and win/lose conditions
### 🧠 Enemy AI
- Enemy chooses actions randomly each turn:
  - Attack
  - Defend
  - Special Ability
- Makes gameplay dynamic and unpredictable
### 💥 Critical Hit System
- Attacks have a chance to deal double damage
- Adds randomness and excitement to combat
### 🛡️ Defense System
- Damage reduction system using a scalable design
- Defend reduces incoming damage for one turn
- Advanced defense mechanics for certain classes
---
## 🧙 Character Classes
Each class has a unique role and special ability:
### 🛡 Warrior
- Role: Defensive
- Special Ability: **Brace**
  - Reduces incoming damage significantly for the next turn
### 🔮 Mage
- Role: High damage (burst)
- Special Ability: **Powerful Spell**
  - Deals heavy damage to the enemy
### ⚡ Assassin
- Role: Extreme burst damage
- Special Ability: **Shadow Strike**
  - Deals very high damage in a single attack
### 🧱 Tank
- Role: Sustain / durability
- Special Ability: **Fortify**
  - Heals health (with max health cap)
---
## 🧠 Core Concepts Used
This project focuses on fundamental computer science concepts:
- **Inheritance**
  - All character types extend a base `Character` class
- **Polymorphism**
  - Each class overrides methods like `specialAbility()`
- **Encapsulation**
  - Fields are private and accessed through methods
- **Game Loop Design**
  - Continuous combat loop until one character is defeated
- **State Management**
  - Damage reduction system using variables instead of booleans
---
## 🏗️ Project Structure

Main.java → Runs the game and handles user input
Character.java → Base class with shared logic
Warrior.java → Defensive class
Mage.java → High damage class
Assassin.java → Burst damage class
Tank.java → Healing class

---
## ▶️ How to Run
1. Compile the program:

javac Main.java

2. Run the game:

java Main

3. Follow the on-screen prompts to select a character and battle
---
## 🚀 Future Improvements
Planned features and ideas for expansion:
- Smarter enemy AI (decision-making based on health)
- Ability cooldown system
- Status effects (poison, stun, etc.)
- Multiple enemies or wave system
- Expanded class system
- Bio-inspired version (immune system simulation)
---
## 📌 What I Learned
- How to design systems using object-oriented programming
- How to break problems into smaller components
- How to manage game state and logic flow
- How to build reusable and scalable code
---
## 📎 Richard Ricketts 
Built as part of learning Java and software development fundamentals.

