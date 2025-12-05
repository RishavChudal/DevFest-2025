package np.com.chudalrishav.devfest_2025

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import np.com.chudalrishav.devfest_2025.login.LoginActivity
import np.com.chudalrishav.devfest_2025.utils.getDeveloperOptionsStatus
import np.com.chudalrishav.devfest_2025.utils.isDeviceRooted

class SplashActivity : ComponentActivity() {
    private lateinit var splashScreen: SplashScreen
    private val checkCounter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.setKeepOnScreenCondition { true }
        enableEdgeToEdge()
        startActivity(Intent(this, LoginActivity::class.java))
    }
}