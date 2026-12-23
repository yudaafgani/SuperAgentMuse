package com.superagent.muse.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.superagent.muse.databinding.ActivityChatBinding
import com.superagent.muse.model.Agent
import com.superagent.muse.model.Message
import com.superagent.muse.util.AccountManager
import java.util.UUID
import java.util.concurrent.TimeUnit

class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private lateinit var adapter: MessageAdapter
    private lateinit var currentAccountId: String
    private lateinit var currentAccountName: String
    private val messages: MutableList<Message> = mutableListOf()
    private val handler = Handler(Looper.getMainLooper())

    private val agents = listOf(
        Agent(id = "agent_1", name = "Muse Assistant", specialty = "Pembantu pribadi", avatarRes = 0),
        Agent(id = "agent_2", name = "Creative Muse", specialty = "Kreativitas dan ide", avatarRes = 0),
        Agent(id = "agent_3", name = "Tech Muse", specialty = "Teknologi dan pemrograman", avatarRes = 0)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        currentAccountId = intent.getStringExtra("account_id") ?: ""
        currentAccountName = intent.getStringExtra("account_name") ?: "Akun"

        setupToolbar()
        setupRecyclerView()
        setupSendButton()

        loadInitialMessages()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = currentAccountName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupRecyclerView() {
        adapter = MessageAdapter(messages)
        binding.recyclerMessages.adapter = adapter
    }

    private fun setupSendButton() {
        binding.btnSend.setOnClickListener {
            sendUserMessage()
        }
    }

    private fun sendUserMessage() {
        val text = binding.etMessage.text.toString().trim()
        if (text.isEmpty()) return

        binding.etMessage.text.clear()

        val userMessage = Message(
            id = UUID.randomUUID().toString(),
            accountId = currentAccountId,
            text = text,
            isFromUser = true
        )
        messages.add(userMessage)
        adapter.notifyItemInserted(messages.lastIndex)
        scrollToBottom()

        // Simulate agent response after delay
        handler.postDelayed({
            val agentResponse = generateAgentResponse(text)
            val agentMessage = Message(
                id = UUID.randomUUID().toString(),
                accountId = currentAccountId,
                text = agentResponse,
                isFromUser = false
            )
            messages.add(agentMessage)
            adapter.notifyItemInserted(messages.lastIndex)
            scrollToBottom()
        }, 1500)
    }

    private fun generateAgentResponse(userText: String): String {
        val lower = userText.lowercase()
        return when {
            lower.contains("halo") || lower.contains("hai") || lower.contains("hello") ->
                "Halo! Saya ${agents.random().name}, siap membantu Anda."
            lower.contains("apa kabar") -> "Saya baik-baik saja, terima kasih. Ada yang bisa saya bantu?"
            lower.contains("terima kasih") || lower.contains("thanks") -> "Sama-sama! Senang bisa membantu."
            lower.contains("bye") || lower.contains("selamat jalan") -> "Selamat tinggal! Sampai jumpa lagi."
            else -> "Saya menerima pesan Anda: \"$userText\". Ada yang lebih spesifik yang ingin Anda tanyakan?"
        }
    }

    private fun loadInitialMessages() {
        val welcomeMessage = Message(
            id = UUID.randomUUID().toString(),
            accountId = currentAccountId,
            text = "Halo! Saya Muse Agent, siap membantu Anda. Ada yang bisa saya bantu hari ini?",
            isFromUser = false
        )
        messages.add(welcomeMessage)
        adapter.notifyItemInserted(messages.lastIndex)
    }

    private fun scrollToBottom() {
        binding.recyclerMessages.post {
            binding.recyclerMessages.smoothScrollToPosition(messages.lastIndex)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
