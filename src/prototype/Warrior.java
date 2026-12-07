package prototype;

public final class Warrior extends GameCharacter {
    private int fury;

    public Warrior(String name, Stats stats, int fury) {
        super(name, stats);
        this.fury = fury;
    }

    private Warrior(Warrior source) {
        super(source);
        fury = source.fury;
    }

    @Override
    public Warrior clone() {
        return new Warrior(this);
    }

    public int getFury() {
        return fury;
    }

    public void setFury(int fury) {
        this.fury = fury;
    }
}
