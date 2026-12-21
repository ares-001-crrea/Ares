package com.ares.assistant

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 72, 48, 48)
        }

        val title = TextView(this).apply {
            text = "ARES"
            textSize = 34f
        }
        status = TextView(this).apply {
            text = "الحالة: متوقف"
            textSize = 18f
            setPadding(0, 32, 0, 32)
        }

        val start = Button(this).apply {
            text = "تشغيل وضع التجربة"
            setOnClickListener {
                askNotificationPermissionThenStart()
            }
        }
        val stop = Button(this).apply {
            text = "إيقاف"
            setOnClickListener {
                stopService(Intent(this@MainActivity, StatusService::class.java))
                status.text = "الحالة: متوقف"
            }
        }

        val note = TextView(this).apply {
            text = "هذه نسخة اختبار للواجهة والإشعار فقط. لا تستمع إلى كلمة ARES ولا تسجل الصوت بعد."
            textSize = 14f
            setPadding(0, 32, 0, 0)
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(start)
        layout.addView(stop)
        layout.addView(note)
        setContentView(layout)
    }

    private fun askNotificationPermissionThenStart() {
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 100)
            return
        }
        startStatusService()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100) startStatusService()
    }

    private fun startStatusService() {
        val intent = Intent(this, StatusService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
        status.text = "الحالة: وضع التجربة يعمل"
    }
}
