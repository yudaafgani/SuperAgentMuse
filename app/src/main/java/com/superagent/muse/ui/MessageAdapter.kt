package com.superagent.muse.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.superagent.muse.databinding.ItemMessageAgentBinding
import com.superagent.muse.databinding.ItemMessageUserBinding
import com.superagent.muse.model.Message
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MessageAdapter(private val messages: List<Message>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_USER = 0
        private const val VIEW_TYPE_AGENT = 1
    }

    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].isFromUser) VIEW_TYPE_USER else VIEW_TYPE_AGENT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_USER -> {
                val binding = ItemMessageUserBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
                UserViewHolder(binding)
            }
            else -> {
                val binding = ItemMessageAgentBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
                AgentViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = messages[position]
        val time = timeFormat.format(Date(message.timestamp))

        when (holder) {
            is UserViewHolder -> {
                holder.binding.tvText.text = message.text
                holder.binding.tvTime.text = time
            }
            is AgentViewHolder -> {
                holder.binding.tvText.text = message.text
                holder.binding.tvTime.text = time
            }
        }
    }

    override fun getItemCount(): Int = messages.size

    class UserViewHolder(val binding: ItemMessageUserBinding) :
        RecyclerView.ViewHolder(binding.root)

    class AgentViewHolder(val binding: ItemMessageAgentBinding) :
        RecyclerView.ViewHolder(binding.root)
}
