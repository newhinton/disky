package de.felixnuesse.disky

import android.content.Context
import android.util.Log
import fr.bipi.treessence.file.FileLoggerTree
import java.io.File
import timber.log.Timber
import timber.log.Timber.Tree


class LoggingUtils {

    fun configure(context: Context) {

        val externalFilesDir = try {
            context.getExternalFilesDir(null)
        } catch (_: IllegalStateException) {
            null
        } catch (_: SecurityException) {
            null
        }
        val logDirectory = selectLogDirectory(externalFilesDir, context.filesDir)

        val tree = FileLoggerTree.Builder()
            .withFileName("disky-log-%g.txt")
            .withDirName(logDirectory.absolutePath)
            .withSizeLimit(5*1048576)
            .withFileLimit(20)
            .withMinPriority(Log.DEBUG)
            .appendToFile(true)
            .build()
        Timber.plant(tree)
        Timber.plant(Timber.DebugTree())

    }
}

internal fun selectLogDirectory(externalFilesDir: File?, internalFilesDir: File): File =
    externalFilesDir?.takeIf { it.isDirectory } ?: internalFilesDir
