package com.superagent.muse.util

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.superagent.muse.model.Account
import java.lang.reflect.Type

object AccountManager {
    private const val PREFS = "super_agent_prefs"
    private const val KEY_ACCOUNTS = "accounts_list"
    private const val KEY_ACTIVE_ACCOUNT = "active_account_id"

    private val gson = Gson()

    fun saveAccounts(context: Context, accounts: List<Account>) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val json = gson.toJson(accounts)
        prefs.edit().putString(KEY_ACCOUNTS, json).apply()
    }

    fun loadAccounts(context: Context): List<Account> {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_ACCOUNTS, null) ?: return emptyList()
        val type: Type = object : TypeToken<List<Account>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }

    fun setActiveAccount(context: Context, accountId: String) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_ACTIVE_ACCOUNT, accountId).apply()
    }

    fun getActiveAccountId(context: Context): String? {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return prefs.getString(KEY_ACTIVE_ACCOUNT, null)
    }

    fun addAccount(context: Context, account: Account) {
        val accounts = loadAccounts(context).toMutableList()
        accounts.add(account)
        saveAccounts(context, accounts)
        setActiveAccount(context, account.id)
    }

    fun removeAccount(context: Context, accountId: String) {
        val accounts = loadAccounts(context).filter { it.id != accountId }
        saveAccounts(context, accounts)
        val activeId = getActiveAccountId(context)
        if (activeId == accountId) {
            setActiveAccount(context, accounts.firstOrNull()?.id ?: "")
        }
    }
}
