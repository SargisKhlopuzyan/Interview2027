package com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread

import android.util.Log

class MyThread : Thread() {

    //IMPORTANT - as soon as run is finished, the thread is destroyed.
    override fun run() {
        Log.e("LOG_TAG", "MyThread - run")
        longRunningOperation()
    }

    private fun longRunningOperation() {
        Log.e("LOG_TAG", "MyThread - Long running operation started")
        sleep(5000)
        Log.e("LOG_TAG", "MyThread - Long running operation finished")
    }
}