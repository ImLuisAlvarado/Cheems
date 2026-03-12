package mx.itson.cheemsgood

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import mx.itson.cheemsgood.entities.Winner

class WinnerFormActivity : AppCompatActivity(), View.OnClickListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_winner_form)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnSave = findViewById<View>(R.id.btn_save) as Button
        btnSave.setOnClickListener(this)





    }

    override fun onClick(view: View) {
        when(view.id){
            R.id.btn_save -> {

                try {
                    val name = findViewById<EditText>(R.id.form_name).text.toString()
                    val nickname = findViewById<EditText>(R.id.form_nickname).text.toString()

                    val intentWinnerForm = Intent(this, MainActivity::class.java)
                    startActivity(intentWinnerForm)

                    Winner().save(this,name, nickname)
                    Toast.makeText(this, R.string.register_saved, Toast.LENGTH_LONG).show()

                } catch (ex: Exception){
                    Toast.makeText(this, R.string.register_error, Toast.LENGTH_LONG).show()
                    Log.e("Error al guardar el registro", ex.message.toString())
                }


            }
        }
    }
}