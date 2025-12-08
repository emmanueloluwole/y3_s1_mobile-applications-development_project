package com.example.project.work

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.project.data.FlashcardDb

class CleanupWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        return try {
            // ✅ Get database instance
            val db = FlashcardDb.getInstance(applicationContext)
            val deckDao = db.deckDao()

            // ✅ Call cleanup query (deletes decks with no cards)
            deckDao.deleteEmptyDecks()

            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure()
        }
    }
}
