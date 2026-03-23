package com.example.pt7_bbdd_locals_bunales_jose;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etNom, etCognoms, etTelefon, etMarca, etModel, etMatricula;
    private Button btnAdd;
    private RecyclerView rvVehicles;
    private List<Vehicle> vehicleList;
    private MyRecyclerViewAdapter adapter;
    private ManegadorDades db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new ManegadorDades(this);

        etNom = findViewById(R.id.etNom);
        etCognoms = findViewById(R.id.etCognoms);
        etTelefon = findViewById(R.id.etTelefon);
        etMarca = findViewById(R.id.etMarca);
        etModel = findViewById(R.id.etModel);
        etMatricula = findViewById(R.id.etMatricula);
        btnAdd = findViewById(R.id.btnAdd);
        rvVehicles = findViewById(R.id.rvVehicles);

        vehicleList = db.getAllVehicles();
        adapter = new MyRecyclerViewAdapter(vehicleList);
        rvVehicles.setLayoutManager(new LinearLayoutManager(this));
        rvVehicles.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String matricula = etMatricula.getText().toString().trim();
            if (matricula.isEmpty()) {
                Toast.makeText(this, "La matrícula és obligatòria", Toast.LENGTH_SHORT).show();
                return;
            }

            Vehicle vehicle = new Vehicle();
            vehicle.setNom(etNom.getText().toString());
            vehicle.setCognoms(etCognoms.getText().toString());
            vehicle.setTelefon(etTelefon.getText().toString());
            vehicle.setMarca(etMarca.getText().toString());
            vehicle.setModel(etModel.getText().toString());
            vehicle.setMatricula(matricula);

            if (db.addVehicle(vehicle)) {
                vehicleList.clear();
                vehicleList.addAll(db.getAllVehicles());
                adapter.notifyDataSetChanged();
                clearFields();
                Toast.makeText(this, "Vehicle afegit!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error: La matrícula ja existeix!", Toast.LENGTH_LONG).show();
            }
        });
    }

    private void clearFields() {
        etNom.setText(""); etCognoms.setText(""); etTelefon.setText("");
        etMarca.setText(""); etModel.setText(""); etMatricula.setText("");
    }

    @Override
    protected void onResume() {
        super.onResume();

        vehicleList.clear();
        vehicleList.addAll(db.getAllVehicles());
        adapter.notifyDataSetChanged();
    }
}