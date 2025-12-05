package np.com.chudalrishav.devfest_2025.utils

import android.content.Context
import np.com.chudalrishav.devfest_2025.BuildConfig
import java.io.File

fun isDeviceRooted(context: Context): Boolean {
    return isSuperUserBinaryPathsPresent() or isRootingAppsPresent(context)
}

fun getDeveloperOptionsStatus(context: Context): DeveloperOptions {
    val isEnabled = if (BuildConfig.DEBUG) {
        runCatching {
            android.provider.Settings.Secure.getInt(
                context.contentResolver,
                android.provider.Settings.Global.ADB_ENABLED,
                0
            ) == 1
        }.getOrNull()
    } else {
        false
    }

    isEnabled?.let {
        return if (isEnabled) {
            DeveloperOptions.ENABLED
        } else {
            DeveloperOptions.DISABLED
        }
    } ?: run {
        return DeveloperOptions.UNKNOWN
    }
}

fun isAppGenuine(): Boolean {
    //TODO Integrate Firebase for PlayStore Integrity Check
    return true
}

enum class DeveloperOptions {
    ENABLED,
    DISABLED,
    UNKNOWN
}

private val superUserBinaryPaths = listOf(
    "/system/bin/su",
    "/system/xbin/su",
    "/sbin/su",
    "/vendor/bin/su",
)

private val rootingAppsPackageNames = listOf(
    "com.koushikdutta.superuser",
    "com.noshufou.android.su",
    "com.keramidas.TitaniumBackup",
    "com.oasisfeng.greenify",
    "com.chelpus.luckypatcher"
)

private fun isSuperUserBinaryPathsPresent(): Boolean {
    return superUserBinaryPaths.any() { paths ->
        File(paths).exists()
    }
}

private fun isRootingAppsPresent(context: Context): Boolean {
    val packageManager = context.packageManager
    return rootingAppsPackageNames.any { packageName ->
        runCatching {
            packageManager.getPackageInfo(packageName, 0)
            true
        }.getOrDefault(false)
    }
}