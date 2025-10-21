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

public class segundo extends Fragment implements View.OnClickListener {
Button atras2, cuadruple;
EditText numero3;
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        atras2=view.findViewById(R.id.btnatras2);
        atras2.setOnClickListener(this);
        cuadruple=view.findViewById(R.id.btnCuadruple);
        cuadruple.setOnClickListener(this);

        numero3 = view.findViewById(R.id.num3);
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_segundo, container, false);
    }
    @Override
    public void onClick(View v) {
        Metodos met = new Metodos();
        String cual = ((Button)v).getText().toString();
        int num3 = Integer.parseInt(numero3.getText().toString());
        if (cual.equals("Cuadruple")){
            Toast.makeText( getContext(), "El cuadruple de "+ num3+ " es: "+ met.Cuadruple(num3), Toast.LENGTH_SHORT).show();
        }else if (cual
                .equals("atras")) {
            Navigation.findNavController(v).navigate(R.id.primero);
        }



    }
}