package com.ashutosh.cleanarchitecture

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.ashutosh.cleanarchitecture.presentation.BookMarkScreenFragment.BookMarkFragment
import com.ashutosh.cleanarchitecture.presentation.HomeScreenFragment.HomeFragment
import com.ashutosh.cleanarchitecture.presentation.SearchScreenFragment.SearchFragment
import com.ashutosh.cleanarchitecture.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    lateinit var HomeScreenFragment : HomeFragment
    lateinit var SearchScreenFragment : SearchFragment
    lateinit var BookMarkFragment : BookMarkFragment

    private lateinit var mainBinding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        window.statusBarColor = getColor(R.color.black)

        mainBinding = ActivityMainBinding.inflate(layoutInflater)
        val view  = mainBinding.root
        setContentView(view)

    }

    override fun onResume() {
        Log.e("CheckingId", "onResume: ", )
        super.onResume()
        HomeScreenFragment = HomeFragment()
        SearchScreenFragment = SearchFragment()
        BookMarkFragment = BookMarkFragment()
        loadFragment(HomeScreenFragment)
        mainBinding.btnNavBar.setOnItemSelectedListener { item->
            when(item.itemId){
                R.id.home -> {
                    Log.e("CheckingId", "onResume: ${item.itemId}" )
                    loadFragment(HomeScreenFragment)
                    true
                }
                R.id.search ->{

                    loadFragment(SearchScreenFragment)
                    true
                }
                R.id.bookmark ->{
                    loadFragment(BookMarkFragment)
                    true
                }
                else ->{
                    false
                }
            }
        }

    }
    private fun loadFragment(fragment: Fragment) {

            val transaction = supportFragmentManager.beginTransaction()
            transaction.replace(com.google.android.material.R.id.container, fragment)
            transaction.commit()

    }
}
