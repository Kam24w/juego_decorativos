package com.rpg.combat;

public class Enemy {
    public final String id, name, sprite;
    public final int attack, defense, health;

    public Enemy(String id, String name, String sprite, int attack, int defense, int health) {
        this.id = id; this.name = name; this.sprite = sprite;
        this.attack = attack; this.defense = defense; this.health = health;
    }

    public static final Enemy[] CATALOGUE = {
        new Enemy("goblin",  "Goblin",         "goblin",   8,  3,  70),
        new Enemy("orc",     "Guerrero orco",  "orc",      15, 8,  120),
        new Enemy("mage",    "Mago oscuro",    "mage",     20, 5,  90),
        new Enemy("golem",   "Golem de piedra", "golem",   25, 15, 200),
        new Enemy("dragon",  "Dragon",         "dragon",   35, 12, 180),
    };
}
