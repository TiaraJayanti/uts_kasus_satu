package com.example.tiarajayanti_352301008_uts;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etNama = findViewById(R.id.etNama);
        RadioGroup rgTipe = findViewById(R.id.rgTipe);
        CheckBox cbPedas = findViewById(R.id.cbPedas);
        CheckBox cbAlatMakan = findViewById(R.id.cbAlatMakan);
        Button btnPesan = findViewById(R.id.btnPesan);

        btnPesan.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();

            if (nama.isEmpty()) {
                etNama.setError("Nama wajib diisi!");
                Toast.makeText(this, "Pemesanan Gagal: Nama Kosong", Toast.LENGTH_SHORT).show();
            } else {

                int selectedId = rgTipe.getCheckedRadioButtonId();
                String tipe = "Belum memilih";
                if (selectedId != -1) {
                    RadioButton rbSelected = findViewById(selectedId);
                    tipe = rbSelected.getText().toString();
                }

                String tambahan = "";
                if (cbPedas.isChecked()) {
                    tambahan += "- Ekstra Pedas\n";
                }
                if (cbAlatMakan.isChecked()) {
                    tambahan += "- Minta Alat Makan\n";
                }
                if (tambahan.isEmpty()) {
                    tambahan = "- Tidak ada tambahan";
                }

                new AlertDialog.Builder(this)
                        .setTitle("Konfirmasi Pesanan")
                        .setMessage("Nama: " + nama +
                                "\nTipe: " + tipe +
                                "\nOpsi:\n" + tambahan)
                        .setPositiveButton("PROSES", (dialog, which) -> {
                            Toast.makeText(this, "Pesanan Diproses!", Toast.LENGTH_LONG).show();
                        })
                        .setNegativeButton("BATAL", null)
                        .show();
            }
        });
    }
}