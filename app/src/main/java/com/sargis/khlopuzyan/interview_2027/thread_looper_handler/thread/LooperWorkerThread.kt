package com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread

import android.os.Handler
import android.os.Looper
import android.util.Log

class LooperWorkerThread : Thread() {

    private lateinit var handler : Handler

    init {
        Log.e("LOG_TAG", "LooperWorkerThread - init")
        start()
    }

    override fun run() {
        Log.e("LOG_TAG", "LooperWorkerThread - run")
        // Prepare a looper on the current thread.
        // The current thread is being detected implicitly
        Looper.prepare()

        // Attach the Handler to the Looper of current thread
//        while (!::handler.isInitialized) {
            Log.e("LOG_TAG", "LooperWorkerThread - while : ${currentThread().name}")
        //            if (Looper.myLooper() != null) {
//                Log.e("LOG_TAG", "LooperWorkerThread - handler isInitialized")
        Log.e("LOG_TAG", "LooperWorkerThread - handler !isInitialized")
        handler = Handler(Looper.myLooper()!!)
        Log.e("LOG_TAG", "LooperWorkerThread - handler isInitialized")
        //            }
//        }

        // After the following line this thread will start
        // running the message loop and will not normally exit
        // the loop unless a problem happens, or you call quit()
        Looper.loop()
    }

    fun execute(block: () -> Unit) {
        if (::handler.isInitialized) {
            handler.post { block() }
        }
    }

    fun quit() {
//        Looper.myLooper()?.quit()
        if (::handler.isInitialized) {
            handler.looper.quit()
        }
    }
}