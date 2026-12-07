package prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Monster extends GameCharacter {
    private final List<String> lootTable;

    public Monster(String name, Stats stats, List<String> lootTable) {
        super(name, stats);
        this.lootTable = new ArrayList<>(lootTable);
    }

    private Monster(Monster source) {
        super(source);
        lootTable = new ArrayList<>(source.lootTable);
    }

    @Override
    public Monster clone() {
        return new Monster(this);
    }

    public List<String> getLootTable() {
        return Collections.unmodifiableList(lootTable);
    }

    public void addLoot(String item) {
        lootTable.add(item);
    }
}
