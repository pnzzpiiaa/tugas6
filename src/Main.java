public class Main {
    public static void main(String[] args) {

        Tank t = new Tank("Gatot", 10);
        Mage m = new Mage("Lunara", 12);
        Marksman mm = new Marksman("Arven", 8);

        System.out.println("=== TANK ===");
        t.tampilkanInfo();
        t.attack();
        t.defend();

        System.out.println("\n=== MAGE ===");
        m.tampilkanInfo();
        m.attack();
        m.castSpell();

        System.out.println("\n=== MARKSMAN ===");
        mm.tampilkanInfo();
        mm.attack();
        mm.shoot();
    }
}