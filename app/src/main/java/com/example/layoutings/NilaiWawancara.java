package com.example.layoutings;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NilaiWawancara extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nilai_wawancara);

        EditText etNama = findViewById(R.id.etNamaPelamar);
        EditText etNilai = findViewById(R.id.etNilai);
        Button btnHitung = findViewById(R.id.btnHitung);
        TextView tvHasil = findViewById(R.id.tvHasil);

        btnHitung.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String nilaiStr = etNilai.getText().toString().trim();

            if (nama.isEmpty() || nilaiStr.isEmpty()) {
                Toast.makeText(this, "Nama dan nilai harus diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            int nilai = Integer.parseInt(nilaiStr);
            if (nilai < 0 || nilai > 100) {
                Toast.makeText(this, "Nilai harus 0 - 100", Toast.LENGTH_SHORT).show();
                return;
            }

            String keterangan;
            if (nilai >= 80) keterangan = "LULUS (Sangat Baik)";
            else if (nilai >= 60) keterangan = "LULUS (Cukup)";
            else keterangan = "TIDAK LULUS";

            tvHasil.setText("Nama: " + nama + "\nNilai: " + nilai + "\nHasil: " + keterangan);
        });
    }
}
