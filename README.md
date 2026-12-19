# pemrograman2-25183207045-Studi-Kasus1

**Nama** : Wahyu Fadilah
**NIM**  : 25183207045
**Kelas** : PTI 3A


Cara Menjalankan
1. Pastikan JDK sudah terinstall.
2. Compile: `javac *.java`
3. Jalankan: `java Main`

Screenshot Output:

<img width="452" height="489" alt="Screenshot 2026-12-19 023034" src="https://github.com/user-attachments/assets/23e06e71-6a64-4159-8740-c36e0bcf3383" />

Jawaban Analisis:
1. Kenapa Kendaraan dibuat abstract? Karena "kendaraan" itu konsep umum, bukan benda nyata yang disewakan. Yang disewakan itu mobil atau motor, dan cara hitung biayanya beda. Dengan abstract, Kendaraan jadi cetakan yang memaksa semua subclass punya hitungBiayaSewa() dengan rumus masing-masing. Kalau ditulis new Kendaraan(...), program error saat compile karena abstract class tidak bisa dibuat objeknya langsung (pesan: Kendaraan is abstract; cannot be instantiated).
2. Keuntungan menyimpan Mobil dan Motor dalam satu list bertipe Kendaraan? Bisa diproses dengan satu perulangan, tanpa kode terpisah untuk tiap jenis. Berkat polymorphism, hitungBiayaSewa() otomatis menjalankan versi milik objek aslinya. Kalau nanti ada jenis baru (misalnya Bus), cukup buat subclass baru dan masukkan ke list tanpa mengubah perulangannya.
