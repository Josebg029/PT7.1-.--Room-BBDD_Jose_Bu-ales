package com.example.pt7_bbdd_locals_bunales_jose;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MyRecyclerViewAdapter extends RecyclerView.Adapter<MyRecyclerViewAdapter.ViewHolder> {

    private List<Vehicle> elements;

    public MyRecyclerViewAdapter(List<Vehicle> elements) {
        this.elements = elements;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_holder, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Vehicle v = elements.get(position);
        String info = "Matrícula: " + v.getMatricula();
        holder.txtElement.setText(info);
    }

    @Override
    public int getItemCount() { return elements.size(); }

    private void abrirEditarVehicle(View view, Vehicle vehicle) {
        Intent intent = new Intent(view.getContext(), EditarVehicle.class);
        intent.putExtra("vehicle", vehicle);
        view.getContext().startActivity(intent);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtElement;

        public ViewHolder(View itemView) {
            super(itemView);
            txtElement = itemView.findViewById(R.id.textElement);

            itemView.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    Vehicle vehicle = elements.get(pos);

                    new AlertDialog.Builder(v.getContext())
                            .setTitle("Matricula: " + vehicle.getMatricula())
                            .setMessage("Propietari: " + vehicle.getNom() + " " + vehicle.getCognoms() +
                                    "\nTelèfon: " + vehicle.getTelefon() + "\nCotxe: " + vehicle.getMarca() + " " + vehicle.getModel())
                            .setPositiveButton("Editar", (dialog, which) -> {
                                abrirEditarVehicle(v, vehicle);
                            })
                            .setNegativeButton("Cancelar", null)
                            .show();
                }
            });
        }
    }
}