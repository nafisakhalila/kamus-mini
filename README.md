# kamus-mini

# Kamus Mini (Inggris → Indonesia)

Tugas Mata Kuliah Struktur Data - Materi HashMap
Program Studi Informatika, Universitas Muhammadiyah Malang

## Anggota Kelompok
| No | Nama | NIM |
|----|------|-----|
| 1  | Olivia Saqina Wardany  | 202510370110057 |
| 2  | Nafisa Khalila Rahman  | 202510370110075 |

## Deskripsi
Aplikasi desktop berbasis GUI Java (Swing) untuk menerjemahkan kata dari
bahasa Inggris ke bahasa Indonesia. Data kosakata disimpan menggunakan
`java.util.HashMap`, dengan kata Inggris sebagai key dan terjemahan
Indonesia sebagai value.

## Fitur
1. **Pencarian kata** melalui input GUI, lalu klik tombol Terjemahkan atau tekan Enter.
2. **Tidak case-sensitive**: "Apple", "APPLE", dan "apple" menghasilkan hasil yang sama.
3. **Penanganan kata tidak ditemukan**: muncul peringatan "Kata tidak ada di kamus" jika `get(k)` bernilai `null`.
4. **Validasi input kosong**: muncul peringatan jika kolom kata belum diisi.
5. **Lebih dari 100 kosakata** tersimpan di dalam HashMap.

## Screenshots
### Tampilan awal
![Tampilan awal](screenshots/tampilan-awal.png)

### Kata ditemukan
![Berhasil](screenshots/kata-ditemukan.png)

### Kata tidak ditemukan
![Tidak ada](screenshots/katatidak-ditemukan.png)

### Input kosong
![Kosong](screenshots/input-kosong.png)

## Struktur Program
| File | Fungsi |
|------|--------|
| `Main.java` | Titik awal program |
| `KamusData.java` | Menyimpan kosakata di HashMap dan method pencarian |
| `KamusGUI.java` | Tampilan GUI dan logika tombol |

## Cara Menjalankan
    javac -d out src/*.java
    java -cp out Main

## Cara Kerja Singkat
`HashMap.put(kata, arti)` menyimpan pasangan key-value, sedangkan
`HashMap.get(kata)` mengambil arti dengan kompleksitas rata-rata O(1).
Jika key tidak ditemukan, `get` mengembalikan `null`.
