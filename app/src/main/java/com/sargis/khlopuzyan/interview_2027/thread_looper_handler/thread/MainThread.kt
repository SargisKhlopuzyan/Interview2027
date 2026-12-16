package com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread

import android.util.Log
import java.lang.Thread.sleep

fun initThreads() {

}

val myThread = MyThread()
val myHandcraftedWorkerThread = HandcraftedWorkerThread()
val looperWorkerThread: LooperWorkerThread = LooperWorkerThread()
val myHandlerThread: MyHandlerThread = MyHandlerThread()

fun startMyThread() {
    myThread.start()
}

// HandcraftedWorkerThread

fun executeHandcraftedWorkerThread() {
    myHandcraftedWorkerThread.execute( {
        Log.e("LOG_TAG", "HandcraftedWorkerThread - block - Long running operation started")
        sleep(4000)
        Log.e("LOG_TAG", "HandcraftedWorkerThread - block - Long running operation finished")
    })

    myHandcraftedWorkerThread.execute(Runnable {
        Log.e("LOG_TAG", "HandcraftedWorkerThread - task - Long running operation started")
        sleep(4000)
        Log.e("LOG_TAG", "HandcraftedWorkerThread - task - Long running operation finished")
    })
}

fun quitHandcraftedWorkerThread() {
    myHandcraftedWorkerThread.quit()
}

// LooperWorkerThread

fun executeLooperWorkerThread() {
    looperWorkerThread.execute {
        Log.e("LOG_TAG", "LooperWorkerThread - Long running operation started")
        sleep(4000)
        Log.e("LOG_TAG", "LooperWorkerThread - Long running operation finished")
    }
}

fun quitLooperWorkerThread() {
    looperWorkerThread.quit()
}

// HandlerThread

fun executeMyHandlerThread() {
    myHandlerThread.execute {
        Log.e("LOG_TAG", "MyHandlerThread - Long running operation started")
        sleep(4000)
        Log.e("LOG_TAG", "MyHandlerThread - Long running operation finished")
    }
}

fun quitMyHandlerThread() {
    myHandlerThread.quit()
}