import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Buku {
    private String judul;
    private int tahunTerbit;
    private Penulis[] penulis;
    private String sinopsis;

    public Buku(String judul, int tahunTerbit, Penulis[] penulis, String sinopsis) {
        this.judul = judul;
        this.tahunTerbit = tahunTerbit;
        this.penulis = penulis;
        this.sinopsis = sinopsis;
    }

    public String getJudul() {
        return judul;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    public Penulis[] getPenulis() {
        return penulis;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public int hitungJumlahKataSinopsis() {
        if (sinopsis == null || sinopsis.isEmpty()) {
            return 0;
        }
        String[] kata = sinopsis.split(" ");
        return kata.length;
    }

    public double cekKesamaan(Buku bukuLain) {
        int sama = 0;
        int total = 4;
        if (this.judul.equals(bukuLain.judul)) {
            sama++;
        }
        if (this.tahunTerbit == bukuLain.tahunTerbit) {
            sama++;
        }
        if (this.sinopsis.equals(bukuLain.sinopsis)) {
            sama++;
        }
        if (this.penulis.length == bukuLain.penulis.length) {
            boolean penulisSama = true;
            for (int i = 0; i < penulis.length; i++) {
                if (!this.penulis[i].getNama().equals(bukuLain.penulis[i].getNama())) {
                    penulisSama = false;
                    break;
                }
            }
            if (penulisSama) {
                sama++;
            }
        }
        return (sama * 100.0) / total;
    }

    public Buku copy() {
        Penulis[] copyPenulis = new Penulis[this.penulis.length];
        for (int i = 0; i < penulis.length; i++) {
            copyPenulis[i] = new Penulis(this.penulis[i].getNama());
        }
        return new Buku(this.judul, this.tahunTerbit, copyPenulis, this.sinopsis);
    }

    public void bacaFile(String pathFile) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(pathFile));
            String data = br.readLine();
            if (data != null) {
                String[] bagian = data.split(";");
                this.judul = bagian[0].trim();
                this.penulis = new Penulis[1];
                this.penulis[0] = new Penulis(bagian[1].trim());
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Gagal membaca file");
        }
    }

    public void simpanFile(String namaFile) {
        try {
            FileWriter writer = new FileWriter(namaFile);
            writer.write(judul + ";");
            for (int i = 0; i < penulis.length; i++) {
                writer.write(penulis[i].getNama());

                if (i < penulis.length - 1) {
                    writer.write(",");
                }
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file");
        }
    }

    public double hitungRoyalti(double hargaBuku) {
        return hargaBuku * 0.10;
    }

    public double hitungRoyalti(double hargaBuku, double persen) {
        return hargaBuku * (persen / 100);
    }
}
