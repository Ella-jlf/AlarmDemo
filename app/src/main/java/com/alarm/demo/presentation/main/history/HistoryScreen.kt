package com.alarm.demo.presentation.main.history

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import java.util.Calendar
import java.util.Date
import kotlin.math.absoluteValue

@Composable
fun HistoryScreen() {


    val viewModel: HistoryViewModel = koinViewModel()
    val state: HistoryState by viewModel.collectAsState()
    val context = LocalContext.current
    var fromDate by remember { mutableStateOf<Long?>(null) }
    var toDate by remember { mutableStateOf<Long?>(null) }



    viewModel.collectSideEffect {
        handleSideEffect(
            context,
            it,
        )
    }


    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = {
                    showDatePicker(context) { selected ->
                        fromDate = selected
                    }
                }) {
                    Text(text = fromDate?.let { Date(it).toString() } ?: "From")
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = { fromDate = null },
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    Image(Icons.Default.Clear, contentDescription = "delete")
                }
            }


            Row(verticalAlignment = Alignment.CenterVertically){


                TextButton(onClick = {
                    showDatePicker(context) { selected ->
                        toDate = selected
                    }
                }) {
                    Text(text = toDate?.let { Date(it).toString() } ?: "To")
                }
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = { toDate = null },
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    Image(Icons.Default.Clear, contentDescription = "delete")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(

        ) {

            items(state.photoList.filter { photo ->
                val photoDate = photo.date ?: return@filter false

                val afterFrom = fromDate?.let { photoDate >= it } ?: true
                val beforeTo = toDate?.let { photoDate <= it } ?: true

                afterFrom && beforeTo
            }) { photo ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(0.dp, 6.dp)
                        .clickable { /*onSelect(photo)*/ }
                        .background(Color.Cyan, RoundedCornerShape(12.dp)),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(8.dp)
                    ) {

                        photo.path?.let {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.Gray)
                            ) {
                                AsyncImage(
                                    model = it.toUri(),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Fit
                                )
                            }
                        }

                        Column(Modifier.padding(12.dp)) {

                            Text(
                                photo.fileName ?: "Unknown",
                                color = Color.Black
                            )

                            Text(
                                Date(photo.date ?: 0L).toString(),
                                color = Color.Black
                            )
                            Row(
                                modifier = Modifier
                                    .padding(start = 8.dp, bottom = 8.dp)
                                    .align(Alignment.End),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                IconButton(
                                    onClick = {
                                        if (photo.path != null) {
                                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                                setDataAndType(
                                                    photo.path.toUri(),
                                                    context.contentResolver.getType(photo.path.toUri())
                                                )
                                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                            }
                                            context.startActivity(
                                                Intent.createChooser(
                                                    intent,
                                                    "Open with"
                                                )
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(Color.LightGray)
                                ) {
                                    Image(
                                        Icons.Default.PlayArrow,
                                        contentDescription = "open image"
                                    )
                                }

                                IconButton(
                                    onClick = {
                                        Toast.makeText(
                                            context,
                                            "To be implemented",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(Color.LightGray)
                                ) {
                                    Image(
                                        Icons.Default.LocationOn,
                                        contentDescription = "show on map"
                                    )
                                }

                                IconButton(
                                    onClick = { viewModel.deletePhoto(photo.id) },
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(Color.LightGray)
                                ) {
                                    Image(Icons.Default.Delete, contentDescription = "delete")
                                }
                            }
                        }


                    }
                }
            }
        }
    }
}

private fun handleSideEffect(
    context: Context,
    sideEffect: HistorySideEffect,
) {

}

fun showDatePicker(context: Context, onDateTimeSelected: (Long) -> Unit) {
    val calendar = Calendar.getInstance()

    DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->

            calendar.set(Calendar.YEAR, year)
            calendar.set(Calendar.MONTH, month)
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)

            TimePickerDialog(
                context,
                { _, hourOfDay, minute ->
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                    calendar.set(Calendar.MINUTE, minute)
                    calendar.set(Calendar.SECOND, 0)
                    calendar.set(Calendar.MILLISECOND, 0)

                    onDateTimeSelected(calendar.timeInMillis)
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()

        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    ).show()
}