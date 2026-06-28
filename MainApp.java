public class MainApp {
    public static void main(String[] args) {
        HeroDAO dao = new HeroDAO();

        // ===================== CREATE =====================
        dao.tambahHero(new Hero(1, "Aragorn", 50));
        dao.tambahHero(new Hero(2, "Legolas", 45));
        dao.tambahHero(new Hero(3, "Gimli", 40));

        // ===================== READ AWAL =====================
        System.out.println("\n--- Data Awal ---");
        for (Hero hero : dao.ambilSemuaHero()) {
            System.out.println(hero);
        }

        // ===================== UPDATE =====================
        System.out.println("\n--- Proses UPDATE: Edit Level Hero ID 1 ---");
        dao.updateLevel(1, 100); // Edit hero dengan ID 1, levelnya dinaikkan jadi 100

        // ===================== DELETE =====================
        System.out.println("\n--- Proses DELETE: Memecat Hero ID 2 ---");
        dao.hapusHero(2); // Hapus hero dengan ID 2

        // ===================== VERIFIKASI DENGAN READ =====================
        System.out.println("\n--- Data Setelah Update & Delete ---");
        for (Hero hero : dao.ambilSemuaHero()) {
            System.out.println(hero);
        }
    }
}