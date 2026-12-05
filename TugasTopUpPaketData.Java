// Aplikasi Top Up Paket Data

//tidak menggunakan modifier public karena yang digunakan dalam file ini class "TopUpPaketData" adalah class utama.
class PenggunaKartu {   //Mendefinisikan class PenggunaKartu sebagai superclass/Class induk untuk pengguna kartu reguler
    protected String NomorTelepon;      //menggunakan protected agar dapat diakses oleh class ini dan subclass (KartuBonusKuota)
    protected int PaketData;        //dalam MB
    protected int MasaAktif;        //dalam hari

    // Variabel static untuk menghitung total transaksi top up yang dimulai dari 0
    public static int totalTransaksiTopUp = 0;      //Menggunakan static agar dapat diakses diluar class, dan "static" digunakan agar nilainya dapat diakses tanpa membuat objek dari class PenggunaKartu.
    
    // Constructor keyword "this" untuk menginisialisasi nilai awal atribut saat objek dibuat dengan "new"
    public PenggunaKartu(String NomorTelepon, int PaketData, int MasaAktif) {
        this.NomorTelepon = NomorTelepon; 
        this.PaketData = PaketData;
        this.MasaAktif = MasaAktif;
    }

    // Get method untuk membaca/mendapatkan nilai nomor telepon, paket data, dan masa aktif
    public String getNomorTelepon() {   //get method untuk mendapatkan nilai nomor telepon
        return NomorTelepon;    //return untuk mengembalikan nilai nomor telepon
    }

    public int getPaketData() {     //get method untuk mendapatkan nilai paket data
        return PaketData;   //return untuk mengembalikan nilai paket data
    }

    public int getMasaAktif() {     //get method untuk mendapatkan nilai masa aktif
        return MasaAktif;   //return untuk mengembalikan nilai masa aktif
    }

    // Static method untuk melihat jumlah top up yang telah dilakukan
    public static int LihatJumlahTopUp() {     //static agar bisa dipanggil tanpa membuat objek dari class PenggunaKartu
        return totalTransaksiTopUp;     //untuk mengembalikan nilai total transaksi top up yang telah dilakukan
    }

    // Metode untuk menampilkan informasi pengguna kartu
    public void TampilkanInfo() {   //metode untuk menampilkan informasi pengguna kartu, menggunakan void karena tidak mengembalikan nilai apapun
        System.out.println("Nomor Telepon: " + NomorTelepon);   //Menampilkan nomor telepon pengguna kartu ke layar
        System.out.println("Paket Data: " + PaketData + " MB");    //Menampilkan paket data pengguna kartu ke layar
        System.out.println("Masa Aktif: " + MasaAktif + " hari");   //Menampilkan masa aktif pengguna kartu ke layar
    }

    // Metode untuk melakukan top up paket data
    public void TopUpPaketData(int jumlahTopUp) {   //metode untuk melakukan top up paket data, menggunakan void karena untuk memproses top up paket data berdasarkan jumlah top up yang diberikan sebagai parameter.
        if (jumlahTopUp <= 0) {     // Mengecek apakah jumlah top up yang diberikan lebih dari 0
            System.out.println("Jumlah top up harus lebih dari 0 MB.");     // Menampilkan pesan kesalahan jika jumlah top up tidak valid
        } else {
            this.PaketData += jumlahTopUp;  // Menambahkan jumlah top up ke paket data yang ada ke sisa PaketData/
            this.MasaAktif += 30; // Menambahkan masa aktif 30 hari setiap kali top up
            totalTransaksiTopUp++; // Menambahkan jumlah top up yang telah dilakukan
            System.out.println("Top Up Berhasil! Paket Data sekarang: " + PaketData + " MB, Masa Aktif: " + MasaAktif + " hari");   // Menampilkan pesan sukses top up paket data ke layar
        }
    }
}

// Subclass menggunakan keyword "extends" dan "super"
class KartuBonusKuota extends PenggunaKartu {
    protected int BonusKuota;   //Atribut tambahan untuk bonus kuota yang dimiliki oleh pengguna kartu bonus kuota.

