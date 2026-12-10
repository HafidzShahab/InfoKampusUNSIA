// File: HomeFragment.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
import android.app.AlertDialog; import android.widget.EditText;
public class HomeFragment extends BaseFragment {
 // Tampilkan username, status, serta keterangan hak akses akun.
 @Override void render(){heading("Selamat datang, "+host.username);card("Status: "+host.role+"\n"+(host.isAdmin()?"Akses penuh":"Akses terbatas"));heading("Layanan kampus");
 // Kedua tombol layanan membuka Fragment yang dapat diakses semua akun.
 button("Informasi akademik",()->host.show(new InfoFragment()));button("Profil saya",()->host.show(new ProfileFragment()));
 // Fitur khusus Admin tidak ditampilkan kepada User.
 // Khusus Admin: tampilkan menu pengelolaan pengumuman dan data akun demo. Pengumuman disimpan dalam SharedPreferences setelah validasi input; User hanya melihat keterangan pembatasan.
 if(host.isAdmin()){heading("Administrasi");button("Kelola pengumuman",()->{EditText input=new EditText(host);input.setHint("Isi pengumuman");new AlertDialog.Builder(host).setTitle("Tambah pengumuman demo").setView(input).setPositiveButton("Simpan",(d,w)->{if(host.isAdmin()&&!input.getText().toString().trim().isEmpty()){host.getSharedPreferences("campus",0).edit().putString("announcement",input.getText().toString()).apply();dialog("Berhasil","Pengumuman disimpan secara lokal.");}}).setNegativeButton("Batal",null).show();});button("Data pengguna",()->dialog("Akun demo","admin — Admin\nmahasiswa — User"));}else card("Pengelolaan pengumuman dan data pengguna hanya tersedia untuk Admin."); }
}
