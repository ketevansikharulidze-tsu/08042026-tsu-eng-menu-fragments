package com.example.myapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.databinding.FragmentHomeBinding
import com.example.myapplication.vpLogic.ViewPagerFragment

class HomeFragment : Fragment() {

    lateinit var binding: FragmentHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding){
        super.onViewCreated(view, savedInstanceState)

        goToSearchBtn.setOnClickListener {

            val number = numberET.text.toString()

            val newFragment = SearchFragment()
            val bundle = Bundle()

            bundle.putString("KEY", number)

            newFragment.arguments = bundle

            parentFragmentManager
                .beginTransaction()
                .replace(R.id.placeHolder, newFragment)
                .commit()
        }

        goToViewPagerBtn.setOnClickListener {

            parentFragmentManager
                .beginTransaction()
                .replace(R.id.placeHolder, ViewPagerFragment())
                .commit()

        }

    }

    companion object {
        @JvmStatic
        fun newInstance() = HomeFragment()
    }
}