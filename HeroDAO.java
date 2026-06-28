import java.util.ArrayList;

public class HeroDAO {
    private ArrayList<Hero> daftarHero = new ArrayList<>();

    // ===================== CREATE =====================
    public void tambahHero(Hero hero) {
        daftarHero.add(hero);
        System.out.println("✅ Hero " + hero.getNama() + " berhasil ditambahkan!");
    }

    // ===================== READ =====================
    public ArrayList<Hero> ambilSemuaHero() {
        return daftarHero;
    }

    // ===================== UPDATE =====================
    public void updateLevel(int id_target, int level_baru) {
        // id_target -> dipakai untuk MENCARI hero mana yang levelnya ingin diubah
        // level_baru -> nilai level baru yang akan menggantikan level lama

        boolean ditemukan = false;

        for (Hero hero : daftarHero) {
            if (hero.getId() == id_target) {
                hero.setLevel(level_baru); // ganti level lama dengan level_baru
                ditemukan = true;
                System.out.println("✅ Update Sukses! Hero ID " + id_target + " levelnya sekarang menjadi " + level_baru);
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("⚠️ Update Gagal, hero dengan ID " + id_target + " tidak ditemukan.");
        }
    }

    // ===================== DELETE =====================
    public void hapusHero(int id_target) {
        // id_target -> dipakai untuk MENCARI hero mana yang akan dihapus/dipecat dari ArrayList

        Hero heroDihapus = null;

        for (Hero hero : daftarHero) {
            if (hero.getId() == id_target) {
                heroDihapus = hero;
                break;
            }
        }

        if (heroDihapus != null) {
            daftarHero.remove(heroDihapus); // hapus objek hero dari ArrayList
            System.out.println("🗑️ Hero dengan ID " + id_target + " berhasil dipecat dari guild.");
        } else {
            System.out.println("⚠️ Hapus Gagal, hero dengan ID " + id_target + " tidak ditemukan.");
        }
    }
}