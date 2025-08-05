package com.example.recyclerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview.databinding.PeopleListBinding

class ExamplePersonListAdapter(): RecyclerView.Adapter<ExamplePersonListAdapter.ExampleViewHolder>() {

    private val personList = mutableListOf<Person>()

    inner class ExampleViewHolder(private var binding: PeopleListBinding):RecyclerView.ViewHolder(binding.root){
        fun onBind(item: Person){
            binding.textPeopleName.text = item.name
            binding.textPeopleAge.text = item.age.toString()
        }
    }

    fun submitList(list: List<Person>){
        personList.addAll(list)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ExamplePersonListAdapter.ExampleViewHolder {
        return ExampleViewHolder(
            PeopleListBinding.inflate(LayoutInflater.from(parent.context),parent, false)
        )
    }

    override fun onBindViewHolder(holder: ExampleViewHolder, position: Int) {
        holder.onBind(personList[position])
    }

    override fun getItemCount(): Int {
        return personList.size
    }


}