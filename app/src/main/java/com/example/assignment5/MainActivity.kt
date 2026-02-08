package com.example.assignment5

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity :
    AppCompatActivity(),
    CreateUserFragment.UserListener,
    WelcomeFragment.WelcomeListener,
    ProfileFragment.ProfileListener,
    UpdateUserFragment.UpdateUserListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.main_container, WelcomeFragment.newInstance())
                .commit()
        }
    }

    override fun next() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.main_container, CreateUserFragment.newInstance())
            .addToBackStack(null)
            .commit()
    }

    override fun sendUser(user: User) {
        Log.d("USER_LOG", "User from createUser: ${user.name}, ${user.email}, ${user.role}")
        supportFragmentManager.beginTransaction()
            .replace(R.id.main_container, ProfileFragment.newInstance(user))
            .addToBackStack(null)
            .commit()
    }

    override fun updateProfile(user: User?) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.main_container, UpdateUserFragment.newInstance(user!!))
            .addToBackStack(null)
            .commit()
    }

    override fun updateUser(user: User?) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.main_container, ProfileFragment.newInstance(user!!))
            .addToBackStack(null)
            .commit()
    }

    override fun cancel(oldUser: User?) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.main_container, ProfileFragment.newInstance(oldUser!!))
            .addToBackStack(null)
            .commit()
    }
}
