package ro.pub.cs.systems.eim.practicaltest01var05

import android.app.Service
import android.content.Intent
import android.os.IBinder

class PracticalTest01Var05Service : Service() {
    private lateinit var thread: MyThread

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        var newString = intent?.getStringExtra("TEXT_SERVICE")

        if (!::thread.isInitialized || !thread.isAlive) {
            thread = MyThread(this, newString!!)
            thread.start()
        } else {
            thread.updateString(newString!!)
        }
        return Service.START_REDELIVER_INTENT
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onDestroy() {
        thread.stopThread()
        super.onDestroy()
    }
}