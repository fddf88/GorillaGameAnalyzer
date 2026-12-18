package com.gorilla.gameanalyzer

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val modes = listOf(
        "ШД", "Нокаут", "Ранкед", "Броулбол",
        "Захват кристаллов", "Горячая зона", "Ограбление", "Другое"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 24)
            setBackgroundColor(Color.rgb(18, 22, 31))
        }

        val title = TextView(this).apply {
            text = "GORILLA GAME ANALYZER"
            textSize = 22f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "Тактический помощник • версия 0.1.0"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 20)
        }
        root.addView(subtitle)

        addLabel(root, "Режим игры")
        val modeSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                modes
            )
        }
        root.addView(modeSpinner)

        addSwitch(root, "Smart Pick", "Подсказка бойца по режиму и карте")
        addSwitch(root, "Ranked Smart Pick", "Учитывать карту и состав команды")
        addSwitch(root, "Favorite Only", "Рекомендовать только избранных бойцов")

        addLabel(root, "Тактический анализ")
        val status = TextView(this).apply {
            text = "Анализ экрана пока не подключён.\nЗдесь будут отображаться подсказки и рекомендации."
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(0, 8, 0, 16)
        }
        root.addView(status)

        val analyzeButton = Button(this).apply {
            text = "Показать статус анализатора"
            setOnClickListener {
                status.text = "Прототип запущен.\nВыбран режим: ${modeSpinner.selectedItem}.\nМодуль анализа экрана будет добавлен следующим этапом."
            }
        }
        root.addView(analyzeButton)

        val footer = TextView(this).apply {
            text = "Важно: приложение показывает рекомендации и не управляет персонажем в матче."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(0, 24, 0, 0)
        }
        root.addView(footer)

        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun addLabel(root: LinearLayout, value: String) {
        root.addView(TextView(this).apply {
            text = value
            textSize = 17f
            setTextColor(Color.rgb(120, 190, 255))
            setPadding(0, 18, 0, 8)
        })
    }

    private fun addSwitch(root: LinearLayout, title: String, description: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 10, 0, 10)
        }
        val toggle = Switch(this).apply {
            text = title
            textSize = 16f
            setTextColor(Color.WHITE)
            isChecked = false
        }
        val detail = TextView(this).apply {
            text = description
            textSize = 12f
            setTextColor(Color.LTGRAY)
        }
        box.addView(toggle)
        box.addView(detail)
        root.addView(box)
    }
}
