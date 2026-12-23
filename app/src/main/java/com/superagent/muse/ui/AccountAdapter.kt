package com.superagent.muse.ui

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.superagent.muse.databinding.ItemAccountBinding
import com.superagent.muse.model.Account
import com.superagent.muse.util.AccountManager

class AccountAdapter(
    private val context: Context,
    private var accounts: List<Account>,
    private val onAccountClick: (Account) -> Unit,
    private val onAccountDelete: (Account) -> Unit
) : RecyclerView.Adapter<AccountAdapter.AccountViewHolder>() {

    class AccountViewHolder(val binding: ItemAccountBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccountViewHolder {
        val binding = ItemAccountBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AccountViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AccountViewHolder, position: Int) {
        val account = accounts[position]
        val binding = holder.binding

        binding.tvName.text = account.name
        binding.tvEmail.text = account.email
        binding.ivActive.visibility =
            if (account.isActive) android.view.View.VISIBLE else android.view.View.GONE

        binding.root.setOnClickListener {
            onAccountClick(account)
        }

        binding.root.setOnLongClickListener {
            onAccountDelete(account)
            true
        }
    }

    override fun getItemCount(): Int = accounts.size

    fun updateAccounts(newAccounts: List<Account>) {
        accounts = newAccounts
        notifyDataSetChanged()
    }

    companion object {
        fun navigateToAddAccount(context: Context) {
            val intent = Intent(context, AddAccountActivity::class.java)
            context.startActivity(intent)
        }
    }
}
