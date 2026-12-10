// File: ProfileFragment.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
public class ProfileFragment extends BaseFragment {
 // Tampilkan username dan role dari Dashboard. Akun merupakan akun demo, bukan akun resmi kampus. Tombol informasi hak akses tambahan hanya tersedia bagi Admin.
 @Override void render(){heading("Profil Pengguna");card("Username: "+host.username+"\nStatus: "+host.role+"\nUniversitas Siber Asia");card("Aplikasi demonstrasi tugas kuliah. Akun lokal bukan akun resmi universitas.");if(host.isAdmin())button("Informasi hak akses",()->dialog("Admin","Dapat membaca informasi serta mengelola pengumuman demo dan melihat data akun demo."));}
}
