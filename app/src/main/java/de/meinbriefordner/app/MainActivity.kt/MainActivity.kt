
package de.meinbriefordner.app

import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var categoryList: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 40, 32, 24)
            setBackgroundColor(Color.rgb(242, 245, 249))
        }

        val title = TextView(this).apply {
            text = "📁 Mein Briefordner"
            textSize = 28f
            setTextColor(Color.rgb(30, 55, 80))
            gravity = Gravity.CENTER
        }
        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "Deine Briefe. Sicher auf deinem Handy."
            textSize = 15f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 30)
        }
        layout.addView(subtitle)

        val search = EditText(this).apply {
            hint = "Briefe durchsuchen ..."
            singleLine = true
        }
        layout.addView(search)

        val addButton = Button(this).apply {
            text = "+ Neue Kategorie"
            setOnClickListener { addCategory() }
        }
        layout.addView(addButton)

        categoryList = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        layout.addView(categoryList)

        listOf(
            "🏦 Bank",
            "🧾 Abrechnungen",
            "🛡️ Versicherungen",
            "🏠 Wohnen",
            "💼 Arbeit"
        ).forEach { addCategoryButton(it) }

        val scanButton = Button(this).apply {
            text = "📷 Brief fotografieren"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Briefscanner folgt im nächsten Schritt",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
        layout.addView(scanButton)

        setContentView(layout)
    }

    private fun addCategory() {
        val input = EditText(this)
        input.hint = "Name der Kategorie"

        AlertDialog.Builder(this)
            .setTitle("Neue Kategorie")
            .setView(input)
            .setPositiveButton("Hinzufügen") { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    addCategoryButton("📁 $name")
                }
            }
            .setNegativeButton("Abbrechen", null)
            .show()
    }

    private fun addCategoryButton(name: String) {
        val button = Button(this).apply {
            text = name
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    name,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        categoryList.addView(button)
    }
}
