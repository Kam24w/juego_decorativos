package com.rpg.model;

import java.util.List;

/** Interfaz de componente: Patron Decorator */
public interface Hero {
    String getName();
    int getAttack();
    int getDefense();
    int getHealth();
    int getMana();
    String getDescription();
    List<String> getEquipment();
    String getSkin();       // clave visual de skin para el renderizador de sprites
}
