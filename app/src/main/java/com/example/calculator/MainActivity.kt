package com.example.calculator

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import net.objecthunter.exp4j.ExpressionBuilder


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val result: TextView = findViewById(R.id.result) as TextView
        val operation: TextView = findViewById(R.id.operation) as TextView
        val sqrt: TextView = findViewById(R.id.b_sqrt) as TextView
        val log: TextView = findViewById(R.id.b_log2) as TextView
        val ln: TextView = findViewById(R.id.b_ln) as TextView
        val bracketL: TextView = findViewById(R.id.b_leftb) as TextView
        val bracketR: TextView = findViewById(R.id.b_rightb) as TextView
        val powerOf: TextView = findViewById(R.id.b_xy) as TextView
        val ac: TextView = findViewById(R.id.b_ac) as TextView
        val back: TextView = findViewById(R.id.b_back) as TextView
        val percent: TextView = findViewById(R.id.b_percent) as TextView
        val divide: TextView = findViewById(R.id.b_divide) as TextView
        val sin: TextView = findViewById(R.id.b_sin) as TextView
        val b7: TextView = findViewById(R.id.b_7) as TextView
        val b8: TextView = findViewById(R.id.b_8) as TextView
        val b9: TextView = findViewById(R.id.b_9) as TextView
        val multiplication = findViewById(R.id.b_multiplication) as TextView
        val cos: TextView = findViewById(R.id.b_cos) as TextView
        val b4: TextView = findViewById(R.id.b_4) as TextView
        val b5: TextView = findViewById(R.id.b_5) as TextView
        val b6: TextView = findViewById(R.id.b_6) as TextView
        val minus: TextView = findViewById(R.id.b_minus) as TextView
        val pi: TextView = findViewById(R.id.b_pi) as TextView
        val b1: TextView = findViewById(R.id.b_1) as TextView
        val b2: TextView = findViewById(R.id.b_2) as TextView
        val b3: TextView = findViewById(R.id.b_3) as TextView
        val plus: TextView = findViewById(R.id.b_plus) as TextView
        val be: TextView = findViewById(R.id.b_e) as TextView
        val b000: TextView = findViewById(R.id.b_000) as TextView
        val dot: TextView = findViewById(R.id.b_dot) as TextView
        val b0: TextView = findViewById(R.id.b_0) as TextView
        val bresult: TextView = findViewById(R.id.b_result) as TextView

        sqrt.setOnClickListener { operation.append("sqrt(") }
        log.setOnClickListener { operation.append("log(") }
        ln.setOnClickListener { operation.append("ln(") }
        bracketL.setOnClickListener { operation.append("(") }
        bracketR.setOnClickListener { operation.append(")") }
        powerOf.setOnClickListener { operation.append("^") }
        percent.setOnClickListener { operation.append("%") }
        divide.setOnClickListener { operation.append("/") }
        sin.setOnClickListener { operation.append("sin(") }
        b7.setOnClickListener { operation.append("7") }
        b8.setOnClickListener { operation.append("8") }
        b9.setOnClickListener { operation.append("9") }
        multiplication.setOnClickListener { operation.append("*") }
        cos.setOnClickListener { operation.append("cos(") }
        b4.setOnClickListener { operation.append("4") }
        b5.setOnClickListener { operation.append("5") }
        b6.setOnClickListener { operation.append("6") }
        minus.setOnClickListener { operation.append("-") }
        pi.setOnClickListener { operation.append("3.14") }
        b1.setOnClickListener { operation.append("1") }
        b2.setOnClickListener { operation.append("2") }
        b3.setOnClickListener { operation.append("3") }
        plus.setOnClickListener { operation.append("+") }
        b000.setOnClickListener { operation.append("000") }
        dot.setOnClickListener { operation.append(".") }
        b0.setOnClickListener { operation.append("0") }

        //Кнопка "back"
        back.setOnClickListener {
            val s = operation.text.toString()
            if (s != "") {
                operation.text = s.substring(0, s.length - 1)
            }
        }

        ac.setOnClickListener {
            operation.text = ""
            result.text = ""
        }

        result.setOnClickListener {
            val restext = result.text.toString()
            if (restext != "Error" && restext != ""){
                operation.text = restext
                result.text = ""
            }
        }

        bresult.setOnClickListener{
            val optext = operation.text.toString() //Выражение в формате строки
            if (optext != "") {
                try {
                    val expr = ExpressionBuilder(operation.text.toString()).build() //строим выражение
                    val res = expr.evaluate() //Находим ответ (число, может быть нецелое)
                    val longres = res.toLong() //longres - число в формате long (целочисленное)
                    if (longres.toDouble() == res) { //Если число целое,
                        result.text = longres.toString() //То: Отбрасываем ноль после запятой
                    } else {
                        result.text = res.toString() //Иначе: Сохраняем числа после запятой
                    }
                } catch (e: Exception) { //Если выражение записано некорректно
                    result.text = "Error" //В поле ответа пишем 'Error'
                }
            }
        }
    }
}