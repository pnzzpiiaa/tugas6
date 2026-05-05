class Marksman extends Hero {

    public Marksman(String nama, int level) {
        super(nama, "Marksman", level);
    }

    @Override
    public void attack() {
        System.out.println(nama + " menembak dari jarak jauh!");
    }

    public void shoot() {
        System.out.println(nama + " menembakkan panah cepat!");
    }
}