package com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread

import android.util.Log
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 1 - When there is no task to execute, the while loop inside
 * the run method is constantly checking the value of isAlive.
 * This is busy waiting and as we all know we are wasting CPU cycles.
 *
 * 2 - We are doing too much work to implement a worker thread!
 * Actually not too much really but we can avoid things like managing the queue of tasks ourselves.
 * */
class HandcraftedWorkerThread : Thread() {

    private val isAlive: AtomicBoolean = AtomicBoolean(true)

    private val taskQueue: ConcurrentLinkedQueue<Runnable> = ConcurrentLinkedQueue<Runnable>()

    init {
        Log.e("LOG_TAG", "HandcraftedWorkerThread - init")
        start()
    }

    override fun run() {
        Log.e("LOG_TAG", "HandcraftedWorkerThread - run")
        while (isAlive.get()) {
            val task = taskQueue.poll()
            task?.run()
        }
    }

    fun execute(block: () -> Unit) {
        taskQueue.add(Runnable {
            block()
        })
    }

    fun execute(task: Runnable) {
        taskQueue.add(task)
    }

    fun quit() {
        isAlive.set(false)
    }
}