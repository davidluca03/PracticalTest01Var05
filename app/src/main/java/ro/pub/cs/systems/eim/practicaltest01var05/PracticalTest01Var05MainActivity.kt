package ro.pub.cs.systems.eim.practicaltest01var05

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class PracticalTest01Var05MainActivity : AppCompatActivity() {
    private lateinit var tlButton: Button
    private lateinit var trButton: Button
    private lateinit var blButton: Button
    private lateinit var brButton: Button
    private lateinit var centerButton: Button

    private lateinit var goToSecond: Button

    private lateinit var outText: TextView
    private lateinit var countText: TextView
    private var buttonCount: Int = 0
    private lateinit var service: Intent
    private var receiver = messageReceiver()
    private var intentFilter = IntentFilter()

    private inner class messageReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            var text = intent!!.getStringExtra("BROADCAST_MESSAGE")
            Log.d("BROADCAST RECEIVER", intent.getStringExtra("BROADCAST_MESSAGE") ?:"NO MESSAGE")
        }
    }
    private fun startOrUpdateService(data: String) {
        val serviceIntent = Intent(this, PracticalTest01Var05Service::class.java)
        serviceIntent.putExtra("TEXT_SERVICE", data)

        startService(serviceIntent)
    }

    val activityResultsLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            Toast.makeText(this, "The activity returned with result OK", Toast.LENGTH_LONG).show()
        }
        else if (result.resultCode == Activity.RESULT_CANCELED) {
            Toast.makeText(this, "The activity returned with result CANCELED", Toast.LENGTH_LONG).show()
        }

        buttonCount = 0
        outText.setText("")
        countText.setText("Button count: 0")
    }

    fun updateClicksCount() {
        buttonCount++
        countText.setText("Button count: " + buttonCount.toString())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01_var05_main)

        tlButton = findViewById<Button>(R.id.tl)
        trButton = findViewById<Button>(R.id.tr)
        blButton = findViewById<Button>(R.id.bl)
        brButton = findViewById<Button>(R.id.br)
        centerButton = findViewById<Button>(R.id.center)

        buttonCount = 0

        goToSecond = findViewById<Button>(R.id.second)

        outText = findViewById<TextView>(R.id.text_1)
        countText = findViewById<TextView>(R.id.count_text)
        countText.setText("Button count: 0")

        tlButton.setOnClickListener {
            if(outText.text.isNullOrEmpty()) {
                var newText = "Top left"
                outText.setText(newText)
            } else {
                var newText = outText.text.toString() + ", Top left"
                outText.setText(newText)
            }
            updateClicksCount()
            startOrUpdateService(outText.text.toString())
        }

        trButton.setOnClickListener {
            if(outText.text.isNullOrEmpty()) {
                var newText = "Top right"
                outText.setText(newText)
            } else {
                var newText = outText.text.toString() + ", Top right"
                outText.setText(newText)
            }
            updateClicksCount()
            startOrUpdateService(outText.text.toString())
        }

        blButton.setOnClickListener {
            if(outText.text.isNullOrEmpty()) {
                var newText = "Bottom left"
                outText.setText(newText)
            } else {
                var newText = outText.text.toString() + ", Bottom left"
                outText.setText(newText)
            }
            updateClicksCount()
            startOrUpdateService(outText.text.toString())
        }

        brButton.setOnClickListener {
            if(outText.text.isNullOrEmpty()) {
                var newText = "Bottom right"
                outText.setText(newText)
            } else {
                var newText = outText.text.toString() + ", Bottom right"
                outText.setText(newText)
            }
            updateClicksCount()
            startOrUpdateService(outText.text.toString())
        }

        centerButton.setOnClickListener {
            if(outText.text.isNullOrEmpty()) {
                var newText = "Center"
                outText.setText(newText)
            } else {
                var newText = outText.text.toString() + ", Center"
                outText.setText(newText)
            }
            updateClicksCount()
            startOrUpdateService(outText.text.toString())
        }

        startOrUpdateService(outText.text.toString())
        intentFilter

        goToSecond.setOnClickListener {
            var intent = Intent(this, PracticalTest01Var05SecondaryActivity::class.java)
            intent.putExtra("SECOND_TEXT", outText.text.toString())
            activityResultsLauncher.launch(intent)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("CLICKS_SAVE", buttonCount)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        buttonCount = savedInstanceState.getInt("CLICKS_SAVE", 0)
        countText.setText("Button count: " + buttonCount.toString())
    }

    override fun onDestroy() {
        stopService(service)
        super.onDestroy()
    }
}