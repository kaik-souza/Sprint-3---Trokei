package com.example.trokei__;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Cadastre_se extends AppCompatActivity implements View.OnClickListener {
    EditText txtCadNome, txtCadEmail, txtCadSenha;
    Button btCadGravar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastre_se);

        txtCadNome = findViewById(R.id.txtCadNome);
        txtCadEmail = findViewById(R.id.txtCadEmail);
        txtCadSenha = findViewById(R.id.txtCadSenha);
        btCadGravar = findViewById(R.id.btCadGravar);

        btCadGravar.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (ValidaDados()) {
            // gravar os dados
            BancoControllerUsuarios bd = new BancoControllerUsuarios(getBaseContext());
            String resultado;

            resultado = bd.insereDados(txtCadNome.getText().toString(),
                    txtCadEmail.getText().toString(),
                    txtCadSenha.getText().toString());

            Toast.makeText(getApplicationContext(), resultado, Toast.LENGTH_LONG).show();

            if (resultado.equals("Cadastro realizado com sucesso")){
                finish();
            }
        }
    }

    public boolean ValidaDados() {
        String msg = "";
        if (txtCadNome.getText().length() == 0) {
            msg = "ATENÇÃO - O Campo NOME deve ser preenchido!";
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
            return false;
        }
        if (txtCadEmail.getText().length() == 0) {
            msg = "ATENÇÃO - O Campo E-mail deve ser preenchido!";
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
            return false;
        }
        if (txtCadSenha.getText().length() == 0) {
            msg = "ATENÇÃO - O Campo Senha deve ser preenchido!";
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
            return false;
        }
        return true;
    }
}