package id.nurfadiya.tugas16;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNama, editTextUsia, editTextHobi;
    private TextView textViewHasil;
    private SharedPreferences preferences;

    private static final String PREFS_NAME = "PreferensiUser";
    private static final String KEY_NAMA = "nama";
    private static final String KEY_USIA = "usia";
    private static final String KEY_HOBI = "hobi";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi komponen UI
        editTextNama = findViewById(R.id.editTextNama);
        editTextUsia = findViewById(R.id.editTextUsia);
        editTextHobi = findViewById(R.id.editTextHobi);
        textViewHasil = findViewById(R.id.textViewHasil);
        Button buttonSimpan = findViewById(R.id.buttonSimpan);
        Button buttonHapus = findViewById(R.id.buttonHapus);

        // Inisialisasi SharedPreferences
        preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Tampilkan data yang sudah tersimpan saat aplikasi dibuka
        tampilkanData();

        // Tombol Simpan
        buttonSimpan.setOnClickListener(v -> {
            String nama = editTextNama.getText().toString().trim();
            String usia = editTextUsia.getText().toString().trim();
            String hobi = editTextHobi.getText().toString().trim();

            if (nama.isEmpty() || usia.isEmpty() || hobi.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences.Editor editor = preferences.edit();
            editor.putString(KEY_NAMA, nama);
            editor.putString(KEY_USIA, usia);
            editor.putString(KEY_HOBI, hobi);
            editor.apply();

            tampilkanData();
            editTextNama.setText("");
            editTextUsia.setText("");
            editTextHobi.setText("");
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show();
        });

        // Tombol Hapus
        buttonHapus.setOnClickListener(v -> {
            SharedPreferences.Editor editor = preferences.edit();
            editor.clear();
            editor.apply();

            textViewHasil.setText("Belum ada data tersimpan");
            editTextNama.setText("");
            editTextUsia.setText("");
            editTextHobi.setText("");
            Toast.makeText(this, "Data berhasil dihapus!", Toast.LENGTH_SHORT).show();
        });
    }

    private void tampilkanData() {
        String nama = preferences.getString(KEY_NAMA, null);
        String usia = preferences.getString(KEY_USIA, null);
        String hobi = preferences.getString(KEY_HOBI, null);

        if (nama != null && usia != null && hobi != null) {
            String hasil = "Nama  : " + nama + "\n" +
                    "Usia  : " + usia + " tahun\n" +
                    "Hobi  : " + hobi;
            textViewHasil.setText(hasil);
        } else {
            textViewHasil.setText("Belum ada data tersimpan");
        }
    }
}