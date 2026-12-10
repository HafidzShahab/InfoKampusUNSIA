// File: DashboardActivity.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
import android.app.*; import android.os.Bundle; import android.content.Intent; import android.widget.*;
public class DashboardActivity extends Activity {
 // Variabel menyimpan identitas akun yang sedang login.
 String username,role;
 // Tampilkan layout Dashboard ketika Activity dibuat.
 @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_dashboard);
 // Baca username dan role yang dikirim Login melalui Intent.
 username=getIntent().getStringExtra("username");role=getIntent().getStringExtra("role");
 // Jika identitas tidak tersedia atau role tidak valid, kembali ke Login.
 if(username==null || !("Admin".equals(role)||"User".equals(role))){logout();return;}
 // Tiga menu bawah mengganti Fragment, bukan membuka Activity baru.
 // Menu Beranda mengganti isi container dengan HomeFragment.
 findViewById(R.id.home).setOnClickListener(v->show(new HomeFragment()));
 // Menu Informasi menampilkan InfoFragment.
 findViewById(R.id.info).setOnClickListener(v->show(new InfoFragment()));
 // Menu Profil menampilkan ProfileFragment.
 findViewById(R.id.profile).setOnClickListener(v->show(new ProfileFragment()));
 // Dialog konfirmasi mencegah logout yang tidak disengaja.
 findViewById(R.id.logout).setOnClickListener(v->new AlertDialog.Builder(this).setMessage("Keluar dari akun?").setPositiveButton("Ya",(d,w)->logout()).setNegativeButton("Batal",null).show());
 // Tampilkan Beranda hanya pada pembuatan awal; Android dapat memulihkan Fragment saat rotasi.
 if(b==null)show(new HomeFragment()); }
 // Method boolean memeriksa hak akses Admin.
 boolean isAdmin(){return "Admin".equals(role);}
 // FragmentTransaction mengganti isi FrameLayout tanpa membuka Activity baru.
 void show(Fragment f){getFragmentManager().beginTransaction().replace(R.id.container,f).commit();}
 // Bersihkan back stack agar tombol Back tidak mengembalikan dashboard.
 // Intent flags menghapus riwayat Activity agar Back tidak membuka Dashboard lagi.
 void logout(){Intent i=new Intent(this,LoginActivity.class);i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TASK);startActivity(i);finish();}
}
