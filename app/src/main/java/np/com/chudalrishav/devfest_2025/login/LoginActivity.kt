package np.com.chudalrishav.devfest_2025.login

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import np.com.chudalrishav.devfest_2025.ui.theme.DevFest2025Theme
import np.com.chudalrishav.devfest_2025.utils.DeveloperOptions
import np.com.chudalrishav.devfest_2025.utils.getDeveloperOptionsStatus
import np.com.chudalrishav.devfest_2025.utils.isAppGenuine
import np.com.chudalrishav.devfest_2025.utils.isDeviceRooted

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevFest2025Theme {
                LoginScreen()
            }
        }
        checkDeviceIntegrity()
    }

    private fun checkDeviceIntegrity() {
        val isDeviceRooted = isDeviceRooted(this)
        val developerOptionStatus = getDeveloperOptionsStatus(this)

        if (!isDeviceRooted) {
            showBetterUxAlertDialog(
                title = "Potential Threat Detected",
                message = "We have detected suspicious activity on your device that may compromise your security. Please take immediate action to protect your data."
            )
            return
        }

        if (developerOptionStatus == DeveloperOptions.ENABLED) {
            //TODO Add in Analytics for future use
        }

        if (!isAppGenuine()) {
            showAlertDialog(
                title = "App Not Genuine",
                message = "Your App is not genuine. You cannot use this application now"
            )
        }
    }

    private fun showAlertDialog(title: String, message: String) {
        val builder = AlertDialog.Builder(this)

        builder.setTitle(title)
            .setMessage(message)
            .setPositiveButton("Exit App") { dialog, which ->
                Toast.makeText(this, "Action confirmed!", Toast.LENGTH_SHORT).show()
                dialog.dismiss()
                exitFromApp()
            }
            .setCancelable(false)

        val dialog: AlertDialog = builder.create()
        dialog.show()
    }

    private fun showBetterUxAlertDialog(title: String, message: String) {
        val builder = AlertDialog.Builder(this)

        builder.setTitle(title)
            .setMessage(message)
            .setPositiveButton("Check Again") { dialog, which ->
                dialog.dismiss()
                checkDeviceIntegrity()
            }
            .setNegativeButton("Exit App") { dialog, which ->
                dialog.cancel()
                exitFromApp()
            }
            .setCancelable(false)

        val dialog: AlertDialog = builder.create()
        dialog.show()
    }

    private fun exitFromApp() {
        finish()
    }

}