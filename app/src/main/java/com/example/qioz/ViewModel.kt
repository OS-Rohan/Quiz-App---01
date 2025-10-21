package com.example.qioz

import  androidx.lifecycle.ViewModel

class ViewModel: ViewModel() {
    private var quizgame = local_data_qs.Questions
    var qsindex =0
    private var correct =0
    private var incorrect =0
    private var totalscore =0



    fun getcurrentquestion() : quiz_data{

        return quizgame[qsindex]

    }
    fun getnextQuestion(): quiz_data?{
        qsindex++
        return if (qsindex<quizgame.size){
            quizgame[qsindex]
        }
        else{
            null
        }
    }
    fun checkanswer(useranswer:Int){
        val currentqs = quizgame[qsindex]

        if (useranswer==currentqs.ansindx){
            correct++
            totalscore+=5
        }
        else{
            incorrect++
        }
    }
    fun gettotal(): Int {
        return totalscore
    }
    fun correct(): Int {
        return correct
    }
    fun incorrect(): Int {
        return incorrect
    }

}