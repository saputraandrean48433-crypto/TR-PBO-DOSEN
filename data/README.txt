DATABASE CSV APLIKASI CARWASH

Isi folder:
- users.csv             : akun admin/kasir
- pelanggan.csv         : data pelanggan
- kendaraan.csv         : kendaraan milik pelanggan
- layanan.csv           : daftar layanan dan harga
- transaksi.csv         : transaksi utama
- detail_transaksi.csv  : rincian layanan setiap transaksi

RELASI DATA:
- kendaraan.id_pelanggan -> pelanggan.id_pelanggan
- transaksi.id_pelanggan -> pelanggan.id_pelanggan
- transaksi.id_kendaraan -> kendaraan.id_kendaraan
- transaksi.id_user -> users.id_user
- detail_transaksi.id_transaksi -> transaksi.id_transaksi
- detail_transaksi.id_layanan -> layanan.id_layanan

CATATAN:
1. Data di dalam file merupakan data contoh/dummy dan dapat diganti.
2. Harga disimpan sebagai angka tanpa tanda Rp agar mudah diproses di Java.
3. Format tanggal transaksi: yyyy-MM-dd HH:mm:ss.
4. Untuk prototipe tugas, kolom password dibuat sederhana. Untuk aplikasi nyata,
   jangan menyimpan password dalam teks biasa; gunakan password hashing.
5. Simpan seluruh file CSV dalam satu folder data di root project agar mudah
   dibaca oleh aplikasi Java. Sesuaikan path file dengan lokasi project kamu.
