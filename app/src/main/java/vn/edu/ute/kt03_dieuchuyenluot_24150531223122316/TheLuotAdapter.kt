package vn.edu.ute.kt03_dieuchuyenluot_24150531223122316

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import vn.edu.ute.kt03_dieuchuyenluot_24150531223122316.databinding.ItemTheLuotBinding
class TheLuotAdapter(
    private val dsThe: List<TheLuot>,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.TheViewHolder>() {

    inner class TheViewHolder(val binding: ItemTheLuotBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TheViewHolder {
        val binding = ItemTheLuotBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TheViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TheViewHolder, position: Int) {
        val item = dsThe[position]
        holder.binding.tvDongChinh.text =
            "${item.maThe_2316} • ${item.hoTen_2316} •${item.soLuot_2316} lượt"
        holder.binding.tvDongPhu.text =

            "Viết tắt: ${item.tenVietTat_2316} vert{} Nhóm: ${item.nhomLuot_2316}"

        holder.binding.root.setOnClickListener {
            onItemClick(item.maThe_2316)
        }
    }
    override fun getItemCount(): Int = dsThe.size
}

