package mx.itson.cheemsgood.persistence

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import androidx.lifecycle.ViewModelProvider

class CheemsDB(context: Context, name: String, factory: SQLiteDatabase.CursorFactory?, version: Int) : SQLiteOpenHelper (context, name, factory, version) {

    override fun onCreate(sqliteDataBase: SQLiteDatabase) {
        try {
            sqliteDataBase.execSQL("CREATE TABLE Winner(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, nickname TEXT)")
        } catch (ex: Exception){
            Log.e("Error al crear la base de datos", ex.message.toString())
        }
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {

    }


}