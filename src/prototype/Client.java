package prototype;

import java.util.List;
import java.util.Set;

public class Client {
    public static void main(String[] args) {
        Warrior warrior = new Warrior("Chiến binh", new Stats(120, 15, 25, 18), 10);
        warrior.equip(new Equipment("Kiếm", 8));

        Mage mage = new Mage("Pháp sư", new Stats(75, 100, 14, 8), List.of("Cầu lửa"));
        mage.equip(new Equipment("Gậy phép", 12));

        Monster monster = new Monster("Quái vật", new Stats(100, 0, 20, 12), List.of("Vàng"));
        monster.equip(new Equipment("Giáp đá", 5));

        CharacterRegistry registry = new CharacterRegistry();
        registry.register("warrior", warrior);
        registry.register("mage", mage);
        registry.register("monster", monster);

        check(registry.keys().equals(Set.of("warrior", "mage", "monster")),
                "Registry phải chứa đủ ba khóa");
        testWarriorCopies(registry, warrior);
        testMageCopies(registry, mage);
        testMonsterCopies(registry, monster);
        System.out.println("Tất cả kiểm thử đều đạt.");
    }

    private static void testWarriorCopies(CharacterRegistry registry, Warrior original) {
        Warrior first = (Warrior) registry.create("warrior");
        Warrior second = (Warrior) registry.create("warrior");
        check(first != second && first != original && second != original,
                "Mỗi lần tạo phải trả về một nhân vật riêng");
        check(first.getStats() != second.getStats() && first.getStats() != original.getStats(),
                "Mỗi nhân vật phải có Stats riêng");
        check(first.getEquipments().get(0) != second.getEquipments().get(0)
                        && first.getEquipments().get(0) != original.getEquipments().get(0),
                "Mỗi nhân vật phải có đối tượng Kiếm riêng");
        checkDefaultWarrior(first);

        first.setName("Chiến binh A");
        first.getStats().setHp(150);
        first.getEquipments().get(0).setBonus(30);
        first.equip(new Equipment("Khiên", 5));
        first.setFury(25);
        check(first.getName().equals("Chiến binh A") && first.getStats().getHp() == 150
                        && first.getEquipments().size() == 2
                        && first.getEquipments().get(0).getBonus() == 30 && first.getFury() == 25,
                "Thay đổi phải có hiệu lực trên bản sao thứ nhất");

        checkDefaultWarrior(original);
        checkDefaultWarrior(second);
        checkDefaultWarrior((Warrior) registry.create("warrior"));
        System.out.println("PASS Warrior | Bản A: HP 150, Kiếm +30, 2 món. Mẫu và bản B: HP 120, Kiếm +8, 1 món.");

        original.getStats().setHp(1);
        original.getEquipments().get(0).setBonus(1);
        checkDefaultWarrior((Warrior) registry.create("warrior"));
        System.out.println("PASS Registry | Sửa đối tượng đã đem đăng ký không làm đổi mẫu trong kho.");
    }

    private static void checkDefaultWarrior(Warrior warrior) {
        Stats stats = warrior.getStats();
        List<Equipment> equipments = warrior.getEquipments();
        check(warrior.getName().equals("Chiến binh") && warrior.getFury() == 10
                        && stats.getHp() == 120 && stats.getMp() == 15
                        && stats.getAttack() == 25 && stats.getDefense() == 18
                        && equipments.size() == 1 && equipments.get(0).getName().equals("Kiếm")
                        && equipments.get(0).getBonus() == 8,
                "Mẫu và các bản sao khác phải giữ cấu hình Chiến binh ban đầu");
    }

    private static void testMageCopies(CharacterRegistry registry, Mage original) {
        Mage first = (Mage) registry.create("mage");
        Mage second = (Mage) registry.create("mage");
        first.addSpell("Băng tiễn");
        check(first.getSpells().equals(List.of("Cầu lửa", "Băng tiễn")),
                "Phép mới phải được thêm vào bản sao thứ nhất");
        check(original.getSpells().equals(List.of("Cầu lửa"))
                        && second.getSpells().equals(List.of("Cầu lửa"))
                        && ((Mage) registry.create("mage")).getSpells().equals(List.of("Cầu lửa")),
                "Mỗi Pháp sư phải có danh sách phép riêng");
        System.out.println("PASS Mage | Danh sách phép của từng bản sao độc lập.");
    }

    private static void testMonsterCopies(CharacterRegistry registry, Monster original) {
        Monster first = (Monster) registry.create("monster");
        Monster second = (Monster) registry.create("monster");
        first.addLoot("Ngọc");
        check(first.getLootTable().equals(List.of("Vàng", "Ngọc")),
                "Vật phẩm mới phải được thêm vào bản sao thứ nhất");
        check(original.getLootTable().equals(List.of("Vàng"))
                        && second.getLootTable().equals(List.of("Vàng"))
                        && ((Monster) registry.create("monster")).getLootTable().equals(List.of("Vàng")),
                "Mỗi Quái vật phải có bảng vật phẩm rơi riêng");
        System.out.println("PASS Monster | Bảng vật phẩm rơi của từng bản sao độc lập.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
