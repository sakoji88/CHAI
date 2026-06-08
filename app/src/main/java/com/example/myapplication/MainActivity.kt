package com.example.myapplication



import android.os.Bundle

import android.widget.Button

import android.widget.EditText

import android.widget.RadioGroup

import android.widget.TextView

import androidx.appcompat.app.AppCompatActivity

import kotlin.math.ceil

import kotlin.math.floor

import kotlin.math.roundToInt



class MainActivity : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)



        val etBill: EditText = findViewById(R.id.etBill)

        val etTip: EditText = findViewById(R.id.etTip)

        val etPeople: EditText = findViewById(R.id.etPeople)

        val rgRounding: RadioGroup = findViewById(R.id.rgRounding)

        val btnCalculate: Button = findViewById(R.id.btnCalculate)

        val tvResult: TextView = findViewById(R.id.tvResult)



        btnCalculate.setOnClickListener {

            val billStr = etBill.text.toString()

            val tipStr = etTip.text.toString()

            val peopleStr = etPeople.text.toString()



            val bill = billStr.toDoubleOrNull()

            if (billStr.isEmpty() || bill == null || bill < 0) {

                tvResult.text = "Ошибка: введите корректную сумму счёта"

                return@setOnClickListener

            }



            val tipPct: Int = if (tipStr.isEmpty()) 15 else (tipStr.toIntOrNull() ?: -1)

            if (tipPct < 5 || tipPct > 30) {

                tvResult.text = "Ошибка: процент чаевых — целое число от 5 до 30"

                return@setOnClickListener

            }



            val people: Int = if (peopleStr.isEmpty()) 1 else (peopleStr.toIntOrNull() ?: -1)

            if (people < 1 || people > 20) {

                tvResult.text = "Ошибка: количество человек — целое число от 1 до 20"

                return@setOnClickListener

            }



            val rawTip = bill * tipPct / 100.0

            val roundedTip: Double = when (rgRounding.checkedRadioButtonId) {

                R.id.rbFloor -> floor(rawTip)

                R.id.rbCeil  -> ceil(rawTip)

                else         -> rawTip.roundToInt().toDouble()

            }



            val total = bill + roundedTip

            val perPerson = total / people



            tvResult.text = "Чаевые:      %.2f р.\nИтого:       %.2f р.\nНа каждого:  %.2f р."

                .format(roundedTip, total, perPerson)

        }

    }

}

