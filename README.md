# Info Kampus UNSIA — project tugas Android
Java 17, XML, Activity dan tiga Android native Fragment. Tidak memakai database/server. Logo adalah ilustrasi ulang vektor berdasarkan referensi visual, bukan file logo resmi karena unduhan gagal. Dapat diganti dengan PNG resmi bernama logo_unsia.png (hapus XML logo lama terlebih dahulu).

## Menjalankan
1. Ekstrak ZIP, buka Android Studio > Open > pilih folder InfoKampusUNSIA yang berisi settings.gradle.
2. Gunakan Gradle JDK 17 dan instal Android SDK Platform 35 lewat SDK Manager. Gradle versi 8.9 diperlukan untuk AGP 8.7.3. Jika IDE meminta Gradle distribution, pilih 8.9 atau gunakan instalasi Gradle 8.9 lokal. Project ini tidak menyertakan binary Gradle wrapper; jika perlu jalankan `gradle wrapper --gradle-version 8.9` dari root dengan Gradle 8.9 terinstal.
3. Sync Project with Gradle Files (internet dibutuhkan pertama kali), pilih emulator atau HP Android (USB debugging), klik Run.
ad
## Akun demo
admin / admin123 / Admin; mahasiswa / user123 / User.

## Uji sesuai bobot
- Splash 3 detik, lalu Login.
- Login -> Register -> Login; Register tidak beraksi; Reset mengosongkan isian.
- Login salah ditolak, termasuk mahasiswa dengan role Admin.
- Admin: Beranda, Informasi, Profil; tambah pengumuman demo dan lihat data akun. User: tiga menu, tanpa fungsi administrasi. Pengumuman demo tersimpan lokal dan dapat dibaca User.
- Logout -> konfirmasi Ya -> Login, Back tidak kembali ke Dashboard.

## Referensi
Informasi kampus: https://pmb.unsia.ac.id/spmbfront/ dan https://unsia.ac.id/.
Referensi visual logo: https://campusnet.news/universitas-siber-asia-buka-peluang-suksesmu-di-era-digital/ dan https://ramaekayudha-250401010385.vercel.app/images/logo-unsia.png.
Aplikasi tugas, bukan aplikasi resmi UNSIA. Kredensial hardcoded hanya untuk demonstrasi; jangan digunakan pada produksi. Belum diuji build/emulator karena Android SDK/Gradle tidak tersedia pada lingkungan pembuatan.
