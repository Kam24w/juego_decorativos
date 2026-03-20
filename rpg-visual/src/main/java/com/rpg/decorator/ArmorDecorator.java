package com.rpg.decorator;

import com.rpg.model.Hero;
import java.util.List;

public class ArmorDecorator extends HeroDecorator {
    private final String id, name;
    private final int defBonus, hpBonus;

    public ArmorDecorator(Hero hero, String id, String name, int defBonus, int hpBonus) {
        super(hero);
        this.id = id; this.name = name;
        this.defBonus = defBonus; this.hpBonus = hpBonus;
    }

    @Override public int getDefense() { return super.getDefense() + defBonus; }
    @Override public int getHealth()  { return super.getHealth()  + hpBonus; }
    @Override public String getSkin() { return super.getSkin() + "+armor_" + id; }
    @Override public String getDescription() {
        return super.getDescription() + " Lleva " + name + ".";
    }
    @Override public List<String> getEquipment() {
        List<String> l = super.getEquipment();
        l.add("ARMOR|" + id + "|" + name + "|+DEF " + defBonus + " +HP " + hpBonus);
        return l;
    }
}
