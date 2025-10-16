package com.example.mykotlinapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var btnAdd : Button
    lateinit var btnSub : Button
    lateinit var btnMultiply : Button
    lateinit var btnDivision : Button
    lateinit var btnBinomial : Button
    lateinit var btnNewton : Button
    lateinit var etA : EditText
    lateinit var etB : EditText
    lateinit var resultTv : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        btnAdd = findViewById(R.id.btn_add)
        btnSub = findViewById(R.id.btn_subtraction)
        btnMultiply = findViewById(R.id.btn_multiplication)
        btnDivision = findViewById(R.id.btn_division)
        btnBinomial = findViewById(R.id.btn_binomial)
        btnNewton = findViewById(R.id.btn_newton)
        etA = findViewById(R.id.et_a)
        etB = findViewById(R.id.et_b)
        resultTv = findViewById(R.id.result_tv)

        btnAdd.setOnClickListener(this)
        btnSub.setOnClickListener(this)
        btnMultiply.setOnClickListener(this)
        btnDivision.setOnClickListener(this)
        btnBinomial.setOnClickListener(this)
        btnNewton.setOnClickListener(this)
    }

    fun factorialIterative(num: Int): Long {
        if (num < 0) {
            throw IllegalArgumentException("O fatorial não é definido para números negativos.")
        }
        if (num == 0 || num == 1) {
            return 1
        }
        var result = 1L
        for (i in 2..num) {
            result *= i
        }
        return result
    }

    override fun onClick(v: View?) {
        var a = etA.text.toString().toDouble()
        var b = etB.text.toString().toDouble()
        var result = 0.0
        when(v?.id){
            R.id.btn_add -> {
                result = a+b
            }
            R.id.btn_subtraction -> {
                result = a-b
            }
            R.id.btn_multiplication -> {
                result = a*b
            }
            R.id.btn_division -> {
                result = a/b
            }
            R.id.btn_binomial -> {
                result = a*a+2*a*b+b*b
            }
            R.id.btn_newton -> {
                val n = a.toInt()
                val k = b.toInt()

                if (n < 0 || k < 0) {
                    resultTv.text = "Erro: Insira apenas números positivos."
                    return
                } else if (k > n) {
                    resultTv.text = "Erro: O segundo número não pode ser maior que o primeiro."
                    return
                } else {
                    result = (factorialIterative(n) / (factorialIterative(k) * factorialIterative(n - k))).toDouble()
                }
            }
        }
        resultTv.text = "Result is $result"
    }
}