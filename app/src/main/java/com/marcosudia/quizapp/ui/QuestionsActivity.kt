package com.marcosudia.quizapp.ui

import android.annotation.SuppressLint
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.marcosudia.quizapp.R
import com.marcosudia.quizapp.model.Question
import com.marcosudia.quizapp.utils.Constants
import androidx.core.graphics.toColorInt

class QuestionsActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgrss: TextView
    private lateinit var textViewQuestion: TextView
    private lateinit var imageViewQuestion: ImageView
    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView
    private lateinit var buttonCheck: Button

    private val currentPosition = 1
    private var selectedOptionPosition: Int = 0
    private lateinit var questionsList: MutableList<Question>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_questions_activities)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        progressBar = findViewById(R.id.progress_bar)
        textViewProgrss = findViewById(R.id.progress_text_view)
        textViewQuestion = findViewById(R.id.question_text_view)
        imageViewQuestion = findViewById(R.id.image_view_question)
        textViewOptionOne = findViewById(R.id.option_one)
        textViewOptionTwo = findViewById(R.id.option_two)
        textViewOptionThree = findViewById(R.id.option_three)
        textViewOptionFour = findViewById(R.id.option_four)
        buttonCheck = findViewById(R.id.check_button)


        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)

        buttonCheck.setOnClickListener(this)

        questionsList = Constants.getQuestions()
        Log.i("QuestionsList size is", "${questionsList.size}")

        setQuestion()
        // TODO: Continuar no tempo 22:04:54 no youtube


    }

    @SuppressLint("SetTextI18n")
    private fun setQuestion() {
        val question: Question = questionsList[currentPosition - 1]
        imageViewQuestion.setImageResource(question.image)
        progressBar.progress = currentPosition
        textViewProgrss.text = "$currentPosition/${progressBar.max}"
        textViewQuestion.text = question.question
        textViewOptionOne.text = question.optionOne
        textViewOptionTwo.text = question.optionTwo
        textViewOptionThree.text = question.optionThree
        textViewOptionFour.text = question.optionFour


        if (currentPosition == questionsList.size) {
            buttonCheck.text = "FINISH"
        } else {
            buttonCheck.text = "CHECK"
        }


    }

    private fun resetOptions() {
        val options = mutableListOf<TextView>()
        options.add(textViewOptionOne)
        options.add(textViewOptionTwo)
        options.add(textViewOptionThree)
        options.add(textViewOptionFour)

        for (option in options) {
            option.setTextColor("#7A8089".toColorInt())
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(this, R.drawable.default_option_border_bg)

        }

    }


    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.option_one -> {
                selectedOptionView(textViewOptionOne, 1)
            }

            R.id.option_two -> {
                selectedOptionView(textViewOptionTwo, 2)
            }

            R.id.option_three -> {
                selectedOptionView(textViewOptionThree, 3)
            }

            R.id.option_four -> {
                selectedOptionView(textViewOptionFour, 4)
            }
            R.id.check_button -> {

            }

        }
    }

    private fun selectedOptionView(textView: TextView, selectedOptionNum: Int) {
        resetOptions()

        selectedOptionPosition = selectedOptionNum
        textView.setTextColor("#363A43".toColorInt())
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(this, R.drawable.selected_option_border_bg)
    }


}