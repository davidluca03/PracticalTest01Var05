package ro.pub.cs.systems.eim.practicaltest01var05

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class PracticalTest01Var05SecondaryActivity : AppCompatActivity() {
    private lateinit var verifyButton: Button
    private lateinit var cancelButton: Button
    private lateinit var outText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01_var05_secondary)

        verifyButton = findViewById<Button>(R.id.verify)
        cancelButton = findViewById<Button>(R.id.cancel)
        outText = findViewById<TextView>(R.id.outtext)

        outText.setText(intent.getStringExtra("SECOND_TEXT"))

        verifyButton.setOnClickListener {
            setResult(RESULT_OK)
            finish()
        }

        cancelButton.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}