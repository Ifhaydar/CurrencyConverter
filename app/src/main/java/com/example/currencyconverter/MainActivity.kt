package com.example.currencyconverter

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewbinding.ViewBinding
import com.example.currencyconverter.databinding.ActivityMainBinding
import java.text.DecimalFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var isUsdToSgd = true

        binding.ivCircle.setOnClickListener {
            if (isUsdToSgd) {

                binding.ivAmountUSD.visibility = View.GONE
                binding.tvUSD.visibility = View.GONE

                binding.ivAmountSGD.visibility = View.VISIBLE
                binding.tvSGD.visibility = View.VISIBLE

                binding.ivConvertedAmountSGD.visibility = View.GONE
                binding.tvConvertedAmountSGD.visibility = View.GONE

                binding.ivConvertedAmountUSD.visibility = View.VISIBLE
                binding.tvConvertedAmountUSD.visibility = View.VISIBLE

                val etAmount = binding.etAmount.text?.toString()?:""

                if (etAmount.isNotEmpty()) binding.etConvertedAmount.setText("%.2f".format(etAmount.toDouble()*0.73706).replace(',','.'))
                else binding.etConvertedAmount.setText("")

                binding.tvIndicativeExchangeRate.setText("1 SGD = 0.74 USD")
                isUsdToSgd = false
            }
            else {

                binding.ivAmountUSD.visibility = View.VISIBLE
                binding.tvUSD.visibility = View.VISIBLE

                binding.ivAmountSGD.visibility = View.GONE
                binding.tvSGD.visibility = View.GONE

                binding.ivConvertedAmountSGD.visibility = View.VISIBLE
                binding.tvConvertedAmountSGD.visibility = View.VISIBLE

                binding.ivConvertedAmountUSD.visibility = View.GONE
                binding.tvConvertedAmountUSD.visibility = View.GONE

                val etAmount = binding.etAmount.text?.toString()?:""

                if (etAmount.isNotEmpty()) binding.etConvertedAmount.setText("%.2f".format(etAmount.toDouble()*1.35674).replace(',','.'))
                else binding.etConvertedAmount.setText("")

                binding.tvIndicativeExchangeRate.setText("1 USD = 1.36 SGD")
                isUsdToSgd = true
            }
        }

        binding.etAmount.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val amount = s?.toString() ?: ""
                if (amount.isNotEmpty()) {
                    if (isUsdToSgd) binding.etConvertedAmount.setText("%.2f".format(s.toString().toDouble() * 1.35674).replace(',','.'))
                    else binding.etConvertedAmount.setText("%.2f".format(s.toString().toDouble() * 0.73706).replace(',','.'))
                }
                else binding.etConvertedAmount.setText("")
            }
        })

    }

}