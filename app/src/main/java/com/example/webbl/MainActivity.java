package com.example.webbl;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button btnRegister = findViewById(R.id.btn_register);
        EditText txtFullName = findViewById(R.id.txt_fullname);
        EditText txtEmail = findViewById(R.id.txt_email);
        EditText txtAddress = findViewById(R.id.txt_address);
        EditText txtPassword = findViewById(R.id.txt_password);
        Spinner spinnerJurusan = findViewById(R.id.spinner_jurusan);
        RadioGroup rgSemester = findViewById(R.id.rg_semester);
        CheckBox cbAgreement = findViewById(R.id.cb_agreement);
        TextView tvResult = findViewById(R.id.tv_result);

        btnRegister.setOnClickListener(v -> {

            String name = txtFullName.getText().toString().trim();
            String email = txtEmail.getText().toString().trim();
            String address = txtAddress.getText().toString().trim();
            String password = txtPassword.getText().toString().trim();
            String jurusan = spinnerJurusan.getSelectedItem().toString();
            int selectedSemesterId = rgSemester.getCheckedRadioButtonId();
            boolean isAgreed = cbAgreement.isChecked();

            if (name.isEmpty() || email.isEmpty() || address.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            } else if (spinnerJurusan.getSelectedItemPosition() == 0) {
                Toast.makeText(this, "Please select a Jurusan", Toast.LENGTH_SHORT).show();
            } else if (selectedSemesterId == -1) {
                Toast.makeText(this, "Please select a Semester", Toast.LENGTH_SHORT).show();
            } else if (!isAgreed) {
                Toast.makeText(this, "Please agree to the terms", Toast.LENGTH_SHORT).show();
            } else {
                RadioButton selectedSemester = findViewById(selectedSemesterId);
                String semester = selectedSemester.getText().toString();

                String result = "Registration Success!\n\n" +
                        "Name: " + name + "\n" +
                        "Email: " + email + "\n" +
                        "Address: " + address + "\n" +
                        "Jurusan: " + jurusan + "\n" +
                        "Semester: " + semester;
                tvResult.setText(result);
                Toast.makeText(this, "Registration Success!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}