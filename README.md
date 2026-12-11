# Biodata Dua Layar

Tugas Android Fundamentals 07 (Intent) - Pemrograman Mobile.

**Nama:** Reysa Nailah
**NPM:** 2409020236
**Mata kuliah:** Pemrograman Mobile
**Dosen:** Mhd. Iqbal Pradipta, S.Si., M.Kom.

## Deskripsi

Aplikasi Android sederhana (Kotlin) dengan tiga layar yang saling terhubung memakai Intent.

## Fitur

- **MainActivity**: form nama, NIM, dan program studi, dengan validasi semua field wajib diisi.
- **DetailActivity**: menampilkan data dari extras, dilengkapi tombol Edit dan Bagikan.
- **EditActivity**: mengubah nama dan program studi, lalu mengirim hasilnya kembali memakai Activity Result API.
- **Implicit Intent**: tombol Bagikan membuka chooser untuk berbagi ringkasan biodata.

## Konsep yang digunakan

- Explicit Intent dan Implicit Intent
- Kirim dan terima data dengan extras (contract key berupa constant)
- Activity Result API (`registerForActivityResult`, `setResult`, `finish`)
- Penanganan `ActivityNotFoundException`
- `android:exported="false"` untuk Activity internal
- View Binding

## Pengujian

Sudah diuji: validasi data kosong, tombol Simpan dan Batal, tombol Back, tombol Bagikan, serta rotasi layar.

## Cara menjalankan

1. Buka project di Android Studio.
2. Tunggu Gradle sync selesai.
3. Hubungkan HP Android (USB debugging aktif) atau pakai emulator.
4. Klik tombol Run.

<img src="PM-android(1).jpeg" width="250">
<img src="PM-android(2).jpeg" width="250">
