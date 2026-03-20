# ⚔ RPG Hero Builder — Visual Edition
### Decorator Design Pattern · Patrones de Software
**Universidad Cooperativa de Colombia — Semestre Cuarto**  
**Docente:** Jhonatan Andres Mideros Narvaez

---

## 🎮 What is this?

A **fully visual RPG combat game** that demonstrates the **Decorator Design Pattern**.
Your hero is drawn as a **pixel-art character** on a canvas, animated with attack/hurt
states. You equip armor, weapons, magic powers and temporary buffs — each one is a
**Decorator** that wraps the hero and dynamically adds stats. Then battle one of 5
enemies with animated round-by-round combat.

Features:
- 🎨 Pixel-art procedural sprites for hero + 5 enemies (all drawn with Canvas API)
- ⚔ Animated combat: attack, hurt, idle states per character
- 🛡 Visual equipment slots — each piece changes the hero sprite appearance
- 🎵 Procedural background music + SFX via Web Audio API (no files needed)
- 📊 Live stat bars updating as you equip items
- 🔗 Live Decorator chain visualization
- 🖥 Embedded HTTP server (no frameworks, Java standard library only)

---

## 📁 Project Structure

```
rpg-visual/
├── run.sh                          ← Linux/Mac: compile & run
├── run.bat                         ← Windows:   compile & run
├── README.md
│
├── resources/
│   └── static/
│       └── index.html              ← Full game UI (served at localhost:8080)
│
└── src/main/java/com/rpg/
    ├── Main.java                   ← Entry point, HTTP server startup
    │
    ├── model/
    │   ├── Hero.java               ← Component Interface
    │   └── BaseHero.java           ← Concrete Component (base stats)
    │
    ├── decorator/
    │   ├── HeroDecorator.java      ← Abstract Decorator
    │   ├── ArmorDecorator.java     ← +DEF +HP  / changes sprite armor layer
    │   ├── WeaponDecorator.java    ← +ATK      / renders weapon in sprite hand
    │   ├── PowerDecorator.java     ← +ATK +MANA/ adds magic glow to sprite
    │   └── BuffDecorator.java      ← +ATK +DEF +HP / adds aura to sprite
    │
    ├── combat/
    │   ├── Enemy.java              ← Enemy model + static catalogue (5 enemies)
    │   └── CombatSimulator.java    ← Round-by-round combat → JSON event list
    │
    └── server/
        ├── Main.java               ← (see com/rpg/Main.java)
        ├── FrontendHandler.java    ← GET /          → serves index.html
        ├── HeroHandler.java        ← GET /hero      → hero JSON + combat events
        ├── CatalogueHandler.java   ← GET /catalogue → all items + enemies
        ├── HeroFactory.java        ← Builds decorator chain from HTTP params
        ├── QueryParser.java        ← Parses query strings
        └── JsonBuilder.java        ← Minimal JSON serializer (no dependencies)
```

---

## 🎯 Decorator Pattern Roles

| Role | Class |
|------|-------|
| **Component Interface** | `Hero` |
| **Concrete Component** | `BaseHero` |
| **Abstract Decorator** | `HeroDecorator` |
| **Concrete Decorators** | `ArmorDecorator`, `WeaponDecorator`, `PowerDecorator`, `BuffDecorator` |

### How the chain works in code

```java
// Start with a plain hero (ATK:10 DEF:5 HP:100 MANA:30)
Hero hero = new BaseHero("Aldric");

// Wrap with armor  → DEF +8, HP +40
hero = new ArmorDecorator(hero, "chain", "Chainmail", 8, 40);

// Wrap with weapon → ATK +28
hero = new WeaponDecorator(hero, "excal", "Excalibur", 28);

// Wrap with magic  → ATK +18, MANA +35
hero = new PowerDecorator(hero, "thunder", "Thunder Bolt", 18, 35);

// Wrap with buff   → ATK +5, DEF +3, HP +15
hero = new BuffDecorator(hero, "warcry", "War Cry", 5, 3, 15);

// Each call delegates upward through the chain:
hero.getAttack()   // → 10 + 28 + 18 + 5  = 61
hero.getDefense()  // → 5  + 8  + 3        = 16
hero.getHealth()   // → 100 + 40 + 15      = 155
hero.getMana()     // → 30 + 35            = 65
```

---

## 🚀 How to Run

### Requirements
- **Java 11 or higher** (uses `var`, text blocks, `readAllBytes`)
- No external libraries — only `com.sun.net.httpserver` (included in JDK)

### Linux / macOS
```bash
chmod +x run.sh
./run.sh
```

### Windows
```bat
run.bat
```

### Manual compile & run
```bash
# Compile
mkdir out
find src/main/java -name "*.java" | xargs javac -d out -sourcepath src/main/java

# Run  (colon on Linux/Mac, semicolon on Windows)
java -cp out:resources com.rpg.Main
```

Then open **http://localhost:8080** in your browser.

---

## 🌐 REST API

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/` | GET | Serves the game UI (`index.html`) |
| `/catalogue` | GET | Returns all items and enemies as JSON |
| `/hero` | GET | Returns hero stats; add `&enemy=N` for combat |

### `/hero` Query Parameters

| Param | Values | Description |
|-------|--------|-------------|
| `name` | string | Hero name |
| `armor` | 0–2 | 0=Leather Vest, 1=Chainmail, 2=Dragon Scale |
| `weapon` | 0–2 | 0=Iron Dagger, 1=Battle Axe, 2=Excalibur |
| `power` | 0–2 | 0=Fire Aura, 1=Thunder Bolt, 2=Arcane Surge |
| `buff` | 0–2 | 0=War Cry, 1=Berserker, 2=Holy Shield |
| `enemy` | 0–4 | Triggers combat simulation; 4=Dragon |

### Example
```
GET /hero?name=Aldric&armor=2&weapon=2&power=1&buff=0&enemy=4
```

---

## ✅ Decorator Pattern Advantages (applied here)

- **Flexibility** — Any combination of 4 equipment types works at runtime without subclasses.
- **Composition > Inheritance** — No `ArmoredSwordsmanWithThunderBuffedHero` class needed.
- **Open/Closed Principle** — Adding a new item type = one new decorator class, zero changes elsewhere.
- **Transparent wrapping** — The game engine always calls `hero.getAttack()`, regardless of how many layers are stacked.
- **Visual reflection** — The `getSkin()` chain builds a composite key that the canvas renderer reads to draw the correct sprite layers.
