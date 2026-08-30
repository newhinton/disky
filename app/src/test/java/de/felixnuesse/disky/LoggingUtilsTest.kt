package de.felixnuesse.disky

import org.junit.Assert.assertEquals
import org.junit.Test
import java.nio.file.Files

class LoggingUtilsTest {
    @Test
    fun fallsBackToInternalStorageWhenExternalLogDirectoryIsMissing() {
        val root = Files.createTempDirectory("disky-logging-test").toFile()
        try {
            val externalFilesDir = root.resolve("Android/data/de.felixnuesse.disky/files")
            val internalFilesDir = root.resolve("internal/files").apply { mkdirs() }

            assertEquals(internalFilesDir, selectLogDirectory(externalFilesDir, internalFilesDir))
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun keepsUsingExternalStorageWhenLogDirectoryExists() {
        val root = Files.createTempDirectory("disky-logging-test").toFile()
        try {
            val externalFilesDir = root.resolve("Android/data/de.felixnuesse.disky/files").apply { mkdirs() }
            val internalFilesDir = root.resolve("internal/files").apply { mkdirs() }

            assertEquals(externalFilesDir, selectLogDirectory(externalFilesDir, internalFilesDir))
        } finally {
            root.deleteRecursively()
        }
    }
}
