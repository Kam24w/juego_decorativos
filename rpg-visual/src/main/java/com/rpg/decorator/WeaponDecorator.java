package com.rpg.decorator;

import com.rpg.model.Hero;
import java.util.List;

public class WeaponDecorator extends HeroDecorator {
    private final String id, name;
    private final int atkBonus;

    public WeaponDecorator(Hero hero, String id, String name, int atkBonus) {
        super(hero);
        this.id = id; this.name = name; this.atkBonus = atkBonus;
    }

    @Override public int getAttack() { return super.getAttack() + atkBonus; }
    @Override public String getSkin() { return super.getSkin() + "+weapon_" + id; }
    @Override public String getDescription() {
        return super.getDescription() + " Empuna " + name + ".";
    }
    @Override public List<String> getEquipment() {
        List<String> l = super.getEquipment();
        l.add("WEAPON|" + id + "|" + name + "|+ATK " + atkBonus);
        return l;
    }
}
