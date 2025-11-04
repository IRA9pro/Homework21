package com.example.homework21

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.homework21.databinding.FragmentMainBinding

class MainFragment : Fragment() {

    private lateinit var binding: FragmentMainBinding
    private lateinit var adapter: SeriesAdapter
    private var listSeries = arrayListOf<SeriesModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = SeriesAdapter(listSeries)
        binding.rvSeries.adapter
    }

    fun seriesList1() {
        listSeries.add(SeriesModel("Chernobyl", "S1.E5", "Mon, Jun 3, 2019", 1, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQe6PHq5OU29Q6UE8DoH6eU1Aj47zBgy_YcrZ8MOUfhJhpYHWTO"))
        listSeries.add(SeriesModel("The Bear", "S2.E10", "Thu, Jun 22, 2023", 1, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRVH8wMPXa-TURAoGXdAMPg8vVYNipirANcWeqjL_B3DO6g0FU7WWSaWmDTgltKeZ5sc4FwFfJQLUhK5sTtO8wrf3Wx14d6pOJ870Y2IQ&s=10"))
        listSeries.add(SeriesModel("Shogun", "S1.E9", "Tue, Apr 16, 2024", 3, "https://encrypted-tbn2.gstatic.com/images?q=tbn:ANd9GcRrEUyZMD-A7fiLGHtR2AzsMQfdWOGBot8Wkwgrg75ZC_81tjoa"))
        listSeries.add(SeriesModel("For All Mankind", "S4.E10", "Thu, Jan 11, 2023", 5, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTqcxOf-49-RtxbFEc-Cyq5YZfNMZAfCFFV5g&s"))
    }
}