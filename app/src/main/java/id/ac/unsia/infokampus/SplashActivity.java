// File: SplashActivity.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
import android.app.Activity; import android.os.*; import android.content.Intent;
public class SplashActivity extends Activity {
 // Handler memakai main looper agar perpindahan layar berjalan pada thread UI.
 private final Handler handler=new Handler(Looper.getMainLooper());
 // Pindah otomatis setelah 3000 milidetik.
 // onCreate dipanggil saat Activity dibuat. Layout splash ditampilkan lalu Intent membuka Login setelah 3 detik.
 @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_splash);handler.postDelayed(()->{startActivity(new Intent(this,LoginActivity.class));finish();},3000);}
 // Hapus callback saat Activity dihancurkan agar perpindahan layar tidak berjalan setelah Activity ditutup.
 @Override protected void onDestroy(){handler.removeCallbacksAndMessages(null);super.onDestroy();}
}
