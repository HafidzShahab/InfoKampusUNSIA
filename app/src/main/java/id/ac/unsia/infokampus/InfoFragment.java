// File: InfoFragment.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
public class InfoFragment extends BaseFragment {
 // Tampilkan profil kampus, alamat, pengumuman lokal, dan tautan website. SharedPreferences membaca pengumuman yang disimpan Admin; nilai default digunakan jika belum ada data.
 @Override void render(){heading("Informasi Kampus");card("Universitas Siber Asia (UNSIA)\nPerguruan tinggi dengan pembelajaran jarak jauh (PJJ) secara daring.");card("Alamat: Jl. Harsono RM No. 1, Ragunan, Pasar Minggu, Jakarta Selatan 12550.");heading("Pengumuman");card(host.getSharedPreferences("campus",0).getString("announcement","Belum ada pengumuman demo."));button("Website resmi UNSIA",()->link("https://unsia.ac.id/"));button("Penerimaan mahasiswa baru",()->link("https://pmb.unsia.ac.id/"));}
}
