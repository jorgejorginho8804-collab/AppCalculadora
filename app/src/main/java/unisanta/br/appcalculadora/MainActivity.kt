package unisanta.br.appcalculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val txvResultado = findViewById<TextView>(R.id.txv_resultado)

        val btnSoma = findViewById<Button>(R.id.btn_soma)
        val btnSubtrair = findViewById<Button>(R.id.btn_subtrair)
        val btnMultiplicar = findViewById<Button>(R.id.btn_multiplicacao)
        val btnDividir = findViewById<Button>(R.id.btn_divisao)
        val btnLei = findViewById<Button>(R.id.btn_lei)

        // Função auxiliar para ler números
        fun getNumbers(): Pair<Double?, Double?> {
            val a = edtNum1.text.toString().replace(',', '.').toDoubleOrNull()
            val b = edtNum2.text.toString().replace(',', '.').toDoubleOrNull()
            return Pair(a, b)
        }

        btnSoma.setOnClickListener {
            val (a, b) = getNumbers()
            txvResultado.text = if (a == null || b == null) {
                "Resultado: preencha os dois números"
            } else {
                "Resultado: ${a + b}"
            }
        }

        btnSubtrair.setOnClickListener {
            val (a, b) = getNumbers()
            txvResultado.text = if (a == null || b == null) {
                "Resultado: preencha os dois números"
            } else {
                "Resultado: ${a - b}"
            }
        }

        btnMultiplicar.setOnClickListener {
            val (a, b) = getNumbers()
            txvResultado.text = if (a == null || b == null) {
                "Resultado: preencha os dois números"
            } else {
                "Resultado: ${a * b}"
            }
        }

        btnDividir.setOnClickListener {
            val (a, b) = getNumbers()
            txvResultado.text = when {
                a == null || b == null -> "Resultado: preencha os dois números"
                b == 0.0 -> "Erro: divisão por zero"
                else -> "Resultado: ${a / b}"
            }
        }

        btnLei.setOnClickListener {
            val (a, b) = getNumbers()
            txvResultado.text = if (a == null || b == null) {
                "Lei de Ohm: preencha os dois números"
            } else {
                val v = a * b // V = R * I
                "Lei de Ohm (V = R x I): $v"
            }
        }
    }
}
