// FileName: NeonTasksApplication.kt
package com.rahul.auric.neontask

import android.app.Application
import com.rahul.auric.neontask.data.TaskDatabase
import com.rahul.auric.neontask.data.TaskRepository

class NeonTasksApplication : Application() {
    // Using lazy so the database and repository are only created when they're needed
    // rather than when the application starts.
    val database by lazy { TaskDatabase.getDatabase(this) }
    val repository by lazy { TaskRepository(database.taskDao()) }
}