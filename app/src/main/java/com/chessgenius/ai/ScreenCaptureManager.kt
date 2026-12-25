package com.chessgenius.ai

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.widget.Toast

class CaptureActivity : Activity() {

    private lateinit var projectionManager: MediaProjectionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        projectionManager = getSystemService(
            Context.MEDIA_PROJECTION_SERVICE
        ) as MediaProjectionManager

        startActivityForResult(
            projectionManager.createScreenCaptureIntent(),
            1001
        )
    }

    @Deprecated("Callback legado de autorização de captura")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 1001) {
            if (resultCode == RESULT_OK && data != null) {
                val intent = Intent(
                    this,
                    CaptureService::class.java
                ).apply {
                    putExtra("resultCode", resultCode)
                    putExtra("captureData", data)
                }

                startForegroundService(intent)

                Toast.makeText(
                    this,
                    "Permissão concedida!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Captura cancelada.",
                    Toast.LENGTH_SHORT
                ).show()
            }

            finish()
        }
    }
}
