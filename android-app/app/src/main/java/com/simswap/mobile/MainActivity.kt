package com.simswap.mobile

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast

/**
 * Initial UI shell. Inference is deliberately disabled until a real,
 * validated on-device model and a configured HTTPS API are supplied.
 */
class MainActivity : Activity() {
    private var selectedImage: Uri? = null
    private lateinit var status: TextView
    private lateinit var modeGroup: RadioGroup

    private val imagePicker =
        registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                selectedImage = uri
                contentResolver.takePersistableUriPermission(
                    uri,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                status.text = "تصویر انتخاب شد. برای شروع پردازش، موتور مدل باید پیکربندی شود."
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 36, 28, 28)
        }

        val title = TextView(this).apply {
            text = "SimSwap Mobile"
            textSize = 26f
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "نسخه آزمایشی — عکس"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 24)
        }
        root.addView(subtitle)

        val choose = Button(this).apply {
            text = "انتخاب تصویر"
            setOnClickListener { imagePicker.launch(arrayOf("image/*")) }
        }
        root.addView(choose)

        modeGroup = RadioGroup(this).apply {
            orientation = RadioGroup.VERTICAL
            addView(RadioButton(this@MainActivity).apply {
                id = 1
                text = "آفلاین روی گوشی"
            })
            addView(RadioButton(this@MainActivity).apply {
                id = 2
                text = "آنلاین با سرور GPU"
            })
            check(1)
            setPadding(0, 20, 0, 20)
        }
        root.addView(modeGroup)

        val run = Button(this).apply {
            text = "شروع تعویض چهره"
            setOnClickListener {
                if (selectedImage == null) {
                    Toast.makeText(this@MainActivity, "ابتدا یک تصویر انتخاب کنید", Toast.LENGTH_SHORT).show()
                } else {
                    val mode = if (modeGroup.checkedRadioButtonId == 1) "آفلاین" else "آنلاین"
                    status.text = "حالت $mode انتخاب شده؛ موتور پردازش هنوز متصل نشده است."
                    Toast.makeText(
                        this@MainActivity,
                        "این نسخه آزمایشی هنوز پردازش واقعی انجام نمی‌دهد.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
        root.addView(run)

        status = TextView(this).apply {
            text = "برای انتخاب عکس، دکمه بالا را بزنید."
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        }
        root.addView(status)

        setContentView(root)
    }
}
