package com.mjt.nerd

import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var pageContainer: FrameLayout
    private lateinit var bottomNav: BottomNavigationView

    private lateinit var homeSection: HomeSection
    private lateinit var profileSection: ProfileSection

    private var currentPage: String = "home" // Track which page is currently visible

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pageContainer = findViewById(R.id.pageContainer)
        bottomNav = findViewById(R.id.bottomNav)

        // Initialize sections
        homeSection = HomeSection(this)
        profileSection = ProfileSection(this)

        // Show home page by default
        setPage(homeSection.view, "home")

        // Bottom navigation listener
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    if (currentPage != "home") setPage(homeSection.view, "home")
                }
                R.id.nav_profile -> {
                    if (currentPage != "profile") setPage(profileSection.view, "profile")
                }
            }
            true
        }
    }

    private fun setPage(view: View, targetPage: String) {
        // Choose animation based on direction
        val anim = if (currentPage == "home" && targetPage == "profile") {
            AnimationUtils.loadAnimation(this, R.anim.slide_in_right)
        } else if (currentPage == "profile" && targetPage == "home") {
            AnimationUtils.loadAnimation(this, R.anim.slide_in_left)
        } else {
            null
        }

        anim?.let { view.startAnimation(it) }

        pageContainer.removeAllViews()
        pageContainer.addView(view)

        currentPage = targetPage
    }
}
