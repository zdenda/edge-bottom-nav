package com.example.myapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import androidx.paging.DataSource
import androidx.paging.LivePagedListBuilder
import androidx.paging.PagedList
import androidx.paging.PagedListAdapter
import androidx.paging.PositionalDataSource
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.FragmentFirstBinding

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null

    // This property is only valid between onCreateView and onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonFirst.setOnClickListener {
            findNavController().navigate(R.id.action_from_first_to_second)
        }

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val adapter = StringAdapter { item ->
            val bundle = Bundle().apply {
                putString("item_text", item)
            }
            findNavController().navigate(R.id.action_firstFragment_to_firstDetailFragment, bundle)
        }
        binding.recyclerviewFirst.layoutManager = LinearLayoutManager(context)
        binding.recyclerviewFirst.adapter = adapter

        val config = PagedList.Config.Builder()
            .setPageSize(20)
            .setEnablePlaceholders(true)
            .build()

        val liveData = LivePagedListBuilder(object : DataSource.Factory<Int, String>() {
            override fun create(): DataSource<Int, String> = SimpleDataSource()
        }, config).build()

        liveData.observe(viewLifecycleOwner) { pagedList ->
            adapter.submitList(pagedList)
        }
    }

    class StringAdapter(private val onClick: (String) -> Unit) : PagedListAdapter<String, StringAdapter.ViewHolder>(DIFF_CALLBACK) {
        class ViewHolder(val textView: TextView) : RecyclerView.ViewHolder(textView)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val textView = LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_1, parent, false) as TextView
            return ViewHolder(textView)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = getItem(position)
            holder.textView.text = item ?: "Loading..."
            holder.itemView.setOnClickListener {
                item?.let { onClick(it) }
            }
        }

        companion object {
            private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<String>() {
                override fun areItemsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
                override fun areContentsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
            }
        }
    }

    class SimpleDataSource : PositionalDataSource<String>() {
        override fun loadInitial(params: LoadInitialParams, callback: LoadInitialCallback<String>) {
            val totalCount = 1000
            val list = List(params.requestedLoadSize) { "Item ${params.requestedStartPosition + it}" }
            callback.onResult(list, params.requestedStartPosition, totalCount)
        }

        override fun loadRange(params: LoadRangeParams, callback: LoadRangeCallback<String>) {
            val list = List(params.loadSize) { "Item ${params.startPosition + it}" }
            callback.onResult(list)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
