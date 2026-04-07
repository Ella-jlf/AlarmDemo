package com.alarm.demo.presentation.main.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.alarm.demo.domain.entity.Photo
import com.alarm.demo.presentation.main.PhotoState
import java.io.File
import java.util.Date

@Composable
fun HistoryScreen(
    state: PhotoState
) {

    LazyColumn {

        items(state.photoList) { photo ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable { /*onSelect(photo)*/ }
            ) {

                Row {

                    AsyncImage(
                        model = File(photo.path),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp)
                    )

                    Column {

                        Text(photo.fileName)

                        Text(
                            Date(photo.date).toString()
                        )

                    }
                }
            }
        }
    }
}