    // Constructor subclass yang memanggil constructor superclass menggunakan keyword "super" untuk menginisialisasi atribut yang diwarisi dari superclass.
    public KartuBonusKuota(String NomorTelepon, int PaketData, int MasaAktif, int BonusKuota) {
        super(NomorTelepon, PaketData, MasaAktif);  //Memanggil constructor superclass (PenggunaKartu) untuk mengisi atribut induk (NomorTelepon, PaketData, MasaAktif) dari subclass (KartuBonusKuota).
        this.BonusKuota = BonusKuota;   //Menginisialisasi atribut BonusKuota milik subclass (KartuBonusKuota) dengan nilai yang diberikan saat objek dibuat.
    }

    // Getter method untuk membaca/mendapatkan nilai bonus kuota
    public int getBonusKuota() {    //get method untuk mendapatkan nilai bonus kuota
        return BonusKuota;  //return untuk mengembalikan nilai bonus kuota
    }

    // Override(Menimpa) metode TopUpPaketData milik superclass untuk menambahkan bonus kuota saat melakukan top up paket data.
    @Override
    public void TopUpPaketData(int jumlahTopUp) {
        if (jumlahTopUp <= 0) { // Mengecek apakah jumlah top up yang diberikan lebih dari 0
            System.out.println("Jumlah top up harus lebih dari 0 MB."); // Menampilkan pesan kesalahan jika jumlah top up tidak valid
        } else {
            int totalTopUp = jumlahTopUp + BonusKuota;  // Menjumlahkan total top up dengan menambahkan bonus kuota
            super.TopUpPaketData(totalTopUp); // Memanggil metode top up dari superclass
            System.out.println("Bonus Kuota: " + BonusKuota + " MB telah ditambahkan ke paket data.");  // Menampilkan pesan bonus kuota yang telah ditambahkan ke paket data
        }
    }
    
    // Override(Menimpa) metode TampilkanInfo milik superclass untuk menampilkan informasi tambahan tentang bonus kuota.
    @Override
    public void TampilkanInfo() {  
        super.TampilkanInfo();   // Memanggil metode TampilkanInfo dari superclass untuk menampilkan informasi dasar pengguna kartu
        System.out.println("Bonus Kuota: " + BonusKuota + " MB");   // Menampilkan informasi tambahan bonus kuota pengguna kartu bonus kuota
    }
}

// Class utama untuk menjalankan aplikasi top up paket data
public class TugasTopUpPaketData {
    public static void main(String[] args) {    // Method main untuk menjalankan aplikasi top up paket data
        // Object pengguna1 = pengguna kartu reguler (superclass)
        PenggunaKartu pengguna1 = new PenggunaKartu("081234567890", 500, 30);   
        System.out.println("Informasi Pengguna 1 Sebelum Top Up:"); // Menampilkan informasi pengguna 1 sebelum melakukan top up paket data
        pengguna1.TampilkanInfo();  // Memanggil metode TampilkanInfo untuk menampilkan informasi pengguna 1

        System.out.println("\nMelakukan Top Up Paket Data...");     // Menampilkan pesan bahwa pengguna 1 akan melakukan top up paket data
        pengguna1.TopUpPaketData(1000); // Top up 1000 MB

        System.out.println("\nInformasi Pengguna 1 Setelah Top Up:");   // Menampilkan informasi pengguna 1 setelah melakukan top up paket data
        pengguna1.TampilkanInfo();  // Memanggil metode TampilkanInfo untuk menampilkan informasi pengguna 1 setelah top up

        // Object pengguna2 = pengguna kartu bonus kuota (subclass)
        KartuBonusKuota pengguna2 = new KartuBonusKuota("081987654321", 300, 15, 200);
        System.out.println("\nInformasi Pengguna 2 Sebelum Top Up:");
        pengguna2.TampilkanInfo();

        System.out.println("\nMelakukan Top Up Paket Data...");
        pengguna2.TopUpPaketData(500); // Top up 500 MB

        System.out.println("\nInformasi Pengguna 2 Setelah Top Up:");
        pengguna2.TampilkanInfo();

        // Panggil metode static untuk melihat jumlah top up yang telah dilakukan
        System.out.println("\nJumlah Top Up yang telah dilakukan: " + PenggunaKartu.LihatJumlahTopUp());  //Menampilkan jumlah top up yang telah dilakukan oleh semua pengguna kartu (baik reguler maupun bonus kuota) dengan memanggil metode static LihatJumlahTopUp() dari class PenggunaKartu.
    }   //Menutup blok method main
}   //Menutup blok class TugasTopUpPaketData
