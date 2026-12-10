// File: BaseFragment.java — Aplikasi Info Kampus UNSIA.
// Keterangan bahasa Indonesia untuk pembelajaran dan presentasi.
package id.ac.unsia.infokampus;
import android.app.*; import android.os.Bundle; import android.view.*; import android.widget.*; import android.graphics.Color; import android.graphics.Typeface; import android.content.Intent; import android.net.Uri;
public abstract class BaseFragment extends Fragment {
 // content adalah wadah tampilan; host mengacu pada DashboardActivity.
 LinearLayout content; DashboardActivity host;
 // Inflate layout Fragment, ambil container, lalu panggil render milik subclass.
 @Override public View onCreateView(LayoutInflater inflater,ViewGroup parent,Bundle b){View v=inflater.inflate(R.layout.fragment_page,parent,false);content=v.findViewById(R.id.content);host=(DashboardActivity)getActivity();render();return v;}
 // Method abstrak wajib diimplementasikan oleh setiap Fragment.
 abstract void render();
 // Buat TextView judul secara dinamis dengan ukuran, warna dan gaya tebal.
 void heading(String s){TextView t=new TextView(host);t.setText(s);t.setTextSize(22);t.setTypeface(null,Typeface.BOLD);t.setTextColor(Color.rgb(16,59,101));t.setPadding(0,16,0,10);content.addView(t);}
 // Buat TextView informasi dengan latar putih, padding dan margin.
 void card(String s){TextView t=new TextView(host);t.setText(s);t.setTextSize(16);t.setTextColor(Color.rgb(25,48,76));t.setBackgroundColor(Color.WHITE);t.setPadding(20,20,20,20);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,0,0,12);content.addView(t,p);}
 // Buat tombol dinamis; Runnable menyimpan aksi yang dijalankan saat diklik.
 void button(String s,Runnable action){Button b=new Button(host);b.setText(s);b.setAllCaps(false);content.addView(b);b.setOnClickListener(v->action.run());}
 // AlertDialog menampilkan informasi dengan tombol Tutup.
 void dialog(String title,String message){new AlertDialog.Builder(host).setTitle(title).setMessage(message).setPositiveButton("Tutup",null).show();}
 // ACTION_VIEW membuka URL di browser; jika gagal, tampilkan URL melalui dialog.
 void link(String url){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));}catch(Exception e){dialog("Informasi",url);}}
}
