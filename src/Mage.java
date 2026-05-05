class Mage extends Hero {

    public Mage(String nama, int level) {
        super(nama, "Mage", level);
    }

    @Override
    public void attack() {
        System.out.println(nama + " menyerang dengan sihir!");
    }

    public void castSpell() {
        System.out.println(nama + " mengeluarkan spell dahsyat!");
    }
}