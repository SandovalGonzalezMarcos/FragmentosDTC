package com.example.fragmentos2;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


public class primero extends Fragment implements View.OnClickListener {
    Button siguiente2, triple, atras;
    EditText numero2;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        siguiente2=view.findViewById(R.id.btnsiguiente2);
        siguiente2.setOnClickListener(this);
        triple=view.findViewById(R.id.btntriple);
        triple.setOnClickListener(this);
        atras=view.findViewById(R.id.btnatras);
        atras.setOnClickListener(this);

        numero2 = view.findViewById(R.id.num2);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_primero, container, false);
    }

    @Override
    public void onClick(View v) {
        String opcion = ((Button)v).getText().toString();
        int num2 =  Integer.parseInt(numero2.getText().toString());
        Metodos met = new Metodos();
        if (opcion.equals("atras")){
            Navigation.findNavController(v).navigate(R.id.principal);
        } else if (opcion.equals("siguiente")) {
            Navigation.findNavController(v).navigate(R.id.segundo);
        }
        else if (opcion.equals("Triple")){
            Toast.makeText( getContext(), "El triple de "+ num2+ " es: "+ met.Triple(num2), Toast.LENGTH_SHORT).show();
        }
    }
}