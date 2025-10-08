package com.example.oving3

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class FriendAdapter(
    private val context: Context,
    private val friends: MutableList<Friend>
) : ArrayAdapter<Friend>(context, 0, friends) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var rowView = convertView
        if (rowView == null) {
            rowView = LayoutInflater.from(context).inflate(R.layout.friend_item, parent, false)
        }

        val friend = friends[position]

        val nameText = rowView!!.findViewById<TextView>(R.id.nameText)
        val birthdateText = rowView.findViewById<TextView>(R.id.birthdateText)

        nameText.text = friend.name
        birthdateText.text = friend.birthdate

        return rowView
    }
}
