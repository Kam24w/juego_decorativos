package com.rpg.combat;

import com.rpg.model.Hero;
import java.util.*;

public class CombatSimulator {

    public static List<Map<String,Object>> simulate(Hero hero, int enemyIdx) {
        List<Map<String,Object>> events = new ArrayList<>();

        if (enemyIdx < 0 || enemyIdx >= Enemy.CATALOGUE.length) return events;
        Enemy enemy = Enemy.CATALOGUE[enemyIdx];

        int heroHp  = hero.getHealth();
        int enemyHp = enemy.health;
        Random rng  = new Random(System.currentTimeMillis());

        events.add(event("start",
            "hero", hero.getName(), "enemy", enemy.name,
            "heroHp", heroHp, "enemyHp", enemyHp,
            "heroMaxHp", heroHp, "enemyMaxHp", enemy.health));

        for (int round = 1; round <= 30; round++) {

            // El heroe ataca
            int heroHit = Math.max(1, hero.getAttack() - enemy.defense + rng.nextInt(6));
            enemyHp = Math.max(0, enemyHp - heroHit);
            events.add(event("hero_attack",
                "round", round, "damage", heroHit,
                "enemyHp", enemyHp, "heroHp", heroHp,
                "crit", heroHit > hero.getAttack()));

            if (enemyHp <= 0) {
                events.add(event("victory", "round", round, "heroHp", heroHp));
                return events;
            }

            // El enemigo ataca
            boolean isSpell = enemy.id.equals("mage") || enemy.id.equals("dragon");
            int enemyHit = Math.max(1, enemy.attack - hero.getDefense() + rng.nextInt(6));
            heroHp = Math.max(0, heroHp - enemyHit);
            events.add(event("enemy_attack",
                "round", round, "damage", enemyHit,
                "heroHp", heroHp, "enemyHp", enemyHp,
                "spell", isSpell));

            if (heroHp <= 0) {
                events.add(event("defeat", "round", round, "enemyHp", enemyHp));
                return events;
            }
        }

        events.add(event("draw", "heroHp", heroHp, "enemyHp", enemyHp));
        return events;
    }

    private static Map<String,Object> event(String type, Object... kv) {
        Map<String,Object> m = new LinkedHashMap<>();
        m.put("type", type);
        for (int i = 0; i < kv.length - 1; i += 2) m.put(kv[i].toString(), kv[i+1]);
        return m;
    }
}
