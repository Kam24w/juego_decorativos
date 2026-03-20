package com.rpg.decorator;

import com.rpg.model.Hero;
import java.util.List;

public class PowerDecorator extends HeroDecorator {
    private final String id, name;
    private final int atkBonus, manaBonus;

    public PowerDecorator(Hero hero, String id, String name, int atkBonus, int manaBonus) {
        super(hero);
        this.id = id; this.name = name;
        this.atkBonus = atkBonus; this.manaBonus = manaBonus;
    }

    @Override public int getAttack() { return super.getAttack() + atkBonus; }
    @Override public int getMana()   { return super.getMana()   + manaBonus; }
    @Override public String getSkin() { return super.getSkin() + "+power_" + id; }
    @Override public String getDescription() {
        return super.getDescription() + " Potenciado por " + name + ".";
    }
    @Override public List<String> getEquipment() {
        List<String> l = super.getEquipment();
        l.add("POWER|" + id + "|" + name + "|+ATK " + atkBonus + " +MANA " + manaBonus);
        return l;
    }
}
