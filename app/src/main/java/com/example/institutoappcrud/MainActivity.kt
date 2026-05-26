package com.example.institutoappcrud

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtId = findViewById<EditText>(R.id.txtId)
        val txtNombre = findViewById<EditText>(R.id.txtNombre)
        val txtMateria = findViewById<EditText>(R.id.txtMateria)
        val spinner = findViewById<Spinner>(R.id.spinnerAsistencia)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnConsultar = findViewById<Button>(R.id.btnConsultar)
        val btnActualizar = findViewById<Button>(R.id.btnActualizar)
        val btnEliminar = findViewById<Button>(R.id.btnEliminar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        db = DBHelper(this)

        val opciones = arrayOf("Presente", "Ausente")
        val adaptador = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            opciones
        )
        spinner.adapter = adaptador

        btnGuardar.setOnClickListener {
            val res = db.insertar(
                txtNombre.text.toString(),
                txtMateria.text.toString(),
                spinner.selectedItem.toString()
            )
            if (res) {
                Toast.makeText(this, "Asistencia guardada", Toast.LENGTH_SHORT).show()
                txtNombre.setText("")
                txtMateria.setText("")
            }
        }

        btnConsultar.setOnClickListener {
            val cursor = db.consultar()
            var datos = ""
            while (cursor.moveToNext()) {
                datos +=
                    "ID: ${cursor.getInt(0)}\n" +
                            "Alumno: ${cursor.getString(1)}\n" +
                            "Materia: ${cursor.getString(2)}\n" +
                            "Asistencia: ${cursor.getString(3)}\n\n"
            }
            cursor.close()
            txtResultado.text = datos
        }

        btnActualizar.setOnClickListener {
            val id = txtId.text.toString()
            if (id.isEmpty()) {
                Toast.makeText(this, "Ingresa el ID a actualizar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val res = db.actualizar(
                id.toInt(),
                txtNombre.text.toString(),
                txtMateria.text.toString(),
                spinner.selectedItem.toString()
            )
            if (res) {
                Toast.makeText(this, "Registro actualizado", Toast.LENGTH_SHORT).show()
                txtId.setText("")
                txtNombre.setText("")
                txtMateria.setText("")
            } else {
                Toast.makeText(this, "ID no encontrado", Toast.LENGTH_SHORT).show()
            }
        }

        btnEliminar.setOnClickListener {
            val id = txtId.text.toString()
            if (id.isEmpty()) {
                Toast.makeText(this, "Ingresa el ID a eliminar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val res = db.eliminar(id.toInt())
            if (res) {
                Toast.makeText(this, "Registro eliminado", Toast.LENGTH_SHORT).show()
                txtId.setText("")
            } else {
                Toast.makeText(this, "ID no encontrado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}