package prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Mage extends GameCharacter {
    private final List<String> spells;

    public Mage(String name, Stats stats, List<String> spells) {
        super(name, stats);
        this.spells = new ArrayList<>(spells);
    }

    private Mage(Mage source) {
        super(source);
        spells = new ArrayList<>(source.spells);
    }

    @Override
    public Mage clone() {
        return new Mage(this);
    }

    public List<String> getSpells() {
        return Collections.unmodifiableList(spells);
    }

    public void addSpell(String spell) {
        spells.add(spell);
    }
}
