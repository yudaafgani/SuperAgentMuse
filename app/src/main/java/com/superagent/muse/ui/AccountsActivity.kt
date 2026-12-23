package com.superagent.muse.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.superagent.muse.R
import com.superagent.muse.databinding.ActivityMainBinding
import com.superagent.muse.model.Account
import com.superagent.muse.util.AccountManager

class AccountsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: AccountAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecyclerView()
        setupFab()

        loadAccounts()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.accounts)
    }

    private fun setupRecyclerView() {
        adapter = AccountAdapter(
            context = this,
            accounts = emptyList(),
            onAccountClick = { account ->
                selectAccount(account)
            },
            onAccountDelete = { account ->
                deleteAccount(account)
            }
        )
        binding.recyclerAccounts.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAddAccount.setOnClickListener {
            val intent = Intent(this, AddAccountActivity::class.java)
            startActivityForResult(intent, 1001)
        }
    }

    private fun loadAccounts() {
        val accounts = AccountManager.loadAccounts(this)
        adapter.updateAccounts(accounts)
        binding.emptyAccounts.visibility =
            if (accounts.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun selectAccount(account: Account) {
        // Set as active
        AccountManager.setActiveAccount(this, account.id)

        val intent = Intent(this, ChatActivity::class.java)
        intent.putExtra("account_id", account.id)
        intent.putExtra("account_name", account.name)
        startActivity(intent)
    }

    private fun deleteAccount(account: Account) {
        AccountManager.removeAccount(this, account.id)
        loadAccounts()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1001 && resultCode == RESULT_OK) {
            loadAccounts()
        }
    }
}
