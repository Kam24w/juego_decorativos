package com.rpg.server;

import com.rpg.decorator.*;
import com.rpg.model.BaseHero;
import com.rpg.model.Hero;
import java.util.Map;

public class HeroFactory {

    public static final Object[][] ARMORS = {
        {"leather", "Chaleco de cuero",   4,  20},
        {"chain",   "Cota de malla",      8,  40},
        {"dragon",  "Escama de dragon",  15,  70},
    };
    public static final Object[][] WEAPONS = {
        {"dagger",  "Daga de hierro",    8},
        {"axe",     "Hacha de batalla",    15},
        {"excal",   "Excalibur",     28},
    };
    public static final Object[][] POWERS = {
        {"fire",    "Aura de fuego",     10, 20},
        {"thunder", "Rayo de trueno",  18, 35},
        {"arcane",  "Oleada arcana",  12, 65},
    };
    public static final Object[][] BUFFS = {
        {"warcry",  "Grito de guerra",        5,  3, 15},
        {"berserk", "Furia berserker",     10,  0, 20},
        {"holy",    "Escudo sagrado",    3, 10, 35},
    };

    public static Hero build(Map<String,String> p) {
        Hero h = new BaseHero(p.getOrDefault("name","Hero"));

        int ai = idx(p.get("armor"),  ARMORS.length);
        int wi = idx(p.get("weapon"), WEAPONS.length);
        int pi = idx(p.get("power"),  POWERS.length);
        int bi = idx(p.get("buff"),   BUFFS.length);

        if (ai >= 0) h = new ArmorDecorator(h,
            (String)ARMORS[ai][0], (String)ARMORS[ai][1],
            (int)ARMORS[ai][2],    (int)ARMORS[ai][3]);

        if (wi >= 0) h = new WeaponDecorator(h,
            (String)WEAPONS[wi][0], (String)WEAPONS[wi][1],
            (int)WEAPONS[wi][2]);

        if (pi >= 0) h = new PowerDecorator(h,
            (String)POWERS[pi][0], (String)POWERS[pi][1],
            (int)POWERS[pi][2],    (int)POWERS[pi][3]);

        if (bi >= 0) h = new BuffDecorator(h,
            (String)BUFFS[bi][0], (String)BUFFS[bi][1],
            (int)BUFFS[bi][2],    (int)BUFFS[bi][3], (int)BUFFS[bi][4]);

        return h;
    }

    private static int idx(String v, int max) {
        if (v == null) return -1;
        try { int i = Integer.parseInt(v); return (i>=0 && i<max) ? i : -1; }
        catch (NumberFormatException e) { return -1; }
    }
}
