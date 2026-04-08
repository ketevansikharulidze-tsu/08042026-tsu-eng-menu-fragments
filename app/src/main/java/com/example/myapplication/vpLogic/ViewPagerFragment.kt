package com.example.myapplication.vpLogic

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentBlankBinding
import com.example.myapplication.databinding.FragmentViewPagerBinding
import com.google.android.material.tabs.TabLayoutMediator

class ViewPagerFragment : Fragment() {

    private var _binding: FragmentViewPagerBinding? = null
    private val binding get() = _binding!!
    val fList = listOf<Fragment>(
        BlankFragment(),
        BlankFragment2()
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentViewPagerBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)



        val myAdapter = MyViewPagerAdapter(requireActivity(), fList)
        vp.adapter = myAdapter

        val tList = listOf<String>(
            "Blank1",
            "Blank2"
        )

        TabLayoutMediator(tabLayout,vp) { tab, pos ->
            tab.text = tList[pos]
        }.attach()

    }
}