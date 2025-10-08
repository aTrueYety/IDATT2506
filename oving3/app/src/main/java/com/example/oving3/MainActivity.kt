package com.example.oving3

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import kotlin.text.get

class MainActivity : Activity() {

    private lateinit var listView: ListView
    private lateinit var adapter: FriendAdapter
    private val friends = mutableListOf<Friend>()

    private val ADD_FRIEND_REQUEST = 1
    private val EDIT_FRIEND_REQUEST = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listView)

        adapter = FriendAdapter(this, friends)
        listView.adapter = adapter

        // Handle item click → open edit screen
        listView.setOnItemClickListener { _, _, position, _ ->
            val friend = friends[position]
            val intent = Intent(this, EditFriendActivity::class.java)
            intent.putExtra("name", friend.name)
            intent.putExtra("birthdate", friend.birthdate)
            intent.putExtra("position", position)
            startActivityForResult(intent, EDIT_FRIEND_REQUEST)
        }

        // Handle add friend button
        val addButton: Button = findViewById(R.id.addButton)
        addButton.setOnClickListener {
            val intent = Intent(this, AddFriendActivity::class.java)
            startActivityForResult(intent, ADD_FRIEND_REQUEST)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == Activity.RESULT_OK && data != null) {
            val name = data.getStringExtra("name") ?: return
            val birthdate = data.getStringExtra("birthdate") ?: return

            when (requestCode) {
                ADD_FRIEND_REQUEST -> {
                    friends.add(Friend(name, birthdate))
                    adapter.notifyDataSetChanged()
                }

                EDIT_FRIEND_REQUEST -> {
                    val position = data.getIntExtra("position", -1)
                    if (position >= 0) {
                        friends[position].name = name
                        friends[position].birthdate = birthdate
                        adapter.notifyDataSetChanged()
                    }
                }
            }
        }
    }
}
