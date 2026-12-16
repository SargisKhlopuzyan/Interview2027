package com.sargis.khlopuzyan.interview_2027

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.executeHandcraftedWorkerThread
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.executeLooperWorkerThread
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.executeMyHandlerThread
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.initThreads
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.quitHandcraftedWorkerThread
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.quitLooperWorkerThread
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.quitMyHandlerThread
import com.sargis.khlopuzyan.interview_2027.thread_looper_handler.thread.startMyThread
import com.sargis.khlopuzyan.interview_2027.ui.theme.Interview2027Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initThreads()
        enableEdgeToEdge()
        setContent {
            Interview2027Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier.padding(innerPadding)
                    ) {
//                        Button(onClick = {
//                            initThreads()
//                        }) {
//                            Text(text = "Init Threads")
//                        }

                        // MyThread

                        Button(onClick = {
                            startMyThread()
                        }) {
                            Text(text = "Start MyThread")
                        }

                        // HandcraftedWorkerThread

                        Button(onClick = {
                            executeHandcraftedWorkerThread()
                        }) {
                            Text(text = "execute HandcraftedWorkerThread")
                        }
                        Button(onClick = {
                            quitHandcraftedWorkerThread()
                        }) {
                            Text(text = "quit HandcraftedWorkerThread")
                        }

                        // LooperWorkerThread

                        Button(onClick = {
                            executeLooperWorkerThread()
                        }) {
                            Text(text = "execute LooperWorkerThread")
                        }
                        Button(onClick = {
                            quitLooperWorkerThread()
                        }) {
                            Text(text = "quit LooperWorkerThread")
                        }

                        // MyHandlerWorkerThread

                        Button(onClick = {
                            executeMyHandlerThread()
                        }) {
                            Text(text = "execute MyHandlerThread")
                        }
                        Button(onClick = {
                            quitMyHandlerThread()
                        }) {
                            Text(text = "quit MyHandlerThread")
                        }
                    }
                }
            }
        }
    }
}