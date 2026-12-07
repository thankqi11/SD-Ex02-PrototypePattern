package prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class GameCharacter implements Prototype<GameCharacter> {
    protected String name;
    protected final Stats stats;
    protected final List<Equipment> equipments = new ArrayList<>();

    protected GameCharacter(String name, Stats stats) {
        this.name = name;
        this.stats = stats.copy();
    }

    protected GameCharacter(GameCharacter source) {
        this(source.name, source.stats);
        for (Equipment equipment : source.equipments) {
            equipments.add(equipment.copy());
        }
    }

    @Override
    public abstract GameCharacter clone();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Stats getStats() {
        return stats;
    }

    public List<Equipment> getEquipments() {
        return Collections.unmodifiableList(equipments);
    }

    public void equip(Equipment equipment) {
        equipments.add(equipment.copy());
    }
}
