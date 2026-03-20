package com.rpg.decorator;

import com.rpg.model.Hero;
import java.util.List;

public class BuffDecorator extends HeroDecorator {
    private final String id, name;
    private final int atkBonus, defBonus, hpBonus;

    public BuffDecorator(Hero hero, String id, String name,
                         int atkBonus, int defBonus, int hpBonus) {
        super(hero);
        this.id = id; this.name = name;
        this.atkBonus = atkBonus; this.defBonus = defBonus; this.hpBonus = hpBonus;
    }

    @Override public int getAttack()  { return super.getAttack()  + atkBonus; }
    @Override public int getDefense() { return super.getDefense() + defBonus; }
    @Override public int getHealth()  { return super.getHealth()  + hpBonus; }
    @Override public String getSkin() { return super.getSkin() + "+buff_" + id; }
    @Override public String getDescription() {
        return super.getDescription() + " Bendecido por " + name + ".";
    }
    @Override public List<String> getEquipment() {
        List<String> l = super.getEquipment();
        l.add("BUFF|" + id + "|" + name + "|+ATK " + atkBonus + " +DEF " + defBonus + " +HP " + hpBonus);
        return l;
    }
}
