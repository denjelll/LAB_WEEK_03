package com.example.lab_week_03

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class ListFragment : Fragment(), View.OnClickListener {

    private var param1: String? = null
    private var param2: String? = null
    private lateinit var coffeeListener: CoffeeListener // placeholder, karena interface dihapus

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is CoffeeListener) { // Add opening brace here
            coffeeListener = context
        } else { // Correctly place else here
            throw RuntimeException("$context must implement CoffeeListener") // It's good practice to include the context in the error message
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ListFragment.ARG_PARAM1)
            param2 = it.getString(ListFragment.ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val coffeeList = listOf<View>(
            view.findViewById(R.id.affogato),
            view.findViewById(R.id.americano),
            view.findViewById(R.id.latte)
        )

        coffeeList.forEach {
            it.setOnClickListener(this)
        }
    }

    override fun onClick(v: View?) {
        v?.let { view ->
            val coffeeType = when(view.id) {
                R.id.affogato -> DetailFragment.CoffeeType.AFFOGATO
                R.id.americano -> DetailFragment.CoffeeType.AMERICANO
                R.id.latte -> DetailFragment.CoffeeType.LATTE
                else -> null
            }
            coffeeType?.let {
                coffeeListener.onSelected(it) // kirim enum, bukan Int
            }
        }
    }



    companion object {
        private const val ARG_PARAM1 = "param1"
        private const val ARG_PARAM2 = "param2"

        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ListFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}
