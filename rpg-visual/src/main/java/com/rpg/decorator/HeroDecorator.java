package com.rpg.decorator;

import com.rpg.model.Hero;
import java.util.ArrayList;
import java.util.List;

/** Decorador abstracto: todos los decoradores de equipo extienden esta clase */
public abstract class HeroDecorator implements Hero {
    protected final Hero hero;
    public HeroDecorator(Hero hero) { this.hero = hero; }

    @Override public String getName()        { return hero.getName(); }
    @Override public int    getAttack()      { return hero.getAttack(); }
    @Override public int    getDefense()     { return hero.getDefense(); }
    @Override public int    getHealth()      { return hero.getHealth(); }
    @Override public int    getMana()        { return hero.getMana(); }
    @Override public String getSkin()        { return hero.getSkin(); }
    @Override public String getDescription() { return hero.getDescription(); }
    @Override public List<String> getEquipment() { return new ArrayList<>(hero.getEquipment()); }
}
