package com.example.pt7_bbdd_locals_bunales_jose;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class EditarVehicle extends AppCompatActivity {

    private EditText etNom, etCognoms, etTelefon, etMarca, etModel, etMatricula;
    private Button btnSave, btnDelete, btnCancel;

    private ManegadorDades db;
    private Vehicle vehicle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_editar_vehicle);

        // Recibir el vehicle
        vehicle = (Vehicle) getIntent().getSerializableExtra("vehicle");

        db = new ManegadorDades(this);

        // Referencias UI
        etNom = findViewById(R.id.etNom);
        etCognoms = findViewById(R.id.etCognoms);
        etTelefon = findViewById(R.id.etTelefon);
        etMarca = findViewById(R.id.etMarca);
        etModel = findViewById(R.id.etModel);
        etMatricula = findViewById(R.id.etMatricula);

        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);
        btnCancel = findViewById(R.id.btnCancel);

        // Rellenar datos
        if (vehicle != null) {
            etNom.setText(vehicle.getNom());
            etCognoms.setText(vehicle.getCognoms());
            etTelefon.setText(vehicle.getTelefon());
            etMarca.setText(vehicle.getMarca());
            etModel.setText(vehicle.getModel());
            etMatricula.setText(vehicle.getMatricula());
        }

        // GUARDAR
        btnSave.setOnClickListener(v -> {

            vehicle.setNom(etNom.getText().toString());
            vehicle.setCognoms(etCognoms.getText().toString());
            vehicle.setTelefon(etTelefon.getText().toString());
            vehicle.setMarca(etMarca.getText().toString());
            vehicle.setModel(etModel.getText().toString());
            vehicle.setMatricula(etMatricula.getText().toString());

            db.updateVehicle(vehicle);

            Toast.makeText(this, "Vehículo actualizado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        });

        // BORRAR
        btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Eliminar vehículo")
                    .setMessage("¿Seguro que deseas eliminar este vehículo?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        db.deleteVehicle(vehicle);
                        Toast.makeText(this, "Vehículo eliminado", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // CANCELAR
        btnCancel.setOnClickListener(v -> finish());
    }
}