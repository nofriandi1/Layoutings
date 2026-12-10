package com.example.layoutings;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNama, etAlamat;
    private RadioGroup rgJenisKelamin;
    private Spinner spAgama;
    private CheckBox cbAdmin, cbStaff;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etNama = findViewById(R.id.etNama);
        etAlamat = findViewById(R.id.etAlamat);
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin);
        spAgama = findViewById(R.id.spAgama);
        cbAdmin = findViewById(R.id.cbAdmin);
        cbStaff = findViewById(R.id.cbStaff);
        Button btnKirim = findViewById(R.id.btnKirim);

        btnKirim.setOnClickListener(v -> kirimData());
    }

    private void kirimData() {
        String nama = etNama.getText().toString().trim();
        String alamat = etAlamat.getText().toString().trim();

        if (nama.isEmpty() || alamat.isEmpty()) {
            Toast.makeText(this, "Nama dan alamat harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        String jk = (rgJenisKelamin.getCheckedRadioButtonId() == R.id.rbPria) ? "Pria" : "Wanita";
        String agama = spAgama.getSelectedItem().toString();

        StringBuilder posisi = new StringBuilder();
        if (cbAdmin.isChecked()) posisi.append("Admin, ");
        if (cbStaff.isChecked()) posisi.append("Staff, ");
        String posisiStr = posisi.length() > 0
                ? posisi.substring(0, posisi.length() - 2) : "-";

        String hasil = "Nama: " + nama
                + "\nAlamat: " + alamat
                + "\nJenis Kelamin: " + jk
                + "\nAgama: " + agama
                + "\nMinat Posisi: " + posisiStr;

        new AlertDialog.Builder(this)
                .setTitle("Data Pelamar")
                .setMessage(hasil)
                .setPositiveButton("OK", null)
                .show();
    }
}
