package com.example.myapplication

import android.content.Context

class Pref(context: Context) {
    val pref = context.getSharedPreferences("Key_", Context.MODE_PRIVATE)

    fun saveCount(value: Int){
        pref.edit().putInt("key",value).apply()
    }
    fun getCount(): Int{
        return pref.getInt("key",0)
    }
}
