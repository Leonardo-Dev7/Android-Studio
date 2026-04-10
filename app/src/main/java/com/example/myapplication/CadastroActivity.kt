package com.example.myapplication
// A SUA LINHA DE PACKAGE DEVE CONTINUAR AQUI EM CIMA ☝️

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class CadastroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        // Encontrando os campos de texto e o botão na tela (XML)
        val etNome = findViewById<TextInputEditText>(R.id.etNome)
        val etCpf = findViewById<TextInputEditText>(R.id.etCpf)
        val etTelefone = findViewById<TextInputEditText>(R.id.etTelefone)
        val etConvenio = findViewById<TextInputEditText>(R.id.etConvenio)
        val btnSalvar = findViewById<MaterialButton>(R.id.btnSalvar)

        // O que acontece quando clica no botão "Finalizar Cadastro"
        btnSalvar.setOnClickListener {
            // Pegando o texto que o usuário digitou
            val nome = etNome.text.toString().trim()
            val cpf = etCpf.text.toString().trim()
            val telefone = etTelefone.text.toString().trim()
            val convenio = etConvenio.text.toString().trim()

            // Validação 1: Verificar se os campos obrigatórios estão preenchidos
            if (nome.isEmpty() || cpf.isEmpty() || telefone.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha os campos obrigatórios (Nome, CPF e Telefone)", Toast.LENGTH_LONG).show()
            }
            // Validação 2: Verificar se o CPF tem 11 números
            else if (cpf.length < 11) {
                etCpf.error = "O CPF deve ter 11 dígitos"
            }
            // Se tudo estiver certo, mostra a mensagem de sucesso!
            else {
                val mensagem = if (convenio.isNotEmpty()) {
                    "Paciente $nome cadastrado com convênio $convenio!"
                } else {
                    "Paciente $nome cadastrado como particular!"
                }

                Toast.makeText(this, mensagem, Toast.LENGTH_LONG).show()
            }
        }
    }
}
