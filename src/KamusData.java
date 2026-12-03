import java.util.HashMap;

public class KamusData {

    // Key = kata Inggris, Value = terjemahan Indonesia
    private HashMap<String, String> kamus = new HashMap<>();

    public KamusData() {
        isiData();
    }

    private void isiData() {
        // Hewan
        kamus.put("cat", "kucing");     kamus.put("dog", "anjing");
        kamus.put("bird", "burung");    kamus.put("fish", "ikan");
        kamus.put("horse", "kuda");     kamus.put("cow", "sapi");
        kamus.put("goat", "kambing");   kamus.put("chicken", "ayam");
        kamus.put("duck", "bebek");     kamus.put("rabbit", "kelinci");

        // Benda
        kamus.put("book", "buku");      kamus.put("pen", "pena");
        kamus.put("pencil", "pensil");  kamus.put("table", "meja");
        kamus.put("chair", "kursi");    kamus.put("door", "pintu");
        kamus.put("window", "jendela"); kamus.put("bag", "tas");
        kamus.put("shoe", "sepatu");    kamus.put("hat", "topi");

        // Alam
        kamus.put("water", "air");      kamus.put("fire", "api");
        kamus.put("earth", "tanah");    kamus.put("wind", "angin");
        kamus.put("sun", "matahari");   kamus.put("moon", "bulan");
        kamus.put("star", "bintang");   kamus.put("rain", "hujan");
        kamus.put("tree", "pohon");     kamus.put("flower", "bunga");

        // Makanan
        kamus.put("rice", "nasi");      kamus.put("bread", "roti");
        kamus.put("milk", "susu");      kamus.put("egg", "telur");
        kamus.put("meat", "daging");    kamus.put("apple", "apel");
        kamus.put("banana", "pisang");  kamus.put("orange", "jeruk");
        kamus.put("sugar", "gula");     kamus.put("salt", "garam");

        // Orang
        kamus.put("father", "ayah");    kamus.put("mother", "ibu");
        kamus.put("brother", "saudara laki-laki");
        kamus.put("sister", "saudara perempuan");
        kamus.put("child", "anak");     kamus.put("friend", "teman");
        kamus.put("teacher", "guru");   kamus.put("student", "siswa");
        kamus.put("doctor", "dokter");  kamus.put("farmer", "petani");

        // Kata kerja
        kamus.put("eat", "makan");      kamus.put("drink", "minum");
        kamus.put("sleep", "tidur");    kamus.put("walk", "berjalan");
        kamus.put("run", "berlari");    kamus.put("read", "membaca");
        kamus.put("write", "menulis");  kamus.put("speak", "berbicara");
        kamus.put("listen", "mendengarkan"); kamus.put("see", "melihat");
        kamus.put("buy", "membeli");    kamus.put("sell", "menjual");
        kamus.put("open", "membuka");   kamus.put("close", "menutup");
        kamus.put("learn", "belajar");  kamus.put("teach", "mengajar");
        kamus.put("play", "bermain");   kamus.put("work", "bekerja");
        kamus.put("sing", "menyanyi");  kamus.put("swim", "berenang");

        // Kata sifat
        kamus.put("big", "besar");      kamus.put("small", "kecil");
        kamus.put("long", "panjang");   kamus.put("short", "pendek");
        kamus.put("hot", "panas");      kamus.put("cold", "dingin");
        kamus.put("new", "baru");       kamus.put("old", "tua");
        kamus.put("good", "baik");      kamus.put("bad", "buruk");
        kamus.put("happy", "senang");   kamus.put("sad", "sedih");
        kamus.put("fast", "cepat");     kamus.put("slow", "lambat");
        kamus.put("beautiful", "cantik"); kamus.put("clean", "bersih");
        kamus.put("dirty", "kotor");    kamus.put("easy", "mudah");
        kamus.put("difficult", "sulit"); kamus.put("expensive", "mahal");

        // Warna dan angka
        kamus.put("red", "merah");      kamus.put("blue", "biru");
        kamus.put("green", "hijau");    kamus.put("yellow", "kuning");
        kamus.put("black", "hitam");    kamus.put("white", "putih");
        kamus.put("one", "satu");       kamus.put("two", "dua");
        kamus.put("three", "tiga");     kamus.put("four", "empat");
        kamus.put("five", "lima");

        // Lain-lain
        kamus.put("house", "rumah");    kamus.put("school", "sekolah");
        kamus.put("car", "mobil");      kamus.put("time", "waktu");
        kamus.put("day", "hari");       kamus.put("night", "malam");
        kamus.put("morning", "pagi");   kamus.put("computer", "komputer");
        kamus.put("phone", "telepon");
    }

    // Mengembalikan terjemahan, atau null jika kata tidak ada
    public String cari(String kata) {
        return kamus.get(kata.trim().toLowerCase());
    }

    public int jumlahKata() {
        return kamus.size();
    }
}