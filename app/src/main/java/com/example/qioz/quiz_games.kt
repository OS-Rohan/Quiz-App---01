package com.example.qioz
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.qioz.databinding.ActivityQuizGamesBinding
class quiz_games : AppCompatActivity() {
    private val viewModel : ViewModel by viewModels ()
    lateinit var binding : ActivityQuizGamesBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityQuizGamesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showCurrentQuestion()

        binding.nextQsBtn.setOnClickListener {
            val slct_index= binding.radioGroup.indexOfChild(
                findViewById(binding.radioGroup.checkedRadioButtonId)
            )
            if(slct_index!= -1){
                viewModel.checkanswer(slct_index)
                gotonextQuestion()
            }
            else{
                Toast.makeText(this@quiz_games,"Answer to select kar vai !!!", Toast.LENGTH_LONG).show()
            }
        }
    }
    private fun showCurrentQuestion() {
        val quiz = viewModel.getcurrentquestion()

        with(binding){
            qs.text= quiz.Question
            option1.text= quiz.option[0]
            option2.text= quiz.option[1]
            option3.text= quiz.option[2]
            option4.text= quiz.option[3]
            radioGroup.clearCheck()
        }
    }
    private fun gotonextQuestion() {
        val quiz = viewModel.getnextQuestion()

        if (quiz != null){
            showCurrentQuestion()
        }else{
            var rsltintent = Intent(this@quiz_games, result::class.java)
            rsltintent.putExtra("total",viewModel.gettotal())
            rsltintent.putExtra("correct",viewModel.correct())
            rsltintent.putExtra("incorrect",viewModel.incorrect())
            startActivity(rsltintent)
        }

    }

}

