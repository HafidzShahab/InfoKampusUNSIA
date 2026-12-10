// File: LoginActivity.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
import android.app.Activity; import android.os.Bundle; import android.content.Intent; import android.widget.*;
public class LoginActivity extends Activity {
 // Inisialisasi halaman login dan hubungkan layout XML dengan kode Java.
 @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_login);
 // EditText menerima username dan password; Spinner menyediakan pilihan status.
 EditText username=findViewById(R.id.username), password=findViewById(R.id.password); Spinner status=findViewById(R.id.status);
 // Spinner mempunyai tepat dua pilihan.
 // ArrayAdapter menghubungkan daftar Admin dan User ke Spinner.
 ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,new String[]{"Admin","User"});adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);status.setAdapter(adapter);
 // Listener Reset mengosongkan input dan mengembalikan Spinner ke pilihan awal.
 findViewById(R.id.reset).setOnClickListener(v->{username.setText("");password.setText("");status.setSelection(0);});
 // Intent membuka halaman Register; halaman Login tetap ada pada back stack.
 findViewById(R.id.switchPage).setOnClickListener(v->{startActivity(new Intent(this,RegisterActivity.class));});
 // Listener Login dijalankan ketika tombol Login ditekan.
 findViewById(R.id.submit).setOnClickListener(v->{// Validasi akun sekaligus role; user tidak bisa memilih Admin untuk menaikkan hak akses.
 // Ambil input pengguna. trim() membuang spasi di awal dan akhir username.
 String u=username.getText().toString().trim(), p=password.getText().toString(), r=status.getSelectedItem().toString();
 // Operator && mewajibkan ketiga input cocok; || memperbolehkan salah satu dari dua akun demo.
 boolean valid=(u.equals("admin") && p.equals("admin123") && r.equals("Admin")) || (u.equals("mahasiswa") && p.equals("user123") && r.equals("User"));
 // Jika data salah, tampilkan Toast dan hentikan proses login.
 if(!valid){Toast.makeText(this,"Username, password atau status salah",Toast.LENGTH_SHORT).show();return;}
 // Kirim username dan status melalui Intent extras, lalu tutup Login.
 Intent i=new Intent(this,DashboardActivity.class);i.putExtra("username",u);i.putExtra("role",r);startActivity(i);finish();
});
 }
}
