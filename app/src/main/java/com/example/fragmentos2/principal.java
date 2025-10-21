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


public class principal extends Fragment implements View.OnClickListener {

    Button botoncito, doble;
    EditText numero;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
         botoncito=view.findViewById(R.id.btnadelante);
        botoncito.setOnClickListener(this);
        doble=view.findViewById(R.id.btndoble);
        doble.setOnClickListener(this);

        numero = view.findViewById(R.id.num);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_principal, container, false);

    }

    @Override
    public void onClick(View v) {
        Metodos met = new Metodos();
        String cual = ((Button)v).getText().toString();
        int num = Integer.parseInt(numero.getText().toString());
        if (cual.equals("Doble")){
            Toast.makeText( getContext(), "El doble de "+ num+ " es: "+ met.Doble(num), Toast.LENGTH_SHORT).show();
        }else if (cual
                .equals("adelante")) {
            Navigation.findNavController(v).navigate(R.id.primero);
        }
    }
}