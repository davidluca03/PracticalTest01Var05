package ro.pub.cs.systems.eim.practicaltest01var05
import android.content.Context
import android.content.Intent
import android.util.Log

class MyThread(var ctx: Context, var string: String) : Thread() {
    var isRunning = true
    var counter = 0

    companion object {
        val SLEEP_TIME = 10000L
    }

    override fun run() {
        while(isRunning) {
            sendMessage()
            Log.d("D", "SENDING MESSAGE...")
            try {
                Thread.sleep(SLEEP_TIME)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }
    }

    fun sendMessage() {
        var intent = Intent()
        intent.setAction("com.idk_myapp.SEND_BROADCAST")

        val buttonList = string.split(", ")
        val sendWord = buttonList[counter]
        counter = (counter + 1) % buttonList.size
        intent.putExtra("BROADCAST_MESSAGE", sendWord)

        ctx.sendBroadcast(intent)
    }
    fun updateString(newString: String) {
        synchronized(this) {
            this.string = newString
        }
    }
    fun stopThread() {
        isRunning = false
    }
}