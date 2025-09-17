package com.example.lab_week_03

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class DetailFragment : Fragment() {

    private val coffeeTitle: TextView?
        get() = view?.findViewById(R.id.coffee_title)
    private val coffeeDesc: TextView?
        get() = view?.findViewById(R.id.coffee_desc)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    private fun setCoffeeData(coffeeType: CoffeeType) {
        when (coffeeType) {
            CoffeeType.AFFOGATO -> {
                coffeeTitle?.text = getString(R.string.affogato_title)
                coffeeDesc?.text = getString(R.string.affogato_desc)
            }
            CoffeeType.AMERICANO -> {
                coffeeTitle?.text = getString(R.string.americano_title)
                coffeeDesc?.text = getString(R.string.americano_desc)
            }
            CoffeeType.LATTE -> {
                coffeeTitle?.text = getString(R.string.latte_title)
                coffeeDesc?.text = getString(R.string.latte_desc)
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val coffeeId = arguments?.getInt(COFFEE_ID)
        val coffeeType = when (coffeeId) {
            R.id.affogato -> CoffeeType.AFFOGATO
            R.id.americano -> CoffeeType.AMERICANO
            R.id.latte -> CoffeeType.LATTE
            else -> null
        }
        coffeeType?.let { setCoffeeData(it) }
    }




    companion object {
        private const val COFFEE_ID = "COFFEE_ID"

        fun newInstance(coffeeType: CoffeeType) =
            DetailFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(COFFEE_ID, coffeeType)
                }
            }
    }

    enum class CoffeeType(val id: Int) {
        AFFOGATO(1), AMERICANO(2), LATTE(3)
        // Tambahkan jenis kopi lain sesuai kebutuhan
    }
}