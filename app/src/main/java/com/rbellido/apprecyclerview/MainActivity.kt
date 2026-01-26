package com.rbellido.apprecyclerview

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CustomAdapter
    private lateinit var dataset: MutableList<Device>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dataset = mutableListOf(
            Device("Dispositivo móvil", "AA:AA:AA:AA:AA:AA"),
            Device("Auriculares", "BB:BB:BB:BB:BB:BB"),
            Device("Portátil", "CC:CC:CC:CC:CC:CC")
        )

        adapter = CustomAdapter(dataset) { position ->
            val device = dataset[position]
            AlertDialog.Builder(this)
                .setTitle("Detalles del dispositivo")
                .setMessage("Nombre: ${device.name}\nMAC: ${device.mac}")
                .setPositiveButton("OK", null)
                .show()
        }

        recyclerView = findViewById(R.id.my_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val button: Button = findViewById(R.id.btnAdd)
        button.setOnClickListener {
            val newDevice = Device(generateName(), generateMac())
            dataset.add(newDevice)
            adapter.notifyItemInserted(dataset.size - 1)
        }
    }

    private fun generateMac(): String {
        return List(6) {
            Random.nextInt(0, 256).toString(16).padStart(2, '0')
        }.joinToString(":").uppercase()
    }

    private fun generateName(): String {
        return "Device ${(1000..9999).random()}"
    }
}
