package com.example.ringtones

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ringtones.databinding.ItemRingtoneBinding

class RingtoneAdapter(
    private val ringtoneList: List<Ringtone>,
    private val onPlayClick: (Ringtone) -> Unit,
    private val onStopClick: () -> Unit
) : RecyclerView.Adapter<RingtoneAdapter.RingtoneViewHolder>() {

    inner class RingtoneViewHolder(private val binding: ItemRingtoneBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(ringtone: Ringtone) {
            binding.tvRingtoneName.text = ringtone.name

            binding.btnPlay.setOnClickListener {
                onPlayClick(ringtone)
            }

            binding.btnStop.setOnClickListener {
                onStopClick()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RingtoneViewHolder {
        val binding = ItemRingtoneBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RingtoneViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RingtoneViewHolder, position: Int) {
        holder.bind(ringtoneList[position])
    }

    override fun getItemCount(): Int = ringtoneList.size
}