package com.marcosudia.quizapp.utils

import com.marcosudia.quizapp.R
import com.marcosudia.quizapp.model.Question

object Constants {
    fun getQuestions(): MutableList<Question> {
        val questions = mutableListOf<Question>()

        val quest1 = Question(
            1, "what country does this flag belong to?",
            R.drawable.br, "Brazil", "Argentina", "Germany", "France", 1
        )
        val quest2 = Question(
            2, "what country does this flag belong to?",
            R.drawable.ar, "Brazil", "Argentina", "Germany", "France", 2
        )
        val quest3 = Question(
            3, "what country does this flag belong to?",
            R.drawable.es, "Spain", "Argentina", "Germany", "France", 1
        )
        val quest4 = Question(
            4, "what country does this flag belong to?",
            R.drawable.fi, "Brazil", "Argentina", "Finland", "France", 3
        )
        val quest5 = Question(
            5, "what country does this flag belong to?",
            R.drawable.`in`, "Brazil", "Argentina", "Germany", "India", 4
        )

        questions.add(quest1)
        questions.add(quest2)
        questions.add(quest3)
        questions.add(quest4)
        questions.add(quest5)
        return questions


    }
}