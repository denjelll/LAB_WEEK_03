package com.example.lab_week_03

import android.os.Bundle
import android.widget.Button
import androidx.navigation.fragment.findNavController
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
            CoffeeType.CAPPUCINO -> {
                coffeeTitle?.text = getString(R.string.cappucino_title)
                coffeeDesc?.text = getString(R.string.cappucino_desc)
            }
            CoffeeType.MACCHIATO -> {
                coffeeTitle?.text = getString(R.string.macchiato_title)
                coffeeDesc?.text = getString(R.string.macchiato_desc)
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
            R.id.cappucino -> CoffeeType.CAPPUCINO
            R.id.macchiato -> CoffeeType.MACCHIATO
            else -> null
        }
        coffeeType?.let { setCoffeeData(it) }

        val btnBack = view.findViewById<Button>(R.id.btn_back)
        btnBack?.setOnClickListener {
            // Gunakan extension function findNavController dari view
            findNavController().navigateUp()
        }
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
        AFFOGATO(1), AMERICANO(2), LATTE(3), CAPPUCINO(4), MACCHIATO(5)
        // Tambahkan jenis kopi lain sesuai kebutuhan
    }
}