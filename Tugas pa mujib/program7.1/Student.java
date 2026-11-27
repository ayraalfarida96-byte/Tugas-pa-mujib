public class Student {
    private String nama;
    private int kredit;
    private double ip;
    private double poinMutu;

    public Student(String nama, int kredit, double poinMutu) {
        this.nama = nama;
        this.kredit = kredit;
        this.poinMutu = poinMutu;
        hitungIP();
    }

    // 4a. Mengembalikan nilai rata-rata IP saat ini (poin mutu / kredit)
    public double hitungIP() {
        if (kredit > 0) {
            this.ip = poinMutu / kredit;
        } else {
            this.ip = 0.0;
        }
        return this.ip;
    }

    // 4b. Menambah kredit & poin mutu, lalu memperbarui IP
    public void tambahKreditDanPoin(int kreditBaru, double poinMutuBaru) {
        this.kredit += kreditBaru;
        this.poinMutu += poinMutuBaru;
        hitungIP();
    }

    public String getNama() {
        return nama;
    }

    public int getKredit() {
        return kredit;
    }

    public double getPoinMutu() {
        return poinMutu;
    }

    public double getIp() {
        return ip;
    }

    public void tampilkanInfo() {
        System.out.printf("Nama: %s | Kredit: %d | Poin Mutu: %.1f | IP: %.2f%n",
                nama, kredit, poinMutu, ip);
    }
}