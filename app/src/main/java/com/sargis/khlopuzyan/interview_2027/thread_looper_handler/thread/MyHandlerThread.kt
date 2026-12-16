package com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread

import android.os.Handler
import android.os.HandlerThread
import android.util.Log

class MyHandlerThread(threadName: String = "MyHandlerThread") : HandlerThread(threadName) {

    private lateinit var handler: Handler

    init {
        Log.e("LOG_TAG", "MyHandlerThread - init")
        start()
    }

    override fun onLooperPrepared() {
        handler = Handler(looper)
//        handler = Handler()
    }

    fun execute(block: () -> Unit) {
        if (::handler.isInitialized) {
            handler.post { block() }
        }
    }
}