package mx.itson.cheemsgood.entities

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.provider.ContactsContract.CommonDataKinds.Nickname
import android.util.Log
import mx.itson.cheemsgood.persistence.CheemsDB

class Winner {

    var id = 0
    var name : String = ""
    var nickname : String = ""

    constructor()

    constructor(id: Int, name: String, nickname: String){
        this.id = id
        this.name = name
        this.nickname = nickname
    }


    fun save(context: Context, name: String, nickname: String){
        try {
            val cheemsDB = CheemsDB(context, "CheemsDB", null, 1)

            val dataBase : SQLiteDatabase = cheemsDB.writableDatabase


            val values = ContentValues()
            values.put("name",name)
            values.put("nickname", nickname)

            dataBase.insert("Winner", null, values)

        }catch (ex: Exception){
            Log.e("Error saving winner", ex.message.toString())
        }

    }

}