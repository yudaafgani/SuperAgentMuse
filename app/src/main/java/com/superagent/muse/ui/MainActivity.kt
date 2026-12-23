package com.superagent.muse.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.superagent.muse.util.AccountManager

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val activeAccountId = AccountManager.getActiveAccountId(this)
        if (activeAccountId.isNullOrEmpty()) {
            startActivity(Intent(this, AccountsActivity::class.java))
        } else {
            val accounts = AccountManager.loadAccounts(this)
            val activeAccount = accounts.find { it.id == activeAccountId }
            if (activeAccount != null) {
                val intent = Intent(this, ChatActivity::class.java)
                intent.putExtra("account_id", activeAccount.id)
                intent.putExtra("account_name", activeAccount.name)
                startActivity(intent)
            } else {
                startActivity(Intent(this, AccountsActivity::class.java))
            }
        }
        finish()
    }
}
