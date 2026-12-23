package com.superagent.muse.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.superagent.muse.R
import com.superagent.muse.model.Account
import com.superagent.muse.util.AccountManager
import java.util.UUID

class AddAccountActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_account)

        etName = findViewById(R.id.etAccountName)
        etEmail = findViewById(R.id.etAccountEmail)
        btnSave = findViewById(R.id.btnSaveAccount)

        btnSave.setOnClickListener {
            saveAccount()
        }
    }

    private fun saveAccount() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()

        if (name.isEmpty()) {
            etName.error = getString(R.string.account_name)
            etName.requestFocus()
            return
        }
        if (email.isEmpty()) {
            etEmail.error = getString(R.string.account_email)
            etEmail.requestFocus()
            return
        }

        val account = Account(
            id = UUID.randomUUID().toString(),
            name = name,
            email = email,
            isActive = true
        )

        AccountManager.addAccount(this, account)

        Toast.makeText(this, "Akun berhasil ditambahkan", Toast.LENGTH_SHORT).show()

        val resultIntent = Intent().putExtra("account_id", account.id)
        setResult(RESULT_OK, resultIntent)
        finish()
    }
}
