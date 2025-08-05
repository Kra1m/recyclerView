package com.example.recyclerview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.recyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        val listOfProduct = listOf<Product>(
//            Product("apple", 100),
//            Product("banana", 150),
//            Product("cherry", 290),
//            Product("strawberry", 500),
//            Product("pineapple", 520),
//            Product("watermelon", 450),
//            Product("pear", 120)
//        )
//
//        val adapter = ExampleRecyclerAdapter()
//        binding.rcProducts.adapter = adapter
//        adapter.submitList(listOfProduct)


        val listOfPeople = listOf<Person>(
            Person("Eli", 21),
            Person("Norton", 29),
            Person("Martha", 19),
            Person("Demi", 22),
            Person("Fiona", 32),
            Person("Luca", 21),
            Person("Vera", 26),
            Person("Emma", 21),
            Person("Mary", 26),
            Person("Lily", 19),
            Person("Helena", 19),
            Person("Aesop", 21),
            Person("Victor", 23),
            Person("Anne", 21)
        )

        val peopleShow = ExamplePersonListAdapter()
        binding.rcProducts.adapter = peopleShow
        peopleShow.submitList(listOfPeople)

    }
}