package org.dany.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch
import org.dany.demo.data.CatDatabase
import org.dany.demo.data.getCatName

@Composable
fun App(database: CatDatabase) {
    MaterialTheme {
        val cats = database.dao().getCatsFlow().collectAsState(emptyList())
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = {
                database.getCoroutineScope().launch {
                    database.dao().insertCat(getCatName())
                }
            }) {
                Text("Add Cat!")
            }
            Button(onClick = {
                database.getCoroutineScope().launch {
                    database.dao().deleteAllCats()
                }
            }) {
                Text("Clear List")
            }
            LazyColumn {
                items(cats.value) {
                    Text(it.name)
                }
            }
        }
    }
}