// File: RegisterActivity.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
import android.app.Activity; import android.os.Bundle; import android.content.Intent; import android.widget.*;
public class RegisterActivity extends Activity {
 // Tampilkan layout Register.
 @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_register);
 // Hubungkan ketiga komponen input dengan ID pada XML.
 EditText username=findViewById(R.id.username), password=findViewById(R.id.password); Spinner status=findViewById(R.id.status);
 // Spinner mempunyai tepat dua pilihan.
 // Isi Spinner dengan dua status yang tersedia.
 ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,new String[]{"Admin","User"});adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);status.setAdapter(adapter);
 // Kosongkan input ketika Reset ditekan.
 findViewById(R.id.reset).setOnClickListener(v->{username.setText("");password.setText("");status.setSelection(0);});
 // finish() menutup Register sehingga kembali ke Login sebelumnya.
 findViewById(R.id.switchPage).setOnClickListener(v->{finish();});
 // Listener sengaja kosong karena soal tidak meminta proses pendaftaran.
 findViewById(R.id.submit).setOnClickListener(v->{// Sesuai soal: tombol Register tidak menjalankan aksi.
});
 }
}
