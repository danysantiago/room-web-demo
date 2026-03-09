package org.dany.demo

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import androidx.room3.Room
import org.dany.demo.data.CatDatabase
import org.dany.worker.createSQLiteWasmWorker
import org.dany.worker.createSqlJsWorker

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport {
        App(createDatabase())
    }
}

/**
 * Creates a [CatDatabase]
 *
 * There are two web worker implementations to choose:
 * * [createSQLiteWasmWorker] that uses SQLite WASM
 * * [createSqlJsWorker] that uses sql.js
 */
private fun createDatabase(): CatDatabase {
    return Room.inMemoryDatabaseBuilder<CatDatabase>()
        .setDriver(createSQLiteWasmWorker())
        .build()
}