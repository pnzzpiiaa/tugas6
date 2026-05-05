class Hero {
    String nama;
    String role;
    int level;

    public Hero(String nama, String role, int level) {
        this.nama = nama;
        this.role = role;
        this.level = level;
    }

    public void tampilkanInfo() {
        System.out.println("Nama Hero : " + nama);
        System.out.println("Role      : " + role);
        System.out.println("Level     : " + level);
    }

    public void attack() {
        System.out.println(nama + " melakukan serangan biasa!");
    }
}