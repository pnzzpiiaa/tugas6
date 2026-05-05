class Tank extends Hero {

    public Tank(String nama, int level) {
        super(nama, "Tank", level);
    }

    @Override
    public void attack() {
        System.out.println(nama + " menyerang dengan perisai kuat!");
    }

    public void defend() {
        System.out.println(nama + " mengaktifkan skill pertahanan!");
    }
}