package com.example.oving4

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.example.oving4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), ItemListFragment.OnItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private var detailFragment: DetailFragment? = null
    private var currentIndex = 0

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("currentIndex", currentIndex)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        currentIndex = savedInstanceState?.getInt("currentIndex") ?: 0
        detailFragment = supportFragmentManager.findFragmentById(R.id.detail_fragment) as? DetailFragment
        detailFragment?.updateContent(currentIndex)
    }

    override fun onItemSelected(position: Int) {
        currentIndex = position
        detailFragment?.updateContent(position)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_prev -> {
                if (currentIndex > 0) currentIndex--
                detailFragment?.updateContent(currentIndex)
                return true
            }
            R.id.action_next -> {
                if (currentIndex < 2) currentIndex++
                detailFragment?.updateContent(currentIndex)
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }
}
