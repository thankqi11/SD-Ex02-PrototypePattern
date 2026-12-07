package prototype;

public final class Equipment {
    private final String name;
    private int bonus;

    public Equipment(String name, int bonus) {
        this.name = name;
        this.bonus = bonus;
    }

    public Equipment copy() {
        return new Equipment(name, bonus);
    }

    public String getName() {
        return name;
    }

    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }
}
