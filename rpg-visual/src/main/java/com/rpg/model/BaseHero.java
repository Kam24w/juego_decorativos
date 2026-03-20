package com.rpg.model;

import java.util.ArrayList;
import java.util.List;

/** Componente concreto: heroe base con estadisticas por defecto */
public class BaseHero implements Hero {

    private final String name;

    public BaseHero(String name) { this.name = name; }

    @Override public String getName()        { return name; }
    @Override public int    getAttack()      { return 10; }
    @Override public int    getDefense()     { return 5; }
    @Override public int    getHealth()      { return 100; }
    @Override public int    getMana()        { return 30; }
    @Override public String getSkin()        { return "base"; }
    @Override public String getDescription() { return "Un heroe valiente sin equipamiento."; }
    @Override public List<String> getEquipment() { return new ArrayList<>(); }
}
