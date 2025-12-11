package com.example.trokei__;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Login extends AppCompatActivity implements View.OnClickListener {
    EditText txtLogEmail, txtLogSenha;
    Button btLogAcessar;
    TextView btLogCadastre_se;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        txtLogEmail = findViewById(R.id.txtLogEmail);
        txtLogSenha = findViewById(R.id.txtLogSenha);
        btLogAcessar = findViewById(R.id.btLogAcessar);
        btLogCadastre_se = findViewById(R.id.btLogCadastrar);

        btLogAcessar.setOnClickListener(this);
        btLogCadastre_se.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btLogAcessar){
            if (ValidaDados()){
                Intent tela = new Intent(this, Marketplace.class);
                startActivity(tela);
            }
        }
        if (v.getId() == R.id.btLogCadastrar){
                Intent telaCad = new Intent(this, Cadastre_se.class);
                startActivity(telaCad);
        }
    }
    public boolean ValidaDados() {
        String msg = "";
        if (txtLogEmail.getText().length() == 0){
            msg = "O campo E-mail deve ser preenchido!";
            Toast.makeText(this,msg,Toast.LENGTH_LONG).show();
            return false;
        }
        if (txtLogSenha.getText().length() == 0){
            msg = "O campo Senha deve ser preenchido!";
            Toast.makeText(this,msg,Toast.LENGTH_LONG).show();
            return false;
        }

        BancoControllerUsuarios bd = new BancoControllerUsuarios(getBaseContext());
        Cursor dados = bd.carregaDadosLogin(txtLogEmail.getText().toString(),txtLogSenha.getText().toString());

        if (dados.moveToFirst()){
            return true;
        }else{
            msg = "O usuário não está cadastrado no sistema, CADASTRE-SE!";
            Toast.makeText(this,msg,Toast.LENGTH_LONG).show();
            return false;
        }
    }
}